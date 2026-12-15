package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.BitmovinResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Nielsen audio watermarking settings of an encoding. With &#x60;pcmToId3TaggingEnabled&#x60;, the encoder detects the Nielsen watermarks in the decoded audio and turns them into ID3 tags. By default, the ID3 tags are written into the audio segments of the muxings, in VOD and in live encodings. In a live encoding with a Live Media Ingest output that has &#x60;id3Passthrough&#x60; enabled, the tags are written to the timed metadata track of that output instead, and no longer into the audio segments of any muxing. 
 */

public class NielsenWatermarkingConfiguration extends BitmovinResponse {
  @JsonProperty("pcmToId3TaggingEnabled")
  private Boolean pcmToId3TaggingEnabled;

  @JsonProperty("distributorId")
  private String distributorId;


  /**
   * Enable PCM-to-ID3 timed metadata extraction for Nielsen audio watermarks. (required)
   * @return pcmToId3TaggingEnabled
   */
  public Boolean getPcmToId3TaggingEnabled() {
    return pcmToId3TaggingEnabled;
  }

  /**
   * Enable PCM-to-ID3 timed metadata extraction for Nielsen audio watermarks. (required)
   *
   * @param pcmToId3TaggingEnabled
   *        Enable PCM-to-ID3 timed metadata extraction for Nielsen audio watermarks. (required)
   */
  public void setPcmToId3TaggingEnabled(Boolean pcmToId3TaggingEnabled) {
    this.pcmToId3TaggingEnabled = pcmToId3TaggingEnabled;
  }


  /**
   * Nielsen-assigned distributor identifier. Included in the ID3 metadata alongside the Source ID (SID) extracted from the PCM watermark. (required)
   * @return distributorId
   */
  public String getDistributorId() {
    return distributorId;
  }

  /**
   * Nielsen-assigned distributor identifier. Included in the ID3 metadata alongside the Source ID (SID) extracted from the PCM watermark. (required)
   *
   * @param distributorId
   *        Nielsen-assigned distributor identifier. Included in the ID3 metadata alongside the Source ID (SID) extracted from the PCM watermark. (required)
   */
  public void setDistributorId(String distributorId) {
    this.distributorId = distributorId;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NielsenWatermarkingConfiguration nielsenWatermarkingConfiguration = (NielsenWatermarkingConfiguration) o;
    return Objects.equals(this.pcmToId3TaggingEnabled, nielsenWatermarkingConfiguration.pcmToId3TaggingEnabled) &&
        Objects.equals(this.distributorId, nielsenWatermarkingConfiguration.distributorId) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pcmToId3TaggingEnabled, distributorId, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NielsenWatermarkingConfiguration {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    pcmToId3TaggingEnabled: ").append(toIndentedString(pcmToId3TaggingEnabled)).append("\n");
    sb.append("    distributorId: ").append(toIndentedString(distributorId)).append("\n");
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

