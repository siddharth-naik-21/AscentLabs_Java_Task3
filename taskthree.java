
import java.util.ArrayList;
import java.util.Scanner;
;class Member{

    private String name;
    private int member_id;
    private int age;
    private String dept;

    Member(String name,int member_id,int age,String dept) {
        this.member_id= member_id;
        this.name =name;
        this.age = age;
        this.dept = dept;

    }
    public void memberinfo(){
        System.out.println("ID: "+ member_id);
        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Department: "+ dept);

    }
}

class president extends Member{
    president(String name,int member_id,int age,String dept){
        super(name, member_id, age, dept);
    }
    @Override
    public void memberinfo(){
        super.memberinfo();
        System.out.println("Role: President");
        System.out.println("Description: Leads and manages the Club ");
    }
    
}
class treasurer extends Member{
    treasurer(String name,int member_id,int age,String dept){
        super(name, member_id, age, dept);
    }
    @Override
    public void memberinfo(){
        super.memberinfo();
        System.out.println("Role: Treasurer");
        System.out.println("Description: The one who manages all the finances of the club");
    }
}

class volunteer extends Member{
    volunteer(String name,int member_id,int age,String dept){
        super(name, member_id, age, dept);

    }
    @Override
    public void memberinfo(){
        super.memberinfo();

        System.out.println("Role: Volunteer");
        System.out.println("Description: Helper in all the club events");
    }
}  

public class taskthree {
    public static void main(String[] args) {
        Scanner insert = new Scanner(System.in);
        ArrayList<Member> members = new ArrayList<>();
        boolean running = true;

        do{
            System.out.println("Campus Club Manager!!!");
            System.out.println("1. Register a member");
            System.out.println("2. View all members");
            System.out.println("3. Exit");
            System.out.println("Enter your choice");
            int choice = insert.nextInt();
            insert.nextLine();
            switch (choice) {
                case 1:
                        System.out.println("Member Registration");
                        System.out.println("Enter your name: ");
                        String name = insert.nextLine();

                        System.out.println("Enter your age: ");
                        int age = insert.nextInt();
                        insert.nextLine();

                        System.out.println("Enter your Department: ");
                        String dept = insert.nextLine();

                        System.out.println("Role Selection");
                        System.out.println("1. President");
                        System.out.println("2. Treasurer");
                        System.out.println("3. Volunteer");
                        System.out.println("Select your role: ");
                        int role = insert.nextInt();
                        insert.nextLine();
                        Member m=null;

                        int member_id =members.size() + 1;

                        switch(role){
                            case 1: 
                            m = new president(name, member_id, age, dept);
                            break; 
                            case 2:
                                m = new treasurer(name, member_id, age, dept);
                                break;
                                case 3: 
                                m = new volunteer(name, member_id, age, dept);
                                break;

                            default:
                                System.out.println("Invalid role");
                                break;

                        }

                    if(m != null){
                        members.add(m);
                            System.out.println("Members registered successfull!");
                        }
                    break;
            case 2:
                System.out.println("Member list");

                if(members.size()==0){
                    System.out.println("No members registered yet.");
                }
                else{
                    for (int i =0; i<members.size(); i++) {
                        System.out.println("");
                        members.get(i).memberinfo();
                    }
                }
                break;
            case 3: 
            System.out.println("Exiting");
            running = false;
            break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
        while(running);
        insert.close();
    } 
}
