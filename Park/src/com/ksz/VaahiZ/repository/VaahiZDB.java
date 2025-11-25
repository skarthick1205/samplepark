package com.ksz.VaahiZ.repository;

import com.ksz.VaahiZ.dto.LoginInfo;
import com.ksz.VaahiZ.dto.Operator;

public class VaahiZDB {
    private LoginInfo credentials = new LoginInfo();
    public boolean isValidUser(String userName, String password){
        return userName.equals(credentials.getUserName()) && password.equals(credentials.getPassword());
    }



    public void insertLibrarian(Operator operator){
        //insert query
    }

    public Operator getUserInfo(String id){
        //get query
        return new Operator();
    }
}
