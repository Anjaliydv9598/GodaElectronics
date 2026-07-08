package com.jsp.crudPractice.repository;


import com.jsp.crudPractice.entity.GodaElectronics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GodaRepository extends JpaRepository<GodaElectronics, Integer> {

}


















//{
//    //custom query
//    //to override methods from jparepository
//    //why we make it interface? -> methods ko implementatn na deni pde
//}
