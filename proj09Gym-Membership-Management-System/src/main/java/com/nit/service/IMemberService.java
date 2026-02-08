package com.nit.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.nit.entity.Member;

public interface IMemberService {
	public List<Member> findAll();

	public Member addMember(Member m);

	public Optional<Member> findById(Long id);

	public Member UpdateMember(Member m);

	public String deleteByMember(Long id);

	public List<Member> findExpried(LocalDate date);
}