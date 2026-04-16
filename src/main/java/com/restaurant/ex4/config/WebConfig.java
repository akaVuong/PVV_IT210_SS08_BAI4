package com.restaurant.ex4.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration @EnableWebMvc
@ComponentScan(basePackages = " com.restaurant.ex4")
public class WebConfig implements WebMvcConfigurer {}