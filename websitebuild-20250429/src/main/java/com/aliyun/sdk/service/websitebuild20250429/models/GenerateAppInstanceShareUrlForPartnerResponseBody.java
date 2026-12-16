// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link GenerateAppInstanceShareUrlForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>GenerateAppInstanceShareUrlForPartnerResponseBody</p>
 */
public class GenerateAppInstanceShareUrlForPartnerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GenerateAppInstanceShareUrlForPartnerResponseBody(Builder builder) {
        this.module = builder.module;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateAppInstanceShareUrlForPartnerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Module module; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GenerateAppInstanceShareUrlForPartnerResponseBody model) {
            this.module = model.module;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The build status, original publish order ID, and conditionally returned share result of the PC share preview.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The unique identifier of the current OpenAPI request, which is used to troubleshoot the call result.</p>
         * 
         * <strong>example:</strong>
         * <p>4F795B1E-6214-4B2F-8D98-308C1CD0A6DA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBody build() {
            return new GenerateAppInstanceShareUrlForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GenerateAppInstanceShareUrlForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>GenerateAppInstanceShareUrlForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private Long expireTime;

        @com.aliyun.core.annotation.NameInMap("FailureReason")
        private String failureReason;

        @com.aliyun.core.annotation.NameInMap("PublishOrderId")
        private Long publishOrderId;

        @com.aliyun.core.annotation.NameInMap("ShareUrl")
        private String shareUrl;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TempShortUrl")
        private String tempShortUrl;

        private Module(Builder builder) {
            this.expireTime = builder.expireTime;
            this.failureReason = builder.failureReason;
            this.publishOrderId = builder.publishOrderId;
            this.shareUrl = builder.shareUrl;
            this.status = builder.status;
            this.tempShortUrl = builder.tempShortUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return expireTime
         */
        public Long getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return failureReason
         */
        public String getFailureReason() {
            return this.failureReason;
        }

        /**
         * @return publishOrderId
         */
        public Long getPublishOrderId() {
            return this.publishOrderId;
        }

        /**
         * @return shareUrl
         */
        public String getShareUrl() {
            return this.shareUrl;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tempShortUrl
         */
        public String getTempShortUrl() {
            return this.tempShortUrl;
        }

        public static final class Builder {
            private Long expireTime; 
            private String failureReason; 
            private Long publishOrderId; 
            private String shareUrl; 
            private String status; 
            private String tempShortUrl; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.expireTime = model.expireTime;
                this.failureReason = model.failureReason;
                this.publishOrderId = model.publishOrderId;
                this.shareUrl = model.shareUrl;
                this.status = model.status;
                this.tempShortUrl = model.tempShortUrl;
            } 

            /**
             * <p>Returned only when the status is READY. The expiration time of the share URL, which is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797436800000</p>
             */
            public Builder expireTime(Long expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The build failure description returned when the status is FAILED. You can use this description to provide feedback to the customer about the failure.</p>
             * 
             * <strong>example:</strong>
             * <p>The current preview build failed. Generate the share preview again</p>
             */
            public Builder failureReason(String failureReason) {
                this.failureReason = failureReason;
                return this;
            }

            /**
             * <p>The publish order ID of the current PC preview. Use this ID and the BizId of the same site to continue querying during the build process.</p>
             * 
             * <strong>example:</strong>
             * <p>801234567890123456</p>
             */
            public Builder publishOrderId(Long publishOrderId) {
                this.publishOrderId = publishOrderId;
                return this;
            }

            /**
             * <p>Returned only when the status is READY. The complete PC build preview URL that contains the access token. Protect the access URL and token, and do not write them to logs.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://preview.example.com/build/801234567890123456?token=demo-only">https://preview.example.com/build/801234567890123456?token=demo-only</a></p>
             */
            public Builder shareUrl(String shareUrl) {
                this.shareUrl = shareUrl;
                return this;
            }

            /**
             * <p>The build status. PUBLISHING indicates that the build is still in progress and you should continue to query by using the original ID. READY indicates that the preview is ready to be shared. FAILED indicates that the current build failed and you can read FailureReason for details.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Returned only when the status is READY. The temporary share short URL that points to the same build preview.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://share.example.com/p/7qQ92mn">https://share.example.com/p/7qQ92mn</a></p>
             */
            public Builder tempShortUrl(String tempShortUrl) {
                this.tempShortUrl = tempShortUrl;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
