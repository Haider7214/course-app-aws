package com.telusko.courseapp.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.telusko.courseapp.entity.Course;


@Repository
public interface ICourseRepo extends CrudRepository<Course, Integer>
{

}
