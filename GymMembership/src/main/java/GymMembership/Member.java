package GymMembership;

import java.util.ArrayList;
import java.util.List;

/** Data about a gym member. */
public class Member {

    public int memberId;
    public String name;
    public MembershipStatus membershipStatus;
    public List<Workout> workouts;

    public Member(int memberId, String name, MembershipStatus membershipStatus) {
        this.memberId = memberId;
        this.name = name;
        this.membershipStatus = membershipStatus;
        this.workouts = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Member ID: " + memberId + ", Name: " + name + ", Membership Status: " + membershipStatus;
    }
}
