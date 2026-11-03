package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * AdOpportunity
 */

public class AdOpportunity {
  @JsonProperty("reason")
  private String reason;

  @JsonProperty("score")
  private Double score;


  /**
   * Explanation of the scene boundary&#39;s suitability for an ad break, including low or zero suitability.
   * @return reason
   */
  public String getReason() {
    return reason;
  }

  /**
   * Explanation of the scene boundary&#39;s suitability for an ad break, including low or zero suitability.
   *
   * @param reason
   *        Explanation of the scene boundary&#39;s suitability for an ad break, including low or zero suitability.
   */
  public void setReason(String reason) {
    this.reason = reason;
  }


  /**
   * Suitability of placing an ad break at the end of the scene. Higher scores indicate greater suitability. A score of 0.5 can also mean that no assessment is available.
   * minimum: 0
   * maximum: 1
   * @return score
   */
  public Double getScore() {
    return score;
  }

  /**
   * Suitability of placing an ad break at the end of the scene. Higher scores indicate greater suitability. A score of 0.5 can also mean that no assessment is available.
   * minimum: 0
   * maximum: 1
   *
   * @param score
   *        Suitability of placing an ad break at the end of the scene. Higher scores indicate greater suitability. A score of 0.5 can also mean that no assessment is available.
   *        minimum: 0
   *        maximum: 1
   */
  public void setScore(Double score) {
    this.score = score;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AdOpportunity adOpportunity = (AdOpportunity) o;
    return Objects.equals(this.reason, adOpportunity.reason) &&
        Objects.equals(this.score, adOpportunity.score);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reason, score);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdOpportunity {\n");
    
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    score: ").append(toIndentedString(score)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

