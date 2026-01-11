package com.leong.service;

import com.leong.entity.GamingSession;
import com.leong.repository.GamingSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GamingSessionService {
    @Autowired
    private GamingSessionRepository gamingSessionRepository;

    public List<GamingSession> findAll(){return gamingSessionRepository.findAll();}

    public GamingSession findById(Long id){return gamingSessionRepository.findById(id).orElse(null);}

    public GamingSession save(GamingSession gamingSession){return gamingSessionRepository.save(gamingSession);}

    public void deleteById(Long id){gamingSessionRepository.deleteById(id);}



}
