package br.com.studiofilmmaker.service;



import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.studiofilmmaker.entity.Galeria;
import br.com.studiofilmmaker.repository.GaleriaRepository;

@Service
public class GaleriaService {

    @Autowired
    private GaleriaRepository repository;

    @Autowired
    private GoogleDriveService driveService;

    public List<Galeria> listarTodas() {
        return repository.findAll();
    }

    public List<Galeria> listarPublicas() {
        return repository.findByPublicaTrue();
    }

    public Optional<Galeria> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<Galeria> buscarPorSlug(String slug) {
        return repository.findBySlug(slug);
    }

    public Galeria salvar(Galeria galeria) {
        // Limpa o slug (tira espaços e deixa minúsculo: "Carol & Lucas" -> "carol-lucas")
        String slugLimpo = galeria.getSlug().trim().toLowerCase().replaceAll("[^a-z0-9-]", "");
        galeria.setSlug(slugLimpo);

        // Extrai apenas os IDs caso a filmmaker tenha colado links completos do Drive
        galeria.setIdPastaDrive(driveService.extrairIdDoLink(galeria.getIdPastaDrive()));
        galeria.setIdFotoCapa(driveService.extrairIdDoLink(galeria.getIdFotoCapa()));
        galeria.setIdVideoDestaque(driveService.extrairIdDoLink(galeria.getIdVideoDestaque()));

        return repository.save(galeria);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}