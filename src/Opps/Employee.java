 class Employee {
    double salary= 50000;
}

 class bonus extends Employee{
    int bonus= 2000;

    public static void main(String[] args){
        bonus bns = new bonus();

        System.out.println(bns.salary);
        System.out.println(bns.bonus);
    }

}