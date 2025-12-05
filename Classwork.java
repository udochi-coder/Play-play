import java.util.Arrays;
public class Classwork{
public static void main(String[]args){
int [] array={2,5,3,8,7,-3};


System.out.print(Arrays.toString(Calculation(array)));

}
















public static int [] Calculation(int [] array){
int length=array.length;
int [] newArray=new int [array.length];
for(int count=0;count < length;count++){
if(array[count]% 2==0){
newArray[count]=array[count] * array[count];
}
if(array[count]% 2!=0){
newArray[count]=array[count] + 1;

}
}
return newArray;
}
}
