package com.example.numberguessing.controller;

import com.example.numberguessing.model.Game;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@SessionAttributes("game")
public class GameController {

  @ModelAttribute("game")
  public Game setupGame() {
    return new Game(6, 3); // デフォルト初級
  }

  @GetMapping("/")
  public String index() {
    return "index";
  }

  @PostMapping("/start")
  public String startGame(@RequestParam int level, Model model) {
    int maxAnswer = 6;
    int maxCount = 3;

    switch (level) {
      case 1: maxAnswer = 6;    maxCount = 3;  break;
      case 2: maxAnswer = 13;   maxCount = 5;  break;
      case 3: maxAnswer = 100;  maxCount = 7;  break;
      case 4: maxAnswer = 1000; maxCount = 10; break;
    }

    model.addAttribute("game", new Game(maxAnswer, maxCount));
    return "index";
  }

  @PostMapping("/guess")
  public String guess(@RequestParam int number, @ModelAttribute("game") Game game, Model model) {
    String result = game.guess(number);
    if (result == "error") {
      model.addAttribute("error", "Error: invalid value");
      return "index";
    } else {
      model.addAttribute("result", result);
      return "index";
    }
  }
}

