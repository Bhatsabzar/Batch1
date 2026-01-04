package com.batch1.Repository;

import com.batch1.Entity.Usage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Batch1Repository extends JpaRepository<Usage,Long> {
}
