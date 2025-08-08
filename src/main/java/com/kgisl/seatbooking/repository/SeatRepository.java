package com.kgisl.seatbooking.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.kgisl.seatbooking.model.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat, String>{

    //to list the seats of a department
        List<Seat> findByDeptId(int deptId);

}
