package model;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class DataStore {
    private static DataStore instance;
    private List<Member> members;
    private List<Activity> activities;
    private List<Registration> registrations;
    private int nextMemberId;
    private int nextActivityId;
    private int nextRegistrationId;

    private static final String DATA_DIR = "data";
    private static final String MEMBERS_FILE = DATA_DIR + "/members.ser";
    private static final String ACTIVITIES_FILE = DATA_DIR + "/activities.ser";
    private static final String REGISTRATIONS_FILE = DATA_DIR + "/registrations.ser";
    private static final String IDS_FILE = DATA_DIR + "/ids.ser";

    private DataStore() {
        loadAll();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    @SuppressWarnings("unchecked")
    private void loadAll() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) dir.mkdir();

        // Load members
        if (new File(MEMBERS_FILE).exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(MEMBERS_FILE))) {
                members = (List<Member>) ois.readObject();
            } catch (Exception e) {
                members = new ArrayList<>();
            }
        } else {
            members = new ArrayList<>();
        }

        // Load activities (with sample data if empty)
        if (new File(ACTIVITIES_FILE).exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ACTIVITIES_FILE))) {
                activities = (List<Activity>) ois.readObject();
            } catch (Exception e) {
                activities = new ArrayList<>();
            }
        } else {
            activities = new ArrayList<>();
            // Sample activities for demonstration
            activities.add(new Activity(1, "Musculation", "Salle de musculation avec equipement complet", 20, "Lun/Mer/Ven 18h-20h"));
            activities.add(new Activity(2, "Yoga", "Cours de relaxation et souplesse", 15, "Mar/Jeu 10h-12h"));
            activities.add(new Activity(3, "Natation", "Piscine olympique", 25, "Lun/Mer/Sam 14h-16h"));
            nextActivityId = 4;
        }

        // Load registrations
        if (new File(REGISTRATIONS_FILE).exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(REGISTRATIONS_FILE))) {
                registrations = (List<Registration>) ois.readObject();
            } catch (Exception e) {
                registrations = new ArrayList<>();
            }
        } else {
            registrations = new ArrayList<>();
        }

        // Load IDs
        if (new File(IDS_FILE).exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(IDS_FILE))) {
                Map<String, Integer> ids = (Map<String, Integer>) ois.readObject();
                nextMemberId = ids.getOrDefault("memberId", 1);
                nextActivityId = ids.getOrDefault("activityId", 1);
                nextRegistrationId = ids.getOrDefault("registrationId", 1);
            } catch (Exception e) {
                initIds();
            }
        } else {
            initIds();
        }
    }

    private void initIds() {
        nextMemberId = members.stream().mapToInt(Member::getId).max().orElse(0) + 1;
        nextActivityId = activities.stream().mapToInt(Activity::getId).max().orElse(0) + 1;
        nextRegistrationId = registrations.stream().mapToInt(Registration::getId).max().orElse(0) + 1;
    }

    private void saveAll() {
        try {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MEMBERS_FILE))) {
                oos.writeObject(members);
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ACTIVITIES_FILE))) {
                oos.writeObject(activities);
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(REGISTRATIONS_FILE))) {
                oos.writeObject(registrations);
            }
            Map<String, Integer> ids = new HashMap<>();
            ids.put("memberId", nextMemberId);
            ids.put("activityId", nextActivityId);
            ids.put("registrationId", nextRegistrationId);
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(IDS_FILE))) {
                oos.writeObject(ids);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ------------------- Member CRUD -------------------
    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }

    public Member getMemberById(int id) {
        return members.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public Member getMemberByLogin(String login) {
        return members.stream().filter(m -> m.getLogin().equals(login)).findFirst().orElse(null);
    }

    public void addMember(Member m) {
        m.setId(nextMemberId++);
        members.add(m);
        saveAll();
    }

    public void updateMember(Member m) {
        int index = members.indexOf(getMemberById(m.getId()));
        if (index != -1) members.set(index, m);
        saveAll();
    }

    public void deleteMember(int id) {
        members.removeIf(m -> m.getId() == id);
        registrations.removeIf(r -> r.getMemberId() == id);
        saveAll();
    }

    // ------------------- Activity CRUD -------------------
    public List<Activity> getAllActivities() {
        return new ArrayList<>(activities);
    }

    public Activity getActivityById(int id) {
        return activities.stream().filter(a -> a.getId() == id).findFirst().orElse(null);
    }

    public void addActivity(Activity a) {
        a.setId(nextActivityId++);
        activities.add(a);
        saveAll();
    }

    public void updateActivity(Activity a) {
        int index = activities.indexOf(getActivityById(a.getId()));
        if (index != -1) activities.set(index, a);
        saveAll();
    }

    public void deleteActivity(int id) {
        activities.removeIf(a -> a.getId() == id);
        registrations.removeIf(r -> r.getActivityId() == id);
        saveAll();
    }

    // ------------------- Registration CRUD -------------------
    public List<Registration> getAllRegistrations() {
        return new ArrayList<>(registrations);
    }

    public List<Registration> getRegistrationsByMember(int memberId) {
        return registrations.stream().filter(r -> r.getMemberId() == memberId).collect(Collectors.toList());
    }

    public List<Registration> getRegistrationsByActivity(int activityId) {
        return registrations.stream().filter(r -> r.getActivityId() == activityId).collect(Collectors.toList());
    }

    public Registration getRegistrationById(int id) {
        return registrations.stream().filter(r -> r.getId() == id).findFirst().orElse(null);
    }

    public void addRegistration(Registration r) {
        r.setId(nextRegistrationId++);
        registrations.add(r);
        saveAll();
    }

    public void updateRegistration(Registration r) {
        int index = registrations.indexOf(getRegistrationById(r.getId()));
        if (index != -1) registrations.set(index, r);
        saveAll();
    }

    public void deleteRegistration(int id) {
        registrations.removeIf(r -> r.getId() == id);
        saveAll();
    }

    // ------------------- Business logic -------------------
    public int getAcceptedCountForActivity(int activityId) {
        return (int) registrations.stream()
                .filter(r -> r.getActivityId() == activityId && r.getStatus() == RegistrationStatus.ACCEPTED)
                .count();
    }

    // List of activities that are full (accepted >= maxCapacity)
    public List<Activity> getFullActivities() {
        return activities.stream()
                .filter(a -> getAcceptedCountForActivity(a.getId()) >= a.getMaxCapacity())
                .collect(Collectors.toList());
    }

    // Top 5 members with most accepted registrations
    public List<Member> getMostActiveMembers() {
        Map<Integer, Long> countMap = registrations.stream()
                .filter(r -> r.getStatus() == RegistrationStatus.ACCEPTED)
                .collect(Collectors.groupingBy(Registration::getMemberId, Collectors.counting()));
        return countMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(5)
                .map(e -> getMemberById(e.getKey()))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    // Most popular activity (by number of accepted registrations)
    public Activity getMostPopularActivity() {
        Map<Integer, Long> countMap = registrations.stream()
                .filter(r -> r.getStatus() == RegistrationStatus.ACCEPTED)
                .collect(Collectors.groupingBy(Registration::getActivityId, Collectors.counting()));
        return countMap.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> getActivityById(e.getKey()))
                .orElse(null);
    }

    // Number of participants (accepted) for an activity – used in UI
    public int getParticipantCount(int activityId) {
        return getAcceptedCountForActivity(activityId);
    }
}