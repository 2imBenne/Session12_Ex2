package com.session12_bai2.service;

import com.session12_bai2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);
    private final List<Course> courses = new ArrayList<>();

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        Optional<Course> course = courses.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (course.isPresent()) {
            return course.get();
        } else {
            logger.warn("Không tìm thấy Course theo ID: {}", id);
            return null;
        }
    }

    public Course createCourse(Course course) {
        courses.add(course);
        logger.info("Tạo mới khóa học thành công: {}", course.getCourseName());
        return course;
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existingCourse = getCourseById(id);
        if (existingCourse != null) {
            existingCourse.setCourseName(updatedCourse.getCourseName());
            existingCourse.setInstructor(updatedCourse.getInstructor());
            existingCourse.setDurationHours(updatedCourse.getDurationHours());
            existingCourse.setFee(updatedCourse.getFee());
            logger.info("Cập nhật khóa học thành công: {}", existingCourse.getCourseName());
            return existingCourse;
        }
        return null;
    }

    public boolean deleteCourse(Long id) {
        Course existingCourse = getCourseById(id);
        if (existingCourse != null) {
            courses.remove(existingCourse);
            return true;
        }
        return false;
    }
}
