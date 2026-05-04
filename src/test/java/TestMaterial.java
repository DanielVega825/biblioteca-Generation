import com.daniel.model.biblioteca.Revista;
import com.daniel.model.biblioteca.Tematica;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestMaterial {

    @Test
    public void testMaterial() {
        Revista r = new Revista("testTitle Revista", 1997, true, "testNumEdicion",
                Tematica.ARTE);
        assertEquals(r.isAvailable(), "Disponible");
        assertEquals(r.getId(), 1);
        assertEquals(r.mostrarInfo(), "Tipo: Revista\nTitulo: testTitle Revista\nAnio de Publicación: 1997\nEstado: Disponible");
    }

    @Test
    public void registrarMaterialHashMap() {

    }
}
