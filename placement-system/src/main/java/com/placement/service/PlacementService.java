package com.placement.service;

import com.placement.exception.PlacementException;
import com.placement.exception.ResourceNotFoundException;
import com.placement.model.*;
import com.placement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class PlacementService {

    @Autowired private StudentRepository studentRepo;
    @Autowired private CompanyRepository companyRepo;
    @Autowired private PlacementRepository placementRepo;
    @Autowired private ApplicationRepository applicationRepo;
    @Autowired private InterviewRepository interviewRepo;
    @Autowired private OfferRepository offerRepo;
    @Autowired private TrainingRepository trainingRepo;
    @Autowired private PlacementOfficerRepository officerRepo;
    @Autowired private DepartmentRepository departmentRepo;

    // ==================== STUDENT OPERATIONS ====================

    public Student addStudent(Student student) {
        if (student.getPersonId() == null || student.getPersonId().isEmpty()) {
            student.setPersonId("STU" + (studentRepo.count() + 1));
        }
        if (studentRepo.existsById(student.getPersonId())) {
            throw new PlacementException("Student with ID " + student.getPersonId() + " already exists", "DUPLICATE_ID");
        }
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents() { return studentRepo.findAll(); }

    public Student getStudentById(String id) {
        return studentRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    public Student updateStudent(String id, Student updated) {
        Student existing = getStudentById(id);
        existing.setCgpa(updated.getCgpa());
        existing.setSemester(updated.getSemester());
        if (updated.getPhoneNumber() != null && !updated.getPhoneNumber().isEmpty())
            existing.setPhoneNumber(updated.getPhoneNumber());
        if (updated.getAddress() != null && !updated.getAddress().isEmpty())
            existing.setAddress(updated.getAddress());
        if (updated.getBacklogCount() >= 0)
            existing.setBacklogCount(updated.getBacklogCount());
        return studentRepo.save(existing);
    }

    public void deleteStudent(String id) {
        if (!studentRepo.existsById(id)) throw new ResourceNotFoundException("Student", id);
        studentRepo.deleteById(id);
    }

    public List<Student> searchStudents(String term) {
        return studentRepo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(term, term);
    }

    public Student addSkillToStudent(String studentId, String skill) {
        Student student = getStudentById(studentId);
        student.addSkill(skill);
        return studentRepo.save(student);
    }

    // ==================== COMPANY OPERATIONS ====================

    public Company addCompany(Company company) {
        if (company.getCompanyId() == null || company.getCompanyId().isEmpty()) {
            company.setCompanyId("CMP" + (companyRepo.count() + 1));
        }
        return companyRepo.save(company);
    }

    public List<Company> getAllCompanies() { return companyRepo.findAll(); }

    public Company getCompanyById(String id) {
        return companyRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Company", id));
    }

    public Company updateCompany(String id, Company updated) {
        Company existing = getCompanyById(id);
        existing.setMinCgpaRequirement(updated.getMinCgpaRequirement());
        if (updated.getContactEmail() != null && !updated.getContactEmail().isEmpty())
            existing.setContactEmail(updated.getContactEmail());
        if (updated.getContactPhone() != null && !updated.getContactPhone().isEmpty())
            existing.setContactPhone(updated.getContactPhone());
        return companyRepo.save(existing);
    }

    public void deleteCompany(String id) {
        if (!companyRepo.existsById(id)) throw new ResourceNotFoundException("Company", id);
        companyRepo.deleteById(id);
    }

    public List<Company> searchCompanies(String term) {
        return companyRepo.findByCompanyNameContainingIgnoreCase(term);
    }

    public Map<String, Object> checkEligibility(String studentId, String companyId) {
        Student student = getStudentById(studentId);
        Company company = getCompanyById(companyId);
        Map<String, Object> result = new HashMap<>();
        boolean eligible = company.checkEligibility(student);
        result.put("eligible", eligible);
        result.put("student", student.getFullName());
        result.put("company", company.getCompanyName());
        result.put("studentCgpa", student.getCgpa());
        result.put("requiredCgpa", company.getMinCgpaRequirement());
        result.put("studentTenth", student.getTenthPercentage());
        result.put("requiredTenth", company.getMinTenthPercentage());
        result.put("studentTwelfth", student.getTwelfthPercentage());
        result.put("requiredTwelfth", company.getMinTwelfthPercentage());
        result.put("requiredSkills", company.getRequiredSkillsList());
        result.put("studentSkills", student.getSkillsList());
        if (!eligible) {
            List<String> reasons = new ArrayList<>();
            if (student.getCgpa() < company.getMinCgpaRequirement()) reasons.add("CGPA requirement not met");
            if (student.getTenthPercentage() < company.getMinTenthPercentage()) reasons.add("10th percentage requirement not met");
            if (student.getTwelfthPercentage() < company.getMinTwelfthPercentage()) reasons.add("12th percentage requirement not met");
            if (!student.isEligibleForPlacement()) reasons.add("Student not eligible (backlogs/CGPA < 6.0)");
            result.put("reasons", reasons);
        }
        return result;
    }

    // ==================== PLACEMENT OPERATIONS ====================

    public Placement registerPlacement(Placement placement) {
        if (placement.getPlacementId() == null || placement.getPlacementId().isEmpty()) {
            placement.setPlacementId("PLC" + (placementRepo.count() + 1));
        }
        placement.setStatus("Confirmed");
        Placement saved = placementRepo.save(placement);
        // Update student status
        studentRepo.findById(placement.getStudentId()).ifPresent(student -> {
            student.setPlacementStatus("Placed");
            studentRepo.save(student);
        });
        return saved;
    }

    public List<Placement> getAllPlacements() { return placementRepo.findAll(); }

    public Placement getPlacementById(String id) {
        return placementRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Placement", id));
    }

    public Placement updatePlacementStatus(String id, String status) {
        Placement placement = getPlacementById(id);
        placement.setStatus(status);
        return placementRepo.save(placement);
    }

    public Map<String, Object> getPlacementStatistics() {
        List<Student> students = studentRepo.findAll();
        List<Placement> placements = placementRepo.findAll();
        Map<String, Object> stats = new LinkedHashMap<>();
        int total = students.size();
        long placed = students.stream().filter(s -> "Placed".equals(s.getPlacementStatus())).count();
        stats.put("totalStudents", total);
        stats.put("placedStudents", placed);
        stats.put("unplacedStudents", total - placed);
        stats.put("placementPercentage", total > 0 ? String.format("%.2f", placed * 100.0 / total) : "0.00");
        stats.put("totalCompanies", companyRepo.count());
        stats.put("totalPlacements", placements.size());
        if (!placements.isEmpty()) {
            double avg = placements.stream().mapToDouble(Placement::getPackageAmount).average().orElse(0);
            double max = placements.stream().mapToDouble(Placement::getPackageAmount).max().orElse(0);
            double min = placements.stream().mapToDouble(Placement::getPackageAmount).min().orElse(0);
            stats.put("averagePackage", String.format("%.2f", avg));
            stats.put("highestPackage", String.format("%.2f", max));
            stats.put("lowestPackage", String.format("%.2f", min));
        }
        // Branch-wise stats
        Map<String, Map<String, Object>> branchStats = new LinkedHashMap<>();
        Map<String, Long> branchTotal = students.stream().collect(Collectors.groupingBy(Student::getBranch, Collectors.counting()));
        Map<String, Long> branchPlaced = students.stream().filter(s -> "Placed".equals(s.getPlacementStatus()))
            .collect(Collectors.groupingBy(Student::getBranch, Collectors.counting()));
        branchTotal.forEach((branch, totalCount) -> {
            Map<String, Object> bStat = new LinkedHashMap<>();
            long placedCount = branchPlaced.getOrDefault(branch, 0L);
            bStat.put("total", totalCount);
            bStat.put("placed", placedCount);
            bStat.put("percentage", totalCount > 0 ? String.format("%.2f", placedCount * 100.0 / totalCount) : "0.00");
            branchStats.put(branch, bStat);
        });
        stats.put("branchWise", branchStats);
        // Top companies
        Map<String, Long> companyCount = placements.stream().collect(Collectors.groupingBy(Placement::getCompanyId, Collectors.counting()));
        List<Map<String, Object>> topCompanies = companyCount.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()).limit(5)
            .map(e -> {
                Map<String, Object> c = new LinkedHashMap<>();
                companyRepo.findById(e.getKey()).ifPresent(co -> c.put("companyName", co.getCompanyName()));
                c.put("placements", e.getValue());
                return c;
            }).collect(Collectors.toList());
        stats.put("topCompanies", topCompanies);
        return stats;
    }

    // ==================== APPLICATION OPERATIONS ====================

    public Application submitApplication(Application application) {
        if (application.getApplicationId() == null || application.getApplicationId().isEmpty()) {
            application.setApplicationId("APP" + (applicationRepo.count() + 1));
        }
        application.setApplicationDate(LocalDateTime.now().toString());
        application.setStatus("Submitted");
        application.setApplicationRound(1);
        Application saved = applicationRepo.save(application);
        studentRepo.findById(application.getStudentId()).ifPresent(student -> {
            student.addAppliedCompany(application.getCompanyId());
            studentRepo.save(student);
        });
        return saved;
    }

    public List<Application> getAllApplications() { return applicationRepo.findAll(); }

    public Application getApplicationById(String id) {
        return applicationRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Application", id));
    }

    public Application updateApplicationStatus(String id, String status, String rejectionReason) {
        Application app = getApplicationById(id);
        app.setStatus(status);
        if ("Rejected".equals(status) && rejectionReason != null) app.setRejectionReason(rejectionReason);
        return applicationRepo.save(app);
    }

    public List<Application> getStudentApplications(String studentId) {
        return applicationRepo.findByStudentId(studentId);
    }

    // ==================== INTERVIEW OPERATIONS ====================

    public Interview scheduleInterview(Interview interview) {
        if (interview.getInterviewId() == null || interview.getInterviewId().isEmpty()) {
            interview.setInterviewId("INT" + (interviewRepo.count() + 1));
        }
        interview.setResult("Scheduled");
        Interview saved = interviewRepo.save(interview);
        studentRepo.findById(interview.getStudentId()).ifPresent(student -> {
            String existing = student.getInterviewAttended();
            student.setInterviewAttended(existing == null || existing.isEmpty() ? saved.getInterviewId() : existing + "," + saved.getInterviewId());
            studentRepo.save(student);
        });
        return saved;
    }

    public List<Interview> getAllInterviews() { return interviewRepo.findAll(); }

    public Interview getInterviewById(String id) {
        return interviewRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Interview", id));
    }

    public Interview updateInterviewResult(String id, String result) {
        Interview interview = getInterviewById(id);
        interview.setResult(result);
        Interview saved = interviewRepo.save(interview);
        if ("Selected".equals(result)) {
            String offerId = "OFF" + (offerRepo.count() + 1);
            Offer offer = new Offer(offerId, interview.getStudentId(), interview.getCompanyId(),
                                   id, 0.0, 0.0, 0.0, "", "", "Pending", "", "");
            offerRepo.save(offer);
        }
        return saved;
    }

    public Interview addInterviewFeedback(String id, String feedback, int rating) {
        Interview interview = getInterviewById(id);
        interview.setFeedback(feedback);
        interview.addRating(rating);
        return interviewRepo.save(interview);
    }

    // ==================== OFFER OPERATIONS ====================

    public Offer createOffer(Offer offer) {
        if (offer.getOfferId() == null || offer.getOfferId().isEmpty()) {
            offer.setOfferId("OFF" + (offerRepo.count() + 1));
        }
        offer.setOfferStatus("Pending");
        return offerRepo.save(offer);
    }

    public List<Offer> getAllOffers() { return offerRepo.findAll(); }

    public Offer getOfferById(String id) {
        return offerRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Offer", id));
    }

    public Offer updateOfferStatus(String id, String status) {
        Offer offer = getOfferById(id);
        offer.setOfferStatus(status);
        return offerRepo.save(offer);
    }

    public Map<String, Object> acceptRejectOffer(String id, boolean accept) {
        Offer offer = getOfferById(id);
        Map<String, Object> result = new HashMap<>();
        if (accept) {
            offer.setOfferStatus("Accepted");
            offer.setOfferAcceptanceDate(LocalDateTime.now().toString());
            offerRepo.save(offer);
            String placementId = "PLC" + (placementRepo.count() + 1);
            Placement placement = new Placement(placementId, offer.getStudentId(), offer.getCompanyId(),
                                               "", offer.getCtc(), offer.getJoiningDate(), "",
                                               LocalDateTime.now().toString(), "Confirmed", "", 0, "Campus");
            placementRepo.save(placement);
            studentRepo.findById(offer.getStudentId()).ifPresent(student -> {
                student.setPlacementStatus("Placed");
                studentRepo.save(student);
            });
            result.put("message", "Offer accepted! Placement registered.");
            result.put("placementId", placementId);
        } else {
            offer.setOfferStatus("Rejected");
            offerRepo.save(offer);
            result.put("message", "Offer rejected.");
        }
        result.put("offer", offer);
        return result;
    }

    // ==================== TRAINING OPERATIONS ====================

    public Training addTraining(Training training) {
        if (training.getTrainingId() == null || training.getTrainingId().isEmpty()) {
            training.setTrainingId("TRN" + (trainingRepo.count() + 1));
        }
        return trainingRepo.save(training);
    }

    public List<Training> getAllTrainings() { return trainingRepo.findAll(); }

    public Training getTrainingById(String id) {
        return trainingRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Training", id));
    }

    public Training enrollStudentInTraining(String trainingId, String studentId) {
        Training training = getTrainingById(trainingId);
        if (!studentRepo.existsById(studentId)) throw new ResourceNotFoundException("Student", studentId);
        if (!training.isAvailable()) throw new PlacementException("Training is full! Cannot enroll.", "TRAINING_FULL");
        training.enrollStudent(studentId);
        return trainingRepo.save(training);
    }

    // ==================== OFFICER OPERATIONS ====================

    public PlacementOfficer addOfficer(PlacementOfficer officer) {
        if (officer.getPersonId() == null || officer.getPersonId().isEmpty()) {
            officer.setPersonId("OFC" + (officerRepo.count() + 1));
        }
        return officerRepo.save(officer);
    }

    public List<PlacementOfficer> getAllOfficers() { return officerRepo.findAll(); }

    public PlacementOfficer getOfficerById(String id) {
        return officerRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("PlacementOfficer", id));
    }

    public PlacementOfficer updateOfficer(String id, PlacementOfficer updated) {
        PlacementOfficer officer = getOfficerById(id);
        if (updated.getDesignation() != null && !updated.getDesignation().isEmpty())
            officer.setDesignation(updated.getDesignation());
        if (updated.getSalary() > 0) officer.setSalary(updated.getSalary());
        return officerRepo.save(officer);
    }

    // ==================== DEPARTMENT OPERATIONS ====================

    public Department addDepartment(Department department) {
        if (department.getDepartmentId() == null || department.getDepartmentId().isEmpty()) {
            department.setDepartmentId("DEPT" + (departmentRepo.count() + 1));
        }
        return departmentRepo.save(department);
    }

    public List<Department> getAllDepartments() { return departmentRepo.findAll(); }

    public Department getDepartmentById(String id) {
        return departmentRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Department", id));
    }

    public Department updateDepartment(String id, Department updated) {
        Department dept = getDepartmentById(id);
        if (updated.getHodName() != null && !updated.getHodName().isEmpty()) dept.setHodName(updated.getHodName());
        if (updated.getAveragePlacementPercentage() > 0) dept.setAveragePlacementPercentage(updated.getAveragePlacementPercentage());
        return departmentRepo.save(dept);
    }

    // ==================== REPORTS ====================

    public Map<String, Object> generateCompanyWiseReport() {
        Map<String, Object> report = new LinkedHashMap<>();
        List<Company> companies = companyRepo.findAll();
        List<Map<String, Object>> companyReports = new ArrayList<>();
        for (Company company : companies) {
            List<Placement> companyPlacements = placementRepo.findByCompanyId(company.getCompanyId());
            if (!companyPlacements.isEmpty()) {
                Map<String, Object> cr = new LinkedHashMap<>();
                cr.put("companyName", company.getCompanyName());
                cr.put("industry", company.getIndustry());
                cr.put("totalPlacements", companyPlacements.size());
                double avg = companyPlacements.stream().mapToDouble(Placement::getPackageAmount).average().orElse(0);
                cr.put("averagePackage", String.format("%.2f", avg));
                List<Map<String, Object>> placedStudents = new ArrayList<>();
                for (Placement p : companyPlacements) {
                    studentRepo.findById(p.getStudentId()).ifPresent(s -> {
                        Map<String, Object> ps = new LinkedHashMap<>();
                        ps.put("name", s.getFullName());
                        ps.put("branch", s.getBranch());
                        ps.put("package", p.getPackageAmount());
                        placedStudents.add(ps);
                    });
                }
                cr.put("placedStudents", placedStudents);
                companyReports.add(cr);
            }
        }
        report.put("companyWiseReport", companyReports);
        return report;
    }

    public Map<String, Object> generateStudentPerformanceReport() {
        List<Student> students = studentRepo.findAll();
        Map<String, Object> report = new LinkedHashMap<>();
        List<Map<String, Object>> allStudents = students.stream().map(s -> {
            Map<String, Object> sm = new LinkedHashMap<>();
            sm.put("name", s.getFullName()); sm.put("branch", s.getBranch());
            sm.put("cgpa", s.getCgpa()); sm.put("status", s.getPlacementStatus());
            return sm;
        }).collect(Collectors.toList());
        report.put("allStudents", allStudents);
        report.put("topPerformers", students.stream().filter(s -> s.getCgpa() >= 8.5)
            .map(s -> Map.of("name", s.getFullName(), "cgpa", s.getCgpa(), "branch", s.getBranch()))
            .collect(Collectors.toList()));
        report.put("needsImprovement", students.stream()
            .filter(s -> s.getCgpa() < 6.5 && !"Placed".equals(s.getPlacementStatus()))
            .map(s -> Map.of("name", s.getFullName(), "cgpa", s.getCgpa()))
            .collect(Collectors.toList()));
        return report;
    }
}
