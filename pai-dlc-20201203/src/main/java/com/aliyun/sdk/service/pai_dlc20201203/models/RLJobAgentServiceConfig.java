// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link RLJobAgentServiceConfig} extends {@link TeaModel}
 *
 * <p>RLJobAgentServiceConfig</p>
 */
public class RLJobAgentServiceConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Enable")
    private Boolean enable;

    @com.aliyun.core.annotation.NameInMap("Env")
    private java.util.List<RLJobAgentServiceEnvVar> env;

    private RLJobAgentServiceConfig(Builder builder) {
        this.enable = builder.enable;
        this.env = builder.env;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RLJobAgentServiceConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return env
     */
    public java.util.List<RLJobAgentServiceEnvVar> getEnv() {
        return this.env;
    }

    public static final class Builder {
        private Boolean enable; 
        private java.util.List<RLJobAgentServiceEnvVar> env; 

        private Builder() {
        } 

        private Builder(RLJobAgentServiceConfig model) {
            this.enable = model.enable;
            this.env = model.env;
        } 

        /**
         * <p>是否为作业开通伴生 AgentService，缺省 false</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enable(Boolean enable) {
            this.enable = enable;
            return this;
        }

        /**
         * <p>Name/Value 环境变量列表，不能覆盖平台保留变量。GetRLJob 对 E2B_API_KEY 和平台指定凭据项的 Value 返回 *，其他值保持不变；不保证所有自定义敏感值均会自动脱敏。</p>
         */
        public Builder env(java.util.List<RLJobAgentServiceEnvVar> env) {
            this.env = env;
            return this;
        }

        public RLJobAgentServiceConfig build() {
            return new RLJobAgentServiceConfig(this);
        } 

    } 

}
