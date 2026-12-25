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
 * {@link GetRemoteConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetRemoteConfigResponseBody</p>
 */
public class GetRemoteConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RemoteConfig")
    private RemoteConfig remoteConfig;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetRemoteConfigResponseBody(Builder builder) {
        this.remoteConfig = builder.remoteConfig;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRemoteConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return remoteConfig
     */
    public RemoteConfig getRemoteConfig() {
        return this.remoteConfig;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private RemoteConfig remoteConfig; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetRemoteConfigResponseBody model) {
            this.remoteConfig = model.remoteConfig;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The resource type, query conditions, and query results.</p>
         */
        public Builder remoteConfig(RemoteConfig remoteConfig) {
            this.remoteConfig = remoteConfig;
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

        public GetRemoteConfigResponseBody build() {
            return new GetRemoteConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetRemoteConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetRemoteConfigResponseBody</p>
     */
    public static class RemoteConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RemoteConfigParameter")
        private String remoteConfigParameter;

        @com.aliyun.core.annotation.NameInMap("RemoteConfigResult")
        private String remoteConfigResult;

        @com.aliyun.core.annotation.NameInMap("RemoteConfigType")
        private String remoteConfigType;

        private RemoteConfig(Builder builder) {
            this.remoteConfigParameter = builder.remoteConfigParameter;
            this.remoteConfigResult = builder.remoteConfigResult;
            this.remoteConfigType = builder.remoteConfigType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RemoteConfig create() {
            return builder().build();
        }

        /**
         * @return remoteConfigParameter
         */
        public String getRemoteConfigParameter() {
            return this.remoteConfigParameter;
        }

        /**
         * @return remoteConfigResult
         */
        public String getRemoteConfigResult() {
            return this.remoteConfigResult;
        }

        /**
         * @return remoteConfigType
         */
        public String getRemoteConfigType() {
            return this.remoteConfigType;
        }

        public static final class Builder {
            private String remoteConfigParameter; 
            private String remoteConfigResult; 
            private String remoteConfigType; 

            private Builder() {
            } 

            private Builder(RemoteConfig model) {
                this.remoteConfigParameter = model.remoteConfigParameter;
                this.remoteConfigResult = model.remoteConfigResult;
                this.remoteConfigType = model.remoteConfigType;
            } 

            /**
             * <p>The resource query conditions specified in the request, in the format of a JSON object string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
             */
            public Builder remoteConfigParameter(String remoteConfigParameter) {
                this.remoteConfigParameter = remoteConfigParameter;
                return this;
            }

            /**
             * <p>The JSON string of the query result. The content depends on the resource type. For example, when you query oss_buckets, an array of bucket names is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example-bucket-a&quot;,&quot;example-bucket-b&quot;]</p>
             */
            public Builder remoteConfigResult(String remoteConfigResult) {
                this.remoteConfigResult = remoteConfigResult;
                return this;
            }

            /**
             * <p>The type of resource queried in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>oss_buckets</p>
             */
            public Builder remoteConfigType(String remoteConfigType) {
                this.remoteConfigType = remoteConfigType;
                return this;
            }

            public RemoteConfig build() {
                return new RemoteConfig(this);
            } 

        } 

    }
}
