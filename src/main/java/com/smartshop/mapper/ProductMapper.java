package com.smartshop.mapper;

import com.smartshop.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 商品 Mapper — product 表
 */
public interface ProductMapper {

    /**
     * 多表联查：获取商品及其对应分类名称
     */
    @Select("SELECT p.*, c.name AS cat_name FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id " +
            "ORDER BY p.id DESC")
    List<Product> findAllWithCategory();

    /**
     * 根据ID查商品（含分类名）
     */
    @Select("SELECT p.*, c.name AS cat_name FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id " +
            "WHERE p.id = #{id}")
    Product findByIdWithCategory(@Param("id") Integer id);

    /**
     * 根据ID查商品
     */
    @Select("SELECT * FROM product WHERE id = #{id}")
    Product findById(@Param("id") Integer id);

    /**
     * 阶段三：动态条件组合查询（支持分类、名称模糊搜索、价格区间）
     * PageHelper 会自动追加 LIMIT 子句
     */
    @Select("<script>" +
            "SELECT p.*, c.name AS cat_name FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id " +
            "<where>" +
            "  <if test='catId != null'>AND p.cat_id = #{catId}</if>" +
            "  <if test='keyword != null and keyword != \"\"'>AND p.name LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "  <if test='minPrice != null'>AND p.price &gt;= #{minPrice}</if>" +
            "  <if test='maxPrice != null'>AND p.price &lt;= #{maxPrice}</if>" +
            "</where>" +
            "ORDER BY p.id DESC" +
            "</script>")
    List<Product> searchProducts(@Param("catId") Integer catId,
                                 @Param("keyword") String keyword,
                                 @Param("minPrice") Double minPrice,
                                 @Param("maxPrice") Double maxPrice);

    /**
     * 插入商品
     */
    @Insert("INSERT INTO product (name, photo_url, price, descp, release_date, cat_id) " +
            "VALUES (#{name}, #{photoUrl}, #{price}, #{descp}, #{releaseDate}, #{catId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    /**
     * 更新商品
     */
    @Update("UPDATE product SET name = #{name}, photo_url = #{photoUrl}, price = #{price}, " +
            "descp = #{descp}, release_date = #{releaseDate}, cat_id = #{catId} WHERE id = #{id}")
    int update(Product product);

    /**
     * 删除商品
     */
    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(@Param("id") Integer id);
}
