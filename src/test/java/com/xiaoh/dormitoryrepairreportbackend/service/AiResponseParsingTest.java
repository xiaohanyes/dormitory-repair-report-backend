package com.xiaoh.dormitoryrepairreportbackend.service;

import cn.hutool.core.util.StrUtil;
import org.junit.jupiter.api.Test;

/**
 * AI响应解析测试
 * 测试GLM-Z1格式的响应解析
 */
public class AiResponseParsingTest {

    @Test
    public void testGlmZ1ResponseParsing() {
        // 模拟GLM-Z1的响应格式
        String glmResponse = "<think>\n" +
                "用户询问关于工单分配的问题。我需要分析工单信息，包括标题、描述、地址和维修类别，然后根据可用维修工的技能匹配度来推荐最合适的维修工。\n" +
                "\n" +
                "工单信息：\n" +
                "- 标题：宿舍水龙头漏水\n" +
                "- 描述：宿舍洗手间水龙头一直在滴水\n" +
                "- 地址：A栋201室\n" +
                "- 维修类别：水电维修\n" +
                "\n" +
                "可用维修工信息显示有几个具备水电维修技能的维修工。我需要选择最合适的一个。\n" +
                "</think>\n" +
                "\n" +
                "{\n" +
                "    \"recommendedMaintenanceId\": 123,\n" +
                "    \"reason\": \"该维修工具有丰富的水电维修经验，擅长处理水龙头等水电设备故障\",\n" +
                "    \"confidence\": 0.85\n" +
                "}";

        String extractedJson = extractJson(glmResponse);
        System.out.println("提取的JSON: " + extractedJson);
        
        // 验证提取的JSON是否正确
        assert extractedJson.contains("recommendedMaintenanceId");
        assert extractedJson.contains("123");
        assert extractedJson.contains("reason");
        assert extractedJson.contains("confidence");
    }

    @Test
    public void testNormalResponseParsing() {
        // 测试普通JSON响应（没有think标签）
        String normalResponse = "{\n" +
                "    \"recommendedMaintenanceId\": 456,\n" +
                "    \"reason\": \"技能匹配度高\",\n" +
                "    \"confidence\": 0.9\n" +
                "}";

        String extractedJson = extractJson(normalResponse);
        System.out.println("提取的JSON: " + extractedJson);
        
        // 验证提取的JSON是否正确
        assert extractedJson.contains("recommendedMaintenanceId");
        assert extractedJson.contains("456");
    }

    @Test
    public void testNestedJsonParsing() {
        // 测试嵌套JSON
        String nestedResponse = "<think>分析中...</think>\n" +
                "{\n" +
                "    \"recommendations\": [\n" +
                "        {\n" +
                "            \"maintenanceId\": 123,\n" +
                "            \"reason\": \"经验丰富\",\n" +
                "            \"priority\": 1\n" +
                "        },\n" +
                "        {\n" +
                "            \"maintenanceId\": 456,\n" +
                "            \"reason\": \"技能匹配\",\n" +
                "            \"priority\": 2\n" +
                "        }\n" +
                "    ]\n" +
                "}";

        String extractedJson = extractJson(nestedResponse);
        System.out.println("提取的嵌套JSON: " + extractedJson);
        
        // 验证提取的JSON是否正确
        assert extractedJson.contains("recommendations");
        assert extractedJson.contains("maintenanceId");
    }

    /**
     * 从文本中提取JSON（复制自AiWorkOrderAssignmentServiceImpl）
     */
    private String extractJson(String text) {
        if (StrUtil.isBlank(text)) {
            return "";
        }

        System.out.println("原始AI响应: " + text);

        // 处理GLM-Z1格式：移除<think></think>标签及其内容
        String cleanedText = text;
        if (text.contains("<think>") && text.contains("</think>")) {
            // 找到</think>标签的位置，提取之后的内容
            int endThinkIndex = text.indexOf("</think>");
            if (endThinkIndex != -1) {
                cleanedText = text.substring(endThinkIndex + "</think>".length()).trim();
                System.out.println("移除<think>标签后的内容: " + cleanedText);
            }
        }

        // 尝试提取JSON对象（支持嵌套）
        String jsonStr = extractJsonObject(cleanedText);
        if (StrUtil.isNotBlank(jsonStr)) {
            System.out.println("提取到的JSON: " + jsonStr);
            return jsonStr;
        }

        System.out.println("未能从AI响应中提取到有效JSON，返回清理后的文本: " + cleanedText);
        // 如果没有找到JSON，返回清理后的文本
        return cleanedText.trim();
    }

    /**
     * 从文本中提取JSON对象（支持嵌套）
     */
    private String extractJsonObject(String text) {
        if (StrUtil.isBlank(text)) {
            return "";
        }

        int firstBrace = text.indexOf('{');
        if (firstBrace == -1) {
            return "";
        }

        int braceCount = 0;
        int start = firstBrace;

        for (int i = firstBrace; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '{') {
                braceCount++;
            } else if (c == '}') {
                braceCount--;
                if (braceCount == 0) {
                    // 找到完整的JSON对象
                    return text.substring(start, i + 1);
                }
            }
        }

        return "";
    }
}
