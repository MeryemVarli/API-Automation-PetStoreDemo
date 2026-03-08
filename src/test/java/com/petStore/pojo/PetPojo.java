package com.petStore.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties
public class PetPojo {

  private int id;

  private String name;

  private String status;

  private Category category;

  private List<Tags> tags;

  private List<String> photoUrls;












}
