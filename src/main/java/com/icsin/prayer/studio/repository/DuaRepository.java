package com.icsin.prayer.studio.repository;

import com.icsin.prayer.studio.entity.Dua;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface DuaRepository extends JpaRepository<Dua, UUID> , JpaSpecificationExecutor<Dua> {
    List<Dua> findByPosture(String posture);
    List<Dua> findByCategory(String category);
    List<Dua> findByTagsContaining(String tag);
}
