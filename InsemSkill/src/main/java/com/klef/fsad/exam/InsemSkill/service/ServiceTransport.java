package com.klef.fsad.exam.InsemSkill.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.InsemSkill.entity.EntityTransport;
import com.klef.fsad.exam.InsemSkill.repository.RepositoryTransport;

@Service
public class ServiceTransport 
{

    @Autowired
    RepositoryTransport repo;

    public EntityTransport addTransport(EntityTransport t)
    {
        return repo.save(t);
    }

    public String deleteTransport(int id)
    {
        repo.deleteById(id);
        return "Transport Deleted Successfully";
    }

}