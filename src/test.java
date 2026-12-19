public class test {

    public static void main(String[] args) {
        cal c = new cal();

        assert c.addition(4,5) == 9 ;
        assert c.substraction(5,8) == -3 ;
        assert c.multiplication(3,4) == 12;
        assert c.division(4,2) == 2;
        assert c.division(1,0) == 0;

        System.out.println("All done");
    }
}