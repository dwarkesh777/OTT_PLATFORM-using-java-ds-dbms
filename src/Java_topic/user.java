package Java_topic;

class user {
    long user_id;
    String first_name;
    String middle_name;
    String last_name;
    String email;
    String password;
    Long mobile_no;
    int age;
    String sub;

    public user(long user_id, String first_name, String middle_name, String last_name, String email, String password, long mobile_no, int age,String sub) {
        this.user_id = user_id;
        this.first_name = first_name;
        this.middle_name = middle_name;
        this.last_name = last_name;
        this.email = email;
        this.password = password;
        this.mobile_no = mobile_no;
        this.age = age;
        this.sub=sub;
    }



    public String getFirst_name() {
        return first_name;
    }


    public String getEmail() {
        return email;
    }


    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "user_id=" + user_id +
                ", first_name='" + first_name + '\'' +
                ", middle_name='" + middle_name + '\'' +
                ", last_name='" + last_name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", mobile_no=" + mobile_no
                ;
    }
}