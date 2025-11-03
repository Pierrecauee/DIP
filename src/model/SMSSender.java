package model;

// Implementa a abstração
public class SMSSender implements NotificationSender {

	@Override
	public void send(String message) {
		System.out.println(String.format("Nova SMS \n%s\n", message));
	}
}