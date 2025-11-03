package model;

public class EmailSender implements NotificationSender {

	@Override
	public void send(String message) {
		System.out.println(String.format("Novo e-mail \n%s\n", message));
	}
}