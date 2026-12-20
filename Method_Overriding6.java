class Staff{
    public void duty(){
        System.out.println("Staff Duty:");

    }
}
class Doctor extends Staff{
    public void duty(){
        System.out.println("Doctor is treating to patient:");
    }
}
class Nurse extends Staff{
    public void duty(){
        System.out.println("Nurse is taking care of patient:");
    }
}

class Method_Overriding6{
    public static void main(String[] args) {
        
        Doctor d = new Doctor();
        Nurse n = new Nurse();

        d.duty();
        n.duty();


    }
}