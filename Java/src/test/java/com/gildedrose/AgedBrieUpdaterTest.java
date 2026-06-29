package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgedBrieUpdaterTest {

    private final ItemUpdater updater = new AgedBrieUpdater();

    @Test
    void increasesQualityAsItAges() {
        Item item = new Item("Aged Brie", 5, 10);
        updater.update(item);
        assertEquals(4, item.sellIn);
        assertEquals(11, item.quality);
    }

    @Test
    void increasesQualityTwiceAsFastAfterSellByDate() {
        Item item = new Item("Aged Brie", 0, 10);
        updater.update(item);
        assertEquals(-1, item.sellIn);
        assertEquals(12, item.quality);
    }

    @Test
    void qualityNeverExceedsFifty() {
        Item item = new Item("Aged Brie", 5, 50);
        updater.update(item);
        assertEquals(50, item.quality);
    }
}
