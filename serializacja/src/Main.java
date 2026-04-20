import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        File plik = new File("biblioteka.json");

        List<Ksiazka> ksiazki = new ArrayList<>();
        ksiazki.add(new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 1990, true));
        ksiazki.add(new Ksiazka("1984", "George Orwell", 1949, false));
        ksiazki.add(new Ksiazka("Solaris", "Stanisław Lem", 1961, true));

        mapper.writerWithDefaultPrettyPrinter().writeValue(plik, ksiazki);

        CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, Ksiazka.class);
        List<Ksiazka> wczytane = mapper.readValue(plik, listType);

        for (Ksiazka k : wczytane) {
            if (k.isDostepna()) {
                System.out.println(k);
            }
        }
    }
}