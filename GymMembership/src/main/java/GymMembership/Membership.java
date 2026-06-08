package GymMembership;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data for managing a gym membership, and methods which staff can use to
 * perform any queries or updates.
 */
public class Membership {

    public List<Member> members;

    public Membership() {
        members = new ArrayList<>();
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void updateMembership(int memberId, MembershipStatus membershipStatus) {
        for (Member member : members) {
            if (member.memberId == memberId) {
                member.membershipStatus = membershipStatus;
                break;
            }
        }
    }

    public void addWorkout(int memberId, Workout workout) {
        for (Member member : members) {
            if (member.memberId == memberId) {
                member.workouts.add(workout);
                break;
            }
        }
    }

    public Map<Integer, Double> getAverageWorkoutDurations() {
        Map<Integer, Double> averageDurations = new HashMap<>();
        for (Member member : members) {
            if (member.workouts.isEmpty()) {
                continue;
            }
            int totalDuration = 0;
            for (Workout workout : member.workouts) {
                totalDuration += workout.getDuration();
            }
            averageDurations.put(member.memberId, totalDuration / (double) member.workouts.size());
        }
        return averageDurations;
    }

    public MembershipStatistics getMembershipStatistics() {
        int totalMembers = members.size();
        int totalPaidMembers = 0;
        for (Member member : members) {
            if (member.membershipStatus == MembershipStatus.GOLD ||
                member.membershipStatus == MembershipStatus.SILVER) {
                totalPaidMembers++;
            }
        }

        double conversionRate = (totalPaidMembers / (double) totalMembers) * 100.0;
        return new MembershipStatistics(totalMembers, totalPaidMembers, conversionRate);
    }
}
