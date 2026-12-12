
package com.example.exampledemo.service;

import com.example.exampledemo.modal.BankAccount;
import org.springframework.beans.factory.annotation.Autowired;

public class BankService {

    private String bankName;
    private String bankPinCode;

    @Autowired
    private BankAccount account;




    // Setter Injection
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setBankPinCode(String bankPinCode) {
        this.bankPinCode = bankPinCode;
    }


    public void show() {
        System.out.println("Bank name: " + bankName);
        System.out.println("Bank code: " + bankPinCode);
        account.display();
    }
}
