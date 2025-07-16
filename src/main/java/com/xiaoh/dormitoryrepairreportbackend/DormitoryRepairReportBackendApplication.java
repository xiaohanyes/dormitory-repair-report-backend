package com.xiaoh.dormitoryrepairreportbackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 宿舍维修报修平台后端应用启动类
 */
@SpringBootApplication
@MapperScan("com.xiaoh.dormitoryrepairreportbackend.mapper")
public class DormitoryRepairReportBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(DormitoryRepairReportBackendApplication.class, args);
    }

}
