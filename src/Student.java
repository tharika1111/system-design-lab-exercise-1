public class Student {

    private int id;
    private String name;
    private String department;
    private int mark1;
    private int mark2;
    private int mark3;

    public Student(int id, String name, String department, int mark1, int mark2, int mark3) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotal() {
        return mark1 + mark2 + mark3;
    }

    public double getPercentage() {
        return getTotal() / 3.0;
    }

    public String getGrade() {

        double p = getPercentage();

        if (p >= 90)
            return "A+";
        else if (p >= 80)
            return "A";
        else if (p >= 70)
            return "B";
        else if (p >= 60)
            return "C";
        else
            return "Fail";
    }

    public void display() {

        System.out.println("\n--------------------------");
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Department : " + department);
        System.out.println("Total : " + getTotal());
        System.out.printf("Percentage : %.2f\n", getPercentage());
        System.out.println("Grade : " + getGrade());
        System.out.println("--------------------------");
    }
}