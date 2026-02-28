package com.avadi.police.dsr.repository;

import com.avadi.police.dsr.entity.Location;
import com.avadi.police.dsr.entity.LocationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Integer> {
    List<Location> findByType(LocationType type);

    List<Location> findByParentId(Integer parentId);
}
