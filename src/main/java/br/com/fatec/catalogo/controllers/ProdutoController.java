package br.com.fatec.catalogo.controllers;

import br.com.fatec.catalogo.models.ProdutoModel;
import br.com.fatec.catalogo.services.AuditoriaService;
import br.com.fatec.catalogo.services.CategoriaService;
import br.com.fatec.catalogo.services.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private AuditoriaService auditoriaService;

    @GetMapping
    public String listar(@RequestParam(value = "nome", required = false) String nome,
                         @RequestParam(value = "categoriaId", required = false) Long categoriaId,
                         Model model) {

        if (nome != null && !nome.isBlank()) {
            model.addAttribute("produtos", service.listarPorNome(nome));
        } else if (categoriaId != null) {
            model.addAttribute("produtos", service.listarPorCategoria(categoriaId));
        } else {
            model.addAttribute("produtos", service.listarTodos());
        }

        model.addAttribute("categorias", categoriaService.listarTodas());
        return "lista-produtos";
    }

    @GetMapping("/auditoria")
    public String auditoria(Model model) {
        model.addAttribute("registros", auditoriaService.listarTodos());
        return "auditoria-produtos";
    }

    @GetMapping("/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("produto", new ProdutoModel());
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "cadastro-produto";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("produto") ProdutoModel produto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes,
                         Authentication auth) {
        if (result.hasErrors()) {
            model.addAttribute("categorias", categoriaService.listarTodas());
            return "cadastro-produto";
        }

        boolean isNovo = produto.getIdProduto() == 0;
        try {
            service.salvar(produto);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("categorias", categoriaService.listarTodas());
            model.addAttribute("erroNegocio", ex.getMessage());
            return "cadastro-produto";
        }

        String acao = isNovo ? "CRIACAO" : "EDICAO";
        String detalhes = "Qtd: " + produto.getQuantidade() + " | Valor: R$ " + produto.getValor();
        auditoriaService.registrar(acao, "PRODUTO", produto.getNome(), detalhes, auth.getName());

        String horario = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Operacao concluida com sucesso as " + horario + ".");
        return "redirect:/produtos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable long id, Model model) {
        model.addAttribute("produto", service.buscarPorId(id));
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "cadastro-produto";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable long id, RedirectAttributes redirectAttributes, Authentication auth) {
        ProdutoModel produto = service.buscarPorId(id);
        String nomeProduto = produto.getNome();
        String detalhes = "Qtd era: " + produto.getQuantidade() + " | Valor era: R$ " + produto.getValor();
        service.excluir(id);
        auditoriaService.registrar("EXCLUSAO", "PRODUTO", nomeProduto, detalhes, auth.getName());
        String horario = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Produto excluido com sucesso as " + horario + ".");
        return "redirect:/produtos";
    }
}
