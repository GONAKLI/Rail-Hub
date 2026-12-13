package com.gonakli.railHub.Pojo_Classes;

import com.gonakli.railHub.builders.LastSearchBuilder;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class Input_Field_Last_Search_Structure {
    private String fromCode;
    private String fromValue;
    private String toCode;
    private String toValue;
}
