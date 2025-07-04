package com.sable.sable;

import java.time.LocalDate; // Nouveau : Importation de CrossOrigin
import java.time.format.DateTimeFormatter;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // Nouveau : Autorise les requêtes depuis le frontend
public class WelcomeController {

    @GetMapping("/api/welcome")
    public String getWelcomeMessage() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formattera = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        String formattedDate = today.format(formattera);
        return "Bienvenue sur l'application Pokerrzrt giiiiiiiiiiiiiiiiiiiiiiii  eaaaaaaaaaaaaaaaaeeeeeeeeeeeeeeeeeeeeeeghe    weee    teeerezzzzzzzzzzzzzzzzzzzzzsrrrrrrrrrrrrrrrrrrrr ! Aujourd'hui, nous sommes  ici   aaa la ffffffffaaaaaaaaaaaabbbbb   le les apostrophes "
                + formattedDate
                + ".";
    }
}