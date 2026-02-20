package p4;

import p3.BankService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("p5/con1.xml");
		
	   BankService service = ctx.getBean(BankService.class);
        try {
               service.transferMoney("neya");
               service.transferMoney("sakthi");
        }
        catch(Exception e) {
        System.out.println(e.getMessage());
        }
                }

	}


