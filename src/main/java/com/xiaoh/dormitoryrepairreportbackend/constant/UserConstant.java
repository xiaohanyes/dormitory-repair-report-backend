package com.xiaoh.dormitoryrepairreportbackend.constant;

/**
 * 用户常量
 */
public interface UserConstant {

    /**
     * 用户登录态键
     */
    String USER_LOGIN_STATE = "user_login";

    //  region 权限

    /**
     * 默认角色
     */
    String DEFAULT_ROLE = "user";

    /**
     * 管理员角色
     */
    String ADMIN_ROLE = "admin";

    // endregion

    /**
     * 用户类型
     */
    interface UserType {
        /**
         * 学生
         */
        int STUDENT = 1;

        /**
         * 维修工
         */
        int MAINTENANCE = 2;

        /**
         * 管理员
         */
        int ADMIN = 3;
    }
}
