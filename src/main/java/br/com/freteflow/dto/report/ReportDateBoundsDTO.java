package br.com.freteflow.dto.report;

import java.time.LocalDate;

public record ReportDateBoundsDTO(LocalDate earliestDate, LocalDate latestDate) {}
