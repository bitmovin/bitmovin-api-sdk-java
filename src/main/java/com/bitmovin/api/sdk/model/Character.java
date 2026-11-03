package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.CharacterAppearance;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Character
 */

public class Character {
  @JsonProperty("characterAppearance")
  private CharacterAppearance characterAppearance;

  @JsonProperty("name")
  private String name;

  @JsonProperty("playedBy")
  private String playedBy;

  @JsonProperty("description")
  private String description;


  /**
   * Description of the character&#39;s visible appearance.
   * @return characterAppearance
   */
  public CharacterAppearance getCharacterAppearance() {
    return characterAppearance;
  }

  /**
   * Description of the character&#39;s visible appearance.
   *
   * @param characterAppearance
   *        Description of the character&#39;s visible appearance.
   */
  public void setCharacterAppearance(CharacterAppearance characterAppearance) {
    this.characterAppearance = characterAppearance;
  }


  /**
   * Name assigned to the character when identified. Can be null or an empty string, even when a summary names the person.
   * @return name
   */
  public String getName() {
    return name;
  }

  /**
   * Name assigned to the character when identified. Can be null or an empty string, even when a summary names the person.
   *
   * @param name
   *        Name assigned to the character when identified. Can be null or an empty string, even when a summary names the person.
   */
  public void setName(String name) {
    this.name = name;
  }


  /**
   * Name of the performer credited for the resolved character role when uniquely matched. Can be null or an empty string when identity or the role-to-performer match is unresolved. Retains its original value in language-specific results.
   * @return playedBy
   */
  public String getPlayedBy() {
    return playedBy;
  }

  /**
   * Name of the performer credited for the resolved character role when uniquely matched. Can be null or an empty string when identity or the role-to-performer match is unresolved. Retains its original value in language-specific results.
   *
   * @param playedBy
   *        Name of the performer credited for the resolved character role when uniquely matched. Can be null or an empty string when identity or the role-to-performer match is unresolved. Retains its original value in language-specific results.
   */
  public void setPlayedBy(String playedBy) {
    this.playedBy = playedBy;
  }


  /**
   * Free-text description of the character and their role or actions in this scene.
   * @return description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Free-text description of the character and their role or actions in this scene.
   *
   * @param description
   *        Free-text description of the character and their role or actions in this scene.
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
    Character character = (Character) o;
    return Objects.equals(this.characterAppearance, character.characterAppearance) &&
        Objects.equals(this.name, character.name) &&
        Objects.equals(this.playedBy, character.playedBy) &&
        Objects.equals(this.description, character.description);
  }

  @Override
  public int hashCode() {
    return Objects.hash(characterAppearance, name, playedBy, description);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Character {\n");
    
    sb.append("    characterAppearance: ").append(toIndentedString(characterAppearance)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    playedBy: ").append(toIndentedString(playedBy)).append("\n");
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

