package org.molgenis.vcf.decisiontree.loader.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ConfigOperator {
  @JsonProperty("==")
  EQUALS,
  @JsonProperty("!=")
  NOT_EQUALS,
  @JsonProperty("<")
  LESS,
  @JsonProperty("<=")
  LESS_OR_EQUAL,
  @JsonProperty(">")
  GREATER,
  @JsonProperty(">=")
  GREATER_OR_EQUAL,
  @JsonProperty("max_<")
  MAX_LESS,
  @JsonProperty("max_<=")
  MAX_LESS_OR_EQUAL,
  @JsonProperty("max_>")
  MAX_GREATER,
  @JsonProperty("max_>=")
  MAX_GREATER_OR_EQUAL,
  @JsonProperty("min_<")
  MIN_LESS,
  @JsonProperty("min_<=")
  MIN_LESS_OR_EQUAL,
  @JsonProperty("min_>")
  MIN_GREATER,
  @JsonProperty("min_>=")
  MIN_GREATER_OR_EQUAL,
  @JsonProperty("in")
  IN,
  @JsonProperty("!in")
  NOT_IN,
  @JsonProperty("contains")
  CONTAINS,
  @JsonProperty("!contains")
  NOT_CONTAINS,
  @JsonProperty("contains_any")
  CONTAINS_ANY,
  @JsonProperty("contains_all")
  CONTAINS_ALL,
  @JsonProperty("contains_none")
  CONTAINS_NONE
}
