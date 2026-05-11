public class Human {

    private int age;
    private String name;

    public Human(){
        System.out.println("calling a constructor");
        age=25;
        name="ABDUL WAHAB ANSARI";
    }
    public Human(int age,String name){
        this.age=age;
        this.name=name;
    }


    public void setAge(int Age){
        this.age=Age;
    }

    public int getAge(){
        return age;
    }


    public void setName(String Name){
        this.name=Name;
    }

    public String getName(){
        return name;
    }
    
}
