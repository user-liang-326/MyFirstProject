import java.util.Scanner;
public class TestStudent {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		Student s1=new Student("小明",1,18);
		Student s2=new Student("小红",2,19);
		Student s3=new Student("小刚",3,19);
		Student[]arr=new Student[4];
		arr[0]=s1;
		arr[1]=s2;
		arr[2]=s3;
		int id;
		while(true) {
			System.out.println("请输入学生id");
			id=sc.nextInt();
			if(shifou(id,arr)) {
				System.out.println("该学号已经录入，请重新录入！");
			}else {
				break;
			}
		}
		System.out.println("请输入学生的姓名");
		String newname=sc.next();
		int newid=id;
		System.out.println("请输入学生的年龄");
		int newage=sc.nextInt();
		Student newStu=new Student(newname,newid,newage);
		arr[3]=newStu;
		bianli(arr);
		System.out.println("请输入需要删除的学生id");
		Scanner scs=new Scanner(System.in);
		int student=scs.nextInt();
		shanchu(student,arr);
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=null) {
			System.out.println(arr[i].getName()+","+arr[i].getId()+","+arr[i].getAge());
		}
		}
}
public static boolean shifou(int id,Student[]arr) {
	for (int i=0;i<arr.length-1;i++) {
		int a=arr[i].getId();
		if (id==a) {
			return true;
		}
	}
	return false;
}
public static void bianli(Student[]arr) {
	for(int i=0;i<arr.length;i++) {
		Student student=arr[i];
		System.out.println(student.getName()+","+student.getId()+","+student.getAge());
	}
}
public static boolean shanchu(int scs,Student[]arr) {
	for(int i=0;i<arr.length;i++) {
		if(arr[i]!=null) {
			if(scs==arr[i].getId()) {
			System.out.println("删除成功");
			arr[i]=null;
			return true;
		}
	}
	
}
	System.out.println("删除失败");
	return false;
}

}