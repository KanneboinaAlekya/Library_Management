package com.example._1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example._1.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {}




