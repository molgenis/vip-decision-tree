package org.molgenis.vcf.decisiontree.filter.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class BoolQuery {
  public enum Operator {
    EQUALS,
    NOT_EQUALS,
    LESS,
    LESS_OR_EQUAL,
    GREATER,
    GREATER_OR_EQUAL,
    IN,
    NOT_IN,
    CONTAINS,
    NOT_CONTAINS,
    CONTAINS_ALL,
    CONTAINS_ANY,
    CONTAINS_NONE,
    MAX_LESS,
    MAX_LESS_OR_EQUAL,
    MAX_GREATER,
    MAX_GREATER_OR_EQUAL,
    MIN_LESS,
    MIN_LESS_OR_EQUAL,
    MIN_GREATER,
    MIN_GREATER_OR_EQUAL,
  }

  Field field;
  Operator operator;
  Object value;
}
