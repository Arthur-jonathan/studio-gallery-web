package br.com.studiofilmmaker.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.studiofilmmaker.dto.MidiaDriveDTO;

@Service
public class GoogleDriveService {

    @Value("${google.drive.api.key:}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String extrairIdDoLink(String input) {
        if (input == null || input.isBlank()) return "";
        String limpo = input.trim();

        Pattern patternPasta = Pattern.compile("/folders/([a-zA-Z0-9_-]+)");
        Matcher mPasta = patternPasta.matcher(limpo);
        if (mPasta.find()) return mPasta.group(1);

        Pattern patternArquivo = Pattern.compile("/d/([a-zA-Z0-9_-]+)");
        Matcher mArquivo = patternArquivo.matcher(limpo);
        if (mArquivo.find()) return mArquivo.group(1);

        return limpo;
    }

    @SuppressWarnings("unchecked")
    public List<MidiaDriveDTO> listarArquivosDaPasta(String idPasta) {
        List<MidiaDriveDTO> midias = new ArrayList<>();
        if (idPasta == null || idPasta.isBlank() || apiKey == null || apiKey.isBlank()) {
            return midias;
        }

        try {
            String url = "https://www.googleapis.com/drive/v3/files"
                    + "?q='" + idPasta + "'+in+parents+and+trashed=false"
                    + "&fields=files(id,name,mimeType)"
                    + "&orderBy=name"
                    + "&key=" + apiKey;

            Map<String, Object> resposta = restTemplate.getForObject(url, Map.class);
            if (resposta == null || !(resposta.get("files") instanceof List<?> arquivos)) {
                return midias;
            }

            for (Object item : arquivos) {
                if (!(item instanceof Map<?, ?> arq)) continue;

                String id = arq.get("id") != null ? arq.get("id").toString() : "";
                String nome = arq.get("name") != null ? arq.get("name").toString() : "";
                String mime = arq.get("mimeType") != null ? arq.get("mimeType").toString() : "";

                if (mime.startsWith("image/")) {
                    midias.add(new MidiaDriveDTO(id, nome, "FOTO"));
                } else if (mime.startsWith("video/")) {
                    midias.add(new MidiaDriveDTO(id, nome, "VIDEO"));
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao ler pasta do Google Drive: " + e.getMessage());
        }
        return midias;
    }
}