// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link CreateOssUploadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateOssUploadResponseBody</p>
 */
public class CreateOssUploadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessKeyId")
    private String accessKeyId;

    @com.aliyun.core.annotation.NameInMap("AccessKeySecret")
    private String accessKeySecret;

    @com.aliyun.core.annotation.NameInMap("Bucket")
    private String bucket;

    @com.aliyun.core.annotation.NameInMap("Endpoint")
    private String endpoint;

    @com.aliyun.core.annotation.NameInMap("Expiration")
    private String expiration;

    @com.aliyun.core.annotation.NameInMap("ObjectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("PreviewUrl")
    private String previewUrl;

    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("UploadRecordId")
    private String uploadRecordId;

    private CreateOssUploadResponseBody(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.accessKeySecret = builder.accessKeySecret;
        this.bucket = builder.bucket;
        this.endpoint = builder.endpoint;
        this.expiration = builder.expiration;
        this.objectKey = builder.objectKey;
        this.previewUrl = builder.previewUrl;
        this.region = builder.region;
        this.requestId = builder.requestId;
        this.securityToken = builder.securityToken;
        this.success = builder.success;
        this.uploadRecordId = builder.uploadRecordId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateOssUploadResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessKeyId
     */
    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    /**
     * @return accessKeySecret
     */
    public String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    /**
     * @return bucket
     */
    public String getBucket() {
        return this.bucket;
    }

    /**
     * @return endpoint
     */
    public String getEndpoint() {
        return this.endpoint;
    }

    /**
     * @return expiration
     */
    public String getExpiration() {
        return this.expiration;
    }

    /**
     * @return objectKey
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * @return previewUrl
     */
    public String getPreviewUrl() {
        return this.previewUrl;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return uploadRecordId
     */
    public String getUploadRecordId() {
        return this.uploadRecordId;
    }

    public static final class Builder {
        private String accessKeyId; 
        private String accessKeySecret; 
        private String bucket; 
        private String endpoint; 
        private String expiration; 
        private String objectKey; 
        private String previewUrl; 
        private String region; 
        private String requestId; 
        private String securityToken; 
        private Boolean success; 
        private String uploadRecordId; 

        private Builder() {
        } 

        private Builder(CreateOssUploadResponseBody model) {
            this.accessKeyId = model.accessKeyId;
            this.accessKeySecret = model.accessKeySecret;
            this.bucket = model.bucket;
            this.endpoint = model.endpoint;
            this.expiration = model.expiration;
            this.objectKey = model.objectKey;
            this.previewUrl = model.previewUrl;
            this.region = model.region;
            this.requestId = model.requestId;
            this.securityToken = model.securityToken;
            this.success = model.success;
            this.uploadRecordId = model.uploadRecordId;
        } 

        /**
         * <p>The temporary AccessKey ID for this upload.</p>
         * 
         * <strong>example:</strong>
         * <p>STS.ABC1****9XYZ</p>
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }

        /**
         * <p>The temporary AccessKey secret for this upload.</p>
         * 
         * <strong>example:</strong>
         * <p>a6Ft****s8Qp</p>
         */
        public Builder accessKeySecret(String accessKeySecret) {
            this.accessKeySecret = accessKeySecret;
            return this;
        }

        /**
         * <p>The destination bucket for this upload.</p>
         * 
         * <strong>example:</strong>
         * <p>creative-assets-7c82a9</p>
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * <p>The destination OSS endpoint for this upload.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss-cn-shanghai.aliyuncs.com">https://oss-cn-shanghai.aliyuncs.com</a></p>
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * <p>The expiration time of the temporary upload credential.</p>
         * 
         * <strong>example:</strong>
         * <p>2030-01-07T04:00:00Z</p>
         */
        public Builder expiration(String expiration) {
            this.expiration = expiration;
            return this;
        }

        /**
         * <p>The destination object key for this upload.</p>
         * 
         * <strong>example:</strong>
         * <p>assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>The temporary URL for preview. This value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png">https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</a></p>
         */
        public Builder previewUrl(String previewUrl) {
            this.previewUrl = previewUrl;
            return this;
        }

        /**
         * <p>The region associated with the temporary credentials. This value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>C7B3E87C-586C-5EB7-AEA8-5A5DFFD7F359</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The security token that is used together with the temporary access key.</p>
         * 
         * <strong>example:</strong>
         * <p>CAIS****9w==</p>
         */
        public Builder securityToken(String securityToken) {
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. The value is true if the request is successful.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The ID of the upload record. You can use this ID to confirm the upload or reference the file.</p>
         * 
         * <strong>example:</strong>
         * <p>upl_5811457b1f3949239c7183159b67a2ec</p>
         */
        public Builder uploadRecordId(String uploadRecordId) {
            this.uploadRecordId = uploadRecordId;
            return this;
        }

        public CreateOssUploadResponseBody build() {
            return new CreateOssUploadResponseBody(this);
        } 

    } 

}
