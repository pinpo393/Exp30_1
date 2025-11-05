
public class Main {

	public static void main(String[] args) {

		 Student s1 = new Student(); 
		 s1.name = "太郎"; 
		 s1.score = 85; 
		 
		 Student s2 = new Student(); 
		 s2.name = "花子"; 
		 s2.score = 92; 
		 
		 //s1.showInfo(); 
		 //s2.showInfo(); 
		 
		 System.out.println(s1.name + "さんの大学: " +
				 						s1.university);
		 System.out.println(s2.name + "さんの大学: " +
				 						s2.university);
		 
		 Student.university = "NEO人間環境大学マークⅡ";
		 
		 System.out.println(s1.name + "さんの大学: " +
				 s1.university);
		 System.out.println(s2.name + "さんの大学: " +
				 s2.university);
		 
		 System.out.println("現在の学生数: " + Student.count + "人");
	}

}
