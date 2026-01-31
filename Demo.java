public class Demo {
    public static void main(String[] args) {
        int[] arr={1,0,2,0,3,4};
        int count=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                count++;
            }
        }
        int index=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[index++]=arr[i];
            }
        }
        for(int i=count-n; i<n;i++){
            arr[i]=0;
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}
