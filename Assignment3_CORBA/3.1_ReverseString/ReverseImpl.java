import ReverseApp.ReversePOA;

public class ReverseImpl extends ReversePOA{
    public String reverseString(String str){
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString();
    }
}