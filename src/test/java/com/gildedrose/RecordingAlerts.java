package com.gildedrose;

import java.util.ArrayList;
import java.util.List;

class RecordingAlerts implements ShelfAlerts {

    final List<String> itemsAtZero = new ArrayList<>();

    @Override
    public void qualityReachedZero(Item item) {
        itemsAtZero.add(item.name);
    }
}
