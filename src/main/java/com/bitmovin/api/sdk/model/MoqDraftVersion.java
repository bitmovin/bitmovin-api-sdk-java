package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum MoqDraftVersion {
  
  /**
   * draft-ietf-moq-transport-16
   */
  DRAFT_16("DRAFT_16"),
  
  /**
   * draft-ietf-moq-transport-18
   */
  DRAFT_18("DRAFT_18");

  private String value;

  MoqDraftVersion(String value) {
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
  public static MoqDraftVersion fromValue(String text) {
    for (MoqDraftVersion b : MoqDraftVersion.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}

