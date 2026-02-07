package com.xenspire.reachout.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class HellowWorldController {
  private static final Logger LOGGER =LoggerFactory.getLogger(HellowWorldController.class);
  











  @GetMapping("/")
  public String requestMethodName() {
    LOGGER.info("testing helo Mayank");
    return "Hello World";
  }
}
