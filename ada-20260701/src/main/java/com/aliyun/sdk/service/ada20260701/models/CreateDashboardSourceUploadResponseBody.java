// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link CreateDashboardSourceUploadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDashboardSourceUploadResponseBody</p>
 */
public class CreateDashboardSourceUploadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExpiresAt")
    private Long expiresAt;

    @com.aliyun.core.annotation.NameInMap("FormFields")
    private java.util.Map<String, String> formFields;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UploadId")
    private String uploadId;

    @com.aliyun.core.annotation.NameInMap("UploadUrl")
    private String uploadUrl;

    private CreateDashboardSourceUploadResponseBody(Builder builder) {
        this.expiresAt = builder.expiresAt;
        this.formFields = builder.formFields;
        this.requestId = builder.requestId;
        this.uploadId = builder.uploadId;
        this.uploadUrl = builder.uploadUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDashboardSourceUploadResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expiresAt
     */
    public Long getExpiresAt() {
        return this.expiresAt;
    }

    /**
     * @return formFields
     */
    public java.util.Map<String, String> getFormFields() {
        return this.formFields;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return uploadId
     */
    public String getUploadId() {
        return this.uploadId;
    }

    /**
     * @return uploadUrl
     */
    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public static final class Builder {
        private Long expiresAt; 
        private java.util.Map<String, String> formFields; 
        private String requestId; 
        private String uploadId; 
        private String uploadUrl; 

        private Builder() {
        } 

        private Builder(CreateDashboardSourceUploadResponseBody model) {
            this.expiresAt = model.expiresAt;
            this.formFields = model.formFields;
            this.requestId = model.requestId;
            this.uploadId = model.uploadId;
            this.uploadUrl = model.uploadUrl;
        } 

        /**
         * <p>The expiration time of the upload ticket and signed form, represented as a UNIX timestamp in milliseconds. The ticket is valid for 15 minutes from creation. Submissions after expiration return <code>410 SourceUpload.Expired</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1795166100000</p>
         */
        public Builder expiresAt(Long expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * <p>The key-value pairs of signed fields required for form upload. When submitting the upload request, these fields must be placed before the <code>file</code> field. Keep them secure to prevent leakage.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;tmp-resource/0123456789abcdef0123456789abcdef/source.json&quot;,&quot;policy&quot;:&quot;eyJleHBpcmF0aW9uIjoiMjAyNi0xMS0yMFQwOToxNTowMFoifQ==&quot;,&quot;OSSAccessKeyId&quot;:&quot;STS.ExampleAccessKeyId&quot;,&quot;signature&quot;:&quot;exampleSignatureValue=&quot;,&quot;x-oss-security-token&quot;:&quot;exampleSecurityToken&quot;,&quot;x-oss-forbid-overwrite&quot;:&quot;true&quot;,&quot;Content-Type&quot;:&quot;application/json&quot;}</p>
         */
        public Builder formFields(java.util.Map<String, String> formFields) {
            this.formFields = formFields;
            return this;
        }

        /**
         * <p>The unique identity of the request, used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the signed temporary upload ticket. After the upload is complete, pass this ID as is to the <code>SourceUploadId</code> parameter of <code>CreateDashboard</code> or <code>UpdateDashboard</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>dsu_exampleUploadTicketPayload.0123456789abcdef0123456789abcdef0123456789a</p>
         */
        public Builder uploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }

        /**
         * <p>The Object Storage Service (OSS) URL that receives the <code>multipart/form-data</code> POST upload.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com">https://example-bucket.oss-cn-hangzhou.aliyuncs.com</a></p>
         */
        public Builder uploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
            return this;
        }

        public CreateDashboardSourceUploadResponseBody build() {
            return new CreateDashboardSourceUploadResponseBody(this);
        } 

    } 

}
