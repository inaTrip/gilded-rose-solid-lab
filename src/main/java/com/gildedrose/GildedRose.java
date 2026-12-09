package com.gildedrose;

class GildedRose {
    Item[] items;
    private final ShelfAlerts alerts;

    public GildedRose(Item[] items, ShelfAlerts alerts) {
        this.items = items;
        this.alerts = alerts;
    }

    public void updateQuality() {
        for (Item item : items) {
            int qualityBefore = item.quality;
            ShelfItem.of(item).endOfDay();
            if (qualityBefore > ShelfItem.MIN_QUALITY && item.quality == ShelfItem.MIN_QUALITY) {
                alerts.qualityReachedZero(item);
            }
        }
    }
}
