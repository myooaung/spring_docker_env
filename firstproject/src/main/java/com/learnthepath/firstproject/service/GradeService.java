package com.learnthepath.firstproject.service;

import java.util.List;
import java.util.Optional;
import com.learnthepath.firstproject.pojo.Grade;
import com.learnthepath.firstproject.repository.GradeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GradeService {

    @Autowired
    GradeRepository gradeRepository;

    // Get a grade by its database ID (Long)
    public Grade getGrade(Long id) {
        Optional<Grade> grade = gradeRepository.findById(id);
        return grade.orElse(new Grade());
    }

    // Add or update a grade
    public void addGrade(Grade grade) {
        gradeRepository.save(grade);
    }

    // Update a grade by its database ID
    public void updateGrade(Grade grade, Long id) {
        if (gradeRepository.existsById(id)) {
            grade.setId(id); // <-- FIX: setId expects a Long, not a String
            gradeRepository.save(grade);
        }
    }

    // Get all grades
    public List<Grade> getGrades() {
        return gradeRepository.findAll();
    }

    // Find grade index by string ID (assuming ID is stored as String in Grade)
    public Long getGradeId(String id) {
        List<Grade> grades = getGrades();
        for (Grade grade : grades) {
            if (grade.getId().toString().equals(id)) {
                try {
                    return Long.parseLong(grade.getId().toString());
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        }
        return null;
    }

    // Get grade by string ID
    public Grade getGradeById(String id) {
        Long gradeId = getGradeId(id);
        return (gradeId == null) ? new Grade() : getGrade(gradeId);
    }

    // Submit grade: add if not exists, update if exists
    public void submitGrade(Grade grade) {
        if (grade.getId() == null) {
            addGrade(grade); // New grade
        } else {
            updateGrade(grade, grade.getId()); // Existing grade
        }
    }
}
