package com.nit.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.Member;

@Repository
public interface MemberRepo extends JpaRepository<Member, Long> {
    List<Member> findByExpiryDateBefore(LocalDate date);
}
