package DependencyInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MathsExam {

	public static void main(String[] args) {
		
		ApplicationContext con=new ClassPathXmlApplicationContext("beansDependency.xml");
		
		//setter injection
		Stud th=con.getBean("Iniya",Stud.class);
		Stud rv=con.getBean("Shaf",Stud.class);
		
		th.showInfo();
		rv.showInfo();
		
		//Constructor injection
		Stud1 sk=con.getBean("Madesh",Stud1.class);
		Stud1 hm=con.getBean("Varshan",Stud1.class);
		
		sk.showInfo();
		hm.showInfo();
		
	}
}
