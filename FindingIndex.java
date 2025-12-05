import java.util.Arrays;
public class FindingIndex{
public static void main(String[]args){
int [] arrays = {20, 36, 10, 48, 12, 17};

System.out.print(Arrays.toString(IndexLocate(arrays)));
}














public static int  LargestIndex(int [] arrays){
int length=arrays.length;
int largest=arrays[0];
int smallest=arrays[0];
for(int count=0;count < length;count++){
if(arrays[count] > largest){
largest=arrays[count];

}
if(arrays[count] < smallest){
smallest=arrays[count];

}
}
return largest - smallest;
}


public static int [] IndexLocate(int [] arrays){
int largest = arrays[0];
int smallest= arrays[0];
int [] newArray=new int[2];
for(int count= 0;count < arrays.length;count++){
if(arrays[count] > largest){
largest = arrays[count];
newArray[0]=count;

}
if(arrays[count] < smallest){
smallest=arrays[count];
smallest = arrays[count];
newArray[1]=count;
}

}
return newArray;
}
}
