package com.example.session15_bai4;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public String applyDiscount(String categoryName, double discountPercentage) {

        // BẪY 1: discount invalid
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new InvalidDiscountException(
                    "Phần trăm giảm giá phải nằm trong khoảng từ 0 đến 100"
            );
        }

        // BẪY 2: category không có sản phẩm
        long count = productRepository
                .countByCategoryNameAndStatus(categoryName, "ACTIVE");

        if (count == 0) {
            throw new ProductNotFoundException(
                    "Không tìm thấy sản phẩm nào để cập nhật"
            );
        }

        // UPDATE
        int updatedRows = productRepository
                .updatePriceByCategory(categoryName, discountPercentage);

        return "Đã cập nhật giá cho " + updatedRows + " sản phẩm";
    }
}
