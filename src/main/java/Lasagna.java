public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
public int expectedMinutesInOven() {
    int a =40;
    return a;

}
    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int x){
        int b = x;

      
        int a = expectedMinutesInOven();

        return(a-b);
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int x){
        int b =x;
        int a = b * 2;
        return a;    
    }


    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int x, int y){
       

        int b = preparationTimeInMinutes(x);
        
      
        
        int a = b + y;

        return a;
    }
}
