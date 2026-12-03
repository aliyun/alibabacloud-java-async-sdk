// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link CreateUploadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateUploadResponseBody</p>
 */
public class CreateUploadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateUploadResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUploadResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateUploadResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>请求的唯一标识，可用于定位本次调用。</p>
         * 
         * <strong>example:</strong>
         * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateUploadResponseBody build() {
            return new CreateUploadResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CreateUploadResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExpectedSha256")
        private String expectedSha256;

        @com.aliyun.core.annotation.NameInMap("ExpiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("FormFields")
        private java.util.Map<String, String> formFields;

        @com.aliyun.core.annotation.NameInMap("Headers")
        private java.util.Map<String, String> headers;

        @com.aliyun.core.annotation.NameInMap("Method")
        private String method;

        @com.aliyun.core.annotation.NameInMap("Purpose")
        private String purpose;

        @com.aliyun.core.annotation.NameInMap("RequiredSizeBytes")
        private Long requiredSizeBytes;

        @com.aliyun.core.annotation.NameInMap("UploadId")
        private String uploadId;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private Data(Builder builder) {
            this.expectedSha256 = builder.expectedSha256;
            this.expiresAt = builder.expiresAt;
            this.formFields = builder.formFields;
            this.headers = builder.headers;
            this.method = builder.method;
            this.purpose = builder.purpose;
            this.requiredSizeBytes = builder.requiredSizeBytes;
            this.uploadId = builder.uploadId;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return expectedSha256
         */
        public String getExpectedSha256() {
            return this.expectedSha256;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return formFields
         */
        public java.util.Map<String, String> getFormFields() {
            return this.formFields;
        }

        /**
         * @return headers
         */
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
        }

        /**
         * @return purpose
         */
        public String getPurpose() {
            return this.purpose;
        }

        /**
         * @return requiredSizeBytes
         */
        public Long getRequiredSizeBytes() {
            return this.requiredSizeBytes;
        }

        /**
         * @return uploadId
         */
        public String getUploadId() {
            return this.uploadId;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String expectedSha256; 
            private String expiresAt; 
            private java.util.Map<String, String> formFields; 
            private java.util.Map<String, String> headers; 
            private String method; 
            private String purpose; 
            private Long requiredSizeBytes; 
            private String uploadId; 
            private String url; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.expectedSha256 = model.expectedSha256;
                this.expiresAt = model.expiresAt;
                this.formFields = model.formFields;
                this.headers = model.headers;
                this.method = model.method;
                this.purpose = model.purpose;
                this.requiredSizeBytes = model.requiredSizeBytes;
                this.uploadId = model.uploadId;
                this.url = model.url;
            } 

            /**
             * <p>客户端期望的文件 SHA-256 摘要，用于上传校验。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder expectedSha256(String expectedSha256) {
                this.expectedSha256 = expectedSha256;
                return this;
            }

            /**
             * <p>过期时刻，示例使用 ISO 8601 格式。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-12T00:00:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>表单字段。</p>
             */
            public Builder formFields(java.util.Map<String, String> formFields) {
                this.formFields = formFields;
                return this;
            }

            /**
             * <p>业务响应的 HTTP 头，例如 Content-Type。</p>
             */
            public Builder headers(java.util.Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>方式。</p>
             * 
             * <strong>example:</strong>
             * <p>PUT</p>
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * <p>用途。</p>
             * 
             * <strong>example:</strong>
             * <p>CHAT_ATTACHMENT</p>
             */
            public Builder purpose(String purpose) {
                this.purpose = purpose;
                return this;
            }

            /**
             * <p>上传授权要求的文件大小，单位为字节。</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder requiredSizeBytes(Long requiredSizeBytes) {
                this.requiredSizeBytes = requiredSizeBytes;
                return this;
            }

            /**
             * <p>上传 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            /**
             * <p>访问资源的 URL。</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/artifacts/report.json">https://example.com/artifacts/report.json</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
