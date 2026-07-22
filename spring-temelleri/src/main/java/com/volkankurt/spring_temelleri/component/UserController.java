package com.volkankurt.spring_temelleri.component;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller(value = "bean2")
//@ResponseBody //Controllerin bir restAPI olabilmesi için ikinci bir yardımcı anatasyona ihtiyacımız vardır.
// bu iki anatasyonu aynı çatı altında tek anatasyonla yapabiliriz.

@RestController(value = "RestTestBean")
public class UserController {
}
