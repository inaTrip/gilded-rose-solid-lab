package com.gildedrose;

abstract class ShelfItem {
        public static final String AGED_BRIE = "Aged Brie";
        public static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
        public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
        public static final String CONJURED = "Conjured";
        public static final String FISH = "Fresh Fish";
        public static final int MIN_QUALITY = 0;
        public static final int MAX_QUALITY = 50;
        public static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
        public static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

        protected final Item item; // the goblin's Item, untouched, inside
        ShelfItem(Item item) { this.item = item; }
        void endOfDay() {
        updateQuality();
        item.sellIn = item.sellIn - 1;
        }
        protected abstract void updateQuality(); // each kind of item fills this in
        // increaseQuality, decreaseQuality and hasPassedSellByDate move here
        public void increaseQuality(Item item, int amount) {
            item.quality = Math.min(MAX_QUALITY, item.quality + amount);
        }
        public void decreaseQuality(Item item, int amount) {
            item.quality = Math.max(MIN_QUALITY, item.quality - amount);
        }
        public boolean hasPassedSellByDate(Item item) {
            return item.sellIn <= 0;
        }
        public static ShelfItem of(Item item) {
            if(item.name.startsWith(CONJURED)) {
                return new Conjured(item);
            } else if (item.name.equals(AGED_BRIE)) {
                return new AgedBrie(item);
            } else if (item.name.equals(BACKSTAGE_PASS)) {
                return new Backstage(item);
            } else if (item.name.equals(SULFURAS)) {
                return new LegendaryItem(item);
            } else if (item.name.equals(FISH)) {
                return new Fish(item);
            }
            else{
                return new NormalItem(item);
            }

        }
}