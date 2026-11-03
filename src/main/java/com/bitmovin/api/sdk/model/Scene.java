package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.AdOpportunity;
import com.bitmovin.api.sdk.model.Content;
import com.bitmovin.api.sdk.model.IABTaxonomy;
import com.bitmovin.api.sdk.model.SceneType;
import com.bitmovin.api.sdk.model.Shot;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Scene
 */

public class Scene {
  @JsonProperty("title")
  private String title;

  @JsonProperty("startInSeconds")
  private Double startInSeconds;

  @JsonProperty("endInSeconds")
  private Double endInSeconds;

  @JsonProperty("id")
  private String id;

  @JsonProperty("content")
  private Content content;

  @JsonProperty("summary")
  private String summary;

  @JsonProperty("verboseSummary")
  private String verboseSummary;

  @JsonProperty("sensitiveTopics")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> sensitiveTopics = new ArrayList<String>();

  @JsonProperty("keywords")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> keywords = new ArrayList<String>();

  @JsonProperty("iab")
  private IABTaxonomy iab;

  @JsonProperty("type")
  private SceneType type;

  @JsonProperty("shots")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Shot> shots = new ArrayList<Shot>();

  @JsonProperty("adOpportunityInformation")
  private AdOpportunity adOpportunityInformation;


  /**
   * Short AI-generated title describing the scene.
   * @return title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Short AI-generated title describing the scene.
   *
   * @param title
   *        Short AI-generated title describing the scene.
   */
  public void setTitle(String title) {
    this.title = title;
  }


  /**
   * Start time of the scene in seconds from the beginning of the video.
   * @return startInSeconds
   */
  public Double getStartInSeconds() {
    return startInSeconds;
  }

  /**
   * Start time of the scene in seconds from the beginning of the video.
   *
   * @param startInSeconds
   *        Start time of the scene in seconds from the beginning of the video.
   */
  public void setStartInSeconds(Double startInSeconds) {
    this.startInSeconds = startInSeconds;
  }


  /**
   * End time of the scene in seconds from the beginning of the video.
   * @return endInSeconds
   */
  public Double getEndInSeconds() {
    return endInSeconds;
  }

  /**
   * End time of the scene in seconds from the beginning of the video.
   *
   * @param endInSeconds
   *        End time of the scene in seconds from the beginning of the video.
   */
  public void setEndInSeconds(Double endInSeconds) {
    this.endInSeconds = endInSeconds;
  }


  /**
   * Identifier assigned to this scene within the analysis result.
   * @return id
   */
  public String getId() {
    return id;
  }

  /**
   * Identifier assigned to this scene within the analysis result.
   *
   * @param id
   *        Identifier assigned to this scene within the analysis result.
   */
  public void setId(String id) {
    this.id = id;
  }


  /**
   * Structured description of this scene.
   * @return content
   */
  public Content getContent() {
    return content;
  }

  /**
   * Structured description of this scene.
   *
   * @param content
   *        Structured description of this scene.
   */
  public void setContent(Content content) {
    this.content = content;
  }


  /**
   * Concise summary of the scene.
   * @return summary
   */
  public String getSummary() {
    return summary;
  }

  /**
   * Concise summary of the scene.
   *
   * @param summary
   *        Concise summary of the scene.
   */
  public void setSummary(String summary) {
    this.summary = summary;
  }


  /**
   * Detailed description of the scene, providing more context than summary.
   * @return verboseSummary
   */
  public String getVerboseSummary() {
    return verboseSummary;
  }

  /**
   * Detailed description of the scene, providing more context than summary.
   *
   * @param verboseSummary
   *        Detailed description of the scene, providing more context than summary.
   */
  public void setVerboseSummary(String verboseSummary) {
    this.verboseSummary = verboseSummary;
  }


  public Scene addSensitiveTopicsItem(String sensitiveTopicsItem) {
    this.sensitiveTopics.add(sensitiveTopicsItem);
    return this;
  }

  /**
   * Sensitive topics identified in this scene, expressed as free text rather than taxonomy identifiers. (required)
   * @return sensitiveTopics
   */
  public List<String> getSensitiveTopics() {
    return sensitiveTopics;
  }

  /**
   * Sensitive topics identified in this scene, expressed as free text rather than taxonomy identifiers. (required)
   *
   * @param sensitiveTopics
   *        Sensitive topics identified in this scene, expressed as free text rather than taxonomy identifiers. (required)
   */
  public void setSensitiveTopics(List<String> sensitiveTopics) {
    this.sensitiveTopics = sensitiveTopics;
  }


