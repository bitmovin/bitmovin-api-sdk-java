package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Location
 */

public class Location {
  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;


  /**
   * Short descriptive name of the place, which need not identify a real geographic location.
   * @return name
   */
  public String getName() {
    return name;
  }

  /**
   * Short descriptive name of the place, which need not identify a real geographic location.
   *
   * @param name
   *        Short descriptive name of the place, which need not identify a real geographic location.
   */
  public void setName(String name) {
    this.name = name;
  }


  /**
   * Free-text description of the place.
   * @return description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Free-text description of the place.
   *
   * @param description
   *        Free-text description of the place.
   */
  public void setDescription(String description) {
    this.description = description;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Location location = (Location) o;
    return Objects.equals(this.name, location.name) &&
        Objects.equals(this.description, location.description);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Location {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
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

