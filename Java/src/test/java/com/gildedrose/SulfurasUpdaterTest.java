package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SulfurasUpdaterTest {

    private final ItemUpdater updater = new SulfurasUpdater();

    @Test
    void neverChangesQualityNorSellIn() {
        Item item = new Item("Sulfuras, Hand of Ragnaros", 0, 80);
        updater.update(item);
        assertEquals(0, item.sellIn);
        assertEquals(80, item.quality);
    }
}
