package com.gildedrose;

class Backstage extends ShelfItem {
    Backstage(Item item) { super(item); }

    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;
    private static final int MIN_QUALITY = 0;

    private void updateBackstagePass(Item item) {
        if (hasPassedSellByDate(item)) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(item, backstagePassIncrease(item.sellIn));
    }

    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }
    
    protected void updateQuality() {updateBackstagePass(item);}
}
