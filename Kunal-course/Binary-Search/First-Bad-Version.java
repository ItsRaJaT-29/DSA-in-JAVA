public class FirstBadVersion {
    //Simulating LeetCode api
    static int firstBad = 4;

    public static boolean isBadVersion(int version){
        return version >= firstBad;
    }

    public static int firstBadVersion(int n){
        int start = 1;
        int end = n;

        while(start < end){
            int mid = start + (end - start)/ 2;

            if(isBadVersion(mid)){
                // Mid could be the first bad version
                end = mid;
            }else{
                start = mid + 1;
            }
        }
        return start;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(firstBadVersion(n));
    }
}
