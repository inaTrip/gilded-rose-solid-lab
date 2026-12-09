package com.gildedrose;

class Conjured extends ShelfItem {
        Conjured(Item item) { super(item); }
        protected void updateQuality() { decreaseQuality(item, hasPassedSellByDate(item) ? 4 : 2); }
}
