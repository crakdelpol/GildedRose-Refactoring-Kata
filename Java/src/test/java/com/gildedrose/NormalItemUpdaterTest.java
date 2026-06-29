package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NormalItemUpdaterTest {

    private final ItemUpdater updater = new NormalItemUpdater();

    @Test
    void degradesQualityAndSellInByOne() {
        Item item = new Item("foo", 10, 20);
        updater.update(item);
        assertEquals(9, item.sellIn);
        assertEquals(19, item.quality);
    }

    @Test
    void degradesQualityTwiceAsFastAfterSellByDate() {
        Item item = new Item("foo", 0, 20);
        updater.update(item);
        assertEquals(-1, item.sellIn);
        assertEquals(18, item.quality);
    }

    @Test
    void qualityNeverGoesNegative() {
        Item item = new Item("foo", 5, 0);
        updater.update(item);
        assertEquals(0, item.quality);
    }
}
