package com.gildedrose;

class ItemUpdaterFactory {

    static ItemUpdater forItem(Item item) {
        if (item.name.equals("Aged Brie")) {
            return new AgedBrieUpdater();
        } else if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            return new BackstagePassUpdater();
        } else if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            return new SulfurasUpdater();
        } else {
            return new NormalItemUpdater();
        }
    }
}
