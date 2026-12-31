package DSA;
import java.util.List;
import java.util.stream.Collectors;

public class JavaStream {

    static void streamFilter(List<Integer>nums){
        List <Integer>result=nums.stream()
                .filter(n->n%2==0)  //check the list of even numbers
                .collect(Collectors.toList());
        System.out.println(result);
    }
    static void streamMap(List<String> name){
        List<String> result=name.stream()
                .map(n->n.toUpperCase()) // map of the words from to list to uPpercase
                .collect(Collectors.toList());
        System.out.println(result);
    }
    static void streamDistinct(List<Integer>num){
        Long result=num.stream()
                .distinct().count();
        if(result==num.size())
            System.out.println("false");
        else
            System.out.println("true");;
    }

    public static void main(String[] args){
        List<Integer>nums=List.of(1,1,2,3,4,5);

        streamFilter(nums);
        streamMap(List.of("anu","mahesH"));
        streamDistinct(nums);
    }
}
