package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            boolean isBrie = item.name.equals("Aged Brie");
            boolean isBackstagePass = item.name.equals("Backstage passes to a TAFKAL80ETC concert");
            boolean isSulfuras = item.name.equals("Sulfuras, Hand of Ragnaros");
            updateQualityPrivate(item);
            updateSellIn(item, isBrie, isBackstagePass, isSulfuras);
        }
    }

    interface QualityUpdaterStrategy {
        void update(Item item);
    }

    interface SellInUpdaterStrategy {
        void update(Item item);
    }

    private void updateSellIn(Item item, boolean isBrie, boolean isBackstagePass, boolean isSulfuras) {
        if (!isSulfuras) {
            item.sellIn = item.sellIn - 1;
        }

        if (item.sellIn < 0) {
            if (!isBrie) {
                if (!isBackstagePass) {
                    if (item.quality > 0) {
                        if (!isSulfuras) {
                            item.quality = item.quality - 1;
                        }
                    }
                } else {
                    item.quality = item.quality - item.quality;
                }
            } else {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }
        }
    }

    static class QualityUpdaterFactory {
        static QualityUpdaterStrategy of(Item item) {
            boolean isBrie = item.name.equals("Aged Brie");
            boolean isBackstagePass = item.name.equals("Backstage passes to a TAFKAL80ETC concert");
            boolean isSulfuras = item.name.equals("Sulfuras, Hand of Ragnaros");
            if (isBrie){
                return new BrieQualityUpdater();
            }
            if(isBackstagePass){
                return new BackStageQualityUpdaterStrategy();
            }
            if(isSulfuras){
                return new SulfurasQualityUpdaterStrategy();
            }

            return new StandardQualityUpdaterStrategy();
        }
    }

    private void updateQualityPrivate(Item item) {
        QualityUpdaterFactory.of(item).update(item);
    }
}
