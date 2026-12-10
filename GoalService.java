package goalsetting.service;

import goalsetting.entity.WaterGoal;

/**
 * Service class managing WaterGoal objects in a fixed-size array (Practicals 7, 8, 10).
 * Never prints directly to the console.
 */
public class GoalService {
    private WaterGoal[] goals;
    private int goalCount;

    public GoalService(int capacity) {
        this.goals = new WaterGoal[capacity];
        this.goalCount = 0;
    }

    public boolean addGoal(WaterGoal goal) {
        if (goal == null || goalCount >= goals.length) {
            return false;
        }
        if (findGoalIndexById(goal.getGoalID()) != -1) {
            return false; // duplicate ID
        }
        goals[goalCount] = goal;
        goalCount++;
        return true;
    }

    public int findGoalIndexById(String goalID) {
        for (int i = 0; i < goalCount; i++) {
            if (goals[i].getGoalID().equalsIgnoreCase(goalID)) {
                return i;
            }
        }
        return -1;
    }

    public WaterGoal getGoalAt(int index) {
        if (index >= 0 && index < goalCount) {
            return goals[index];
        }
        return null;
    }

    public boolean recordUsageForGoal(int index, double litres) {
        if (index < 0 || index >= goalCount || litres <= 0) {
            return false;
        }
        goals[index].addUsage(litres);
        return true;
    }

    public int getGoalCount() {
        return goalCount;
    }

    public WaterGoal[] getAllGoals() {
        WaterGoal[] activeGoals = new WaterGoal[goalCount];
        for (int i = 0; i < goalCount; i++) {
            activeGoals[i] = goals[i];
        }
        return activeGoals;
    }
}
