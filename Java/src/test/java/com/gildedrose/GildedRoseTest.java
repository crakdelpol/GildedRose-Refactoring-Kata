package com.gildedrose;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    /**
     * Golden master test: fissa l'intero comportamento di updateQuality() simulando
     * piu' set di item per un numero di giorni variabile e confrontando l'output testuale
     * con uno snapshot del comportamento attuale (src/test/resources/gilded-rose-golden-master_{days}.txt).
     *
     * E' la rete di sicurezza per il refactoring: se cambia un qualsiasi comportamento osservabile,
     * questo test fallisce mostrando il diff.
     *
     * NB: ogni configurazione deve avere un numero di giorni distinto, perche' lo snapshot
     * viene risolto per numero di giorni.
     */

    static class Configuration {
        public final int days;
        public final Item[] items;

        Configuration(int days, Item[] items) {
            this.days = days;
            this.items = items;
        }
    }

    @Test
    void goldenMaster() throws IOException {
        for (Configuration configuration : configurations()) {
            String actual = simulate(configuration);
            assertEquals(readGoldenMaster(configuration.days), actual,
                    "Golden master fallito per " + configuration.days + " giorni");
        }
    }


    private static List<Configuration> configurations() {
        List<Configuration> result = new ArrayList<>();

        // Mix completo, su lungo periodo: un solo pass per il concerto, fatto avanzare nel tempo
        // cosi' da attraversare da solo tutte le soglie (+1, +2, +3, crollo a 0).
        result.add(new Configuration(31, new Item[] {
                new Item("+5 Dexterity Vest", 10, 20),
                new Item("Aged Brie", 2, 0),
                new Item("Elixir of the Mongoose", 5, 7),
                new Item("Sulfuras, Hand of Ragnaros", 0, 80),
                new Item("Sulfuras, Hand of Ragnaros", -1, 80),
                new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
        }));

        // Casi limite ravvicinati: floor a 0, cap a 50, scadenza immediata, concerto il giorno stesso.
        result.add(new Configuration(5, new Item[] {
                new Item("+5 Dexterity Vest", 0, 1),
                new Item("Aged Brie", 0, 49),
                new Item("Sulfuras, Hand of Ragnaros", -1, 80),
                new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20),
        }));

        // Periodo medio focalizzato sulle soglie Backstage (<11, <6) e sul cap dell'Aged Brie:
        // il pass parte da sellIn 12 e attraversa le soglie giorno dopo giorno.
        result.add(new Configuration(15, new Item[] {
                new Item("Aged Brie", 5, 40),
                new Item("Backstage passes to a TAFKAL80ETC concert", 12, 20),
                new Item("Elixir of the Mongoose", 7, 3),
                new Item("Sulfuras, Hand of Ragnaros", 5, 80),
        }));

        return result;
    }

    private static String simulate(Configuration configuration) {
        GildedRose app = new GildedRose(configuration.items);
        StringBuilder out = new StringBuilder();
        for (int day = 0; day < configuration.days; day++) {
            out.append("-------- day ").append(day).append(" --------\n");
            out.append("name, sellIn, quality\n");
            for (Item item : configuration.items) {
                out.append(item).append("\n");
            }
            out.append("\n");
            app.updateQuality();
        }
        return out.toString();
    }

    private static String readGoldenMaster(int days) throws IOException {
        try (InputStream in = GildedRoseTest.class.getResourceAsStream("/gilded-rose-golden-master_" + days + ".txt")) {
            if (in == null) {
                throw new IOException("Golden master resource non trovato per " + days + " giorni");
            }
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] chunk = new byte[8192];
            int read;
            while ((read = in.read(chunk)) != -1) {
                buffer.write(chunk, 0, read);
            }
            return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
        }
    }

}
