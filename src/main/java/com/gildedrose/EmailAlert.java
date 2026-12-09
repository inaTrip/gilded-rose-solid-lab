package com.gildedrose;

class EmailAlert implements ShelfAlerts {

    private static final String ALLISON = "allison@gildedrose.inn";

    private final EmailSender sender;

    EmailAlert() {
        this(new EmailSender());
    }

    EmailAlert(EmailSender sender) {
        this.sender = sender;
    }

    @Override
    public void qualityReachedZero(Item item) {
        sender.send(ALLISON, "Worthless item: " + item.name, item.name + " has reached quality 0.");
    }
}
