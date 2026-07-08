package com.jsp.crudPractice.controller;

import com.jsp.crudPractice.entity.GodaElectronics;
import com.jsp.crudPractice.service.GodaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/GodaElectronics")
public class GodaController {

      public final GodaService service;

//      Create
   @PostMapping
   public GodaElectronics saveElectronics(@RequestBody GodaElectronics e){
      return service.saveElectronics(e);
   }

//   fetch by id
   @GetMapping("/{id}")
   public GodaElectronics getElectronics(@PathVariable Integer id){
      return service.findById(id);
   }

//   fetch all
   @GetMapping("/{all}")
   public List<GodaElectronics > getAllElectronics(){
      return service.getAll();
   }

//   Update
   @PutMapping("/{id}")
   public GodaElectronics update(@PathVariable Integer id, @RequestBody GodaElectronics e){
      return service.updateViaId(id,e);
   }

//   Delete
   @DeleteMapping("/{id}")
   public String delete(@PathVariable Integer id) {
      service.deleteViaId(id);
      return "Deleted Successfully";
   }
   }
