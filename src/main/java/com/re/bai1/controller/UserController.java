package com.re.bai1.controller;

import com.re.bai1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address")
public class UserController {
    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            StringBuilder errorMsg = new StringBuilder();

            for(FieldError error: bindingResult.getFieldErrors()){
                errorMsg.append(error.getDefaultMessage()).append("; ");
            }

            return ResponseEntity.badRequest().body(errorMsg.toString());
        }

        // logic lưu database ở đây

        return ResponseEntity.ok("Cập nhật địa chỉ thành công");
    }
}
