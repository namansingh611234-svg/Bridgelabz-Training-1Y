class DistributedPens{
public static void main(String[] args){
int totalNumberOfPens = 14;
int numberOfStudents = 3;
int remainingStudents =  totalNumberOfPens % numberOfStudents;
int penPerStudent = totalNumberOfPens/numberOfStudents;
System.out.println("The Pen Per Student is" + penPerStudent + "and the remaining pen not distributed is" + remainingStudents );
}
}