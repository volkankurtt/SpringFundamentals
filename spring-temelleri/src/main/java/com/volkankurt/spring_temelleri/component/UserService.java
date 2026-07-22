package com.volkankurt.spring_temelleri.component;

import org.springframework.stereotype.Service;

@Service (value = "bean4")  // eğer tek parametre kullanacaksam value yazmasam da bean4 ismi kabul ediliyor.
// birden fazla parametre gireceksek , ile bölüp value değerini value yazarak belirtmemiz lazım.
public class UserService {
}
