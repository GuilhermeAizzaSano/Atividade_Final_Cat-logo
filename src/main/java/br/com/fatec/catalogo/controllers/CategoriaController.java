package br.com.fatec.catalogo.controllers;

import br.com.fatec.catalogo.models.CategoriaModel;
import br.com.fatec.catalogo.services.AuditoriaService;
import br.com.fatec.catalogo.services.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private AuditoriaService auditoriaService;

    @GetMapping("/novo")
    @PreAuthorize("hasRole('ADMIN')")
    public String exibirForm(Model model) {
        model.addAttribute("categoria", new CategoriaModel());
        return "cadastro-categoria";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid CategoriaModel categoria,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes,
                         Authentication auth) {
        if (result.hasErrors()) {
            return "cadastro-categoria";
        }

        boolean isNova = categoria.getIdCategoria() == null || categoria.getIdCategoria() == 0;
        try {
            categoriaService.salvar(categoria);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("erroNegocio", ex.getMessage());
            return "cadastro-categoria";
        }

        String acao = isNova ? "CRIACAO" : "EDICAO";
        auditoriaService.registrar(acao, "CATEGORIA", categoria.getNome(), null, auth.getName());

        String horario = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Operacao concluida com sucesso as " + horario + ".");
        return "redirect:/produtos";
    }
}
