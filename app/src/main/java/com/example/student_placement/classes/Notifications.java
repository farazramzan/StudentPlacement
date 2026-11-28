package com.example.student_placement.classes;

public class Notifications {
    private String Notification_Id;
    private String Main_Notification;
    private String Student_Id;
    private String Tpo_Id;

    public String getNotification_Id(String s) {
        return Notification_Id;
    }

    public void setNotification_Id(String notification_Id) {
        Notification_Id = notification_Id;
    }

    public String getMain_Notification() {
        return Main_Notification;
    }

    public void setMain_Notification(String main_Notification) {
        Main_Notification = main_Notification;
    }

    public String getStudent_Id() {
        return Student_Id;
    }

    public void setStudent_Id(String student_Id) {
        Student_Id = student_Id;
    }

    public String getTpo_Id() {
        return Tpo_Id;
    }

    public void setTpo_Id(String tpo_Id) {
        Tpo_Id = tpo_Id;
    }
}
