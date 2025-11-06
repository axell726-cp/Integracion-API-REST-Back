package bck.prod.pe.bckprod.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import bck.prod.pe.bckprod.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
