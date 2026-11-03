package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.AdvisoryCategory;
import com.bitmovin.api.sdk.model.AdvisoryConfidence;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * A content advisory reported for a shot, based on detected imagery or a conservative assumption when the analysis was blocked.
 */

public class ContentAdvisory {
  @JsonProperty("category")
  private AdvisoryCategory category;

  @JsonProperty("confidence")
  private AdvisoryConfidence confidence;

  @JsonProperty("reason")
  private String reason;


  /**
   * Kind of advisory-relevant imagery reported, or conservatively assumed when the shot has status BLOCKED. (required)
   * @return category
   */
  public AdvisoryCategory getCategory() {
    return category;
  }

  /**
   * Kind of advisory-relevant imagery reported, or conservatively assumed when the shot has status BLOCKED. (required)
   *
   * @param category
   *        Kind of advisory-relevant imagery reported, or conservatively assumed when the shot has status BLOCKED. (required)
   */
  public void setCategory(AdvisoryCategory category) {
    this.category = category;
  }


  /**
   * Confidence tier derived from the visual evidence reported by the analysis, for prioritizing human review rather than as a calibrated probability. (required)
   * @return confidence
   */
  public AdvisoryConfidence getConfidence() {
    return confidence;
  }

  /**
   * Confidence tier derived from the visual evidence reported by the analysis, for prioritizing human review rather than as a calibrated probability. (required)
   *
   * @param confidence
   *        Confidence tier derived from the visual evidence reported by the analysis, for prioritizing human review rather than as a calibrated probability. (required)
   */
  public void setConfidence(AdvisoryConfidence confidence) {
    this.confidence = confidence;
  }


  /**
   * Explanation of the reported visual evidence, or of the conservative assumption when the shot could not be assessed. Retains its original value in language-specific results.
   * @return reason
   */
  public String getReason() {
    return reason;
  }

  /**
   * Explanation of the reported visual evidence, or of the conservative assumption when the shot could not be assessed. Retains its original value in language-specific results.
   *
   * @param reason
   *        Explanation of the reported visual evidence, or of the conservative assumption when the shot could not be assessed. Retains its original value in language-specific results.
   */
  public void setReason(String reason) {
    this.reason = reason;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContentAdvisory contentAdvisory = (ContentAdvisory) o;
    return Objects.equals(this.category, contentAdvisory.category) &&
        Objects.equals(this.confidence, contentAdvisory.confidence) &&
        Objects.equals(this.reason, contentAdvisory.reason);
  }

  @Override
  public int hashCode() {
    return Objects.hash(category, confidence, reason);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContentAdvisory {\n");
    
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    confidence: ").append(toIndentedString(confidence)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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

