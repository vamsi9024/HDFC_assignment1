//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee e=new Employee();
        e.setName("Vamsi Krishna");
        e.setAge(23);
        e.setCity("Bangalore");
        e.setJoiningPercentage(78.00f);

        System.out.println("Welcome to "+e.getCOMPANY_NAME()+"!");
        e.calPerformanceGrade(e.getJoiningPercentage());
        System.out.println("--- Employee Profile ---");
        e.displayDetails();
        System.out.println();

        System.out.println("--- Prime Employee Codes ---");
        e.primeNumbers();
        System.out.println();

        System.out.println("--- Badge Pattern ---");
        e.pattern();
        System.out.println("");

        e.calculator();

    }
}