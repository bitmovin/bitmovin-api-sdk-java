package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * A subject or object identified in a shot. Positions describe sampled appearances, not continuous tracking.
 */

public class MainSubject {
  @JsonProperty("classification")
  private String classification;

  @JsonProperty("description")
  private String description;

  @JsonProperty("appearanceTimeInSeconds")
  private Double appearanceTimeInSeconds;

  @JsonProperty("centerX")
  private Double centerX;

  @JsonProperty("centerY")
  private Double centerY;

  @JsonProperty("box2d")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Integer> box2d = new ArrayList<Integer>();


  /**
   * Category of the subject, usually an Open Images V7 class name such as Person or Vehicle. Other values can occur. Retains its original value in language-specific results. (required)
   * @return classification
   */
  public String getClassification() {
    return classification;
  }

  /**
   * Category of the subject, usually an Open Images V7 class name such as Person or Vehicle. Other values can occur. Retains its original value in language-specific results. (required)
   *
   * @param classification
   *        Category of the subject, usually an Open Images V7 class name such as Person or Vehicle. Other values can occur. Retains its original value in language-specific results. (required)
   */
  public void setClassification(String classification) {
    this.classification = classification;
  }


  /**
   * A detailed textual description of the subject&#39;s appearance and characteristics (required)
   * @return description
   */
  public String getDescription() {
    return description;
  }

  /**
   * A detailed textual description of the subject&#39;s appearance and characteristics (required)
   *
   * @param description
   *        A detailed textual description of the subject&#39;s appearance and characteristics (required)
   */
  public void setDescription(String description) {
    this.description = description;
  }


  /**
   * Time in seconds from the start of this shot when the subject first appears. (required)
   * @return appearanceTimeInSeconds
   */
  public Double getAppearanceTimeInSeconds() {
    return appearanceTimeInSeconds;
  }

  /**
   * Time in seconds from the start of this shot when the subject first appears. (required)
   *
   * @param appearanceTimeInSeconds
   *        Time in seconds from the start of this shot when the subject first appears. (required)
   */
  public void setAppearanceTimeInSeconds(Double appearanceTimeInSeconds) {
    this.appearanceTimeInSeconds = appearanceTimeInSeconds;
  }


  /**
   * The horizontal center position of the subject as a percentage from the left edge (0-100, where 0 is the left edge and 100 is the right edge) (required)
   * @return centerX
   */
  public Double getCenterX() {
    return centerX;
  }

  /**
   * The horizontal center position of the subject as a percentage from the left edge (0-100, where 0 is the left edge and 100 is the right edge) (required)
   *
   * @param centerX
   *        The horizontal center position of the subject as a percentage from the left edge (0-100, where 0 is the left edge and 100 is the right edge) (required)
   */
  public void setCenterX(Double centerX) {
    this.centerX = centerX;
  }


  /**
   * The vertical center position of the subject as a percentage from the top edge (0-100, where 0 is the top edge and 100 is the bottom edge) (required)
   * @return centerY
   */
  public Double getCenterY() {
    return centerY;
  }

  /**
   * The vertical center position of the subject as a percentage from the top edge (0-100, where 0 is the top edge and 100 is the bottom edge) (required)
   *
   * @param centerY
   *        The vertical center position of the subject as a percentage from the top edge (0-100, where 0 is the top edge and 100 is the bottom edge) (required)
   */
  public void setCenterY(Double centerY) {
    this.centerY = centerY;
  }


  public MainSubject addBox2dItem(Integer box2dItem) {
    this.box2d.add(box2dItem);
    return this;
  }

  /**
   * Bounding box at the subject&#39;s sampled appearance, in [ymin, xmin, ymax, xmax] order. Coordinates use a 0-1000 scale with a top-left origin, normalized independently against the full frame height and width. Omitted when no bounding box is available; the center coordinates remain valid.
   * @return box2d
   */
  public List<Integer> getBox2d() {
    return box2d;
  }

  /**
   * Bounding box at the subject&#39;s sampled appearance, in [ymin, xmin, ymax, xmax] order. Coordinates use a 0-1000 scale with a top-left origin, normalized independently against the full frame height and width. Omitted when no bounding box is available; the center coordinates remain valid.
   *
   * @param box2d
   *        Bounding box at the subject&#39;s sampled appearance, in [ymin, xmin, ymax, xmax] order. Coordinates use a 0-1000 scale with a top-left origin, normalized independently against the full frame height and width. Omitted when no bounding box is available; the center coordinates remain valid.
   */
  public void setBox2d(List<Integer> box2d) {
    this.box2d = box2d;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MainSubject mainSubject = (MainSubject) o;
    return Objects.equals(this.classification, mainSubject.classification) &&
        Objects.equals(this.description, mainSubject.description) &&
        Objects.equals(this.appearanceTimeInSeconds, mainSubject.appearanceTimeInSeconds) &&
        Objects.equals(this.centerX, mainSubject.centerX) &&
        Objects.equals(this.centerY, mainSubject.centerY) &&
        Objects.equals(this.box2d, mainSubject.box2d);
  }

  @Override
  public int hashCode() {
    return Objects.hash(classification, description, appearanceTimeInSeconds, centerX, centerY, box2d);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MainSubject {\n");
    
    sb.append("    classification: ").append(toIndentedString(classification)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    appearanceTimeInSeconds: ").append(toIndentedString(appearanceTimeInSeconds)).append("\n");
    sb.append("    centerX: ").append(toIndentedString(centerX)).append("\n");
    sb.append("    centerY: ").append(toIndentedString(centerY)).append("\n");
    sb.append("    box2d: ").append(toIndentedString(box2d)).append("\n");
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

