package com.xiaoh.dormitoryrepairreportbackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiaoh.dormitoryrepairreportbackend.model.entity.Material;

/**
 * 物料表 服务类
 */
public interface MaterialService extends IService<Material> {

    /**
     * 减少库存
     *
     * @param materialId 物料ID
     * @param quantity   数量
     * @return 是否成功
     */
    boolean reduceStock(Integer materialId, Integer quantity);

    /**
     * 增加库存
     *
     * @param materialId 物料ID
     * @param quantity   数量
     * @return 是否成功
     */
    boolean addStock(Integer materialId, Integer quantity);
}
