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
 * {@link BasicResourceSettingSpec} extends {@link TeaModel}
 *
 * <p>BasicResourceSettingSpec</p>
 */
public class BasicResourceSettingSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("cpu")
    private Double cpu;

    @com.aliyun.core.annotation.NameInMap("memory")
    private String memory;

    private BasicResourceSettingSpec(Builder builder) {
        this.cpu = builder.cpu;
        this.memory = builder.memory;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BasicResourceSettingSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cpu
     */
    public Double getCpu() {
        return this.cpu;
    }

    /**
     * @return memory
     */
    public String getMemory() {
        return this.memory;
    }

    public static final class Builder {
        private Double cpu; 
        private String memory; 

        private Builder() {
        } 

        private Builder(BasicResourceSettingSpec model) {
            this.cpu = model.cpu;
            this.memory = model.memory;
        } 

        /**
         * <p>The number of CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        public Builder cpu(Double cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * <p>The memory size, in GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>4 GiB</p>
         */
        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        public BasicResourceSettingSpec build() {
            return new BasicResourceSettingSpec(this);
        } 

    } 

}
