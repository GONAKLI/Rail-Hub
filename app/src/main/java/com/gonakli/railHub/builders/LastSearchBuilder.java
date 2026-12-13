package com.gonakli.railHub.builders;

import com.gonakli.railHub.Pojo_Classes.Input_Field_Last_Search_Structure;
import com.gonakli.railHub.stepInterface.lastSearch.buildStep;
import com.gonakli.railHub.stepInterface.lastSearch.fromCodeStep;
import com.gonakli.railHub.stepInterface.lastSearch.fromValueStep;
import com.gonakli.railHub.stepInterface.lastSearch.toCodeStep;
import com.gonakli.railHub.stepInterface.lastSearch.toValueStep;

public class LastSearchBuilder implements fromCodeStep, fromValueStep, toCodeStep, toValueStep, buildStep {

    private String fromCode;
    private String fromValue;
    private String toCode;
    private String toValue;

    private LastSearchBuilder() {
    }

    @Override
    public Input_Field_Last_Search_Structure build() {
        Input_Field_Last_Search_Structure lastSearchStructure = new Input_Field_Last_Search_Structure();
        lastSearchStructure.setFromCode(fromCode);
        lastSearchStructure.setFromValue(fromValue);
        lastSearchStructure.setToCode(toCode);
        lastSearchStructure.setToValue(toValue);
        return lastSearchStructure;
    }

    @Override
    public fromValueStep withFromCode(String fromCode) {
        this.fromCode = fromCode;
        return this;
    }

    @Override
    public toCodeStep withFromValue(String fromValue) {
        this.fromValue = fromValue;
        return this;
    }

    @Override
    public toValueStep withToCode(String toCode) {
        this.toCode = toCode;
        return this;
    }

    @Override
    public buildStep withToValue(String toValue) {
        this.toValue = toValue;
        return this;
    }

    public static fromCodeStep builder() {
        return new LastSearchBuilder();
    }
}
