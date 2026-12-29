package br.com.studiofilmmaker.controller;



import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import br.com.studiofilmmaker.dto.MidiaDriveDTO;
import br.com.studiofilmmaker.entity.Galeria;
import br.com.studiofilmmaker.service.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class GaleriaWebController {

    @Autowired
    private GaleriaService galeriaService;

    @Autowired
    private GoogleDriveService driveService;

    // 1. HOME PÚBLICA (Portfólio da Filmmaker)
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("galerias", galeriaService.listarPublicas());
        return "index";
    }

    // 2. PAINEL DA FILMMAKER (STUDIO)
    @GetMapping("/studio/list")
    public String listarStudio(Model model) {
        model.addAttribute("galerias", galeriaService.listarTodas());
        return "studio-list";
    }

    @GetMapping("/studio/new")
    public String novaGaleria(Model model) {
        model.addAttribute("galeria", new Galeria());
        return "studio-form";
    }

    @GetMapping("/studio/{id}/edit")
    public String editarGaleria(@PathVariable Long id, Model model) {
        Galeria galeria = galeriaService.buscarPorId(id).orElseThrow();
        model.addAttribute("galeria", galeria);
        return "studio-form";
    }

    @PostMapping("/studio/save")
    public String salvarGaleria(@ModelAttribute Galeria galeria) {
        galeriaService.salvar(galeria);
        return "redirect:/studio/list";
    }

    @GetMapping("/studio/{id}/delete")
    public String excluirGaleria(@PathVariable Long id) {
        galeriaService.excluir(id);
        return "redirect:/studio/list";
    }

    // 3. PÁGINA PERSONALIZADA DO CLIENTE (Ex: localhost:8080/carolandlucas)
    @GetMapping("/{slug}")
    public String abrirGaleriaCliente(@PathVariable String slug, Model model, HttpSession session) {
        Optional<Galeria> opt = galeriaService.buscarPorSlug(slug);
        if (opt.isEmpty()) {
            return "redirect:/";
        }

        Galeria galeria = opt.get();
        model.addAttribute("galeria", galeria);

        // Verifica se precisa de senha/PIN
        boolean temSenha = !galeria.isPublica() && galeria.getSenhaPin() != null && !galeria.getSenhaPin().isBlank();
        Boolean autorizado = (Boolean) session.getAttribute("acesso_" + slug);

        if (temSenha && !Boolean.TRUE.equals(autorizado)) {
            return "login-galeria";
        }

        // Busca fotos e vídeos automaticamente da pasta do Google Drive
        List<MidiaDriveDTO> midias = driveService.listarArquivosDaPasta(galeria.getIdPastaDrive());
        model.addAttribute("fotos", midias.stream().filter(m -> "FOTO".equals(m.getTipo())).toList());
        model.addAttribute("videos", midias.stream().filter(m -> "VIDEO".equals(m.getTipo())).toList());

        return "galeria-cliente";
    }

    // 4. VALIDAÇÃO DA SENHA DO CLIENTE
    @PostMapping("/{slug}/acessar")
    public String validarPin(@PathVariable String slug, @RequestParam String pin, HttpSession session, Model model) {
        Galeria galeria = galeriaService.buscarPorSlug(slug).orElseThrow();

        if (galeria.getSenhaPin() != null && galeria.getSenhaPin().equals(pin.trim())) {
            session.setAttribute("acesso_" + slug, true);
            return "redirect:/" + slug;
        }

        model.addAttribute("galeria", galeria);
        model.addAttribute("erro", "PIN incorreto. Tente novamente.");
        return "login-galeria";
    }
}