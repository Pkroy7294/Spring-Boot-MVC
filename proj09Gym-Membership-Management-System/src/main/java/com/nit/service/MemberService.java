package com.nit.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Member;
import com.nit.repository.MemberRepo;


@Service
public class MemberService implements IMemberService {
	
	@Autowired
	private MemberRepo repo;
	
	public MemberService(MemberRepo repo) {
		this.repo = repo;
	}

	@Override
	public List<Member> findAll() {
		return repo.findAll();
	}

	@Override
	public Optional<Member> findById(Long id) {
		return repo.findById(id);
	}

	@Override
	public Member UpdateMember(Member m) {
		return repo.save(m);
	}

	@Override
	public String deleteByMember(Long id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return "this memeber is deleted"+id;
		}
		else 
			return "Member not exist";
	}

	@Override
	public List<Member> findExpried(LocalDate date) {
		return repo.findByExpiryDateBefore(date);
	}

	@Override
	public Member addMember(Member m) {
		return repo.save(m);
	}

}
