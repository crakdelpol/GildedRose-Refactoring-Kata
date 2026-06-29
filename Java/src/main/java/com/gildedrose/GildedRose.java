package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (items[i].name.equals("Aged Brie")) {
                updateAgedBrie(i);
            } else if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                updateBackstagePass(i);
            } else if (items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                updateSulfuras(i);
            } else {
                updateNormalItem(i);
            }
        }
    }

    private void updateNormalItem(int i) {
        new NormalItemUpdater().update(items[i]);
    }

    private void updateAgedBrie(int i) {
        new AgedBrieUpdater().update(items[i]);
    }

    private void updateBackstagePass(int i) {
        new BackstagePassUpdater().update(items[i]);
    }

    private void updateSulfuras(int i) {
        new SulfurasUpdater().update(items[i]);
    }
}
