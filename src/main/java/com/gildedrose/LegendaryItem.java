package com.gildedrose;

class LegendaryItem extends ShelfItem {
        LegendaryItem(Item item) { super(item); }
        @Override
        void endOfDay() { }
        protected void updateQuality() { }
}