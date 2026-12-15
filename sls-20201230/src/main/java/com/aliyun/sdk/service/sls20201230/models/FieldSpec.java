// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link FieldSpec} extends {@link TeaModel}
 *
 * <p>FieldSpec</p>
 */
public class FieldSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("analysable")
    private Boolean analysable;

    @com.aliyun.core.annotation.NameInMap("data_format")
    private String dataFormat;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("display_name")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("filterable")
    private Boolean filterable;

    @com.aliyun.core.annotation.NameInMap("launch_stage")
    private String launchStage;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("orderable")
    private Boolean orderable;

    @com.aliyun.core.annotation.NameInMap("short_description")
    private String shortDescription;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("unit")
    private String unit;

    @com.aliyun.core.annotation.NameInMap("value_mapping")
    private java.util.Map<String, String> valueMapping;

    private FieldSpec(Builder builder) {
        this.analysable = builder.analysable;
        this.dataFormat = builder.dataFormat;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.filterable = builder.filterable;
        this.launchStage = builder.launchStage;
        this.name = builder.name;
        this.orderable = builder.orderable;
        this.shortDescription = builder.shortDescription;
        this.type = builder.type;
        this.unit = builder.unit;
        this.valueMapping = builder.valueMapping;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FieldSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analysable
     */
    public Boolean getAnalysable() {
        return this.analysable;
    }

    /**
     * @return dataFormat
     */
    public String getDataFormat() {
        return this.dataFormat;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return filterable
     */
    public Boolean getFilterable() {
        return this.filterable;
    }

    /**
     * @return launchStage
     */
    public String getLaunchStage() {
        return this.launchStage;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return orderable
     */
    public Boolean getOrderable() {
        return this.orderable;
    }

    /**
     * @return shortDescription
     */
    public String getShortDescription() {
        return this.shortDescription;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return unit
     */
    public String getUnit() {
        return this.unit;
    }

    /**
     * @return valueMapping
     */
    public java.util.Map<String, String> getValueMapping() {
        return this.valueMapping;
    }

    public static final class Builder {
        private Boolean analysable; 
        private String dataFormat; 
        private String description; 
        private String displayName; 
        private Boolean filterable; 
        private String launchStage; 
        private String name; 
        private Boolean orderable; 
        private String shortDescription; 
        private String type; 
        private String unit; 
        private java.util.Map<String, String> valueMapping; 

        private Builder() {
        } 

        private Builder(FieldSpec model) {
            this.analysable = model.analysable;
            this.dataFormat = model.dataFormat;
            this.description = model.description;
            this.displayName = model.displayName;
            this.filterable = model.filterable;
            this.launchStage = model.launchStage;
            this.name = model.name;
            this.orderable = model.orderable;
            this.shortDescription = model.shortDescription;
            this.type = model.type;
            this.unit = model.unit;
            this.valueMapping = model.valueMapping;
        } 

        /**
         * <p>Specifies whether the field is analyzable, indicating whether it can be used as a dimension column in a GROUP BY clause.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder analysable(Boolean analysable) {
            this.analysable = analysable;
            return this;
        }

        /**
         * <p>The formatting method for numerical or display values, such as KMB (thousands, millions, and billions), percent (percentage), ms, and dthms (hours:minutes:seconds).</p>
         * 
         * <strong>example:</strong>
         * <p>KMB</p>
         */
        public Builder dataFormat(String dataFormat) {
            this.dataFormat = dataFormat;
            return this;
        }

        /**
         * <p>The description of the business meaning of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Unique identifier of a transaction order</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The display name used for UI display. The value can contain Chinese characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Order number</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>Specifies whether the field is filterable, indicating whether it supports index-based filtering queries.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder filterable(Boolean filterable) {
            this.filterable = filterable;
            return this;
        }

        /**
         * <p>The launch stage of the field. Valid values: preview, beta, ga, and deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>ga</p>
         */
        public Builder launchStage(String launchStage) {
            this.launchStage = launchStage;
            return this;
        }

        /**
         * <p>The name of the field. The value must be formatted as lowercase alphanumeric characters and can include hyphens, underscores, and periods.</p>
         * 
         * <strong>example:</strong>
         * <p>order_id</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>Specifies whether the field is sortable.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder orderable(Boolean orderable) {
            this.orderable = orderable;
            return this;
        }

        /**
         * <p>The short description in a single sentence, used for compact display scenarios such as lists.</p>
         * 
         * <strong>example:</strong>
         * <p>Order number</p>
         */
        public Builder shortDescription(String shortDescription) {
            this.shortDescription = shortDescription;
            return this;
        }

        /**
         * <p>The type of the field. Valid values: string, integer, float, boolean, time, json_object, and json_array.</p>
         * 
         * <strong>example:</strong>
         * <p>string</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The unit of the field. This unit is used only for display purposes and is not automatically converted. For example, ms is not automatically converted to s.</p>
         * 
         * <strong>example:</strong>
         * <p>ms</p>
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        /**
         * <p>The enumeration value mapping. The key is the original value, and the value is the mapped semantic name. This is used to display the business meaning of enumeration values. For example, the value 1 of the status field is mapped to running.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;key&quot;: &quot;status &quot;,
         *     &quot;value&quot;: &quot;running&quot;
         * }</p>
         */
        public Builder valueMapping(java.util.Map<String, String> valueMapping) {
            this.valueMapping = valueMapping;
            return this;
        }

        public FieldSpec build() {
            return new FieldSpec(this);
        } 

    } 

}
