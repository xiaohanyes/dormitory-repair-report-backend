package com.xiaoh.dormitoryrepairreportbackend.utils;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

/**
 * 查询工具类
 */
public class QueryUtils {

    /**
     * 默认页面大小
     */
    public static final int DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大页面大小
     */
    public static final int MAX_PAGE_SIZE = 100;

    /**
     * 添加游标分页条件
     */
    public static <T> void addCursorPagination(QueryWrapper<T> queryWrapper, Long lastId, Integer pageSize) {
        // 游标分页：使用 id > lastId 进行查询
        if (lastId != null && lastId > 0) {
            queryWrapper.gt("id", lastId);
        }

        // 限制页面大小
        int size = pageSize != null ? Math.min(pageSize, MAX_PAGE_SIZE) : DEFAULT_PAGE_SIZE;
        queryWrapper.orderByAsc("id");
        queryWrapper.last("LIMIT " + size);
    }

    /**
     * 添加字符串模糊查询条件
     */
    public static <T> void addLikeCondition(QueryWrapper<T> queryWrapper, String column, String value) {
        if (StrUtil.isNotBlank(value)) {
            queryWrapper.like(column, value);
        }
    }

    /**
     * 添加相等查询条件
     */
    public static <T> void addEqCondition(QueryWrapper<T> queryWrapper, String column, Object value) {
        if (value != null && !value.equals("")) {
            queryWrapper.eq(column, value);
        }
    }

    /**
     * 添加时间范围查询条件
     */
    public static <T> void addTimeRangeCondition(QueryWrapper<T> queryWrapper, String column, 
                                                Object startTime, Object endTime) {
        if (startTime != null) {
            queryWrapper.ge(column, startTime);
        }
        if (endTime != null) {
            queryWrapper.le(column, endTime);
        }
    }

    /**
     * 验证页面大小
     */
    public static int validatePageSize(Integer pageSize) {
        if (pageSize == null || pageSize <= 0) {
            return DEFAULT_PAGE_SIZE;
        }
        return Math.min(pageSize, MAX_PAGE_SIZE);
    }
}
