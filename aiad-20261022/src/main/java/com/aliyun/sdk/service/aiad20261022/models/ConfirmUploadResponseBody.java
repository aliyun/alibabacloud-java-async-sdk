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
 * {@link ConfirmUploadResponseBody} extends {@link TeaModel}
 *
 * <p>ConfirmUploadResponseBody</p>
 */
public class ConfirmUploadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Bucket")
    private String bucket;

    @com.aliyun.core.annotation.NameInMap("Endpoint")
    private String endpoint;

    @com.aliyun.core.annotation.NameInMap("FileSize")
    private Long fileSize;

    @com.aliyun.core.annotation.NameInMap("MediaId")
    private String mediaId;

    @com.aliyun.core.annotation.NameInMap("ObjectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("UploadRecordId")
    private String uploadRecordId;

    private ConfirmUploadResponseBody(Builder builder) {
        this.bucket = builder.bucket;
        this.endpoint = builder.endpoint;
        this.fileSize = builder.fileSize;
        this.mediaId = builder.mediaId;
        this.objectKey = builder.objectKey;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.success = builder.success;
        this.uploadRecordId = builder.uploadRecordId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConfirmUploadResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return fileSize
     */
    public Long getFileSize() {
        return this.fileSize;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
    }

    /**
     * @return objectKey
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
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
        private String bucket; 
        private String endpoint; 
        private Long fileSize; 
        private String mediaId; 
        private String objectKey; 
        private String requestId; 
        private String status; 
        private Boolean success; 
        private String uploadRecordId; 

        private Builder() {
        } 

        private Builder(ConfirmUploadResponseBody model) {
            this.bucket = model.bucket;
            this.endpoint = model.endpoint;
            this.fileSize = model.fileSize;
            this.mediaId = model.mediaId;
            this.objectKey = model.objectKey;
            this.requestId = model.requestId;
            this.status = model.status;
            this.success = model.success;
            this.uploadRecordId = model.uploadRecordId;
        } 

        /**
         * <p>本次上传目标 Bucket；调用方使用签发结果，不自行指定。</p>
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * <p>本次上传目标 OSS Endpoint。</p>
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * <p>文件大小，字节。</p>
         */
        public Builder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        /**
         * <p>媒资业务 ID。</p>
         */
        public Builder mediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>本次上传目标对象键。</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>本次请求标识。</p>
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>状态；不同模块的枚举见状态说明。</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>POP 成功响应固定为 true；由 PopResponseAdvice 在 DTO 外补充。</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>上传记录业务句柄；值是服务端返回的字符串，不是自增主键。</p>
         */
        public Builder uploadRecordId(String uploadRecordId) {
            this.uploadRecordId = uploadRecordId;
            return this;
        }

        public ConfirmUploadResponseBody build() {
            return new ConfirmUploadResponseBody(this);
        } 

    } 

}
