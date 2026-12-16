class InvalidAgeException extends RuntimeException{
    InvalidAgeException(String message){
        super(message);
    }
}
public class Unchecked{
    static void checkAge(int age){
        if(age<18){
            throw new InvalidAgeException("not able to vote");
        }
        else{
            System.out.println("able to vote");
        }
    }
    public static void main(String[]args) {
       try{
        checkAge(20);
       }
       catch(InvalidAgeException e){
        System.out.println("Caught Error:"+ e);
       }
    }
}