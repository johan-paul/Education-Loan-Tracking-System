package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Guarantor;
import com.examly.springapp.service.GuarantorService;

@RestController
@RequestMapping("/api/guarantors")
public class GuarantorController {

    @Autowired
    private GuarantorService guarantorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Guarantor createGuarantor(@RequestBody Guarantor guarantor) {
        return guarantorService.saveGuarantor(guarantor);
    }

    @GetMapping
    public List<Guarantor> getAllGuarantors() {
        return guarantorService.getAllGuarantors();
    }

    @GetMapping("/{id}")
    public Guarantor getGuarantorById(@PathVariable long id) {
        return guarantorService.getGuarantorById(id);
    }
}
