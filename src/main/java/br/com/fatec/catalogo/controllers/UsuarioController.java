package br.com.fatec.catalogo.controllers;

import br.com.fatec.catalogo.models.UsuarioModel;
import br.com.fatec.catalogo.services.AuditoriaService;
import br.com.fatec.catalogo.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private AuditoriaService auditoriaService;

    @GetMapping("/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("usuario", new UsuarioModel());
        return "cadastro-usuario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid UsuarioModel usuario,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes,
                         Authentication auth) {
        if (result.hasErrors()) {
            return "cadastro-usuario";
        }

        boolean isNovo = usuario.getIdUsuario() == null;
        try {
            usuarioService.salvar(usuario);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("erroNegocio", ex.getMessage());
            return "cadastro-usuario";
        }

        String acao = isNovo ? "CRIACAO" : "EDICAO";
        auditoriaService.registrar(acao, "USUARIO", usuario.getUsername(), "Perfil: " + usuario.getRole(), auth.getName());

        String horario = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Operacao concluida com sucesso as " + horario + ".");
        return "redirect:/produtos";
    }
}
