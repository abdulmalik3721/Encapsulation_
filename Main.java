public class Main {
    public static void main(String[] args) {
        Human H1= new Human();
        Human H2=new Human(222,"URuza");
        System.out.println("age: "+ H2.getAge()+" name:"+H2.getName());
       // H1.age=25;
        //H1.name="Abdul Malik";
        System.out.println(H1.getAge());
        System.out.println(H1.getName());
        H1.setAge(56);
        H1.setName("ABDUL MALIK KING OF THE WORLD");
        System.out.println("age: "+H1.getAge());
        System.out.println("Name"+H1.getName());

    }
    
}
