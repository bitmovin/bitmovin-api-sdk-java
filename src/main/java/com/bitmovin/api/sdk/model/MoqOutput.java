package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.AclEntry;
import com.bitmovin.api.sdk.model.MoqDraftVersion;
import com.bitmovin.api.sdk.model.Output;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Media over QUIC (MoQ) output. Publishes the live encoding to a MoQ relay over MoQ Transport (MoQT).  **BETA:** MoQ output is a beta feature. MoQ Transport is still an evolving IETF draft and relay implementations differ, so it might not work with some MoQ relays. It has been tested with &#x60;DRAFT_16&#x60; and the Cloudflare MoQ relay. 
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type", visible = false, defaultImpl = MoqOutput.class)
public class MoqOutput extends Output {
  @JsonProperty("relayUrl")
  private String relayUrl;

  @JsonProperty("trackNamespace")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<String> trackNamespace = new ArrayList<String>();

  @JsonProperty("draftVersion")
  private MoqDraftVersion draftVersion;

  @JsonProperty("authToken")
  private String authToken;

  @JsonProperty("authTokenType")
  private Integer authTokenType;


  /**
   * URL of the MoQ relay the encoder publishes to. (required)
   * @return relayUrl
   */
  public String getRelayUrl() {
    return relayUrl;
  }

  /**
   * URL of the MoQ relay the encoder publishes to. (required)
   *
   * @param relayUrl
   *        URL of the MoQ relay the encoder publishes to. (required)
   */
  public void setRelayUrl(String relayUrl) {
    this.relayUrl = relayUrl;
  }


  public MoqOutput addTrackNamespaceItem(String trackNamespaceItem) {
    this.trackNamespace.add(trackNamespaceItem);
    return this;
  }

  /**
   * MoQT Track Namespace under which the tracks are published. A tuple of one to 32 fields, not a URI or path. (required)
   * @return trackNamespace
   */
  public List<String> getTrackNamespace() {
    return trackNamespace;
  }

  /**
   * MoQT Track Namespace under which the tracks are published. A tuple of one to 32 fields, not a URI or path. (required)
   *
   * @param trackNamespace
   *        MoQT Track Namespace under which the tracks are published. A tuple of one to 32 fields, not a URI or path. (required)
   */
  public void setTrackNamespace(List<String> trackNamespace) {
    this.trackNamespace = trackNamespace;
  }


  /**
   * MoQ Transport draft version to use for the session with the relay. (required)
   * @return draftVersion
   */
  public MoqDraftVersion getDraftVersion() {
    return draftVersion;
  }

  /**
   * MoQ Transport draft version to use for the session with the relay. (required)
   *
   * @param draftVersion
   *        MoQ Transport draft version to use for the session with the relay. (required)
   */
  public void setDraftVersion(MoqDraftVersion draftVersion) {
    this.draftVersion = draftVersion;
  }


  /**
   * Token sent to the MoQ relay as the MoQT AUTHORIZATION TOKEN parameter. This is the only supported authentication mechanism; credentials in the relay URL are not used.
   * @return authToken
   */
  public String getAuthToken() {
    return authToken;
  }

  /**
   * Token sent to the MoQ relay as the MoQT AUTHORIZATION TOKEN parameter. This is the only supported authentication mechanism; credentials in the relay URL are not used.
   *
   * @param authToken
   *        Token sent to the MoQ relay as the MoQT AUTHORIZATION TOKEN parameter. This is the only supported authentication mechanism; credentials in the relay URL are not used.
   */
  public void setAuthToken(String authToken) {
    this.authToken = authToken;
  }


  /**
   * Token type of the MoQT AUTHORIZATION TOKEN parameter (IANA MoQ Auth Token Type registry or private-use range). Only used together with authToken. If not set, the encoder applies its default token type.
   * minimum: 0
   * @return authTokenType
   */
  public Integer getAuthTokenType() {
    return authTokenType;
  }

  /**
   * Token type of the MoQT AUTHORIZATION TOKEN parameter (IANA MoQ Auth Token Type registry or private-use range). Only used together with authToken. If not set, the encoder applies its default token type.
   * minimum: 0
   *
   * @param authTokenType
   *        Token type of the MoQT AUTHORIZATION TOKEN parameter (IANA MoQ Auth Token Type registry or private-use range). Only used together with authToken. If not set, the encoder applies its default token type.
   *        minimum: 0
   */
  public void setAuthTokenType(Integer authTokenType) {
    this.authTokenType = authTokenType;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MoqOutput moqOutput = (MoqOutput) o;
    return Objects.equals(this.relayUrl, moqOutput.relayUrl) &&
        Objects.equals(this.trackNamespace, moqOutput.trackNamespace) &&
        Objects.equals(this.draftVersion, moqOutput.draftVersion) &&
        Objects.equals(this.authToken, moqOutput.authToken) &&
        Objects.equals(this.authTokenType, moqOutput.authTokenType) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(relayUrl, trackNamespace, draftVersion, authToken, authTokenType, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MoqOutput {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    relayUrl: ").append(toIndentedString(relayUrl)).append("\n");
    sb.append("    trackNamespace: ").append(toIndentedString(trackNamespace)).append("\n");
    sb.append("    draftVersion: ").append(toIndentedString(draftVersion)).append("\n");
    sb.append("    authToken: ").append(toIndentedString(authToken)).append("\n");
    sb.append("    authTokenType: ").append(toIndentedString(authTokenType)).append("\n");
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

