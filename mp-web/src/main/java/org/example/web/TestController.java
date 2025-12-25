package org.example.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Leo
 */
@RestController
public class TestController {

    @RequestMapping("/test")
    private String test() {
        return "test";
    }
}
