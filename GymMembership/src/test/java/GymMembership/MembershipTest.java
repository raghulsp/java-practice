package GymMembership;

import java.util.Map;

import org.junit.Test;

import static org.junit.Assert.*;

public class MembershipTest {

    @Test
    public void testMember() {
        Member testMember = new Member(1, "John Doe", MembershipStatus.BRONZE);

        assertEquals(1, testMember.memberId);
        assertEquals("John Doe", testMember.name);
        assertEquals(MembershipStatus.BRONZE, testMember.membershipStatus);
    }

    @Test
    public void testAddMemberAndUpdateMembership() {
        Membership testMembership = new Membership();

        Member testMember = new Member(1, "John Doe", MembershipStatus.BRONZE);
        testMembership.addMember(testMember);

        assertEquals(1, testMembership.members.size());
        assertEquals(testMember, testMembership.members.get(0));

        testMembership.updateMembership(1, MembershipStatus.SILVER);

        assertEquals(MembershipStatus.SILVER, testMembership.members.get(0).membershipStatus);
    }

    @Test
    public void testGetMembershipStatistics() {
        Membership testMembership = new Membership();

        testMembership.addMember(new Member(1, "John Doe", MembershipStatus.SILVER));
        testMembership.addMember(new Member(2, "Alex C", MembershipStatus.BRONZE));
        testMembership.addMember(new Member(3, "Marie C", MembershipStatus.GOLD));
        testMembership.addMember(new Member(4, "Joe D", MembershipStatus.SILVER));
        testMembership.addMember(new Member(5, "June R", MembershipStatus.BRONZE));

        MembershipStatistics stats = testMembership.getMembershipStatistics();

        assertEquals(5, stats.totalMembers);
        assertEquals(3, stats.totalPaidMembers);
        assertEquals(60.0, stats.conversionRate, 0.1);
    }

    @Test
    public void testAddWorkoutIgnoresUnknownMember() {
        Membership testMembership = new Membership();
        testMembership.addMember(new Member(1, "John Doe", MembershipStatus.BRONZE));

        testMembership.addWorkout(99, new Workout(1, 0, 30));

        assertTrue(testMembership.members.get(0).workouts.isEmpty());
    }

    @Test
    public void testAddWorkoutAddsToExistingMember() {
        Membership testMembership = new Membership();
        testMembership.addMember(new Member(1, "John Doe", MembershipStatus.BRONZE));

        Workout workout1 = new Workout(11, 10, 20);
        Workout workout2 = new Workout(12, 30, 50);

        testMembership.addWorkout(1, workout1);
        testMembership.addWorkout(1, workout2);

        assertEquals(2, testMembership.members.get(0).workouts.size());
        assertEquals(workout1, testMembership.members.get(0).workouts.get(0));
        assertEquals(workout2, testMembership.members.get(0).workouts.get(1));
    }

    @Test
    public void testGetAverageWorkoutDurations() {
        Membership testMembership = new Membership();

        Member testMember1 = new Member(12, "John Doe", MembershipStatus.SILVER);
        testMembership.addMember(testMember1);

        Member testMember2 = new Member(22, "Alex Cleeve", MembershipStatus.BRONZE);
        testMembership.addMember(testMember2);

        Member testMember3 = new Member(31, "Marie Cardiff", MembershipStatus.GOLD);
        testMembership.addMember(testMember3);

        Member testMember4 = new Member(37, "George Costanza", MembershipStatus.SILVER);
        testMembership.addMember(testMember4);

        Workout testWorkout1 = new Workout(11, 10, 20);
        Workout testWorkout2 = new Workout(24, 15, 35);
        Workout testWorkout3 = new Workout(32, 45, 90);
        Workout testWorkout4 = new Workout(47, 100, 155);
        Workout testWorkout5 = new Workout(56, 120, 200);
        Workout testWorkout6 = new Workout(62, 300, 400);
        Workout testWorkout7 = new Workout(78, 1000, 1010);
        Workout testWorkout8 = new Workout(80, 1010, 1045);

        testMembership.addWorkout(12, testWorkout1);
        testMembership.addWorkout(22, testWorkout2);
        testMembership.addWorkout(31, testWorkout3);
        testMembership.addWorkout(12, testWorkout4);
        testMembership.addWorkout(22, testWorkout5);
        testMembership.addWorkout(31, testWorkout6);
        testMembership.addWorkout(12, testWorkout7);
        testMembership.addWorkout(4, testWorkout8);

        Map<Integer, Double> averageDurations = testMembership.getAverageWorkoutDurations();

        assertEquals(25.0, averageDurations.get(12), 0.1);
        assertEquals(50.0, averageDurations.get(22), 0.1);
        assertEquals(72.5, averageDurations.get(31), 0.1);
        assertFalse(averageDurations.containsKey(4));
    }
}
