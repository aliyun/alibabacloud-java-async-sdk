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
 * {@link CreateUploadRequest} extends {@link RequestModel}
 *
 * <p>CreateUploadRequest</p>
 */
public class CreateUploadRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 255, minLength = 1)
    private String fileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Purpose")
    @com.aliyun.core.annotation.Validation(required = true)
    private String purpose;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sha256")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sha256;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SizeBytes")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Long sizeBytes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetRef")
    private TargetRef targetRef;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateUploadRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.fileName = builder.fileName;
        this.purpose = builder.purpose;
        this.sha256 = builder.sha256;
        this.sizeBytes = builder.sizeBytes;
        this.targetRef = builder.targetRef;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUploadRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return fileName
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * @return purpose
     */
    public String getPurpose() {
        return this.purpose;
    }

    /**
     * @return sha256
     */
    public String getSha256() {
        return this.sha256;
    }

    /**
     * @return sizeBytes
     */
    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    /**
     * @return targetRef
     */
    public TargetRef getTargetRef() {
        return this.targetRef;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateUploadRequest, Builder> {
        private String clientToken; 
        private String fileName; 
        private String purpose; 
        private String sha256; 
        private Long sizeBytes; 
        private TargetRef targetRef; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateUploadRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.fileName = request.fileName;
            this.purpose = request.purpose;
            this.sha256 = request.sha256;
            this.sizeBytes = request.sizeBytes;
            this.targetRef = request.targetRef;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>幂等标识，长度为 1 至 128 个字符，禁止 U+0000 至 U+001F 及 U+007F 控制字符，由 ATS 后端在业务执行前校验。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>login-regression-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>文件名</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>login.md</p>
         */
        public Builder fileName(String fileName) {
            this.putQueryParameter("FileName", fileName);
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>上传用途</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT_ATTACHMENT</p>
         */
        public Builder purpose(String purpose) {
            this.putQueryParameter("Purpose", purpose);
            this.purpose = purpose;
            return this;
        }

        /**
         * <p>文件 SHA-256 摘要，必须为 64 位十六进制字符串，格式由 ATS 后端在业务执行前校验。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        public Builder sha256(String sha256) {
            this.putQueryParameter("Sha256", sha256);
            this.sha256 = sha256;
            return this;
        }

        /**
         * <p>文件字节数</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.putQueryParameter("SizeBytes", sizeBytes);
            this.sizeBytes = sizeBytes;
            return this;
        }

        /**
         * <p>目标引用。</p>
         */
        public Builder targetRef(TargetRef targetRef) {
            String targetRefShrink = shrink(targetRef, "TargetRef", "json");
            this.putQueryParameter("TargetRef", targetRefShrink);
            this.targetRef = targetRef;
            return this;
        }

        /**
         * <p>UUID 标识</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CreateUploadRequest build() {
            return new CreateUploadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateUploadRequest} extends {@link TeaModel}
     *
     * <p>CreateUploadRequest</p>
     */
    public static class TargetRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Digest")
        private String digest;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("RefType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String refType;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(maximum = 9007199254740991D, minimum = 1)
        private Long revision;

        private TargetRef(Builder builder) {
            this.digest = builder.digest;
            this.id = builder.id;
            this.objectType = builder.objectType;
            this.refType = builder.refType;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetRef create() {
            return builder().build();
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return refType
         */
        public String getRefType() {
            return this.refType;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private String digest; 
            private String id; 
            private String objectType; 
            private String refType; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(TargetRef model) {
                this.digest = model.digest;
                this.id = model.id;
                this.objectType = model.objectType;
                this.refType = model.refType;
                this.revision = model.revision;
            } 

            /**
             * <p>SHA256 十六进制摘要</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>领域返回的不透明标识</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>对象类型</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>web_app</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>引用来源</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>current_object</p>
             */
            public Builder refType(String refType) {
                this.refType = refType;
                return this;
            }

            /**
             * <p>读取响应给出的当前修订</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public TargetRef build() {
                return new TargetRef(this);
            } 

        } 

    }
}
