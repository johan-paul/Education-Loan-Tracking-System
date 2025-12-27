package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guarantor;
import com.examly.springapp.repository.GuarantorRepo;

@Service
public class GuarantorService {

    @Autowired
    private GuarantorRepo guarantorRepo;

    public Guarantor saveGuarantor(Guarantor guarantor) {
        return guarantorRepo.save(guarantor);
    }

    public List<Guarantor> getAllGuarantors() {
        return guarantorRepo.findAll();
    }

    public Guarantor getGuarantorById(long id) {
        return guarantorRepo.findById(id).orElse(null);
    }
}
