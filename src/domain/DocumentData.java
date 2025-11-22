package domain;

import java.util.Map;

public record DocumentData(Map<GradKey, Integer> grades) {}