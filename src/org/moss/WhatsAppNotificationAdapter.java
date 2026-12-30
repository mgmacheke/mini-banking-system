package org.moss;

public class WhatsAppNotificationAdapter implements AccountObserver{
    private final WhatsAppService whatsAppService;

    public WhatsAppNotificationAdapter(WhatsAppService whatsAppService) {
        this.whatsAppService = whatsAppService;
    }

    @Override
    public void update(Transaction transaction) {
        whatsAppService.sendMessage("amount sent is " + transaction.getAmount());
    }
}
