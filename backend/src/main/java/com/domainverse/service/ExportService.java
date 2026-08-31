package com.domainverse.service;

import java.util.List;
import java.util.Map;

public interface ExportService {
    byte[] toCsv(List<Map<String, Object>> rows, List<String> headers);
    byte[] toJson(List<Map<String, Object>> rows);
    String toCsvString(List<Map<String, Object>> rows, List<String> headers);
}
