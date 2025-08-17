public class RecursionTask {

    public int count(int n){

        if (n<=0){
           throw new IllegalArgumentException("n should be greater than 0");
        }
        if(n == 1){
            return 1;
        }
        System.out.println(n);
        return count(n-1);
    }

    public static void main(String[] args) {
        RecursionTask recursionTask = new RecursionTask();
        System.out.println(recursionTask.count(-1));
    }
}
