public class Employee {
    private String name;
    private int age;
    private String city;
    private float joiningPercentage;
    private char performanceGrade;

    public String getCOMPANY_NAME() {
        return COMPANY_NAME;
    }

    final private String COMPANY_NAME="HDFC LIFE";

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public float getJoiningPercentage() {
        return joiningPercentage;
    }

    public void setJoiningPercentage(float joiningPercentage) {
        this.joiningPercentage = joiningPercentage;
    }

    public char getPerformanceGrade() {
        return performanceGrade;
    }

    public void setPerformanceGrade(char performanceGrade) {
        this.performanceGrade = performanceGrade;
    }


    public void calPerformanceGrade(float join_per){

        if(join_per>90){
            this.performanceGrade='A';
        }
        else if(join_per>75 && join_per<90){
            this.performanceGrade='B';
        }
        else if(join_per>60 && join_per<74){
            this.performanceGrade='C';
        }
        else{
            this.performanceGrade='D';
        }

    }

    public String HRFeedback(char grade){

        switch(grade){
            case 'A':return "Star Performer";
            case 'B':return "Strong Start";
            case 'C':return "Statisfactory";
            case 'D':return "Needs Mentorship";
        }
        return "null";
    }

    public void displayDetails(){

        System.out.println("Employee: "+getName()+" | Age: "+getAge()+" | City:"+getCity());
        System.out.println("Joining Percentage: "+getJoiningPercentage());
        System.out.println("Performance Grade: "+getPerformanceGrade());
        System.out.println("HR Feedback: "+HRFeedback(getPerformanceGrade()));
    }

    public void primeNumbers(){

        for(int i=2;i<=50;i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }

    public boolean isPrime(int n){
        if(n<=1){
            return false;
        }

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public void pattern(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void calculator(){

        float ctc=58000.50f;
        int int_ctc=(int)ctc;
        int annul_ctc=(int_ctc*12)+10000;

        System.out.println("Monthly CTC (float): "+ctc);
        System.out.println("Monthly CTC (int): "+(int)ctc);
        System.out.println("Annual CTC (after bonus): "+annul_ctc);

    }

}
