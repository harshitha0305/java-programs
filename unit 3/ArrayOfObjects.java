class Student{
        public int roll_no;
        public String name;
        Student(int roll_no,String name) {
	this.roll_no = roll_no;
	this.name = name;
         }
}
public class ArrayOfObjects {
      public static void main(String[] args) {
            //declares an Array of Student
            Student[] arr;
               //allocating memory for 5 objects of type Student.
            arr  = new Student[5];

           //initialize the elements of  the array
	arr[0] = new Student(roll_no:1, name:"siri");
	arr[1] = new Student(roll_no:2, name:"devi");
	arr[2] = new Student(roll_no:3, name:"deekshi");
	arr[3] = new Student(roll_no:4, name:"poori");
	arr[4] = new Student(roll_no:5, name:"varshi");
 
                   // accessing the elements of the specified array
	for(int i = 0;i < arr.length; i++)
	      System.out.println("Element at " + i +" : {"+ arr[i].roll_no + " " +arr[i].name +"}");
}
}