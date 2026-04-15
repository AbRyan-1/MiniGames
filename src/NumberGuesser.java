public class NumberGuesser {
    int A;
    int B;
    int C;

    int numGuesser(){
        int sum = A+B+C;
        if(sum%9 > 0){
            return sum+(9 - (sum%9)) - sum;
        }
        else return 0;
    }
}
