package com.project.Student_Management.service;

import com.project.Student_Management.dto.StaffDto;
import com.project.Student_Management.dto.StudentDto;
import com.project.Student_Management.dto.StudentUpdateDto;
import com.project.Student_Management.entity.Credential;
import com.project.Student_Management.entity.Semester;
import com.project.Student_Management.entity.Staff;
import com.project.Student_Management.entity.Student;
import com.project.Student_Management.enum_pack.CollegeRole;

import com.project.Student_Management.repository.Credential_repo;
import com.project.Student_Management.repository.Staff_repo;
import com.project.Student_Management.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceImp implements Serviceint {

    private final StudentRepo repo;
    private final Credential_repo credentialRepo;
    private final Staff_repo staffRepo;
    public ServiceImp(Credential_repo credentialRepo, StudentRepo repo,Staff_repo staffRepo) {
        this.credentialRepo = credentialRepo;
        this.repo = repo;
        this.staffRepo=staffRepo;
    }

                                                  //  STUDENT

    @Override
    public StudentDto addStudent(StudentDto studentDto) {      //ADD Students
        Student byMail=repo.findByMail(studentDto.getMail());
        Student reg=repo.findByRegno(studentDto.getRegno());
        if(byMail==null && reg==null)
        {
            Student student=new Student(studentDto.getDept(), new ArrayList<>(), studentDto.getRegno(), studentDto.getMail(), studentDto.getLastname(),
                    studentDto.getGender(), studentDto.getFirstname(), studentDto.getDob());
            Student saved=repo.save(student);
            Credential credential=new Credential(LocalDate.now(),true,student.getRegno(), CollegeRole.STUDENT, student.getMail());
            credentialRepo.save(credential);
            return new StudentDto(saved.getId(), saved.getDept(), saved.getDob(), saved.getFirstname(), saved.getGender(),
                    saved.getLastname(), saved.getMail(), saved.getRegno());

        }
        else {
            throw new RuntimeException("USER ALREADY EXIST");
        }

    }
    private BigDecimal calculateCgpa(Student student) {

        List<Semester> semesters = student.getSemesterList();

        if (semesters == null || semesters.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;

        for (Semester sem : semesters) {
            total = total.add(sem.getGpa());
        }

        return total.divide(
                BigDecimal.valueOf(semesters.size()),
                2,
                RoundingMode.HALF_UP
        );
    }


    @Override
    public List<StudentDto> getAllStudents() {    //View All Student
       List<Student> students=repo.findAll();
       List<StudentDto> studentDtos=new ArrayList<>();
        for(Student s:students)
        {
            // System.out.println(s.getFirstname());
            BigDecimal cgpa= calculateCgpa(s);

            StudentDto studentDto= new StudentDto(cgpa,s.getDept(),s.getDob(), s.getFirstname(), s.getGender(),
                    s.getId(), s.getLastname(), s.getRegno(),s.getMail());
            studentDtos.add(studentDto);
        }
        return studentDtos;
    }

    @Override
    public StudentDto getStudent(String regno) {  // view One Student
        Student student=repo.findByRegno(regno);
        if(student==null)
            throw new RuntimeException("REGISTER NOT FOUND");
        else {
         BigDecimal cgpa= calculateCgpa(student);

            return new StudentDto(cgpa,student.getDept(),student.getDob(), student.getFirstname(), student.getGender(),
                    student.getId(), student.getLastname(), student.getRegno(),student.getMail());
        }

    }

    @Override
    public List<StudentDto> getAllStudents(String dept) {   //View All Student by Department
        List<Student> students=repo.findAllByDept(dept);
        List<StudentDto> studentDtos=new ArrayList<>();
        for(Student s:students)
        {
            // System.out.println(s.getFirstname());
            BigDecimal cgpa= calculateCgpa(s);

            StudentDto studentDto= new StudentDto(cgpa,s.getDept(),s.getDob(), s.getFirstname(), s.getGender(),
                    s.getId(), s.getLastname(), s.getRegno(),s.getMail());
            studentDtos.add(studentDto);
        }
        return studentDtos;
    }

    @Override
    public StudentDto updateDetail(StudentUpdateDto studentDto) {                          //UPDATE STUDENT
        Student student=repo.findByRegno(studentDto.getRegno());

        if(student ==null)
        {
            throw new RuntimeException("USER NOT FOUND");
        }


                student.setDept(studentDto.getDept());
                student.setDob(studentDto.getDob());
                student.setFirstname(studentDto.getFirstname());
                student.setLastname(studentDto.getLastname());
                Student student2=repo.findByMail(studentDto.getMail());
                if(student2!=null)
                    throw new RuntimeException("Email already exist");
                student.setMail(studentDto.getMail());

        Student student1=repo.save(student);
        return new StudentDto(student1.getId(), student1.getDept(), student1.getDob(),student1.getFirstname(),student1.getGender(),
                student1.getLastname(),student1.getMail(),student1.getRegno());
    }

    @Override
    public Boolean deleteStudent(String regno) {             // Delete or disable Student
        Student student=repo.findByRegno(regno);
        if(student==null)
            throw new RuntimeException("USER NOT FOUND");
        Credential credential=credentialRepo.findByStudent(student);
        credential.setEnable(false);
        credentialRepo.save(credential);
        return true;
    }
//                                                 STAFF

    @Override
    public StaffDto addStaff(StaffDto staffDto) {              // Adding Staff
        Staff ex=staffRepo.findByMail(staffDto.getMail());
        //Staff pr=staffRepo.findByRole("PRINCIPLE");
        if(ex==null)
        {
            Staff staff=new Staff(staffDto.getRole(),staffDto.getName(),staffDto.getDept(), staffDto.getMail());
            Staff saved=staffRepo.save(staff);
            Credential credential=new Credential(LocalDate.now(),true, saved.getName(), saved.getRole(), saved.getMail());
            credentialRepo.save(credential);
            return new StaffDto(saved.getDept(), saved.getName(), saved.getRole(), saved.getId(), saved.getMail());

        }
      else {
          throw new RuntimeException("USER EMAIL ALREADY EXIST");
        }

    }

    @Override
    public StaffDto update(StaffDto staffDto) {
       Staff staff=staffRepo.findByMail(staffDto.getMail());
       if(staff==null)
            throw new RuntimeException("USER NOT FOUND");
       staff.setDept(staff.getDept());
       staff.setName(staffDto.getName());
       staff.setRole(staffDto.getRole());
       Staff saved=staffRepo.save(staff);

       return new StaffDto(saved.getDept(), saved.getName(), saved.getRole(), saved.getId(), saved.getMail());
    }

    @Override
    public List<StaffDto> getAllstaff() {
        List<Staff> staffList=staffRepo.findAll();
        List<StaffDto> staffDtos=new ArrayList<>();
        for(Staff i:staffList)
        {
            StaffDto staffDto=new StaffDto(i.getDept(),i.getName(),i.getRole(),i.getId(),i.getMail());
            staffDtos.add(staffDto);
        }
        return staffDtos;
    }

    @Override
    public List<StaffDto> getStaffBydept(String dept) {
        List<Staff> staffList=staffRepo.findByDept(dept);
        List<StaffDto> staffDtos=new ArrayList<>();
        for(Staff i:staffList)
        {
            StaffDto staffDto=new StaffDto(i.getDept(),i.getName(),i.getRole(),i.getId(),i.getMail());
            staffDtos.add(staffDto);
        }
        return staffDtos;
    }

    @Override
    public StaffDto getStaff(String mail) {
        Staff staff=staffRepo.findByMail(mail);
        if(staff==null)
            throw new RuntimeException("USER NOT FOUND");
        return new StaffDto(staff.getDept(),staff.getName(),staff.getRole(), staff.getId(), staff.getMail());
    }

}
