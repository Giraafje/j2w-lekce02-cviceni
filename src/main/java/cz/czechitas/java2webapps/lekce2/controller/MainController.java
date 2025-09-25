package cz.czechitas.java2webapps.lekce2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.time.LocalTime;

// MVC (MODEL - VIEW - CONTROLLER) architecture
@Controller
public class MainController {
  @GetMapping("/datum") //for index.html "/", else the route
  public ModelAndView datum() {
    //datum = name of the template (datum.ftlh)
    ModelAndView modelAndView = new ModelAndView("datum");
    modelAndView.addObject("datum", LocalDate.now()); //set a value to the variable datum
    return modelAndView;
  }

  @GetMapping("/cas") //for index.html "/", else the route
  public ModelAndView cas() {
    //cas = name of the template (cas.ftlh)
    ModelAndView modelAndView = new ModelAndView("cas");
    modelAndView.addObject("cas", LocalTime.now()); //set a value to the variable cas
    return modelAndView;
  }
}
