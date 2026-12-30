// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622.models;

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
 * {@link GetSubtitleUploadCredentialResponseBody} extends {@link TeaModel}
 *
 * <p>GetSubtitleUploadCredentialResponseBody</p>
 */
public class GetSubtitleUploadCredentialResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetSubtitleUploadCredentialResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSubtitleUploadCredentialResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetSubtitleUploadCredentialResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The return code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The return message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9F80A58B-DFBA-55A1-B9D2-819B32904127</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetSubtitleUploadCredentialResponseBody build() {
            return new GetSubtitleUploadCredentialResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSubtitleUploadCredentialResponseBody} extends {@link TeaModel}
     *
     * <p>GetSubtitleUploadCredentialResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dir")
        private String dir;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private Long expireTime;

        @com.aliyun.core.annotation.NameInMap("Host")
        private String host;

        @com.aliyun.core.annotation.NameInMap("ObjectKey")
        private String objectKey;

        @com.aliyun.core.annotation.NameInMap("OssCredential")
        private String ossCredential;

        @com.aliyun.core.annotation.NameInMap("OssDate")
        private String ossDate;

        @com.aliyun.core.annotation.NameInMap("OssSignatureVersion")
        private String ossSignatureVersion;

        @com.aliyun.core.annotation.NameInMap("Policy")
        private String policy;

        @com.aliyun.core.annotation.NameInMap("SecurityToken")
        private String securityToken;

        @com.aliyun.core.annotation.NameInMap("Signature")
        private String signature;

        private Data(Builder builder) {
            this.dir = builder.dir;
            this.expireTime = builder.expireTime;
            this.host = builder.host;
            this.objectKey = builder.objectKey;
            this.ossCredential = builder.ossCredential;
            this.ossDate = builder.ossDate;
            this.ossSignatureVersion = builder.ossSignatureVersion;
            this.policy = builder.policy;
            this.securityToken = builder.securityToken;
            this.signature = builder.signature;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return dir
         */
        public String getDir() {
            return this.dir;
        }

        /**
         * @return expireTime
         */
        public Long getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return host
         */
        public String getHost() {
            return this.host;
        }

        /**
         * @return objectKey
         */
        public String getObjectKey() {
            return this.objectKey;
        }

        /**
         * @return ossCredential
         */
        public String getOssCredential() {
            return this.ossCredential;
        }

        /**
         * @return ossDate
         */
        public String getOssDate() {
            return this.ossDate;
        }

        /**
         * @return ossSignatureVersion
         */
        public String getOssSignatureVersion() {
            return this.ossSignatureVersion;
        }

        /**
         * @return policy
         */
        public String getPolicy() {
            return this.policy;
        }

        /**
         * @return securityToken
         */
        public String getSecurityToken() {
            return this.securityToken;
        }

        /**
         * @return signature
         */
        public String getSignature() {
            return this.signature;
        }

        public static final class Builder {
            private String dir; 
            private Long expireTime; 
            private String host; 
            private String objectKey; 
            private String ossCredential; 
            private String ossDate; 
            private String ossSignatureVersion; 
            private String policy; 
            private String securityToken; 
            private String signature; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.dir = model.dir;
                this.expireTime = model.expireTime;
                this.host = model.host;
                this.objectKey = model.objectKey;
                this.ossCredential = model.ossCredential;
                this.ossDate = model.ossDate;
                this.ossSignatureVersion = model.ossSignatureVersion;
                this.policy = model.policy;
                this.securityToken = model.securityToken;
                this.signature = model.signature;
            } 

            /**
             * <p>The folder.</p>
             */
            public Builder dir(String dir) {
                this.dir = dir;
                return this;
            }

            /**
             * <p>The expiration time in UNIX seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1798561480</p>
             */
            public Builder expireTime(Long expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The upload endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com">https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com</a></p>
             */
            public Builder host(String host) {
                this.host = host;
                return this;
            }

            /**
             * <p>The object key used for uploading.</p>
             */
            public Builder objectKey(String objectKey) {
                this.objectKey = objectKey;
                return this;
            }

            /**
             * <p>The credential scope.</p>
             * 
             * <strong>example:</strong>
             * <p>STS.jpiobVqGjSgca3as8LMSQspco/20261229/cn-zhangjiakou/oss/aliyun_v4_request</p>
             */
            public Builder ossCredential(String ossCredential) {
                this.ossCredential = ossCredential;
                return this;
            }

            /**
             * <p>The signature time.</p>
             * 
             * <strong>example:</strong>
             * <p>20261229T160940Z</p>
             */
            public Builder ossDate(String ossDate) {
                this.ossDate = ossDate;
                return this;
            }

            /**
             * <p>The signature version.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS4-HMAC-SHA256</p>
             */
            public Builder ossSignatureVersion(String ossSignatureVersion) {
                this.ossSignatureVersion = ossSignatureVersion;
                return this;
            }

            /**
             * <p>The upload policy.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJleHBpcmF0aW9uIjoiMjAyNi0xMi0yOVQxNjoyNDo0MC43MzRaIiwiY29uZGl0aW9ucyI6W3siYnVja2V0IjoiZ3RtLXRyYW5zbGF0ZS1zZXJ2aWNlLXByb2QifSx7Ingtb3NzLXNpZ25hdHVyZS12ZXJzaW9uIjoiT1NTNC1ITUFDLVNIQTI1NiJ9LHsieC1vc3MtY3JlZGVudGlhbCI6IlNUUy5qcGlvYlZxR2pTZ2NhM2FzOExNU1FzcGNvLzIwMjYxMjI5L2NuLXpoYW5namlha291L29zcy9hbGl5dW5fdjRfcmVxdWVzdCJ9LHsieC1vc3MtZGF0ZSI6IjIwMjYxMjI5VDE2MDk0MFoifSx7Ingtb3NzLXNlY3VyaXR5LXRva2VuIjoiQ0FJUzRBSjFxNkZ0NUIyeWZTaklpN1BjSk5qaW5KaEw1S1dJWXhYUWx6Z1pRZHg5bkxYSWpUejJJSGhNZjNGdEF1d2Z0L1UwbVdGVzdmb1NscnA2U0p0SVhsZUNadEY5NG94TjloMmdiNGZiNHpaa05uWEExTS9MSTNPYUxqS205dTJ3Q3J5TFliR3dVL09wYkUrKzVVMFg2TERtZERLa2NrVzRPSm1TOC9CT1pjZ1dXUS9LQmxndlJxMGhSRzFZcGRRZEtHSGFPTnUwTHhmdW1SQ3dOa2R6dlJkbWdtNE5nc2JXZ08va3MwT0MxQUNubXJkTS9kdXBlc0wwTVBNQlpza3ZENDJIdThWdGJiZkUzU0pxN0J4SHlieDdscVFzKzAyYzVvbkdXd1FLdjB6ZllyR0pvNE0wY0Y5akxxY21IdXRZdHZINmp2bHhwdUdXakludDFSZEdNS1JIWGo3WUFaeTYzZERZQ0hSdG0yZWN0MTJSMFIzdXBUUHZYdkdkMjJ0TUNmbnJLSnJJOTRkdkFHdlJHTTRSTzlETHE1NVdHZUZicnoycFAweXZ1ay9Zbi9TN0FTdUdFL1FFU1RhaFBUdjd0UVJjRHZzV0N5V01YOEVnQWZhK0dzZHVHb0FCckFQU21uNmM2Uzk3TlU4N3NVT0ZyVkUxYWxjZGpOdUhZQXAxUlpQeWg2YU11QnViaGlrQ0JFQVhFZndMakw2U0RLMXE4ZkZxSmx5VjVFOU5tV0RaY09ZVGZCMVhQNWZqcFdUNWVjRjkrZktva21JdFZGQlRvK2NZS0xBVHZ6ZTdpMEhNbkhwa0JIT2RxcUp5M3BqbW1Kd3RmOU4zdzZHMkJobUlocEZZZXRjZ0FBPT0ifSxbImNvbnRlbnQtbGVuZ3RoLXJhbmdlIiwxLDIwOTcxNTJdLFsiZXEiLCIkc3VjY2Vzc19hY3Rpb25fc3RhdHVzIiwiMjAwIl0sWyJlcSIsIiRrZXkiLCJ2aWRlby10cmFuc2xhdGUvY3VzdG9tLXN1YnRpdGxlLzY4NjQ1L3VwbG9hZC9zdWJ0aXRsZS5zcnQi****</p>
             */
            public Builder policy(String policy) {
                this.policy = policy;
                return this;
            }

            /**
             * <p>The security token.</p>
             * 
             * <strong>example:</strong>
             * <p>CAIS4AJ1q6Ft5B2yfSjIi7PcJNjinJhL5KWIYxXQlzgZQdx9nLXIjTz2IHhMf3FtAuwft/U0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb4zZkNnXA1M/LI3OaLjKm9u2wCryLYbGwU/OpbE++5U0X6LDmdDKkckW4OJmS8/BOZcgWWQ/KBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO/ks0OC1ACnmrdM/dupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs+02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnrKJrI94dvAGvRGM4RO9DLq55WGeFbrz2pP0yvuk/Yn/S7ASuGE/QESTahPTv7tQRcDvsWCyWMX8EgAfa+GsduGoABrAPSmn6c6S97NU87sUOFrVE1alcdjNuHYAp1RZPyh6aMuBubhikCBEAXEfwLjL6SDK1q8fFqJlyV5E9NmWDZcOYTfB1XP5fjpWT5ecF9+fKokmItVFBTo+cYKLATvze7i0HMnHpkBHOdqqJy3pjmmJwtf9N3w6G2BhmIhpFYetcg****</p>
             */
            public Builder securityToken(String securityToken) {
                this.securityToken = securityToken;
                return this;
            }

            /**
             * <p>The signature.</p>
             * 
             * <strong>example:</strong>
             * <p>4f43116fdd823b46f3f9972d2c448f87bbb61f8ed186897aaf737af38df4****</p>
             */
            public Builder signature(String signature) {
                this.signature = signature;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
