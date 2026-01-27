package com.roomexpensetracker.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="months", uniqueConstraints=@UniqueConstraint(columnNames= {"month", "year"}))
@Getter
@Setter
public class Month {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long monthId;
	
	private int month;
	private int year;
	private boolean isclosed = false;
}
