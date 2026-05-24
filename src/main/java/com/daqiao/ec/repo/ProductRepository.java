package com.daqiao.ec.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository {
//    extends PagingAndSortingRepository<Product, Long>
//} {
//    List<Product> findBypNameLike(String pName);
//
//    List<Product> findBypCode(String pCode);
//
//    List<Product> findByType(String type);
//
//    Page<Product> findAllByType(String type, Pageable pageable);
//
//    // 是否为特价商品
//    Page<Product> findAllByBargains(boolean bargains, Pageable pageable);
//
//    // 是否为热销商品
//    Page<Product> findAllByHotProduct(boolean hotProduct, Pageable pageable);
}
