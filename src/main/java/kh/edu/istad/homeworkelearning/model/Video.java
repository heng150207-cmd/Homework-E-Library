package kh.edu.istad.homeworkelearning.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "videos")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;
    @Column(length = 255)
    private String duration;
    private Boolean is_deleted;
    private Boolean is_published;
    @Column(length = 255)
    private String slug;
    @Column(length = 255)
    private String thumbnail;
    @Column(length = 255)
    private String title;
    @Column(length = 255)
    private String youtube;

    @ManyToOne()
    private Course course;

    @OneToMany(mappedBy = "video")
    private List<Comment> comments;

}