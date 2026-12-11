package br.edu.ifpb.demojtev2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class IndexController {

    @GetMapping
    public String index(Model model) {
        model.addAttribute("nome", "Renê");
        return "index";
    }

    @GetMapping("/sobre")
    public String sobre() {
        return "sobre/pagina-sobre";
    }
}
