package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AdvisoryAnalysisStatus {
  
  /**
   * Advisory assessment completed. An empty or omitted advisory list means no advisories were reported.
   */
  ANALYZED("ANALYZED"),
  
  /**
   * The shot could not be assessed. It carries a conservative TOBACCO advisory with UNKNOWN confidence because no verdict is available. This advisory is an assumption, not an observed detection. Review the shot manually.
   */
  BLOCKED("BLOCKED");

  private String value;

  AdvisoryAnalysisStatus(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static AdvisoryAnalysisStatus fromValue(String text) {
    for (AdvisoryAnalysisStatus b : AdvisoryAnalysisStatus.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

