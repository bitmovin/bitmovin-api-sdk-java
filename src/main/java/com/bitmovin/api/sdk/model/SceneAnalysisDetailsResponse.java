package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.Credits;
import com.bitmovin.api.sdk.model.Metadata;
import com.bitmovin.api.sdk.model.Rating;
import com.bitmovin.api.sdk.model.Scene;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * VOD analysis of an encoded video. Field availability depends on enabled features and the analysis version. The REST response includes only fields defined by this API; asset-description.json files in customer outputs can contain additional fields. Empty arrays are omitted. Some unavailable values are returned as null, as noted on individual fields. Empty or missing values alone do not establish whether a feature was assessed. In language-specific results, free-text fields are translated into the requested language unless otherwise noted.
 */

public class SceneAnalysisDetailsResponse {
  @JsonProperty("scenes")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Scene> scenes = new ArrayList<Scene>();

  @JsonProperty("duration")
  private Double duration;

  @JsonProperty("description")
  private String description;

  @JsonProperty("title")
  private String title;

  @JsonProperty("keywords")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> keywords = new ArrayList<String>();

  @JsonProperty("ratings")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Rating> ratings = new ArrayList<Rating>();

  @JsonProperty("sensitiveTopics")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> sensitiveTopics = new ArrayList<String>();

  @JsonProperty("iabSensitiveTopicTaxonomies")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> iabSensitiveTopicTaxonomies = new ArrayList<String>();

  @JsonProperty("inputLanguageCodes")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> inputLanguageCodes = new ArrayList<String>();

  @JsonProperty("credits")
  private Credits credits;

  @JsonProperty("metadata")
  private Metadata metadata;


  public SceneAnalysisDetailsResponse addScenesItem(Scene scenesItem) {
    this.scenes.add(scenesItem);
    return this;
  }

  /**
   * Scenes identified in the video. (required)
   * @return scenes
   */
  public List<Scene> getScenes() {
    return scenes;
  }

  /**
   * Scenes identified in the video. (required)
   *
   * @param scenes
   *        Scenes identified in the video. (required)
   */
  public void setScenes(List<Scene> scenes) {
    this.scenes = scenes;
  }


  /**
   * Duration of the analyzed video in seconds.
   * @return duration
   */
  public Double getDuration() {
    return duration;
  }

  /**
   * Duration of the analyzed video in seconds.
   *
   * @param duration
   *        Duration of the analyzed video in seconds.
   */
  public void setDuration(Double duration) {
    this.duration = duration;
  }


  /**
   * AI-generated summary of the video as a whole. (required)
   * @return description
   */
  public String getDescription() {
    return description;
  }

  /**
   * AI-generated summary of the video as a whole. (required)
   *
   * @param description
   *        AI-generated summary of the video as a whole. (required)
   */
  public void setDescription(String description) {
    this.description = description;
  }


  /**
   * Inferred title representing the analyzed content as a whole. If omitted or null, the title is not available.
   * @return title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Inferred title representing the analyzed content as a whole. If omitted or null, the title is not available.
   *
   * @param title
   *        Inferred title representing the analyzed content as a whole. If omitted or null, the title is not available.
   */
  public void setTitle(String title) {
    this.title = title;
  }


  public SceneAnalysisDetailsResponse addKeywordsItem(String keywordsItem) {
    this.keywords.add(keywordsItem);
    return this;
  }

  /**
   * Free-text keywords describing the video as a whole. Preserve the returned spelling and case. (required)
   * @return keywords
   */
  public List<String> getKeywords() {
    return keywords;
  }

  /**
   * Free-text keywords describing the video as a whole. Preserve the returned spelling and case. (required)
   *
   * @param keywords
   *        Free-text keywords describing the video as a whole. Preserve the returned spelling and case. (required)
   */
  public void setKeywords(List<String> keywords) {
    this.keywords = keywords;
  }


  public SceneAnalysisDetailsResponse addRatingsItem(Rating ratingsItem) {
    this.ratings.add(ratingsItem);
    return this;
  }

  /**
   * AI-estimated content ratings for the indicated regions and rating systems. (required)
   * @return ratings
   */
  public List<Rating> getRatings() {
    return ratings;
  }

  /**
   * AI-estimated content ratings for the indicated regions and rating systems. (required)
   *
   * @param ratings
   *        AI-estimated content ratings for the indicated regions and rating systems. (required)
   */
  public void setRatings(List<Rating> ratings) {
    this.ratings = ratings;
  }


  public SceneAnalysisDetailsResponse addSensitiveTopicsItem(String sensitiveTopicsItem) {
    this.sensitiveTopics.add(sensitiveTopicsItem);
    return this;
  }

  /**
   * Sensitive topics for the video as a whole, in free text. This list can differ from the combined scene-level topics. (required)
   * @return sensitiveTopics
   */
  public List<String> getSensitiveTopics() {
    return sensitiveTopics;
  }

  /**
   * Sensitive topics for the video as a whole, in free text. This list can differ from the combined scene-level topics. (required)
   *
   * @param sensitiveTopics
   *        Sensitive topics for the video as a whole, in free text. This list can differ from the combined scene-level topics. (required)
   */
  public void setSensitiveTopics(List<String> sensitiveTopics) {
    this.sensitiveTopics = sensitiveTopics;
  }


