package com.visitor.vms.service;

import com.visitor.vms.model.GatePass;
import com.visitor.vms.repository.GatePassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class GatePassService {

    @Autowired
    private GatePassRepository repo;

    // 1. Create Visitor + Generate OTP
    public GatePass createVisitor(GatePass gatePass) {
        String otp = String.valueOf((int)(Math.random() * 9000) + 1000);
        gatePass.setOtp(otp);
        gatePass.setVerified(false);
        return repo.save(gatePass);
    }

    // 2. Verify OTP + Entry
    public GatePass verifyOtp(String otp) {
        GatePass gp = repo.findByOtp(otp).orElse(null);

        if (gp != null) {
            gp.setVerified(true);
            gp.setEntryTime(LocalDateTime.now());
            return repo.save(gp);
        }
        return null;
    }

    // 3. Exit Visitor
    public GatePass exitVisitor(Long id) {
        GatePass gp = repo.findById(id).orElse(null);

        if (gp != null) {
            gp.setExitTime(LocalDateTime.now());
            return repo.save(gp);
        }
        return null;
    }
}
