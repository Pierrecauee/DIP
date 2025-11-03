package model;

// Nova implementação (Requisito 3)
// Também implementa a abstração
public class WhatsAppSender implements NotificationSender {

	@Override
	public void send(String message) {
		System.out.println(String.format("Nova mensagem WhatsApp \n%s\n", message));
	}
}