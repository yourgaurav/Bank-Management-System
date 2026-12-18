package org.gauravkothale;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<Account>();

    public Bank(List<Account> accounts){
        this.accounts = accounts;
    }

    public Bank() {

    }

    public Account openAccount(String name){
        Account account = new Account(accounts.size()+1001,name,0.0);
        accounts.add(account);
        return account;
    }

    public Account findAccount(double accountNumber){

        for(Account account: accounts){

            if(account.getAccountNumber() == accountNumber){
                return account;
            }
        }
        return null;
    }

    public List<Account> listAccounts(){
        return new ArrayList<>(accounts);
    }

}
