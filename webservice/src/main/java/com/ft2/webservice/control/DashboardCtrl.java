package com.ft2.webservice.control;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class DashboardCtrl {
    
    @GetMapping("/pra")
    public String dashAwal(){
        return "/dashboard/dashboardLogin";
    }

    @GetMapping("/")
    public String dashboard(HttpSession session, Model model){
        String tujuan ="";
        // Cek session 
        Object userlogin = session.getAttribute("userlogin");
        // System.out.println(userlogin);
        if (userlogin == null) {
            userlogin = new String();
        }
        if (userlogin.equals("")) {
            tujuan = "/dashboard/dashboardLogin";
        }else{
            tujuan = "/dashboard/dashboard";
        }

        model.addAttribute("hUserName", "Halo,"+ userlogin.toString()+"!");
        return tujuan;
    }

    @GetMapping("/setsession/{user}")
    public String setSession(HttpServletRequest request,
                             @PathVariable String user, Model model){
        request.getSession().setAttribute("userlogin",user );
        model.addAttribute("hUserName","Halo,"+ user.toString()+"!");
        return "/dashboard/dashboard";
    }

    @GetMapping("/login")
    public String login(HttpSession session){
         String tujuan ="";
        // Cek session 
        Object userlogin = session.getAttribute("userlogin");
        // System.out.println(userlogin);
        if (userlogin != null) {
             tujuan = "/dashboard/dashboard";
        }else{
             tujuan = "/dashboard/login";
        }
        return tujuan;
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request){
        request.getSession().invalidate(); // kill session
        return "/dashboard/dashboardLogin";
    }

}
