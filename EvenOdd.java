public class EvenOdd {
    public static void main(String[]args){
        int arr[]={10,15,20,30,35,40};
        int even = 0;
        int odd = 0;
        for(int i=0;i<6;i++){
            if(arr[i]%2==0){
                even++;
                
            }
            else{
                odd++;
                
            }
            

        }
        System.out.println("Even = "+even);
            System.out.println("Odd = "+odd);
    }
    
}
