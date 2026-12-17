class Solution {
    public static boolean isPalindrome(int n) {
    if(n<0){
        return false;
    }
    int rever=0;
    int num=n;
    while (num>0){
        int digit=num%10;
        rever=rever*10+digit;
        num=num/10;
    }
    if(rever==n){
        return true;
    }
    else{
        return false;
    }

    }
}