package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.Person;
import com.bitmovin.api.sdk.model.Song;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Credits
 */

public class Credits {
  @JsonProperty("persons")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Person> persons = new ArrayList<Person>();

  @JsonProperty("songs")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Song> songs = new ArrayList<Song>();

  @JsonProperty("copyright")
  private String copyright;


  public Credits addPersonsItem(Person personsItem) {
    this.persons.add(personsItem);
    return this;
  }

  /**
   * Selected people identified in the video credits.
   * @return persons
   */
  public List<Person> getPersons() {
    return persons;
  }

  /**
   * Selected people identified in the video credits.
   *
   * @param persons
   *        Selected people identified in the video credits.
   */
  public void setPersons(List<Person> persons) {
    this.persons = persons;
  }


  public Credits addSongsItem(Song songsItem) {
    this.songs.add(songsItem);
    return this;
  }

  /**
   * Songs extracted from recognized credit text, such as opening, ending or insert songs. This is not a list of all music heard in the video.
   * @return songs
   */
  public List<Song> getSongs() {
    return songs;
  }

  /**
   * Songs extracted from recognized credit text, such as opening, ending or insert songs. This is not a list of all music heard in the video.
   *
   * @param songs
   *        Songs extracted from recognized credit text, such as opening, ending or insert songs. This is not a list of all music heard in the video.
   */
  public void setSongs(List<Song> songs) {
    this.songs = songs;
  }


  /**
   * Production copyright year extracted from on-screen credits. Empty, null or omitted when unavailable. This is not the full copyright notice or a determination of rights or licensing. Retains its original value in language-specific results.
   * @return copyright
   */
  public String getCopyright() {
    return copyright;
  }

  /**
   * Production copyright year extracted from on-screen credits. Empty, null or omitted when unavailable. This is not the full copyright notice or a determination of rights or licensing. Retains its original value in language-specific results.
   *
   * @param copyright
   *        Production copyright year extracted from on-screen credits. Empty, null or omitted when unavailable. This is not the full copyright notice or a determination of rights or licensing. Retains its original value in language-specific results.
   */
  public void setCopyright(String copyright) {
    this.copyright = copyright;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Credits credits = (Credits) o;
    return Objects.equals(this.persons, credits.persons) &&
        Objects.equals(this.songs, credits.songs) &&
        Objects.equals(this.copyright, credits.copyright);
  }

  @Override
  public int hashCode() {
    return Objects.hash(persons, songs, copyright);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Credits {\n");
    
    sb.append("    persons: ").append(toIndentedString(persons)).append("\n");
    sb.append("    songs: ").append(toIndentedString(songs)).append("\n");
    sb.append("    copyright: ").append(toIndentedString(copyright)).append("\n");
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

