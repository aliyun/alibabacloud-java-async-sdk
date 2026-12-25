// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link GetGlobalConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetGlobalConfigResponseBody</p>
 */
public class GetGlobalConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("GlobalConfig")
    private GlobalConfig globalConfig;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetGlobalConfigResponseBody(Builder builder) {
        this.globalConfig = builder.globalConfig;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGlobalConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return globalConfig
     */
    public GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private GlobalConfig globalConfig; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetGlobalConfigResponseBody model) {
            this.globalConfig = model.globalConfig;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The queried global configuration.</p>
         */
        public Builder globalConfig(GlobalConfig globalConfig) {
            this.globalConfig = globalConfig;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetGlobalConfigResponseBody build() {
            return new GetGlobalConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetGlobalConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetGlobalConfigResponseBody</p>
     */
    public static class GlobalConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GlobalConfigName")
        private String globalConfigName;

        @com.aliyun.core.annotation.NameInMap("GlobalConfigValue")
        private String globalConfigValue;

        private GlobalConfig(Builder builder) {
            this.globalConfigName = builder.globalConfigName;
            this.globalConfigValue = builder.globalConfigValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GlobalConfig create() {
            return builder().build();
        }

        /**
         * @return globalConfigName
         */
        public String getGlobalConfigName() {
            return this.globalConfigName;
        }

        /**
         * @return globalConfigValue
         */
        public String getGlobalConfigValue() {
            return this.globalConfigValue;
        }

        public static final class Builder {
            private String globalConfigName; 
            private String globalConfigValue; 

            private Builder() {
            } 

            private Builder(GlobalConfig model) {
                this.globalConfigName = model.globalConfigName;
                this.globalConfigValue = model.globalConfigValue;
            } 

            /**
             * <p>The name of the configuration item queried in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>observability_config</p>
             */
            public Builder globalConfigName(String globalConfigName) {
                this.globalConfigName = globalConfigName;
                return this;
            }

            /**
             * <p>The value of the configuration item. The observability configuration is returned as a JSON object string. This value may be empty if the configuration item does not have a corresponding value.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;observabilityEnabled&quot;:true,&quot;healthObservabilityEnabled&quot;:true,&quot;meteringObservabilityEnabled&quot;:false,&quot;observabilityTtl&quot;:30,&quot;observabilityLang&quot;:&quot;zh&quot;,&quot;observabilityRegionId&quot;:&quot;cn-hangzhou&quot;}</p>
             */
            public Builder globalConfigValue(String globalConfigValue) {
                this.globalConfigValue = globalConfigValue;
                return this;
            }

            public GlobalConfig build() {
                return new GlobalConfig(this);
            } 

        } 

    }
}
