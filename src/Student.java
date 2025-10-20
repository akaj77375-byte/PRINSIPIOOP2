public class Student {
   private String name;
    private String lastname;
    private int age;
    private String[] courses;
    public void setName(String name){
        this.name=name;
    }
    public void setLastname(String lastname){
        this.lastname=lastname;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setCourses(String[] courses){
        this.courses=courses;
    }

    String getName(){
        return name;
    }
    String getLastname(){
        return lastname;
    }

    int getAge(){
        return age;
    } String[] getCourses(){
        return courses;
    }


}


