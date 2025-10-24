package com.anil.studentmanagementsystem.Services;

import com.anil.studentmanagementsystem.Model.Address;
import com.anil.studentmanagementsystem.Model.Student;
import com.anil.studentmanagementsystem.Repository.AddressRepository;
import com.anil.studentmanagementsystem.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {


    private final AddressRepository addressRepository;
    private final StudentRepository studentRepository;

    public AddressService(AddressRepository addressRepository, StudentRepository studentRepository) {
        this.addressRepository = addressRepository;
        this.studentRepository = studentRepository;
    }

    public List<Address> getAllAddresses()
    {
        return addressRepository.findAll();
    }

    public Address getAddressById(Long id)
    {
        return addressRepository.findById(id).orElse(null);
    }

    public Address createAddress(Address address) {
        if (address.getStudent() != null && address.getStudent().getId() != null) {
            Student managed = studentRepository.getReferenceById(address.getStudent().getId());
            address.setStudent(managed);
        }
        return addressRepository.save(address);
    }

    public Address updateAddress(Long id, Address addressDetails) {
        Address address = getAddressById(id);
        address.setStreet(addressDetails.getStreet());
        address.setCity(addressDetails.getCity());
        address.setState(addressDetails.getState());
        address.setZipCode(addressDetails.getZipCode());

        if (addressDetails.getStudent() != null && addressDetails.getStudent().getId() != null) {
            Student managed = studentRepository.getReferenceById(addressDetails.getStudent().getId());
            address.setStudent(managed);
        }

        return addressRepository.save(address);
    }

    public void deleteAddress(Long id) {
        Address address = getAddressById(id);
        addressRepository.delete(address);
    }


}
