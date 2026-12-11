package br.edu.ifpb.demojtev2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public String getPaginaAlunos() {
        return "alunos/cadastro";
    }

    @PostMapping
    public String cadastrarAluno(@ModelAttribute Aluno aluno) {
        alunoService.cadastrar(aluno);
        return "redirect:/alunos"; // Redireciona para a página de alunos após o cadastro
    }

    @GetMapping("/listar")
    public String listarAlunos(Model model) {
        var alunos = alunoService.listarAlunos();
        model.addAttribute("alunos", alunos);
        return "alunos/listar";
    }

    @GetMapping("{id}")
    public String detalhesAluno(@ModelAttribute("id") Long id, Model model) {
        var aluno = alunoService.listarAlunos().stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("aluno", aluno);
        return "templates/modal-aluno-detalhes";
    }
}
