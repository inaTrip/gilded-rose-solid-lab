package com.gildedrose;

class Fish extends ShelfItem {
        Fish(Item item) { super(item); }
        public static final int MIN_QUALITY = 0;
        private void setQuality(Item item, int amount){
            item.quality = amount;
        }
        protected void updateQuality() { decreaseQuality(item, 3); if (hasPassedSellByDate(item)){
                setQuality(item, MIN_QUALITY);
            }}
}