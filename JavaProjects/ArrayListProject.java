import java.util.*;


public class ArrayListProject{
    public static void main (String args[]){
        Scanner sc =new Scanner(System.in);
        ArrayList<String> tasks=new ArrayList<>();
        boolean isTrue=true;
        while(isTrue){
            System.out.println("---Menu---");
            System.out.println("1:----Add Task---");
            System.out.println("2:----View Task---");
            System.out.println("3:----Remove Task---");
            System.out.println("4:----Exit---");
            System.out.println("Which operation do you want to perform?");
            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                System.out.println("Enter the task to add:");
                String task =sc.nextLine();
                tasks.add(task);
                System.out.println("Task added successfully.");
                break;
                case 2:
                if(tasks.size()==0){
                    System.out.println("List is empty.");
                
                }else{
                     System.out.println("Your Tasks");
                for(int i=0;i<tasks.size();i++){
                    System.out.println(tasks.get(i));

                }
                }
                
                break;
                case 3:
                System.out.print("Enter the task number to remove:");
                int index=sc.nextInt();
                 index=index-1;
                if( index<=0 || index>tasks.size()){
                    System.out.println("Invalid task number.");
                    
                }else{
                    tasks.remove(index);
                System.out.println("Task removed successfully.");
                }
               
               
                break;  

                case 4:
                isTrue=false;
                System.out.println("Exiting the program. Goodbye!");
                break;

                default:
                System.out.println("Invalid choice. Please try again.");
                break;
            }

        }
    }
}