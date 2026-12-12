package org.cfs.securityp03;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BankController {
    @Autowired
    AccountService accountService;

    //Only Accesible By user
    @GetMapping("/balance")

    public String getBalance() {
        return accountService.getBalance();

    }
//Only Accesible By Admin

    @PostMapping("/close")
    public String closeAccount() {
        return accountService.closeAccount();

//      Accesible all user
    }

    @GetMapping("/about")
    public String about() {
        return "Welcome to the Bank";

    }
}
