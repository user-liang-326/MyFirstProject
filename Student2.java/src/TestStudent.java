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
		System.out.println("请输入需要添加的学生id");
		int id=sc.nextInt();	
		while(shifou(id,arr)) {
			System.out.println("该学号已存在");
			System.out.println("请重新输入学生id");
		}
		System.out.println("请输入学生的姓名");
		String newname=sc.next();
		int newid=id;
		System.out.println("请输入学生的年龄");
		int newage=sc.nextInt();
		//不会录取新对象的信息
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
		int a=arr[i].getId();//把对象赋值给数组时不会调取他们的信息
		if (id==a) {
			return true;
		}
	}
	return false;
}
//打印数组里面的内容
public static void bianli(Student[]arr) {
	for(int i=0;i<arr.length;i++) {
		Student student=arr[i];
		System.out.println(student.getName()+","+student.getId()+","+student.getAge());
	}
}
//删除学生信息
//注意：！！！！！！把 arr 作为参数传给方法,arr属于main方法里面，并没有传给其他方法
//static：属于整个类，不用创建对象，main 里能直接调用
//不加 static：属于对象，必须 new 对象才能用，main 里不能直接调用,加不加static的区别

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