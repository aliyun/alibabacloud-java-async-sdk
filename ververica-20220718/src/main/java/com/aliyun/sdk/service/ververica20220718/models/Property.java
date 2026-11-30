// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link Property} extends {@link TeaModel}
 *
 * <p>Property</p>
 */
public class Property extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("defaultValue")
    private String defaultValue;

    @com.aliyun.core.annotation.NameInMap("definesFormat")
    private Boolean definesFormat;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("key")
    private String key;

    @com.aliyun.core.annotation.NameInMap("required")
    private Boolean required;

    @com.aliyun.core.annotation.NameInMap("sensitive")
    private Boolean sensitive;

    private Property(Builder builder) {
        this.defaultValue = builder.defaultValue;
        this.definesFormat = builder.definesFormat;
        this.description = builder.description;
        this.key = builder.key;
        this.required = builder.required;
        this.sensitive = builder.sensitive;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Property create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defaultValue
     */
    public String getDefaultValue() {
        return this.defaultValue;
    }

    /**
     * @return definesFormat
     */
    public Boolean getDefinesFormat() {
        return this.definesFormat;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return required
     */
    public Boolean getRequired() {
        return this.required;
    }

    /**
     * @return sensitive
     */
    public Boolean getSensitive() {
        return this.sensitive;
    }

    public static final class Builder {
        private String defaultValue; 
        private Boolean definesFormat; 
        private String description; 
        private String key; 
        private Boolean required; 
        private Boolean sensitive; 

        private Builder() {
        } 

        private Builder(Property model) {
            this.defaultValue = model.defaultValue;
            this.definesFormat = model.definesFormat;
            this.description = model.description;
            this.key = model.key;
            this.required = model.required;
            this.sensitive = model.sensitive;
        } 

        /**
         * <p>The default value of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        public Builder defaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        /**
         * <p>Indicates whether the format is defined.</p>
         * 
         * <strong>example:</strong>
         * <p>flase</p>
         */
        public Builder definesFormat(Boolean definesFormat) {
            this.definesFormat = definesFormat;
            return this;
        }

        /**
         * <p>The description of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>用户名</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the parameter key.</p>
         * 
         * <strong>example:</strong>
         * <p>username</p>
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <p>Indicates whether the parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder required(Boolean required) {
            this.required = required;
            return this;
        }

        /**
         * <p>Indiactes whether the data is sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder sensitive(Boolean sensitive) {
            this.sensitive = sensitive;
            return this;
        }

        public Property build() {
            return new Property(this);
        } 

    } 

}
