// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
 * {@link CreateAttachmentsUploadTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAttachmentsUploadTaskResponseBody</p>
 */
public class CreateAttachmentsUploadTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private CreateAttachmentsUploadTaskResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAttachmentsUploadTaskResponseBody create() {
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateAttachmentsUploadTaskResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The session attachment upload task and direct upload credential information.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate and troubleshoot issues.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. A value of true indicates success.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateAttachmentsUploadTaskResponseBody build() {
            return new CreateAttachmentsUploadTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAttachmentsUploadTaskResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAttachmentsUploadTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("expiresAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("fileId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("formFields")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, String> formFields;

        @com.aliyun.core.annotation.NameInMap("uploadUrl")
        @com.aliyun.core.annotation.Validation(required = true)
        private String uploadUrl;

        @com.aliyun.core.annotation.NameInMap("workspacePath")
        @com.aliyun.core.annotation.Validation(required = true)
        private String workspacePath;

        private Data(Builder builder) {
            this.expiresAt = builder.expiresAt;
            this.fileId = builder.fileId;
            this.formFields = builder.formFields;
            this.uploadUrl = builder.uploadUrl;
            this.workspacePath = builder.workspacePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return formFields
         */
        public java.util.Map<String, String> getFormFields() {
            return this.formFields;
        }

        /**
         * @return uploadUrl
         */
        public String getUploadUrl() {
            return this.uploadUrl;
        }

        /**
         * @return workspacePath
         */
        public String getWorkspacePath() {
            return this.workspacePath;
        }

        public static final class Builder {
            private String expiresAt; 
            private String fileId; 
            private java.util.Map<String, String> formFields; 
            private String uploadUrl; 
            private String workspacePath; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.expiresAt = model.expiresAt;
                this.fileId = model.fileId;
                this.formFields = model.formFields;
                this.uploadUrl = model.uploadUrl;
                this.workspacePath = model.workspacePath;
            } 

            /**
             * <p>The expiration time of the credential or download URL, in ISO 8601 format (UTC).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T00:15:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The ID of the attachment file, returned by the upload task creation API.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>att_12345678</p>
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The set of signature fields required for direct form-based upload. When uploading the file, you must submit all key-value pairs as form fields exactly as they are.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;key&quot;:&quot;source/att_12345678.md&quot;,&quot;policy&quot;:&quot;eyJleHBpcmF0aW9uIjoiMjAyNi0wMS0wMVQwMDoxNTowMFoifQ==&quot;,&quot;x-oss-signature-version&quot;:&quot;OSS4-HMAC-SHA256&quot;}</p>
             */
            public Builder formFields(java.util.Map<String, String> formFields) {
                this.formFields = formFields;
                return this;
            }

            /**
             * <p>The destination HTTPS URL for direct form-based upload of the file (HTTP POST multipart/form-data).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com">https://example-bucket.oss-cn-hangzhou.aliyuncs.com</a></p>
             */
            public Builder uploadUrl(String uploadUrl) {
                this.uploadUrl = uploadUrl;
                return this;
            }

            /**
             * <p>The relative path of the file in the session workspace. This path is consistent with the workspacePath returned when the upload task is created.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>source/att_12345678.md</p>
             */
            public Builder workspacePath(String workspacePath) {
                this.workspacePath = workspacePath;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
