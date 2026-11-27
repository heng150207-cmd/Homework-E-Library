package kh.edu.istad.homeworkelearning.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;
    private Integer count_rating;
    private Timestamp created_at;
    @Column(length = 255)
    private String description;
    private Float discount_percent;
    private Boolean is_deleted;
    private Boolean is_published;
    @Column(length = 255)
    private String keyword;
    @Column(length = 255)
    private String level;
    @Column(precision = 38, scale = 2)
    private BigDecimal price;
    @Column(length = 255)
    private String slug;
    private Float star_rating;
    @Column(length = 255)
    private String thumbnail;
    @Column(length = 255)
    private String title;
    private Float total_hours;
    private Timestamp updated_at;

    @ManyToOne()
    private Category category;

    @ManyToOne()
    private InstructorProfile instructor;

    @OneToMany(mappedBy = "course")
    private List<Video> videos;

    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;

}