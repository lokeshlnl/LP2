public class Test1{
    public static void main(String args[]){
        // int []intArr = new int[]{1,2,3,4,5};
        // for(int i=0; i<intArr.length;){
        //     System.out.println("Value of intArr["+(i+1)+"]:" + intArr[++i]);
        // }

        // 3D array

        int [][][] intArr = new int[][][]{
            {{1,2}, {8,16,24,65}, {22,33,44}},
            {{1,2,3},{6,5,7}},
            {{56,45,34,56,7}, {90,59,594}}
            };
        for(int i = 0; i<intArr.length; i++)
        {
            int[][]t = intArr[i];
            for(int j=0; j<t.length; j++){
                System.out.println("Value at position["+i+","+j+"]:" + intArr[i][j]);
                System.out.println("Value at position["+i+","+j+"]:" + t[j]);

            }
        }
        

        //2D Array 

        // int [][] intArr = new int[][]{{1,2}, {8,16,24,65}, {22,33,44}};
        // for(int i = 0; i<intArr.length; i++)
        // {
        //     int[]t = intArr[i];
        //     for(int j=0; j<t.length; j++){
        //         System.out.println("Value at position["+i+","+j+"]:" + intArr[i][j]);
        //         System.out.println("Value at position["+i+","+j+"]:" + t[j]);

        //     }
        // }
    }
}