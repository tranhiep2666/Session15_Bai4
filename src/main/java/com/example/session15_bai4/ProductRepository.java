package com.example.session15_bai4;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    long countByCategoryNameAndStatus(String categoryName, String status);

    @Modifying
    @Query("""
        UPDATE Product p 
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category.name = :categoryName 
        AND p.status = 'ACTIVE'
    """)
    int updatePriceByCategory(
            @Param("categoryName") String categoryName,
            @Param("discount") double discount
    );
}
