package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BackstagePassUpdaterTest {

    private final ItemUpdater updater = new BackstagePassUpdater();

    @Test
    void increasesByOneWhenMoreThanTenDaysLeft() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 11, 20);
        updater.update(item);
        assertEquals(21, item.quality);
    }

    @Test
    void increasesByTwoWhenTenOrFewerDaysLeft() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20);
        updater.update(item);
        assertEquals(22, item.quality);
    }

    @Test
    void increasesByThreeWhenFiveOrFewerDaysLeft() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20);
        updater.update(item);
        assertEquals(23, item.quality);
    }

    @Test
    void dropsToZeroAfterTheConcert() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20);
        updater.update(item);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityNeverExceedsFifty() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49);
        updater.update(item);
        assertEquals(50, item.quality);
    }
}
