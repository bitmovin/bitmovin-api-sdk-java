package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AdvisoryConfidence {
  
  /**
   * The analysis reported a visible product, packaging or signage associated with the advisory category.
   */
  HIGH("HIGH"),
  
  /**
   * The analysis based the advisory mainly on smoke rising from a person.
   */
  MEDIUM("MEDIUM"),
  
  /**
   * The analysis reported an ambiguous shape that could indicate the advisory category. The cue is uncertain and should be reviewed.
   */
  LOW("LOW"),
  
  /**
   * No confidence could be established because the shot was never assessed. Returned with status BLOCKED, where the advisory is a conservative assumption rather than an observation
   */
  UNKNOWN("UNKNOWN");

  private String value;

  AdvisoryConfidence(String value) {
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
  public static AdvisoryConfidence fromValue(String text) {
    for (AdvisoryConfidence b : AdvisoryConfidence.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

