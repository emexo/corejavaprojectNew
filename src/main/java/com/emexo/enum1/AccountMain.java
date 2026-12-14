package com.emexo.enum1;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class AccountMain {
    static void main() {

        log.info("Account Type: " + AccountType.SAVINGS.getAccountTYpe());
    }
}
