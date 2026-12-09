package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class ShelfAlertsTest {

    @Test
    void warnsAllisonWhenAnItemReachesZeroQuality() {
        RecordingAlerts alerts = new RecordingAlerts();
        Item vest = new Item("+5 Dexterity Vest", 5, 1);

        new GildedRose(new Item[] {vest}, alerts).updateQuality();

        assertEquals(List.of("+5 Dexterity Vest"), alerts.itemsAtZero);
    }

    @Test
    void doesNotWarnAgainForAnItemAlreadyAtZero() {
        RecordingAlerts alerts = new RecordingAlerts();
        Item vest = new Item("+5 Dexterity Vest", 5, 0);

        new GildedRose(new Item[] {vest}, alerts).updateQuality();

        assertEquals(List.of(), alerts.itemsAtZero);
    }

    @Test
    void doesNotWarnForItemsThatKeepTheirQuality() {
        RecordingAlerts alerts = new RecordingAlerts();
        Item brie = new Item("Aged Brie", 5, 10);

        new GildedRose(new Item[] {brie}, alerts).updateQuality();

        assertEquals(List.of(), alerts.itemsAtZero);
    }
}
