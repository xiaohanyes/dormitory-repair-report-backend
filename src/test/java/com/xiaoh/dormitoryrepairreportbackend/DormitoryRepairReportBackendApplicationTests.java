package com.xiaoh.dormitoryrepairreportbackend;

import com.xiaoh.dormitoryrepairreportbackend.service.impl.AiWorkOrderAssignmentServiceImpl;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DormitoryRepairReportBackendApplicationTests {
    @Resource
    private AiWorkOrderAssignmentServiceImpl AiWorkOrderAssignmentServiceImpl;

    @Test
    void testAi() {
        String called = AiWorkOrderAssignmentServiceImpl.callAiApi("hello");
        System.out.println("called = " + called);
    }

    @Test
    void contextLoads() {
    }

}
