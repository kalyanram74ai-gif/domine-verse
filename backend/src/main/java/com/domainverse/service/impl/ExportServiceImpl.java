package com.domainverse.service.impl;

import com.domainverse.service.ExportService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExportServiceImpl implements ExportService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public byte[] toCsv(List<Map<String, Object>> rows, List<String> headers) {
        return toCsvString(rows, headers).getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public byte[] toJson(List<Map<String, Object>> rows) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(rows);
        } catch (Exception e) {
            return "[]".getBytes(StandardCharsets.UTF_8);
        }
    }

    @Override
    public String toCsvString(List<Map<String, Object>> rows, List<String> headers) {
        StringBuilder sb = new StringBuilder();
        if (headers != null && !headers.isEmpty()) {
            sb.append(String.join(",", headers)).append("\n");
            for (Map<String, Object> row : rows) {
                sb.append(headers.stream()
                        .map(h -> escape(row.get(h)))
                        .collect(Collectors.joining(",")))
                  .append("\n");
            }
        } else if (rows != null && !rows.isEmpty()) {
            List<String> keys = rows.get(0).keySet().stream().sorted().collect(Collectors.toList());
            sb.append(String.join(",", keys)).append("\n");
            for (Map<String, Object> row : rows) {
                sb.append(keys.stream().map(k -> escape(row.get(k))).collect(Collectors.joining(",")))
                  .append("\n");
            }
        }
        return sb.toString();
    }

    private String escape(Object value) {
        if (value == null) return "";
        String s = String.valueOf(value);
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }
}
