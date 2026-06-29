package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemUpdaterFactoryTest {

    @Test
    void returnsAgedBrieUpdaterForAgedBrie() {
        assertTrue(ItemUpdaterFactory.forItem(new Item("Aged Brie", 0, 0))
                instanceof AgedBrieUpdater);
    }

    @Test
    void returnsBackstagePassUpdaterForBackstagePasses() {
        assertTrue(ItemUpdaterFactory.forItem(new Item("Backstage passes to a TAFKAL80ETC concert", 0, 0))
                instanceof BackstagePassUpdater);
    }

    @Test
    void returnsSulfurasUpdaterForSulfuras() {
        assertTrue(ItemUpdaterFactory.forItem(new Item("Sulfuras, Hand of Ragnaros", 0, 0))
                instanceof SulfurasUpdater);
    }

    @Test
    void returnsNormalItemUpdaterForAnythingElse() {
        assertTrue(ItemUpdaterFactory.forItem(new Item("+5 Dexterity Vest", 0, 0))
                instanceof NormalItemUpdater);
    }
}
