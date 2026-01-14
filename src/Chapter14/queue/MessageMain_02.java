package Chapter14.queue;

import java.util.LinkedList;
import java.util.Queue;

public class MessageMain_02 {

	public static void main(String[] args) {
		Queue<Message> message = new LinkedList<Message>();
		
		Message lee = new Message("sendMail", "이호준");
		message.offer(lee);
		
		message.offer(new Message("sendSNS", "김지영"));
		message.offer(new Message("sendKakaotalk", "박민주"));
		
		
		
		while(!message.isEmpty()) {
			Message mss = message.poll(); //출력 Queue -> 선입선출
			
			switch(mss.command) {
			case "sendMail" :
				System.out.println(mss.to+"님에게 메일로 보냅니다.");
				break;
			case "sendSNS" :
				System.out.println(mss.to+"님에게 SNS로 보냅니다.");
				break;
			case "sendKakaotalk" :
				System.out.println(mss.to+"님에게 Kakaotalk으로 보냅니다.");
				break;
				
			}
	
		}
		
		
		

	}

}
