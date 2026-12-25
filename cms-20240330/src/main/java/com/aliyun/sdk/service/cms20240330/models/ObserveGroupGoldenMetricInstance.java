// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ObserveGroupGoldenMetricInstance} extends {@link TeaModel}
 *
 * <p>ObserveGroupGoldenMetricInstance</p>
 */
public class ObserveGroupGoldenMetricInstance extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("identityField")
    private String identityField;

    @com.aliyun.core.annotation.NameInMap("key")
    private String key;

    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.NameInMap("value")
    private Double value;

    private ObserveGroupGoldenMetricInstance(Builder builder) {
        this.identityField = builder.identityField;
        this.key = builder.key;
        this.region = builder.region;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObserveGroupGoldenMetricInstance create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return identityField
     */
    public String getIdentityField() {
        return this.identityField;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return value
     */
    public Double getValue() {
        return this.value;
    }

    public static final class Builder {
        private String identityField; 
        private String key; 
        private String region; 
        private Double value; 

        private Builder() {
        } 

        private Builder(ObserveGroupGoldenMetricInstance model) {
            this.identityField = model.identityField;
            this.key = model.key;
            this.region = model.region;
            this.value = model.value;
        } 

        /**
         * <p>实体标识字段。</p>
         */
        public Builder identityField(String identityField) {
            this.identityField = identityField;
            return this;
        }

        /**
         * <p>实体键。</p>
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <p>资源地域。</p>
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * <p>样本值。</p>
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        public ObserveGroupGoldenMetricInstance build() {
            return new ObserveGroupGoldenMetricInstance(this);
        } 

    } 

}
