package com.klef.fsad.exam.InsemSkill.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.InsemSkill.entity.EntityTransport;
import com.klef.fsad.exam.InsemSkill.service.ServiceTransport;

@RestController
@RequestMapping("/transport")
public class ControllerTransport 
{

    @Autowired
    ServiceTransport service;

    @PostMapping("/add")
    public EntityTransport addTransport(@RequestBody EntityTransport t)
    {
        return service.addTransport(t);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id)
    {
        return service.deleteTransport(id);
    }

}