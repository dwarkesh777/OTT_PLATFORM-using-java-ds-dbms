package Java_topic;

class Admin {
    long admin_id;
    String admin_name;
    String email;
    String admin_password;

    public Admin(long admin_id, String admin_name, String email, String admin_password) {
        this.admin_id = admin_id;
        this.admin_name = admin_name;
        this.email = email;
        this.admin_password = admin_password;
    }


    public String getEmail() {
        return email;
    }


    public String getAdmin_password() {
        return admin_password;
    }


    @Override
    public String toString() {
        return "Admin{" +
                "admin_id=" + admin_id +
                ", admin_name='" + admin_name + '\'' +
                ", email='" + email + '\'' +
                ", admin_password='" + admin_password + '\'' +
                '}';
    }
}