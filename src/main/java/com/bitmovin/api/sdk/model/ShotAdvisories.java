package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.AdvisoryAnalysisStatus;
import com.bitmovin.api.sdk.model.ContentAdvisory;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Advisory assessment for a shot.
 */

public class ShotAdvisories {
  @JsonProperty("status")
  private AdvisoryAnalysisStatus status;

  @JsonProperty("advisories")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<ContentAdvisory> advisories = new ArrayList<ContentAdvisory>();


  /**
   * Outcome of the advisory assessment for this shot. (required)
   * @return status
   */
  public AdvisoryAnalysisStatus getStatus() {
    return status;
  }

  /**
   * Outcome of the advisory assessment for this shot. (required)
   *
   * @param status
   *        Outcome of the advisory assessment for this shot. (required)
   */
  public void setStatus(AdvisoryAnalysisStatus status) {
    this.status = status;
  }


  public ShotAdvisories addAdvisoriesItem(ContentAdvisory advisoriesItem) {
    this.advisories.add(advisoriesItem);
    return this;
  }

  /**
   * Advisories reported for this shot. Consult status before interpreting an empty or omitted list. (required)
   * @return advisories
   */
  public List<ContentAdvisory> getAdvisories() {
    return advisories;
  }

  /**
   * Advisories reported for this shot. Consult status before interpreting an empty or omitted list. (required)
   *
   * @param advisories
   *        Advisories reported for this shot. Consult status before interpreting an empty or omitted list. (required)
   */
  public void setAdvisories(List<ContentAdvisory> advisories) {
    this.advisories = advisories;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ShotAdvisories shotAdvisories = (ShotAdvisories) o;
    return Objects.equals(this.status, shotAdvisories.status) &&
        Objects.equals(this.advisories, shotAdvisories.advisories);
  }

  @Override
  public int hashCode() {
    return Objects.hash(status, advisories);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ShotAdvisories {\n");
    
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    advisories: ").append(toIndentedString(advisories)).append("\n");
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

