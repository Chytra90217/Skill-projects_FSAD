package com.klu.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.klu.model.Course;

@Service
public class CourseService {

    List<Course> courseList = new ArrayList<>();


    public Course addCourse(Course course) {
        courseList.add(course);
        return course;
    }


    public List<Course> getAllCourses() {
        return courseList;
    }


    public Course updateCourse(int id, Course newCourse) {

        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                c.setTitle(newCourse.getTitle());
                c.setDuration(newCourse.getDuration());
                c.setFee(newCourse.getFee());
                return c;
            }
        }
        return null;
    }


    public boolean deleteCourse(int id) {

        Iterator<Course> iterator = courseList.iterator();

        while (iterator.hasNext()) {
            Course c = iterator.next();

            if (c.getCourseId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }


    public Course getCourseById(int id) {

        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                return c;
            }
        }
        return null;
    }


    public List<Course> searchByTitle(String title) {

        List<Course> result = new ArrayList<>();

        for (Course c : courseList) {
            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }
        }

        return result;
    }
}