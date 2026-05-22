//package com.example.All_NN_Backend_Mobile.repository;
//
//
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.data.repository.query.Param;
//
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//
//public class ALL_NN_KanpurRoadRepository extends JpaRepository<Road, Long>{
//	
//	
//
//	
//
//		Optional<Road> findByRoadId(String roadId);
//
//
//
//		@Query(value = "SELECT id, gid, road_id, gis_id, zone_no, zone_name, ward_no, ward_name, ownership, "
//				+ "road_name, row_meter, material, length_km, type, category, condition, yoc, cus "
//				+ "FROM kanpur_nn.kanpur_road_net " + "WHERE id = :id", nativeQuery = true)
//		Optional<Map<String, Object>> findRoadAttributesById(@Param("id") Long id);
//		
//
//
//
//		@Query(value = "SELECT gid, ST_AsGeoJSON(geom) AS geojson " + "FROM kanpur_ward_boundary", nativeQuery = true)
//		List<Map<String, Object>> getZoneWardBoundaries();
//
//	}
//
//
