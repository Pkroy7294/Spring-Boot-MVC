package com.nit.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class StudentFeedback {
	@NonNull
	private String studentName;
	
	@NonNull
	private String courseName;
	
	@NonNull
	private int rating;
}
