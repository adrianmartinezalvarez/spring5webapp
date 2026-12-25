package guru.springframework.spring5webapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
class CatalogController {
    private final Catalog service;

    CatalogController(Catalog service) {
        this.service = service;
    }

    @GetMapping("/")
    String index(@RequestParam(defaultValue = "") String q, Model model) {
        try {
            model.addAttribute("books", service.search(q));
            model.addAttribute("query", q.strip());
        } catch (IllegalArgumentException invalid) {
            model.addAttribute("error", invalid.getMessage());
        }
        return "index";
    }
}
