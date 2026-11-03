package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * AdPosition
 */

public class AdPosition {
  @JsonProperty("position")
  private Double position;

  @JsonProperty("duration")
  private Double duration;


  /**
   * Selected ad break position in seconds from the beginning of the video.
   * @return position
   */
  public Double getPosition() {
    return position;
  }

  /**
   * Selected ad break position in seconds from the beginning of the video.
   *
   * @param position
   *        Selected ad break position in seconds from the beginning of the video.
   */
  public void setPosition(Double position) {
    this.position = position;
  }


  /**
   * Ad duration in seconds requested for this placement. Not set for breaks added at all scene boundaries, when the schedule entry has no duration, or when the encoder does not support ad durations.
   * @return duration
   */
  public Double getDuration() {
    return duration;
  }

  /**
   * Ad duration in seconds requested for this placement. Not set for breaks added at all scene boundaries, when the schedule entry has no duration, or when the encoder does not support ad durations.
   *
   * @param duration
   *        Ad duration in seconds requested for this placement. Not set for breaks added at all scene boundaries, when the schedule entry has no duration, or when the encoder does not support ad durations.
   */
  public void setDuration(Double duration) {
    this.duration = duration;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AdPosition adPosition = (AdPosition) o;
    return Objects.equals(this.position, adPosition.position) &&
        Objects.equals(this.duration, adPosition.duration);
  }

  @Override
  public int hashCode() {
    return Objects.hash(position, duration);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdPosition {\n");
    
    sb.append("    position: ").append(toIndentedString(position)).append("\n");
    sb.append("    duration: ").append(toIndentedString(duration)).append("\n");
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

