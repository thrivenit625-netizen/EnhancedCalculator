import java.util.*;

public class Contact {

    private String name;
    private long phone;
    private String email;
    List<Contact> contacts = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setPhone(long phone){
        this.phone = phone;
    }

    public long getPhone(){
        return this.phone;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return this.email;
    }

    public Contact(){ // default
    }

    public Contact(String name, long phone, String email){ // parameterized
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void addContact(){
        System.out.println("Enter the name: ");
        String name = sc.next();
        System.out.println("Enter the number: ");
        long number = sc.nextLong();
        System.out.println("Enter the email: ");
        String email = sc.next();

        Contact contact = new Contact(name, number, email);
        contacts.add(contact);
        System.out.println("Contact "+number+" Added Successfully!");
    }

    public void viewContacts(){
        if(contacts.isEmpty()){
            System.out.println("Contacts is empty!");
            return;
        }
        System.out.println("Total Contacts: ");
        int i =1;
        for(Contact c : contacts){
            System.out.print("Contact #"+i);
            System.out.print("Name: "+c.name);
            System.out.print("Phone: "+c.phone); 
            System.out.print("Email: "+c.email); 
            System.out.println("\n");
            i++;
        }
    }

    public int isValidContact(long number){

        int index = 0;
        for(Contact c: contacts){
            if(number == c.phone){
                return index;
            }
            index++;
        }
        return -1;
    }

    public void updateNumber(int index){
        System.out.println("Enter the new number to update: ");
        long newNumber = sc.nextLong();
        contacts.get(index).phone = newNumber;
        System.out.println("Updated New Number: "+newNumber);
    }

    public void updateName(int index){
        System.out.println("Enter the new name to update: ");
        String newName = sc.next();
        contacts.get(index).name = newName;
        System.out.println("Updated New Name: "+newName);
    }

    public void updateEmail(int index){
        System.out.println("Enter the new email to update: ");
        String newEmail = sc.next();
        contacts.get(index).email = newEmail;
        System.out.println("Updated New email: "+newEmail);
    }


    public void updateContacts(){
        if(contacts.isEmpty()){
            System.out.println("Contacts is empty!");
            return;
        }
        System.out.print("Enter the number to update: ");
        long number = sc.nextLong();

        int targetIndex = isValidContact(number);
        if(targetIndex!=-1){
            System.out.println("Choose from the below: ");
            System.out.println("1. Update number");
            System.out.println("2. Update name");
            System.out.println("3. Update email");
            System.out.print(": ");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    updateNumber(targetIndex);
                    break;

                case 2:
                    updateName(targetIndex);
                    break;
                
                case 3:
                    updateEmail(targetIndex);
                    break;
            
                default:
                    System.out.println("Invalid Option!");
                    break;
            }
        } else {
            System.out.println("Invalid number!"+number);
        }
    }

    public void deleteContact(){
        if(contacts.isEmpty()){
            System.out.println("Contacts is empty!");
            return;
        }
        System.out.println("Enter the number to delete: ");
        long number = sc.nextLong();

        int targetIndex = isValidContact(number);
        if(targetIndex != -1){
            contacts.remove(targetIndex);
            System.out.println("Contact "+number+" Deleted Succesfully!");
        }
        else{
            System.out.println("Invalid number!"+number);
        }
    }

    public static void main(String[] args) {
        Contact cm = new Contact();
        System.out.println("==== Welcome To Contact Manager =====");
        while (true){
            System.out.println("Select From the below options: ");
            System.out.println("1. ADD CONTACT");
            System.out.println("2. VIEW CONTACT");
            System.out.println("3. UPDATE CONTACT");
            System.out.println("4. DELETE CONTACT");
            System.out.println("5. EXIT");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    cm.addContact();
                    break;
                case 2:
                    cm.viewContacts();
                    break;
                case 3:
                    cm.updateContacts();
                    break;
                case 4:
                    cm.deleteContact();
                    break;
                case 5:
                    System.out.println("Thanks, Visit Again!");
                    System.exit(0); // successfull exit
                    break;
            
                default:
                    System.out.println("Invalid option! please try again!");
                    break;
            }
        }
    }

    
}