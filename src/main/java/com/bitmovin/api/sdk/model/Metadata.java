package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Analysis metadata. Retains its original values in language-specific results.
 */

public class Metadata {
  @JsonProperty("version")
  private String version;

  @JsonProperty("disclaimer")
  private String disclaimer;


  /**
   * Version of the analysis software used to generate this result.
   * @return version
   */
  public String getVersion() {
    return version;
  }

  /**
   * Version of the analysis software used to generate this result.
   *
   * @param version
   *        Version of the analysis software used to generate this result.
   */
  public void setVersion(String version) {
    this.version = version;
  }


  /**
   * Attribution or disclaimer attached to the generated analysis.
   * @return disclaimer
   */
  public String getDisclaimer() {
    return disclaimer;
  }

  /**
   * Attribution or disclaimer attached to the generated analysis.
   *
   * @param disclaimer
   *        Attribution or disclaimer attached to the generated analysis.
   */
  public void setDisclaimer(String disclaimer) {
    this.disclaimer = disclaimer;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Metadata metadata = (Metadata) o;
    return Objects.equals(this.version, metadata.version) &&
        Objects.equals(this.disclaimer, metadata.disclaimer);
  }

  @Override
  public int hashCode() {
    return Objects.hash(version, disclaimer);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Metadata {\n");
    
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    disclaimer: ").append(toIndentedString(disclaimer)).append("\n");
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

