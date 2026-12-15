// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomAnalysisParameter} extends {@link TeaModel}
 *
 * <p>CleanRoomAnalysisParameter</p>
 */
public class CleanRoomAnalysisParameter extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("defaultValue")
    private String defaultValue;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private CleanRoomAnalysisParameter(Builder builder) {
        this.defaultValue = builder.defaultValue;
        this.name = builder.name;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomAnalysisParameter create() {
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String defaultValue; 
        private String name; 
        private String type; 

        private Builder() {
        } 

        private Builder(CleanRoomAnalysisParameter model) {
            this.defaultValue = model.defaultValue;
            this.name = model.name;
            this.type = model.type;
        } 

        /**
         * <p>The default value of the parameter. This value is optional, can be up to 4,096 characters in length, and must meet the format requirements of the corresponding data type. If omitted, the parameter must be explicitly provided when running the analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder defaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        /**
         * <p>The parameter name. It must be unique within the same analysis and match the pattern [A-Za-z_][A-Za-z0-9_]{0,63}.</p>
         * 
         * <strong>example:</strong>
         * <p>min_count</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The data type of the parameter. Valid values: STRING, INT, BIGINT, DOUBLE, and BOOLEAN.</p>
         * 
         * <strong>example:</strong>
         * <p>INT</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public CleanRoomAnalysisParameter build() {
            return new CleanRoomAnalysisParameter(this);
        } 

    } 

}
