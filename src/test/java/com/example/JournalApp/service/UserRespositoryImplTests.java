package com.example.JournalApp.service;

import com.example.JournalApp.repository.UserRepository;
import com.example.JournalApp.repository.UserRespositoryImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserRespositoryImplTests {
    @Autowired
    private UserRespositoryImpl userRespositoryImpl;

    @Test
    public void testUserRepositoryImpl(){
        userRespositoryImpl.getUserForSA();
    }
}
