package com.exemplo.forumhub.controller;

import com.exemplo.forumhub.dto.TopicDTO;
import com.exemplo.forumhub.model.Topic;
import com.exemplo.forumhub.model.User;
import com.exemplo.forumhub.repository.TopicRepository;
import com.exemplo.forumhub.service.TopicService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicController {
    private final TopicService topicService;
    private final TopicRepository topicRepository;

    public TopicController(TopicService topicService, TopicRepository topicRepository){
        this.topicService = topicService;
        this.topicRepository = topicRepository;
    }

    @GetMapping
    public List<Topic> listAll(){ return topicService.listAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id){
        return topicService.find(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TopicDTO dto, @AuthenticationPrincipal User user){
        if(user==null) return ResponseEntity.status(403).build();
        Topic t = Topic.builder()
                .title(dto.getTitle())
                .message(dto.getMessage())
                .author(user)
                .build();
        Topic saved = topicService.create(t, dto.getCourseName());
        return ResponseEntity.created(URI.create("/topicos/"+saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TopicDTO dto, @AuthenticationPrincipal User user){
        var opt = topicService.find(id);
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Topic topic = opt.get();
        if(!topic.getAuthor().getId().equals(user.getId())) return ResponseEntity.status(403).build();
        topic.setTitle(dto.getTitle());
        topic.setMessage(dto.getMessage());
        topicService.update(topic);
        return ResponseEntity.ok(topic);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, @AuthenticationPrincipal User user){
        var opt = topicService.find(id);
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Topic topic = opt.get();
        if(!topic.getAuthor().getId().equals(user.getId())) return ResponseEntity.status(403).build();
        topicService.delete(topic);
        return ResponseEntity.ok().build();
    }
}
