package utils;

import java.util.Properties;

import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.FlagTerm;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class EmailUtils {

	public static String fetchResetPasswordLink(String email, String appPassword, String expectedSubject)
			throws Exception {

		Properties properties = new Properties();
		properties.put("mail.store.protocol", "imaps");
		properties.put("mail.imap.host", "imap.gmail.com");
		properties.put("mail.imap.port", "993");
		properties.put("mail.imap.ssl.enable", "true");

		Session emailSession = Session.getDefaultInstance(properties);
		Store store = emailSession.getStore("imaps");
		store.connect("imap.gmail.com", email, appPassword);

		Folder inbox = store.getFolder("INBOX");
		inbox.open(Folder.READ_ONLY);

		Message[] messages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));

		for (int i = messages.length - 1; i >= 0; i--) {

			Message message = messages[i];

			if (message.getSubject() != null && message.getSubject().contains(expectedSubject)) {

				String actualBody = getTextFromMessage(message);
				Document doc = Jsoup.parse(actualBody);
				Elements links = doc.select("a[href]");
				
				for (Element link : links) {
                    String decoded = java.net.URLDecoder.decode(
                            link.attr("href"), "UTF-8");

                    if (decoded.contains("amazon.in/a/c/r")) {
                        inbox.close(false);
                        store.close();
                        return decoded;
                    }
                }
            }
        }

        inbox.close(false);
        store.close();
        return null;
    }
		
		private static String getTextFromMessage(Message message) throws Exception {
	        if (message.isMimeType("text/plain") ||
	            message.isMimeType("text/html")) {
	            return message.getContent().toString();
	        }

	        MimeMultipart multipart = (MimeMultipart) message.getContent();
	        StringBuilder result = new StringBuilder();

	        for (int i = 0; i < multipart.getCount(); i++) {
	            BodyPart part = multipart.getBodyPart(i);
	            result.append(part.getContent());
	        }
	        return result.toString();
	    }
	}