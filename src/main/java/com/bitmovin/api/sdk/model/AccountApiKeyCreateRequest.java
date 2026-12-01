package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * AccountApiKeyCreateRequest
 */

public class AccountApiKeyCreateRequest {
  @JsonProperty("name")
  private String name;


  /**
   * Optional human-readable name of the API key, e.g. to tell keys apart in the dashboard. Allowed characters are ASCII letters, digits, spaces and &#x60;_ - . , : ( ) # / @ +&#x60;. The name must not start with &#x60;+&#x60;, &#x60;-&#x60; or &#x60;@&#x60; (leading spaces are ignored for this check). Leading and trailing whitespace is trimmed and a blank name is treated as no name. Names do not have to be unique and cannot be changed after the API key has been created. An invalid name results in a &#x60;400 Bad Request&#x60;.
   * @return name
   */
  public String getName() {
    return name;
  }

  /**
   * Optional human-readable name of the API key, e.g. to tell keys apart in the dashboard. Allowed characters are ASCII letters, digits, spaces and &#x60;_ - . , : ( ) # / @ +&#x60;. The name must not start with &#x60;+&#x60;, &#x60;-&#x60; or &#x60;@&#x60; (leading spaces are ignored for this check). Leading and trailing whitespace is trimmed and a blank name is treated as no name. Names do not have to be unique and cannot be changed after the API key has been created. An invalid name results in a &#x60;400 Bad Request&#x60;.
   *
   * @param name
   *        Optional human-readable name of the API key, e.g. to tell keys apart in the dashboard. Allowed characters are ASCII letters, digits, spaces and &#x60;_ - . , : ( ) # / @ +&#x60;. The name must not start with &#x60;+&#x60;, &#x60;-&#x60; or &#x60;@&#x60; (leading spaces are ignored for this check). Leading and trailing whitespace is trimmed and a blank name is treated as no name. Names do not have to be unique and cannot be changed after the API key has been created. An invalid name results in a &#x60;400 Bad Request&#x60;.
   */
  public void setName(String name) {
    this.name = name;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AccountApiKeyCreateRequest accountApiKeyCreateRequest = (AccountApiKeyCreateRequest) o;
    return Objects.equals(this.name, accountApiKeyCreateRequest.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AccountApiKeyCreateRequest {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

