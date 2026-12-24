package MultiThreads;

public class StudentThread extends Thread {
	private final int attendence;
	private final int rollnumber;

	public StudentThread(int attendence, int rollnumber, String Studentname) {
		super(Studentname);
		this.rollnumber = rollnumber;
		this.attendence = attendence;
	}


	public void run() {
		System.out.println(
				"Roll Number : " + rollnumber + " | Name : " + getName() + "|Attendence :  " + attendence + "%");
	}

	public static void main(String[] args) {
		StudentThread s1 = new StudentThread(101, 100,  "Raju");
		StudentThread s2 = new StudentThread(102,  98 ,"Manoj");
		StudentThread s3 = new StudentThread(103,  80, "Venu");
		s1.start();
		s2.start();
		s3.start();

	}

}
