package com.example.urlshortener.repository;

import com.example.urlshortener.domain.ClickEvent;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {
    long countByUrlId(Long urlId);

    @Query("select count(distinct c.ipHash) from ClickEvent c where c.urlId = :urlId and c.ipHash is not null")
    long countDistinctVisitors(@Param("urlId") Long urlId);

    @Query("select max(c.clickedAt) from ClickEvent c where c.urlId = :urlId")
    java.time.Instant findLastClickedAt(@Param("urlId") Long urlId);
}
