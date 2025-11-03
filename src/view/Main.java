package view;

import java.util.ArrayList;
import java.util.List;
import model.NotificationService;
import model.NotificationSender;
import model.EmailSender;
import model.SMSSender;
import model.WhatsAppSender; // Importa a nova classe

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {


		List<NotificationSender> sendersParaUsar = new ArrayList<>();
		sendersParaUsar.add(new EmailSender());
		sendersParaUsar.add(new SMSSender());
		sendersParaUsar.add(new WhatsAppSender()); // Adicionamos o novo sender (Requisito 3)

		NotificationService notificationService = new NotificationService(sendersParaUsar);

		notificationService.notifyUser("Seu código de acesso é @eac82");
		
		System.out.println("------------------------------------");
		
	
		List<NotificationSender> apenasWhatsApp = new ArrayList<>();
		apenasWhatsApp.add(new WhatsAppSender());
		
		NotificationService whatsAppService = new NotificationService(apenasWhatsApp);
		whatsAppService.notifyUser("Esta é uma notificação só por WhatsApp.");
	}
}