  public Scene addKeywordsItem(String keywordsItem) {
    this.keywords.add(keywordsItem);
    return this;
  }

  /**
   * Free-text keywords describing this scene. Preserve the returned spelling and case. (required)
   * @return keywords
   */
  public List<String> getKeywords() {
    return keywords;
  }

  /**
   * Free-text keywords describing this scene. Preserve the returned spelling and case. (required)
   *
   * @param keywords
   *        Free-text keywords describing this scene. Preserve the returned spelling and case. (required)
   */
  public void setKeywords(List<String> keywords) {
    this.keywords = keywords;
  }


  /**
   * IAB classification of this scene.
   * @return iab
   */
  public IABTaxonomy getIab() {
    return iab;
  }

  /**
   * IAB classification of this scene.
   *
   * @param iab
   *        IAB classification of this scene.
   */
  public void setIab(IABTaxonomy iab) {
    this.iab = iab;
  }


  /**
   * The detected type of scene based on content analysis
   * @return type
   */
  public SceneType getType() {
    return type;
  }

  /**
   * The detected type of scene based on content analysis
   *
   * @param type
   *        The detected type of scene based on content analysis
   */
  public void setType(SceneType type) {
    this.type = type;
  }


  public Scene addShotsItem(Shot shotsItem) {
    this.shots.add(shotsItem);
    return this;
  }

  /**
   * Camera shots with available analysis associated with this scene. The list can be empty or omitted and need not include every shot.
   * @return shots
   */
  public List<Shot> getShots() {
    return shots;
  }

  /**
   * Camera shots with available analysis associated with this scene. The list can be empty or omitted and need not include every shot.
   *
   * @param shots
   *        Camera shots with available analysis associated with this scene. The list can be empty or omitted and need not include every shot.
   */
  public void setShots(List<Shot> shots) {
    this.shots = shots;
  }


  /**
   * Suitability assessment for an ad break at the end of this scene. This does not confirm that an ad was placed.
   * @return adOpportunityInformation
   */
  public AdOpportunity getAdOpportunityInformation() {
    return adOpportunityInformation;
  }

  /**
   * Suitability assessment for an ad break at the end of this scene. This does not confirm that an ad was placed.
   *
   * @param adOpportunityInformation
   *        Suitability assessment for an ad break at the end of this scene. This does not confirm that an ad was placed.
   */
  public void setAdOpportunityInformation(AdOpportunity adOpportunityInformation) {
    this.adOpportunityInformation = adOpportunityInformation;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Scene scene = (Scene) o;
    return Objects.equals(this.title, scene.title) &&
        Objects.equals(this.startInSeconds, scene.startInSeconds) &&
        Objects.equals(this.endInSeconds, scene.endInSeconds) &&
        Objects.equals(this.id, scene.id) &&
        Objects.equals(this.content, scene.content) &&
        Objects.equals(this.summary, scene.summary) &&
        Objects.equals(this.verboseSummary, scene.verboseSummary) &&
        Objects.equals(this.sensitiveTopics, scene.sensitiveTopics) &&
        Objects.equals(this.keywords, scene.keywords) &&
        Objects.equals(this.iab, scene.iab) &&
        Objects.equals(this.type, scene.type) &&
        Objects.equals(this.shots, scene.shots) &&
        Objects.equals(this.adOpportunityInformation, scene.adOpportunityInformation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(title, startInSeconds, endInSeconds, id, content, summary, verboseSummary, sensitiveTopics, keywords, iab, type, shots, adOpportunityInformation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Scene {\n");
    
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    startInSeconds: ").append(toIndentedString(startInSeconds)).append("\n");
    sb.append("    endInSeconds: ").append(toIndentedString(endInSeconds)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    summary: ").append(toIndentedString(summary)).append("\n");
    sb.append("    verboseSummary: ").append(toIndentedString(verboseSummary)).append("\n");
    sb.append("    sensitiveTopics: ").append(toIndentedString(sensitiveTopics)).append("\n");
    sb.append("    keywords: ").append(toIndentedString(keywords)).append("\n");
    sb.append("    iab: ").append(toIndentedString(iab)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    shots: ").append(toIndentedString(shots)).append("\n");
    sb.append("    adOpportunityInformation: ").append(toIndentedString(adOpportunityInformation)).append("\n");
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

