package com.crisan.pizzeria.service;

import com.crisan.pizzeria.persistence.entity.PizzaEntity;
import com.crisan.pizzeria.persistence.repository.PizzaPagSortRepository;
import com.crisan.pizzeria.persistence.repository.PizzaRepository;
import com.crisan.pizzeria.service.dto.UpdatePizzaPriceDto;
import com.crisan.pizzeria.service.exception.EmailApiException;
import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
public class PizzaService {
    private final PizzaRepository pizzaRepository;
    private final PizzaPagSortRepository pizzaPagSortRepository;

    @Autowired
    public PizzaService(PizzaRepository pizzaRepository, PizzaPagSortRepository pizzaPagSortRepository) {
        this.pizzaRepository = pizzaRepository;
        this.pizzaPagSortRepository = pizzaPagSortRepository;
    }

   public Page<PizzaEntity> getAll(int page, int elements){
       Pageable pageRequest = PageRequest.of(page, elements);
       return this.pizzaPagSortRepository.findAll(pageRequest);
   }

   public Page<PizzaEntity> getAvailable(int page, int elements, String sortBy, String sortDirection) {

       Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageRequest = PageRequest.of(page, elements, sort);

        return this.pizzaPagSortRepository.findByAvailableTrue(pageRequest);
   }
   public PizzaEntity get(int idPizza){
        return this.pizzaRepository.findById(idPizza).orElse(null);
   }

   public PizzaEntity getName(String name){
        return this.pizzaRepository.findFirstByAvailableTrueAndNameIgnoreCase(name).orElseThrow(() -> new RuntimeException("LA pizza no existe"));
   }

   public List<PizzaEntity> getWith(String ingredent){
        return this.pizzaRepository.findAllByAvailableTrueAndDescriptionContainingIgnoreCase(ingredent);
   }

    public List<PizzaEntity> getWithNot(String ingredent){
        return this.pizzaRepository.findAllByAvailableTrueAndDescriptionNotContainingIgnoreCase(ingredent);
    }

    public List<PizzaEntity> getCheapest(double price){
        return this.pizzaRepository.findTop3ByAvailableTrueAndPriceLessThanEqualOrderByPriceAsc(price);
    }

   public PizzaEntity save(PizzaEntity pizzaEntity){
        return this.pizzaRepository.save(pizzaEntity);
   }

   public void delete(int idPizza){
       this.pizzaRepository.deleteById(idPizza);
   }

   @Transactional(noRollbackFor = EmailApiException.class,
   propagation = Propagation.REQUIRED)
   public void updatePrice(UpdatePizzaPriceDto dto){
       this.pizzaRepository.updatePrice(dto);
       this.sendEmail();

   }

   private void sendEmail() {
        throw new EmailApiException();

   }

   public boolean exists(int idPizza){
        return this.pizzaRepository.existsById(idPizza);
   }
}
