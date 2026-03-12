package com.klef.fsad.exam.InsemSkill.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.exam.InsemSkill.entity.EntityTransport;

@Repository
public interface RepositoryTransport extends JpaRepository<EntityTransport, Integer>
{

}