package com.gildedrose;

public class BrieQualityUpdater implements GildedRose.QualityUpdaterStrategy {
    @Override
    public void update(Item item) {
        item.quality = item.quality + 1;

        if (item.quality > 50)
            item.quality = 50;
    }
}
