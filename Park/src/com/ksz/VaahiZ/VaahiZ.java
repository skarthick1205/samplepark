package com.ksz.VaahiZ;

import com.ksz.VaahiZ.features.Login.Login;

public class VaahiZ {
   public static String version="0.0.1";
    public static void main(String[] args) {
        VaahiZ vaahiZ=new VaahiZ();
        vaahiZ.init();
    }
    public void init()
    {
        System.out.println("Welcome To Vaahiz Application"+ version);
        Login login=new Login();
        login.initLogin();
    }
}
