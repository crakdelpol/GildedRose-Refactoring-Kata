package com.gildedrose;

public class StandardQualityUpdaterStrategy implements GildedRose.QualityUpdaterStrategy {
    @Override
    public void update(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }
}
