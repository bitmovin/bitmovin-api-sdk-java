package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.InputStream;
import com.bitmovin.api.sdk.model.StreamSelectionMode;
import java.util.Date;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * **BETA:** HDR10+ support is a beta feature. Hdr10PlusInputStream bundles an input video with a JSON file containing HDR10+ metadata. 
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type", visible = false, defaultImpl = Hdr10PlusInputStream.class)
public class Hdr10PlusInputStream extends InputStream {
  @JsonProperty("inputId")
  private String inputId;

  @JsonProperty("videoInputPath")
  private String videoInputPath;

  @JsonProperty("metadataInputPath")
  private String metadataInputPath;

  @JsonProperty("selectionMode")
  private StreamSelectionMode selectionMode;

  @JsonProperty("position")
  private Integer position;


  /**
   * Id of input (required)
   * @return inputId
   */
  public String getInputId() {
    return inputId;
  }

  /**
   * Id of input (required)
   *
   * @param inputId
   *        Id of input (required)
   */
  public void setInputId(String inputId) {
    this.inputId = inputId;
  }


  /**
   * Path to the HDR10 input video file. (required)
   * @return videoInputPath
   */
  public String getVideoInputPath() {
    return videoInputPath;
  }

  /**
   * Path to the HDR10 input video file. (required)
   *
   * @param videoInputPath
   *        Path to the HDR10 input video file. (required)
   */
  public void setVideoInputPath(String videoInputPath) {
    this.videoInputPath = videoInputPath;
  }


  /**
   * Path to the HDR10+ JSON metadata file. (required)
   * @return metadataInputPath
   */
  public String getMetadataInputPath() {
    return metadataInputPath;
  }

  /**
   * Path to the HDR10+ JSON metadata file. (required)
   *
   * @param metadataInputPath
   *        Path to the HDR10+ JSON metadata file. (required)
   */
  public void setMetadataInputPath(String metadataInputPath) {
    this.metadataInputPath = metadataInputPath;
  }


  /**
   * Specifies the strategy for selecting a video stream from the input file. Only AUTO, POSITION_ABSOLUTE and VIDEO_RELATIVE are supported.
   * @return selectionMode
   */
  public StreamSelectionMode getSelectionMode() {
    return selectionMode;
  }

  /**
   * Specifies the strategy for selecting a video stream from the input file. Only AUTO, POSITION_ABSOLUTE and VIDEO_RELATIVE are supported.
   *
   * @param selectionMode
   *        Specifies the strategy for selecting a video stream from the input file. Only AUTO, POSITION_ABSOLUTE and VIDEO_RELATIVE are supported.
   */
  public void setSelectionMode(StreamSelectionMode selectionMode) {
    this.selectionMode = selectionMode;
  }


  /**
   * Position of the video stream to be selected from the input file (zero-based). Must not be set in combination with selectionMode &#39;AUTO&#39;, defaults to 0 for any other selectionMode. Only used with selectionMode POSITION_ABSOLUTE and VIDEO_RELATIVE.
   * minimum: 0
   * @return position
   */
  public Integer getPosition() {
    return position;
  }

  /**
   * Position of the video stream to be selected from the input file (zero-based). Must not be set in combination with selectionMode &#39;AUTO&#39;, defaults to 0 for any other selectionMode. Only used with selectionMode POSITION_ABSOLUTE and VIDEO_RELATIVE.
   * minimum: 0
   *
   * @param position
   *        Position of the video stream to be selected from the input file (zero-based). Must not be set in combination with selectionMode &#39;AUTO&#39;, defaults to 0 for any other selectionMode. Only used with selectionMode POSITION_ABSOLUTE and VIDEO_RELATIVE.
   *        minimum: 0
   */
  public void setPosition(Integer position) {
    this.position = position;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Hdr10PlusInputStream hdr10PlusInputStream = (Hdr10PlusInputStream) o;
    return Objects.equals(this.inputId, hdr10PlusInputStream.inputId) &&
        Objects.equals(this.videoInputPath, hdr10PlusInputStream.videoInputPath) &&
        Objects.equals(this.metadataInputPath, hdr10PlusInputStream.metadataInputPath) &&
        Objects.equals(this.selectionMode, hdr10PlusInputStream.selectionMode) &&
        Objects.equals(this.position, hdr10PlusInputStream.position) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inputId, videoInputPath, metadataInputPath, selectionMode, position, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Hdr10PlusInputStream {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    inputId: ").append(toIndentedString(inputId)).append("\n");
    sb.append("    videoInputPath: ").append(toIndentedString(videoInputPath)).append("\n");
    sb.append("    metadataInputPath: ").append(toIndentedString(metadataInputPath)).append("\n");
    sb.append("    selectionMode: ").append(toIndentedString(selectionMode)).append("\n");
    sb.append("    position: ").append(toIndentedString(position)).append("\n");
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

