public class SquareRoot {
    public static int mySqrt(int x) {
        int start = 0;
        int end = x;

        while(start<= end){
            int mid = start + (end - start) / 2;

            if((long)mid * mid == x){
                //Found the perfect round about
                return mid;
            }
            if(mid * mid > x){
                //Mid is too large -> search in left
                end = mid -1;
            }
            else if(mid*mid < x){
                // mid is too small search in RIGHT
                start = mid+1;
            }
        }//return floor value
        return end;
    }

    public static void main(String[] args) {
        int x = 15;
        System.out.println(mySqrt(x));
    }

}
