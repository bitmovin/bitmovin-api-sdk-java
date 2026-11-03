package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * A song identified in the video credits. Retains its original values in language-specific results.
 */

public class Song {
  @JsonProperty("name")
  private String name;

  @JsonProperty("artist")
  private String artist;


  /**
   * Song title extracted from the credit text.
   * @return name
   */
  public String getName() {
    return name;
  }

  /**
   * Song title extracted from the credit text.
   *
   * @param name
   *        Song title extracted from the credit text.
   */
  public void setName(String name) {
    this.name = name;
  }


  /**
   * Artist associated with the song in the credit text.
   * @return artist
   */
  public String getArtist() {
    return artist;
  }

  /**
   * Artist associated with the song in the credit text.
   *
   * @param artist
   *        Artist associated with the song in the credit text.
   */
  public void setArtist(String artist) {
    this.artist = artist;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Song song = (Song) o;
    return Objects.equals(this.name, song.name) &&
        Objects.equals(this.artist, song.artist);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, artist);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Song {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    artist: ").append(toIndentedString(artist)).append("\n");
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

