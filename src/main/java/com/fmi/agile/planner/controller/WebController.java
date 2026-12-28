package com.fmi.agile.planner.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

  @GetMapping("/signup")
  public String signup() {
    return "signup";
  }

  @GetMapping("/login")
  public String login() {
    return "login";
  }

  @GetMapping("/index")
  public String home() {
    return "index";
  }
}
