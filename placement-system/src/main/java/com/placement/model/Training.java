package com.placement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trainings")
public class Training {

    @Id
    @Column(name = "training_id") private String trainingId;
    @Column(name = "training_name") private String trainingName;
    @Column(name = "trainer_name") private String trainerName;
    @Column(name = "start_date") private String startDate;
    @Column(name = "end_date") private String endDate;
    @Column(name = "duration_days") private int durationDays;
    @Column(name = "venue") private String venue;
    @Column(name = "max_participants") private int maxParticipants;
    @Column(name = "registered_participants") private int registeredParticipants;
    @Column(name = "training_type") private String trainingType;
    @Column(name = "fee") private double fee;
    @Column(name = "certification_provided") private String certificationProvided;
    @Column(name = "enrolled_students", length = 2000) private String enrolledStudents;
    @Column(name = "topics_covered", length = 2000) private String topicsCovered;

    public Training() { this.enrolledStudents = ""; this.topicsCovered = ""; }

    public Training(String trainingId, String trainingName, String trainerName,
                    String startDate, String endDate, int durationDays, String venue,
                    int maxParticipants, int registeredParticipants, String trainingType,
                    double fee, String certificationProvided) {
        this.trainingId = trainingId; this.trainingName = trainingName; this.trainerName = trainerName;
        this.startDate = startDate; this.endDate = endDate; this.durationDays = durationDays;
        this.venue = venue; this.maxParticipants = maxParticipants;
        this.registeredParticipants = registeredParticipants; this.trainingType = trainingType;
        this.fee = fee; this.certificationProvided = certificationProvided;
        this.enrolledStudents = ""; this.topicsCovered = "";
    }

    public void enrollStudent(String studentId) {
        if (getEnrolledStudentsList().size() < maxParticipants) {
            if (enrolledStudents == null || enrolledStudents.isEmpty()) this.enrolledStudents = studentId;
            else this.enrolledStudents += "," + studentId;
            registeredParticipants = getEnrolledStudentsList().size();
        }
    }

    public java.util.List<String> getEnrolledStudentsList() {
        if (enrolledStudents == null || enrolledStudents.isEmpty()) return new java.util.ArrayList<>();
        return new java.util.ArrayList<>(java.util.Arrays.asList(enrolledStudents.split(",")));
    }

    public void addTopic(String topic) {
        if (topicsCovered == null || topicsCovered.isEmpty()) this.topicsCovered = topic.trim();
        else this.topicsCovered += "," + topic.trim();
    }

    public boolean isAvailable() {
        return getEnrolledStudentsList().size() < maxParticipants;
    }

    public String getTrainingId() { return trainingId; }
    public void setTrainingId(String trainingId) { this.trainingId = trainingId; }
    public String getTrainingName() { return trainingName; }
    public void setTrainingName(String trainingName) { this.trainingName = trainingName; }
    public String getTrainerName() { return trainerName; }
    public void setTrainerName(String trainerName) { this.trainerName = trainerName; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
    public int getMaxParticipants() { return maxParticipants; }
    public void setMaxParticipants(int maxParticipants) { this.maxParticipants = maxParticipants; }
    public int getRegisteredParticipants() { return registeredParticipants; }
    public void setRegisteredParticipants(int registeredParticipants) { this.registeredParticipants = registeredParticipants; }
    public String getTrainingType() { return trainingType; }
    public void setTrainingType(String trainingType) { this.trainingType = trainingType; }
    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }
    public String getCertificationProvided() { return certificationProvided; }
    public void setCertificationProvided(String certificationProvided) { this.certificationProvided = certificationProvided; }
    public String getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(String enrolledStudents) { this.enrolledStudents = enrolledStudents; }
    public String getTopicsCovered() { return topicsCovered; }
    public void setTopicsCovered(String topicsCovered) { this.topicsCovered = topicsCovered; }
}
