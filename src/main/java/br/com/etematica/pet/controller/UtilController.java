package br.com.etematica.pet.controller;

import br.com.etematica.pet.service.UtilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/util")
@CrossOrigin
public class UtilController {

    @Autowired
    UtilService utilService;

    @GetMapping("/importProduct")
    public String importProduct() {
        return utilService.importProducts();
    }
}
