package com.roomexpensetracker.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.roomexpensetracker.config.SecurityUtil;
import com.roomexpensetracker.dto.SettlementResponseDTO;
import com.roomexpensetracker.entity.Expense;
import com.roomexpensetracker.entity.ExpenseType;
import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.entity.Presence;
import com.roomexpensetracker.entity.Settlement;
import com.roomexpensetracker.entity.User;
import com.roomexpensetracker.mapper.SettlementMapper;
import com.roomexpensetracker.repository.ExpenseRepository;
import com.roomexpensetracker.repository.MonthRepository;
import com.roomexpensetracker.repository.PresenceRepository;
import com.roomexpensetracker.repository.SettlementRepository;
import com.roomexpensetracker.repository.UserRepository;
import com.roomexpensetracker.service.SettlementService;


@Service
public class SettlementServiceImpl implements SettlementService {
	
	private final SecurityUtil secUtil;
	private final ExpenseRepository expenseRepo;
	private final PresenceRepository presenceRepo;
	private final MonthRepository monthRepo;
	private final SettlementRepository settlementRepo;
//	private final UserRepository userRepo;
	
	
	SettlementServiceImpl(
			SecurityUtil secUtil,
			ExpenseRepository expenseRepo,
			PresenceRepository presenceRepo,
			MonthRepository monthRepo,
			SettlementRepository settlementRepo
//			UserRepository userRepo
			){
		this.secUtil = secUtil;
		this.expenseRepo = expenseRepo;
		this.presenceRepo = presenceRepo;
		this.monthRepo = monthRepo;
		this.settlementRepo = settlementRepo;
//		this.userRepo = userRepo;
	}

	@Override
	@Transactional
	public List<SettlementResponseDTO> calculateSettlement(LocalDate date) {
		List<SettlementResponseDTO> res = new ArrayList<>();
		List<Settlement> settlements = calculate(date);
		for(Settlement s: settlements) {
			SettlementResponseDTO dto = SettlementMapper.toDTO(s);
			res.add(dto);
		}
		return res;
	}
		
	public List<Settlement> calculate(LocalDate date){
		
		User user = secUtil.getCurUser();
		
		Month month = monthRepo.findByMonthAndYearAndRoom(date.getMonthValue(),
				date.getYear(), user.getRoom())
				.orElseThrow(() -> new RuntimeException("NO Month Found..!"));
		
		if(month.isIsclosed()) throw new RuntimeException("Month has closed");
		
		List<User> users = user.getRoom().getUsers();
		List<Expense> expensesOfMonth = expenseRepo.findByMonthMonthId(month.getMonthId());
		List<Presence> presences = presenceRepo.findByMonth(month);
		
		
		int daysInMonth = YearMonth.of(date.getYear(), date.getMonth()).lengthOfMonth();
		
		BigDecimal fixedTotal = BigDecimal.ZERO;
		BigDecimal variableTotal = BigDecimal.ZERO;
		
		Map<Long, BigDecimal> totalPaidPerUser = new HashMap<>();
		
		for(Expense ex: expensesOfMonth) {
			if(ex.getType() == ExpenseType.FIXED) {
				fixedTotal = fixedTotal.add(ex.getAmount());
			}
			else if(ex.getType() == ExpenseType.VARIABLE) {
				variableTotal = variableTotal.add(ex.getAmount());
			}
			
			totalPaidPerUser.merge(ex.getPaidBy().getUserId(), ex.getAmount(), BigDecimal::add);
		}
		
		Map<Long, Integer> absentDaysPerUser = new HashMap<>();
		
		for(Presence ab : presences) {
			long userId1 = ab.getUser().getUserId();
			int days = (int) (ab.getAbsentTo().toEpochDay() - ab.getAbsentFrom().toEpochDay()+1);
			absentDaysPerUser.merge(userId1, days, Integer::sum);
		}
		
		int totalPresenceDays= 0;
		
		Map<Long, Integer> userPresentDays = new HashMap<>();
		for(User u: users) {
			int totalAbsences = absentDaysPerUser.getOrDefault(u.getUserId(), 0);
			userPresentDays.put(u.getUserId(), daysInMonth - totalAbsences);
			totalPresenceDays += daysInMonth - totalAbsences;
		}
		
		if(users.size() == 0) throw new RuntimeException("there are No users..!");
		
		
		BigDecimal fixedSharePerUser = fixedTotal.divide(BigDecimal.valueOf(users.size()), 2, RoundingMode.HALF_UP);
		
		List<Settlement> settlements = new ArrayList<>();
		
		for(User u: users) {
			BigDecimal variableSharePerUser = BigDecimal.ZERO;
			
			BigDecimal paidAmountByUser = totalPaidPerUser.getOrDefault(u.getUserId(), BigDecimal.ZERO);
			
			
			if(totalPresenceDays >0) {
				int userDays = userPresentDays.getOrDefault(u.getUserId(),0);
				variableSharePerUser = variableTotal.
						multiply(BigDecimal.valueOf(userDays))
						.divide(BigDecimal.valueOf(totalPresenceDays), 2, RoundingMode.HALF_UP);
			}
			
			
			BigDecimal totalShare = fixedSharePerUser.add(variableSharePerUser);
			BigDecimal netBalance = paidAmountByUser.subtract(totalShare);
			
			Settlement s = new Settlement();
			s.setFixedShare(fixedSharePerUser);
			s.setMonth(month);
			s.setNetBalance(netBalance);
			s.setPaidAmount(paidAmountByUser);
			s.setTotalShare(totalShare);
			s.setUser(u);
			s.setVariableShare(variableSharePerUser);
			
			settlements.add(s);
		}
		
		return settlements;
		
	}
	
	

	@Override
	@Transactional
	public void persistSettlementAndCloseMonth(LocalDate date) {
		// TODO Auto-generated method stub
		
		User user = secUtil.getCurUser();
				
		Month month = monthRepo.findByMonthAndYearAndRoom(date.getMonthValue(),date.getYear(),
				 user.getRoom())
				.orElseThrow(() -> new RuntimeException("No month Found..!"));
		
		List<Settlement> settlementData = calculate(date);
		
		settlementRepo.deleteByMonth(month);
		
		for(Settlement s: settlementData) {
			
			
			settlementRepo.save(s);
		}
		
		month.setIsclosed(true);
		monthRepo.save(month);
	}

}
