package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        Arrays.stream(items).forEach(item -> {
            boolean isBrie = item.name.equals("Aged Brie");
            boolean isBackstagePass = item.name.equals("Backstage passes to a TAFKAL80ETC concert");
            boolean isSulfuras = item.name.equals("Sulfuras, Hand of Ragnaros");
            if (isSulfuras) {
                updateQualitySulfuras(item, isBrie, isBackstagePass);
            } else {
                updateQuality(item, isBrie, isBackstagePass, false);
            }
        });
    }

    private void updateQuality(Item item, boolean isBrie, boolean isBackstagePass, boolean isSulfuras) {
        if (!isBrie && !isBackstagePass) {
            if (item.quality > 0) {
                if (!isSulfuras) {
                    item.quality = item.quality - 1;
                }
            }
        } else {
            if (item.quality < 50) {
                item.quality = item.quality + 1;

                if (isBackstagePass) {
                    if (item.sellIn < 11) {
                        if (item.quality < 50) {
                            item.quality = item.quality + 1;
                        }
                    }

                    if (item.sellIn < 6) {
                        if (item.quality < 50) {
                            item.quality = item.quality + 1;
                        }
                    }
                }
            }
        }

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
    private void updateQualitySulfuras(Item item, boolean isBrie, boolean isBackstagePass) {
        if (isBrie || isBackstagePass) {
            if (item.quality < 50) {
                item.quality = item.quality + 1;

                if (isBackstagePass) {
                    if (item.sellIn < 11) {
                        if (item.quality < 50) {
                            item.quality = item.quality + 1;
                        }
                    }

                    if (item.sellIn < 6) {
                        if (item.quality < 50) {
                            item.quality = item.quality + 1;
                        }
                    }
                }
            }
        }

        if (item.sellIn < 0) {
            if (!isBrie) {
                if (isBackstagePass) {
                    item.quality = 0;
                }
            } else {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }
        }
    }
}
