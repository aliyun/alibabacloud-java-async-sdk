// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
 * {@link NonBlockingScheduleConfig} extends {@link TeaModel}
 *
 * <p>NonBlockingScheduleConfig</p>
 */
public class NonBlockingScheduleConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("EnabledBy")
    private String enabledBy;

    private NonBlockingScheduleConfig(Builder builder) {
        this.enabled = builder.enabled;
        this.enabledBy = builder.enabledBy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NonBlockingScheduleConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return enabledBy
     */
    public String getEnabledBy() {
        return this.enabledBy;
    }

    public static final class Builder {
        private Boolean enabled; 
        private String enabledBy; 

        private Builder() {
        } 

        private Builder(NonBlockingScheduleConfig model) {
            this.enabled = model.enabled;
            this.enabledBy = model.enabledBy;
        } 

        /**
         * Enabled.
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * EnabledBy.
         */
        public Builder enabledBy(String enabledBy) {
            this.enabledBy = enabledBy;
            return this;
        }

        public NonBlockingScheduleConfig build() {
            return new NonBlockingScheduleConfig(this);
        } 

    } 

}
