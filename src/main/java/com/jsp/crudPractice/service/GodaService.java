package com.jsp.crudPractice.service;


import com.jsp.crudPractice.entity.GodaElectronics;
import com.jsp.crudPractice.repository.GodaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GodaService{

    public final GodaRepository repository;

//    create
    public GodaElectronics saveElectronics(GodaElectronics e){
        return repository.save(e);
    }

//    Read
    public GodaElectronics findById(Integer id){
        return repository.findById(id).orElse(null);
    }

//    Read All
    public List<GodaElectronics> getAll(){
        return repository.findAll();
    }

//    Delete
    public void deleteViaId(Integer id){
        repository.deleteById(id);
    }

//    Update
    public GodaElectronics updateViaId(Integer id, GodaElectronics e) {
        GodaElectronics exist = repository.findById(id).orElse(null);
        if (exist != null) {
            exist.setName(e.getName());
            exist.setPrice(e.getPrice());
            return repository.save(exist);
        }
        return null;
    }
    }