  public SceneAnalysisDetailsResponse addIabSensitiveTopicTaxonomiesItem(String iabSensitiveTopicTaxonomiesItem) {
    this.iabSensitiveTopicTaxonomies.add(iabSensitiveTopicTaxonomiesItem);
    return this;
  }

  /**
   * Distinct IAB Content Taxonomy identifiers drawn from the scenes&#39; IAB sensitive-topic annotations. The list can be empty or unavailable even when individual scenes have topic annotations. (required)
   * @return iabSensitiveTopicTaxonomies
   */
  public List<String> getIabSensitiveTopicTaxonomies() {
    return iabSensitiveTopicTaxonomies;
  }

  /**
   * Distinct IAB Content Taxonomy identifiers drawn from the scenes&#39; IAB sensitive-topic annotations. The list can be empty or unavailable even when individual scenes have topic annotations. (required)
   *
   * @param iabSensitiveTopicTaxonomies
   *        Distinct IAB Content Taxonomy identifiers drawn from the scenes&#39; IAB sensitive-topic annotations. The list can be empty or unavailable even when individual scenes have topic annotations. (required)
   */
  public void setIabSensitiveTopicTaxonomies(List<String> iabSensitiveTopicTaxonomies) {
    this.iabSensitiveTopicTaxonomies = iabSensitiveTopicTaxonomies;
  }


  public SceneAnalysisDetailsResponse addInputLanguageCodesItem(String inputLanguageCodesItem) {
    this.inputLanguageCodes.add(inputLanguageCodesItem);
    return this;
  }

  /**
   * Language codes identified for spoken dialogue or narration in the source content. Theme-song vocals, lyrics, music and written text are excluded. The list can be empty when no codes were identified, including when the input has no audio stream. These codes do not indicate available translations.
   * @return inputLanguageCodes
   */
  public List<String> getInputLanguageCodes() {
    return inputLanguageCodes;
  }

  /**
   * Language codes identified for spoken dialogue or narration in the source content. Theme-song vocals, lyrics, music and written text are excluded. The list can be empty when no codes were identified, including when the input has no audio stream. These codes do not indicate available translations.
   *
   * @param inputLanguageCodes
   *        Language codes identified for spoken dialogue or narration in the source content. Theme-song vocals, lyrics, music and written text are excluded. The list can be empty when no codes were identified, including when the input has no audio stream. These codes do not indicate available translations.
   */
  public void setInputLanguageCodes(List<String> inputLanguageCodes) {
    this.inputLanguageCodes = inputLanguageCodes;
  }


  /**
   * Credits extracted from the video&#39;s on-screen text.
   * @return credits
   */
  public Credits getCredits() {
    return credits;
  }

  /**
   * Credits extracted from the video&#39;s on-screen text.
   *
   * @param credits
   *        Credits extracted from the video&#39;s on-screen text.
   */
  public void setCredits(Credits credits) {
    this.credits = credits;
  }


  /**
   * Information about the analysis that generated this result. (required)
   * @return metadata
   */
  public Metadata getMetadata() {
    return metadata;
  }

  /**
   * Information about the analysis that generated this result. (required)
   *
   * @param metadata
   *        Information about the analysis that generated this result. (required)
   */
  public void setMetadata(Metadata metadata) {
    this.metadata = metadata;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SceneAnalysisDetailsResponse sceneAnalysisDetailsResponse = (SceneAnalysisDetailsResponse) o;
    return Objects.equals(this.scenes, sceneAnalysisDetailsResponse.scenes) &&
        Objects.equals(this.duration, sceneAnalysisDetailsResponse.duration) &&
        Objects.equals(this.description, sceneAnalysisDetailsResponse.description) &&
        Objects.equals(this.title, sceneAnalysisDetailsResponse.title) &&
        Objects.equals(this.keywords, sceneAnalysisDetailsResponse.keywords) &&
        Objects.equals(this.ratings, sceneAnalysisDetailsResponse.ratings) &&
        Objects.equals(this.sensitiveTopics, sceneAnalysisDetailsResponse.sensitiveTopics) &&
        Objects.equals(this.iabSensitiveTopicTaxonomies, sceneAnalysisDetailsResponse.iabSensitiveTopicTaxonomies) &&
        Objects.equals(this.inputLanguageCodes, sceneAnalysisDetailsResponse.inputLanguageCodes) &&
        Objects.equals(this.credits, sceneAnalysisDetailsResponse.credits) &&
        Objects.equals(this.metadata, sceneAnalysisDetailsResponse.metadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scenes, duration, description, title, keywords, ratings, sensitiveTopics, iabSensitiveTopicTaxonomies, inputLanguageCodes, credits, metadata);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SceneAnalysisDetailsResponse {\n");
    
    sb.append("    scenes: ").append(toIndentedString(scenes)).append("\n");
    sb.append("    duration: ").append(toIndentedString(duration)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    keywords: ").append(toIndentedString(keywords)).append("\n");
    sb.append("    ratings: ").append(toIndentedString(ratings)).append("\n");
    sb.append("    sensitiveTopics: ").append(toIndentedString(sensitiveTopics)).append("\n");
    sb.append("    iabSensitiveTopicTaxonomies: ").append(toIndentedString(iabSensitiveTopicTaxonomies)).append("\n");
    sb.append("    inputLanguageCodes: ").append(toIndentedString(inputLanguageCodes)).append("\n");
    sb.append("    credits: ").append(toIndentedString(credits)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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

