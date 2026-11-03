package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.MainSubject;
import com.bitmovin.api.sdk.model.ShotAdvisories;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * A detected shot associated with one scene. A shot can cross a scene boundary or lie entirely outside its associated scene. Use the shot&#39;s own timestamps to locate its content.
 */

public class Shot {
  @JsonProperty("startInSeconds")
  private Double startInSeconds;

  @JsonProperty("endInSeconds")
  private Double endInSeconds;

  @JsonProperty("detailedDescription")
  private String detailedDescription;

  @JsonProperty("keywords")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> keywords = new ArrayList<String>();

  @JsonProperty("mainSubjects")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<MainSubject> mainSubjects = new ArrayList<MainSubject>();

  @JsonProperty("shotAdvisories")
  private ShotAdvisories shotAdvisories;


  /**
   * The start time of the shot in seconds from the beginning of the video (required)
   * @return startInSeconds
   */
  public Double getStartInSeconds() {
    return startInSeconds;
  }

  /**
   * The start time of the shot in seconds from the beginning of the video (required)
   *
   * @param startInSeconds
   *        The start time of the shot in seconds from the beginning of the video (required)
   */
  public void setStartInSeconds(Double startInSeconds) {
    this.startInSeconds = startInSeconds;
  }


  /**
   * The end time of the shot in seconds from the beginning of the video (required)
   * @return endInSeconds
   */
  public Double getEndInSeconds() {
    return endInSeconds;
  }

  /**
   * The end time of the shot in seconds from the beginning of the video (required)
   *
   * @param endInSeconds
   *        The end time of the shot in seconds from the beginning of the video (required)
   */
  public void setEndInSeconds(Double endInSeconds) {
    this.endInSeconds = endInSeconds;
  }


  /**
   * Description of the shot&#39;s visual content, action and context.
   * @return detailedDescription
   */
  public String getDetailedDescription() {
    return detailedDescription;
  }

  /**
   * Description of the shot&#39;s visual content, action and context.
   *
   * @param detailedDescription
   *        Description of the shot&#39;s visual content, action and context.
   */
  public void setDetailedDescription(String detailedDescription) {
    this.detailedDescription = detailedDescription;
  }


  public Shot addKeywordsItem(String keywordsItem) {
    this.keywords.add(keywordsItem);
    return this;
  }

  /**
   * Keywords describing the shot&#39;s content, themes or notable elements.
   * @return keywords
   */
  public List<String> getKeywords() {
    return keywords;
  }

  /**
   * Keywords describing the shot&#39;s content, themes or notable elements.
   *
   * @param keywords
   *        Keywords describing the shot&#39;s content, themes or notable elements.
   */
  public void setKeywords(List<String> keywords) {
    this.keywords = keywords;
  }


  public Shot addMainSubjectsItem(MainSubject mainSubjectsItem) {
    this.mainSubjects.add(mainSubjectsItem);
    return this;
  }

  /**
   * Selected subjects or objects identified in this shot.
   * @return mainSubjects
   */
  public List<MainSubject> getMainSubjects() {
    return mainSubjects;
  }

  /**
   * Selected subjects or objects identified in this shot.
   *
   * @param mainSubjects
   *        Selected subjects or objects identified in this shot.
   */
  public void setMainSubjects(List<MainSubject> mainSubjects) {
    this.mainSubjects = mainSubjects;
  }


  /**
   * Content advisory results for this shot, or null when no assessment is available. Availability depends on whether advisory analysis was enabled and supported by the analysis version.
   * @return shotAdvisories
   */
  public ShotAdvisories getShotAdvisories() {
    return shotAdvisories;
  }

  /**
   * Content advisory results for this shot, or null when no assessment is available. Availability depends on whether advisory analysis was enabled and supported by the analysis version.
   *
   * @param shotAdvisories
   *        Content advisory results for this shot, or null when no assessment is available. Availability depends on whether advisory analysis was enabled and supported by the analysis version.
   */
  public void setShotAdvisories(ShotAdvisories shotAdvisories) {
    this.shotAdvisories = shotAdvisories;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Shot shot = (Shot) o;
    return Objects.equals(this.startInSeconds, shot.startInSeconds) &&
        Objects.equals(this.endInSeconds, shot.endInSeconds) &&
        Objects.equals(this.detailedDescription, shot.detailedDescription) &&
        Objects.equals(this.keywords, shot.keywords) &&
        Objects.equals(this.mainSubjects, shot.mainSubjects) &&
        Objects.equals(this.shotAdvisories, shot.shotAdvisories);
  }

  @Override
  public int hashCode() {
    return Objects.hash(startInSeconds, endInSeconds, detailedDescription, keywords, mainSubjects, shotAdvisories);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Shot {\n");
    
    sb.append("    startInSeconds: ").append(toIndentedString(startInSeconds)).append("\n");
    sb.append("    endInSeconds: ").append(toIndentedString(endInSeconds)).append("\n");
    sb.append("    detailedDescription: ").append(toIndentedString(detailedDescription)).append("\n");
    sb.append("    keywords: ").append(toIndentedString(keywords)).append("\n");
    sb.append("    mainSubjects: ").append(toIndentedString(mainSubjects)).append("\n");
    sb.append("    shotAdvisories: ").append(toIndentedString(shotAdvisories)).append("\n");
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

