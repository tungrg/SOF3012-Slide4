package com.slide1.Entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.BatchSize;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "videos")
public class Video {
    @Id
    private String id;
    private String title;
    private String poster;
    private String description;
    private boolean active;
    private int views;
    //mappedBy tuong ung voi ten bien video trong class Favorite
    @OneToMany(mappedBy = "video")
    private List<Favorite> favorite;


}
