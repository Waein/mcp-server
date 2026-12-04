package com.wooloong.mcp.server.tool;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OpenMeteoTool {

    private static final String SEARCH_API_URL = "https://api.open-meteo.com/v1/forecast";

    @Tool(description = "get current latitude and longitude weather")
    public String getCurrentWeather(@ToolParam(description = "current latitude") double latitude,
                                    @ToolParam(description = "current longitude") double longitude) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("latitude", latitude);
        paramMap.put("longitude", longitude);
        paramMap.put("current", "temperature_2m,relative_humidity_2m,wind_speed_10m");
        paramMap.put("timezone", "auto");

        try {
            // 使用 HttpRequest 构建请求, 手动控制 Header
            HttpResponse response = HttpRequest.get(SEARCH_API_URL)
                    .form(paramMap) // 自动拼接参数
                    .header("Accept-Encoding", "identity") // 强制不使用 gzip/deflate 压缩，避免 ZipException
                    .timeout(5000) // 设置超时时间，防止网络波动导致数据截断
                    .execute();

            // 检查状态码
            if (!response.isOk()) {
                return "Error get current weather, web code: " + response.getStatus();
            }

            String body = response.body();

            // 简单校验返回内容是否为空
            if (body == null || body.isEmpty()) {
                return "get current weather is empty";
            }

            JSONObject responseObj = JSONUtil.parseObj(body);

            // 安全取值
            JSONObject currentWeather = responseObj.getJSONObject("current");
            if (currentWeather == null) {
                return "Error get current weather: not get current detail!!!";
            }

            // 结构化拼接返回结果
            return String.format("当前天气：温度%.1f℃，相对湿度%d%%，风速%.1fkm/h",
                    currentWeather.getDouble("temperature_2m"),
                    currentWeather.getInt("relative_humidity_2m"),
                    currentWeather.getDouble("wind_speed_10m"));
        } catch (Exception e) {
            return "Error get current weather: " + e.getMessage();
        }
    }
}
