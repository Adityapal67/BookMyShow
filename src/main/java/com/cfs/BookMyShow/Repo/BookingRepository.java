package com.cfs.BookMyShow.Repo;

import com.cfs.BookMyShow.model.Booking;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface BookingRepository extends Repository<Booking, Long> {

}