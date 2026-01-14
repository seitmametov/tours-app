package com.devbaktiyarov.tours_app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devbaktiyarov.tours_app.entity.GuideDetails;

@Repository
public interface GuideDetailsRepository extends JpaRepository<GuideDetails, Long> {

    @Query("""
            SELECT g FROM GuideDetails g
            JOIN g.user u
            JOIN u.roles r
            WHERE r.name = :roleName
            """)
    Page<GuideDetails> findByUserRole(@Param("roleName") String roleName, Pageable pageable);

    @Query("""
            SELECT g FROM GuideDetails g
            JOIN g.user u
            JOIN u.roles r
            WHERE r.name = :roleName
            """)
    List<GuideDetails> findAllByUserRole(String roleName);


    Optional<GuideDetails> findByUserNickname(String nickname);
}
