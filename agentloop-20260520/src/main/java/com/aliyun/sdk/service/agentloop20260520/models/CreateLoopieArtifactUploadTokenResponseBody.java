// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link CreateLoopieArtifactUploadTokenResponseBody} extends {@link TeaModel}
 *
 * <p>CreateLoopieArtifactUploadTokenResponseBody</p>
 */
public class CreateLoopieArtifactUploadTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("accessId")
    private String accessId;

    @com.aliyun.core.annotation.NameInMap("artifactPath")
    private String artifactPath;

    @com.aliyun.core.annotation.NameInMap("dir")
    private String dir;

    @com.aliyun.core.annotation.NameInMap("expire")
    private Long expire;

    @com.aliyun.core.annotation.NameInMap("host")
    private String host;

    @com.aliyun.core.annotation.NameInMap("maxSize")
    private Long maxSize;

    @com.aliyun.core.annotation.NameInMap("policy")
    private String policy;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("securityToken")
    private String securityToken;

    @com.aliyun.core.annotation.NameInMap("signature")
    private String signature;

    @com.aliyun.core.annotation.NameInMap("successActionStatus")
    private String successActionStatus;

    private CreateLoopieArtifactUploadTokenResponseBody(Builder builder) {
        this.accessId = builder.accessId;
        this.artifactPath = builder.artifactPath;
        this.dir = builder.dir;
        this.expire = builder.expire;
        this.host = builder.host;
        this.maxSize = builder.maxSize;
        this.policy = builder.policy;
        this.requestId = builder.requestId;
        this.securityToken = builder.securityToken;
        this.signature = builder.signature;
        this.successActionStatus = builder.successActionStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLoopieArtifactUploadTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessId
     */
    public String getAccessId() {
        return this.accessId;
    }

    /**
     * @return artifactPath
     */
    public String getArtifactPath() {
        return this.artifactPath;
    }

    /**
     * @return dir
     */
    public String getDir() {
        return this.dir;
    }

    /**
     * @return expire
     */
    public Long getExpire() {
        return this.expire;
    }

    /**
     * @return host
     */
    public String getHost() {
        return this.host;
    }

    /**
     * @return maxSize
     */
    public Long getMaxSize() {
        return this.maxSize;
    }

    /**
     * @return policy
     */
    public String getPolicy() {
        return this.policy;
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
     * @return signature
     */
    public String getSignature() {
        return this.signature;
    }

    /**
     * @return successActionStatus
     */
    public String getSuccessActionStatus() {
        return this.successActionStatus;
    }

    public static final class Builder {
        private String accessId; 
        private String artifactPath; 
        private String dir; 
        private Long expire; 
        private String host; 
        private Long maxSize; 
        private String policy; 
        private String requestId; 
        private String securityToken; 
        private String signature; 
        private String successActionStatus; 

        private Builder() {
        } 

        private Builder(CreateLoopieArtifactUploadTokenResponseBody model) {
            this.accessId = model.accessId;
            this.artifactPath = model.artifactPath;
            this.dir = model.dir;
            this.expire = model.expire;
            this.host = model.host;
            this.maxSize = model.maxSize;
            this.policy = model.policy;
            this.requestId = model.requestId;
            this.securityToken = model.securityToken;
            this.signature = model.signature;
            this.successActionStatus = model.successActionStatus;
        } 

        /**
         * <p>The AccessKey ID of the upload credential, which corresponds to the OSSAccessKeyId form field.</p>
         * 
         * <strong>example:</strong>
         * <p>STS.****</p>
         */
        public Builder accessId(String accessId) {
            this.accessId = accessId;
            return this;
        }

        /**
         * <p>The Loopie artifact directory. After the upload, concatenate the file name to this directory to obtain the artifact file path.</p>
         * 
         * <strong>example:</strong>
         * <p>upload/</p>
         */
        public Builder artifactPath(String artifactPath) {
            this.artifactPath = artifactPath;
            return this;
        }

        /**
         * <p>The OSS object key prefix. Concatenate the file name to this prefix to form the key of the upload form.</p>
         * 
         * <strong>example:</strong>
         * <p>example/upload/</p>
         */
        public Builder dir(String dir) {
            this.dir = dir;
            return this;
        }

        /**
         * <p>The expiration time of the upload credential. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796115900</p>
         */
        public Builder expire(Long expire) {
            this.expire = expire;
            return this;
        }

        /**
         * <p>The form submission URL of OSS PostObject.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-beijing.aliyuncs.com">https://example-bucket.oss-cn-beijing.aliyuncs.com</a></p>
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * <p>The maximum size of a single uploaded file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>104857600</p>
         */
        public Builder maxSize(Long maxSize) {
            this.maxSize = maxSize;
            return this;
        }

        /**
         * <p>The Base64-encoded upload policy, which corresponds to the policy form field.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJleHBpcmF0aW9uIjoi****</p>
         */
        public Builder policy(String policy) {
            this.policy = policy;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The Security Token Service (STS) temporary security token. If this field is returned, specify it in the x-oss-security-token form field.</p>
         * 
         * <strong>example:</strong>
         * <p>CAISdemo****</p>
         */
        public Builder securityToken(String securityToken) {
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The signature of the upload policy, which corresponds to the signature form field.</p>
         * 
         * <strong>example:</strong>
         * <p>demoSign****</p>
         */
        public Builder signature(String signature) {
            this.signature = signature;
            return this;
        }

        /**
         * <p>The HTTP status code returned by OSS upon a successful upload, which corresponds to the success_action_status form field.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder successActionStatus(String successActionStatus) {
            this.successActionStatus = successActionStatus;
            return this;
        }

        public CreateLoopieArtifactUploadTokenResponseBody build() {
            return new CreateLoopieArtifactUploadTokenResponseBody(this);
        } 

    } 

}
