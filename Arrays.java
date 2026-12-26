
public class Arrays {

    public static void main(String[] args) {
        System.out.println("This is arrays ");

        Singlearray obj=new Singlearray();
        int[] result = obj.readandprint();
        System.out.println("The array elements are: ");
        for(int n : result){
            System.out.print(n+" ");
        }
    }

}

class Singlearray{

    int nums[]= new int[5];

    public int[] readandprint(){
    for(int i=0;i<nums.length;i++){
        nums[i]=i;
    }
    return nums;
}
}