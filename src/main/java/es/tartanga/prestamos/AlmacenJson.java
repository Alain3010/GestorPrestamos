package es.tartanga.prestamos;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Usa Jackson (dependencia externa) para guardar y leer los materiales en JSON.
public class AlmacenJson {
    private final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private final File fichero;

    public AlmacenJson(File fichero) {
        this.fichero = fichero;
    }

    public void guardar(List<Material> materiales) throws IOException {
        mapper.writeValue(fichero, materiales);
    }

    public List<Material> cargar() throws IOException {
        if (!fichero.exists()) {
            return new ArrayList<>();
        }
        return mapper.readValue(fichero, new TypeReference<List<Material>>() {});
    }
}
