// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sfmmultimodalapp20250909.models;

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
 * {@link AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue} extends {@link TeaModel}
 *
 * <p>AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue</p>
 */
public class AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue(Builder builder) {
        this.description = builder.description;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String description; 
        private String type; 

        private Builder() {
        } 

        private Builder(AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue model) {
            this.description = model.description;
            this.type = model.type;
        } 

        /**
         * Description.
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Type.
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue build() {
            return new AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue(this);
        } 

    } 

}
