package com.mes.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 공정 엔티티
 * 제조 공정 정보 관리
 */
@Entity  // JPA 엔티티임을 선언
@Table(name = "process")  // 테이블 이름 지정 (생략 시 클래스명 소문자)
@Getter  // Lombok: 모든 필드의 getter 메서드 자동 생성
@Setter  // Lombok: 모든 필드의 setter 메서드 자동 생성
@NoArgsConstructor  // Lombok: 파라미터 없는 기본 생성자 생성 (JPA 필수)
@AllArgsConstructor  // Lombok: 모든 필드를 파라미터로 받는 생성자 생성
@Builder  // Lombok: 빌더 패턴 사용 가능
public class Process {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "sequence", nullable = false)
    private Integer sequence;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    /**
     * 이 공정에 속한 스테이션 목록
     * mappedBy: Station 엔티티의 'process' 필드가 연관관계의 주인
     */
    @OneToMany(mappedBy = "process", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Station> stations = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
