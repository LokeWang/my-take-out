package com.sky.service;
import com.sky.dto.DishDTO;
import com.sky.vo.DishVO;

public interface DishService {
    // 新增菜品和对应口味
    public void saveWithFlavor(DishDTO dishDTO);
    // 根据id查询菜品和口味数据
    DishVO getByIdWithFlavor(Long id);
}
