package com.telusko.courseapp.service;


import java.util.List;

import com.telusko.courseapp.entity.Course;


public interface ICourseService
{
    public List<Course> getAllCourses();
    public void registerCourse(Course course);
    public void deleteCourse(Integer id);
}
