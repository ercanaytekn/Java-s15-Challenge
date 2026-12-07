package model;

public class Student extends MemberRecord {

    public Student(long memberId, String dateOfMembership, String address, String phoneNo) {
        super(memberId, "Student", dateOfMembership, address, phoneNo);
    }
}
