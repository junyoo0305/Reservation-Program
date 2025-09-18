package com.du.reservation0919.service;


import com.du.reservation0919.mapper.ServiceMapper;
import com.du.reservation0919.model.MyService;
import org.springframework.stereotype.Service;
//import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class MyServiceService {

    private final ServiceMapper serviceMapper;

    public MyServiceService(ServiceMapper serviceMapper) {
        this.serviceMapper = serviceMapper;
    }
//    @Autowired
//    private ServiceMapper serviceMapper;

    public List<MyService> getAllServices() {
        return serviceMapper.findAll();
    }

    public void addService(MyService service) {
        serviceMapper.insert(service);
    }

    public void deleteService(Long id) {
        serviceMapper.delete(id);
    }
}

