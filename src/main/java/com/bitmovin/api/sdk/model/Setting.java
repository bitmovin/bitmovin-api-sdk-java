package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.Atmosphere;
import com.bitmovin.api.sdk.model.Location;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Setting
 */

public class Setting {
  @JsonProperty("location")
  private Location location;

  @JsonProperty("timeOfDay")
  private String timeOfDay;

  @JsonProperty("atmosphere")
  private Atmosphere atmosphere;


  /**
   * Location of the scene.
   * @return location
   */
  public Location getLocation() {
    return location;
  }

  /**
   * Location of the scene.
   *
   * @param location
   *        Location of the scene.
   */
  public void setLocation(Location location) {
    this.location = location;
  }


  /**
   * Time of day described by the analysis, in free text rather than a fixed vocabulary.
   * @return timeOfDay
   */
  public String getTimeOfDay() {
    return timeOfDay;
  }

  /**
   * Time of day described by the analysis, in free text rather than a fixed vocabulary.
   *
   * @param timeOfDay
   *        Time of day described by the analysis, in free text rather than a fixed vocabulary.
   */
  public void setTimeOfDay(String timeOfDay) {
    this.timeOfDay = timeOfDay;
  }


  /**
   * Description of the setting&#39;s atmosphere.
   * @return atmosphere
   */
  public Atmosphere getAtmosphere() {
    return atmosphere;
  }

  /**
   * Description of the setting&#39;s atmosphere.
   *
   * @param atmosphere
   *        Description of the setting&#39;s atmosphere.
   */
  public void setAtmosphere(Atmosphere atmosphere) {
    this.atmosphere = atmosphere;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Setting setting = (Setting) o;
    return Objects.equals(this.location, setting.location) &&
        Objects.equals(this.timeOfDay, setting.timeOfDay) &&
        Objects.equals(this.atmosphere, setting.atmosphere);
  }

  @Override
  public int hashCode() {
    return Objects.hash(location, timeOfDay, atmosphere);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Setting {\n");
    
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    timeOfDay: ").append(toIndentedString(timeOfDay)).append("\n");
    sb.append("    atmosphere: ").append(toIndentedString(atmosphere)).append("\n");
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

