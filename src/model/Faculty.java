package model;

public class Faculty extends MemberRecord {

    public Faculty(long memberId, String dateOfMembership, String address, String phoneNo) {
        super(memberId, "Faculty", dateOfMembership, address, phoneNo);
    }

}
