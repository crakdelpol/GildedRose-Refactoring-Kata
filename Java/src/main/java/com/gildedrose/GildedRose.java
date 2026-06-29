package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            boolean isBrie = items[i].name.equals("Aged Brie");
            boolean isBackstagePass = items[i].name.equals("Backstage passes to a TAFKAL80ETC concert");
            boolean isSulfuras = items[i].name.equals("Sulfuras, Hand of Ragnaros");
            updateQuality(i, isBrie, isBackstagePass, isSulfuras);
        }
    }

    private void updateQuality(int i, boolean isBrie, boolean isBackstagePass, boolean isSulfuras) {
        if (isBrie) {
            updateAgedBrie(i);
        } else if (isBackstagePass) {
            updateBackstagePass(i);
        } else if (isSulfuras) {
            updateSulfuras(i);
        } else {
            updateNormalItem(i);
        }
    }

    private void updateNormalItem(int i) {
        if (items[i].quality > 0) {
            items[i].quality = items[i].quality - 1;
        }

        items[i].sellIn = items[i].sellIn - 1;

        if (items[i].sellIn < 0) {
            if (items[i].quality > 0) {
                items[i].quality = items[i].quality - 1;
            }
        }
    }

    private void updateAgedBrie(int i) {
        if (items[i].quality < 50) {
            items[i].quality = items[i].quality + 1;
        }

        items[i].sellIn = items[i].sellIn - 1;

        if (items[i].sellIn < 0) {
            if (items[i].quality < 50) {
                items[i].quality = items[i].quality + 1;
            }
        }
    }

    private void updateBackstagePass(int i) {
        if (items[i].quality < 50) {
            items[i].quality = items[i].quality + 1;

            if (items[i].sellIn < 11) {
                if (items[i].quality < 50) {
                    items[i].quality = items[i].quality + 1;
                }
            }

            if (items[i].sellIn < 6) {
                if (items[i].quality < 50) {
                    items[i].quality = items[i].quality + 1;
                }
            }
        }

        items[i].sellIn = items[i].sellIn - 1;

        if (items[i].sellIn < 0) {
            items[i].quality = 0;
        }
    }

    private void updateSulfuras(int i) {
        // Legendary item: never changes quality nor sellIn.
    }
}
