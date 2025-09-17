package com.example.demo.controller;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.sql.Connection;

@RestController

public class TestDbController {
    @Autowired DataSource ds;

       @GetMapping("/test-db")
    public String testDb() throws Exception {
        try (Connection conn = ds.getConnection()) {
            return "✅ Connected to " + conn.getMetaData().getURL();
        }
    }
}
