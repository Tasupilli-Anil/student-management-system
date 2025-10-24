package com.anil.studentmanagementsystem.Repository;

import com.anil.studentmanagementsystem.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Long> {
}
