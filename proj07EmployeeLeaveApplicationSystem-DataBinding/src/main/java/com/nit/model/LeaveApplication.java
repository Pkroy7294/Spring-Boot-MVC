package com.nit.model;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@RequestMapping
@NoArgsConstructor
public class LeaveApplication {
	private String employeeName;
	private String leaveType;
	private String fromDate;
	private String toDate;
	private String reason;
}
