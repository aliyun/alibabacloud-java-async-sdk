// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mhub20170825.models;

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
 * {@link QueryAppSecurityInfoResponseBody} extends {@link TeaModel}
 *
 * <p>QueryAppSecurityInfoResponseBody</p>
 */
public class QueryAppSecurityInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppSecurityInfo")
    private AppSecurityInfo appSecurityInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryAppSecurityInfoResponseBody(Builder builder) {
        this.appSecurityInfo = builder.appSecurityInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryAppSecurityInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appSecurityInfo
     */
    public AppSecurityInfo getAppSecurityInfo() {
        return this.appSecurityInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AppSecurityInfo appSecurityInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryAppSecurityInfoResponseBody model) {
            this.appSecurityInfo = model.appSecurityInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The security information of the application.</p>
         */
        public Builder appSecurityInfo(AppSecurityInfo appSecurityInfo) {
            this.appSecurityInfo = appSecurityInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>126D4DDD-05A5-49B1-B18C-39C4A929BFB2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryAppSecurityInfoResponseBody build() {
            return new QueryAppSecurityInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryAppSecurityInfoResponseBody} extends {@link TeaModel}
     *
     * <p>QueryAppSecurityInfoResponseBody</p>
     */
    public static class ExtConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TlogRsaSecret")
        private String tlogRsaSecret;

        private ExtConfig(Builder builder) {
            this.tlogRsaSecret = builder.tlogRsaSecret;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExtConfig create() {
            return builder().build();
        }

        /**
         * @return tlogRsaSecret
         */
        public String getTlogRsaSecret() {
            return this.tlogRsaSecret;
        }

        public static final class Builder {
            private String tlogRsaSecret; 

            private Builder() {
            } 

            private Builder(ExtConfig model) {
                this.tlogRsaSecret = model.tlogRsaSecret;
            } 

            /**
             * <p>The RSA public key used by the remote log service for log encryption.</p>
             * 
             * <strong>example:</strong>
             * <p>MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCoWtUqVpUj0ked9Gs+nM9cem2TKoW4hARfuUX3L2vH3mMaMLPkWpEhJeKBoxBaE6p5JFICOPfFuVNDrpdyEmzYj62+gI54MLi2efh2iz/Y+MhrhpjD40Yyk8rChwDwVv4HL8S04W4v1kh+dKHmHc8Pns2+aPdsdB4TPjSGjhiwhQIDAQAB</p>
             */
            public Builder tlogRsaSecret(String tlogRsaSecret) {
                this.tlogRsaSecret = tlogRsaSecret;
                return this;
            }

            public ExtConfig build() {
                return new ExtConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryAppSecurityInfoResponseBody} extends {@link TeaModel}
     *
     * <p>QueryAppSecurityInfoResponseBody</p>
     */
    public static class AppSecurityInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppKey")
        private String appKey;

        @com.aliyun.core.annotation.NameInMap("AppSecret")
        private String appSecret;

        @com.aliyun.core.annotation.NameInMap("ExtConfig")
        private ExtConfig extConfig;

        private AppSecurityInfo(Builder builder) {
            this.appKey = builder.appKey;
            this.appSecret = builder.appSecret;
            this.extConfig = builder.extConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AppSecurityInfo create() {
            return builder().build();
        }

        /**
         * @return appKey
         */
        public String getAppKey() {
            return this.appKey;
        }

        /**
         * @return appSecret
         */
        public String getAppSecret() {
            return this.appSecret;
        }

        /**
         * @return extConfig
         */
        public ExtConfig getExtConfig() {
            return this.extConfig;
        }

        public static final class Builder {
            private String appKey; 
            private String appSecret; 
            private ExtConfig extConfig; 

            private Builder() {
            } 

            private Builder(AppSecurityInfo model) {
                this.appKey = model.appKey;
                this.appSecret = model.appSecret;
                this.extConfig = model.extConfig;
            } 

            /**
             * <p>The AppKey of the application, which uniquely identifies the application.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder appKey(String appKey) {
                this.appKey = appKey;
                return this;
            }

            /**
             * <p>The AppSecret of the application, which is used for signature authentication in API requests.</p>
             * 
             * <strong>example:</strong>
             * <p>abc123abc123</p>
             */
            public Builder appSecret(String appSecret) {
                this.appSecret = appSecret;
                return this;
            }

            /**
             * <p>The extended security configuration information of the application.</p>
             */
            public Builder extConfig(ExtConfig extConfig) {
                this.extConfig = extConfig;
                return this;
            }

            public AppSecurityInfo build() {
                return new AppSecurityInfo(this);
            } 

        } 

    }
}
