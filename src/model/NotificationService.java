package model;

import java.util.List;

public class NotificationService {

	private List<NotificationSender> senders;

	public NotificationService(List<NotificationSender> senders) {
		this.senders = senders;
	}

	
	public void notifyUser(String message) {
		for (NotificationSender sender : senders) {
			sender.send(message);
		}
	}
}