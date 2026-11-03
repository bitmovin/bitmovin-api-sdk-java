package com.bitmovin.api.sdk.model;

import java.util.Objects;
import java.util.Arrays;
import com.bitmovin.api.sdk.model.Character;
import com.bitmovin.api.sdk.model.SceneDynamics;
import com.bitmovin.api.sdk.model.SceneObject;
import com.bitmovin.api.sdk.model.Setting;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Content
 */

public class Content {
  @JsonProperty("characters")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Character> characters = new ArrayList<Character>();

  @JsonProperty("objects")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<SceneObject> objects = new ArrayList<SceneObject>();

  @JsonProperty("settings")
  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private List<Setting> settings = new ArrayList<Setting>();

  @JsonProperty("dynamics")
  private SceneDynamics dynamics;


  public Content addCharactersItem(Character charactersItem) {
    this.characters.add(charactersItem);
    return this;
  }

  /**
   * Selected people or characters described in this scene. An empty or omitted list can mean that no characters were identified or that character descriptions were unavailable. (required)
   * @return characters
   */
  public List<Character> getCharacters() {
    return characters;
  }

  /**
   * Selected people or characters described in this scene. An empty or omitted list can mean that no characters were identified or that character descriptions were unavailable. (required)
   *
   * @param characters
   *        Selected people or characters described in this scene. An empty or omitted list can mean that no characters were identified or that character descriptions were unavailable. (required)
   */
  public void setCharacters(List<Character> characters) {
    this.characters = characters;
  }


  public Content addObjectsItem(SceneObject objectsItem) {
    this.objects.add(objectsItem);
    return this;
  }

  /**
   * Selected notable objects described in this scene; not an exhaustive object inventory. (required)
   * @return objects
   */
  public List<SceneObject> getObjects() {
    return objects;
  }

  /**
   * Selected notable objects described in this scene; not an exhaustive object inventory. (required)
   *
   * @param objects
   *        Selected notable objects described in this scene; not an exhaustive object inventory. (required)
   */
  public void setObjects(List<SceneObject> objects) {
    this.objects = objects;
  }


  public Content addSettingsItem(Setting settingsItem) {
    this.settings.add(settingsItem);
    return this;
  }

  /**
   * Places and environmental conditions described in this scene. More than one setting can be reported. (required)
   * @return settings
   */
  public List<Setting> getSettings() {
    return settings;
  }

  /**
   * Places and environmental conditions described in this scene. More than one setting can be reported. (required)
   *
   * @param settings
   *        Places and environmental conditions described in this scene. More than one setting can be reported. (required)
   */
  public void setSettings(List<Setting> settings) {
    this.settings = settings;
  }


  /**
   * Narrative dynamics of this scene.
   * @return dynamics
   */
  public SceneDynamics getDynamics() {
    return dynamics;
  }

  /**
   * Narrative dynamics of this scene.
   *
   * @param dynamics
   *        Narrative dynamics of this scene.
   */
  public void setDynamics(SceneDynamics dynamics) {
    this.dynamics = dynamics;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Content content = (Content) o;
    return Objects.equals(this.characters, content.characters) &&
        Objects.equals(this.objects, content.objects) &&
        Objects.equals(this.settings, content.settings) &&
        Objects.equals(this.dynamics, content.dynamics);
  }

  @Override
  public int hashCode() {
    return Objects.hash(characters, objects, settings, dynamics);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Content {\n");
    
    sb.append("    characters: ").append(toIndentedString(characters)).append("\n");
    sb.append("    objects: ").append(toIndentedString(objects)).append("\n");
    sb.append("    settings: ").append(toIndentedString(settings)).append("\n");
    sb.append("    dynamics: ").append(toIndentedString(dynamics)).append("\n");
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

