public class main
{
    public static void main(String[] args)
    {
        int[] [] arr={{2,3,4},{4,2,6},{6,2,1}};
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++){
            sum+=arr[i][j];
        }
    }
    System.out.println(sum);
}
}