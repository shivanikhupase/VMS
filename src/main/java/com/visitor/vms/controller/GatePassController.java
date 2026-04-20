package com.visitor.vms.controller;

import com.visitor.vms.model.GatePass;
import com.visitor.vms.service.GatePassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GatePassController {

    @Autowired
    private GatePassService service;

    // Create Visitor
    @PostMapping("/visitor")
    public GatePass createVisitor(@RequestBody GatePass gp) {
        return service.createVisitor(gp);
    }

    // Verify OTP
    @PostMapping("/verify")
    public GatePass verifyOtp(@RequestParam String otp) {
        return service.verifyOtp(otp);
    }

    // Exit Visitor
    @PostMapping("/exit")
    public GatePass exitVisitor(@RequestParam Long id) {
        return service.exitVisitor(id);
    }
}
