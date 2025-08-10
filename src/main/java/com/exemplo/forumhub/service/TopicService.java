package com.exemplo.forumhub.service;

import com.exemplo.forumhub.model.Course;
import com.exemplo.forumhub.model.Topic;
import com.exemplo.forumhub.model.User;
import com.exemplo.forumhub.repository.CourseRepository;
import com.exemplo.forumhub.repository.TopicRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TopicService {
    private final TopicRepository topicRepository;
    private final CourseRepository courseRepository;

    public TopicService(TopicRepository topicRepository, CourseRepository courseRepository){
        this.topicRepository = topicRepository;
        this.courseRepository = courseRepository;
    }

    public List<Topic> listAll(){ return topicRepository.findAll(); }

    public Optional<Topic> find(Long id){ return topicRepository.findById(id); }

    public Topic create(Topic t, String courseName){
        Course course = courseRepository.findByName(courseName)
                .orElseGet(() -> courseRepository.save(Course.builder().name(courseName).build()));
        t.setCourse(course);
        t.setCreatedAt(LocalDateTime.now());
        return topicRepository.save(t);
    }

    public void delete(Topic t){ topicRepository.delete(t); }

    public Topic update(Topic topic){
        return topicRepository.save(topic);
    }
}
