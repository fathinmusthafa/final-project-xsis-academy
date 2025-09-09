package com.ft2.apiservice.restcontrols;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.repository.CustomerChatRepo;

@RestController
@RequestMapping("/api/chatcustomer")
@CrossOrigin("*")
public class CustomerChatRestControl {

    @Autowired
    private CustomerChatRepo customerChatRepo;

    // @GetMapping("/{id}")
    // CustomerChatModel getChatById(@PathVariable long id){
    //     return customerChatRepo.getChatById(id);
    // }

    @GetMapping("/{id}")
    Map<String, Object> getById(@PathVariable long id){
        return customerChatRepo.getById(id);
    }
}
