package dev.nickinicoll.ecuadorcomparteproyecto.model.repository;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.NewsState;
import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.News;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NewsRepository extends JpaRepository<News, Long> {

    List<News> findByState(NewsState state);
}
