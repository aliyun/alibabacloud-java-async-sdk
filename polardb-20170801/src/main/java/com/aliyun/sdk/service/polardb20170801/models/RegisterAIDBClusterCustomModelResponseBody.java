// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link RegisterAIDBClusterCustomModelResponseBody} extends {@link TeaModel}
 *
 * <p>RegisterAIDBClusterCustomModelResponseBody</p>
 */
public class RegisterAIDBClusterCustomModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Created")
    private Boolean created;

    @com.aliyun.core.annotation.NameInMap("DisplayModelName")
    private String displayModelName;

    @com.aliyun.core.annotation.NameInMap("ImageImportStatus")
    private String imageImportStatus;

    @com.aliyun.core.annotation.NameInMap("ModelId")
    private Long modelId;

    @com.aliyun.core.annotation.NameInMap("ModelName")
    private String modelName;

    @com.aliyun.core.annotation.NameInMap("ModelType")
    private String modelType;

    @com.aliyun.core.annotation.NameInMap("OssPath")
    private String ossPath;

    @com.aliyun.core.annotation.NameInMap("PfsInstanceId")
    private String pfsInstanceId;

    @com.aliyun.core.annotation.NameInMap("PfsPath")
    private String pfsPath;

    @com.aliyun.core.annotation.NameInMap("PublicWeightId")
    private String publicWeightId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    private RegisterAIDBClusterCustomModelResponseBody(Builder builder) {
        this.created = builder.created;
        this.displayModelName = builder.displayModelName;
        this.imageImportStatus = builder.imageImportStatus;
        this.modelId = builder.modelId;
        this.modelName = builder.modelName;
        this.modelType = builder.modelType;
        this.ossPath = builder.ossPath;
        this.pfsInstanceId = builder.pfsInstanceId;
        this.pfsPath = builder.pfsPath;
        this.publicWeightId = builder.publicWeightId;
        this.requestId = builder.requestId;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RegisterAIDBClusterCustomModelResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return created
     */
    public Boolean getCreated() {
        return this.created;
    }

    /**
     * @return displayModelName
     */
    public String getDisplayModelName() {
        return this.displayModelName;
    }

    /**
     * @return imageImportStatus
     */
    public String getImageImportStatus() {
        return this.imageImportStatus;
    }

    /**
     * @return modelId
     */
    public Long getModelId() {
        return this.modelId;
    }

    /**
     * @return modelName
     */
    public String getModelName() {
        return this.modelName;
    }

    /**
     * @return modelType
     */
    public String getModelType() {
        return this.modelType;
    }

    /**
     * @return ossPath
     */
    public String getOssPath() {
        return this.ossPath;
    }

    /**
     * @return pfsInstanceId
     */
    public String getPfsInstanceId() {
        return this.pfsInstanceId;
    }

    /**
     * @return pfsPath
     */
    public String getPfsPath() {
        return this.pfsPath;
    }

    /**
     * @return publicWeightId
     */
    public String getPublicWeightId() {
        return this.publicWeightId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder {
        private Boolean created; 
        private String displayModelName; 
        private String imageImportStatus; 
        private Long modelId; 
        private String modelName; 
        private String modelType; 
        private String ossPath; 
        private String pfsInstanceId; 
        private String pfsPath; 
        private String publicWeightId; 
        private String requestId; 
        private String source; 

        private Builder() {
        } 

        private Builder(RegisterAIDBClusterCustomModelResponseBody model) {
            this.created = model.created;
            this.displayModelName = model.displayModelName;
            this.imageImportStatus = model.imageImportStatus;
            this.modelId = model.modelId;
            this.modelName = model.modelName;
            this.modelType = model.modelType;
            this.ossPath = model.ossPath;
            this.pfsInstanceId = model.pfsInstanceId;
            this.pfsPath = model.pfsPath;
            this.publicWeightId = model.publicWeightId;
            this.requestId = model.requestId;
            this.source = model.source;
        } 

        /**
         * <p>Indicates whether a new registration is created. A value of false indicates that an existing registration is updated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder created(Boolean created) {
            this.created = created;
            return this;
        }

        /**
         * <p>The display name and the initial name for client invocation.</p>
         * 
         * <strong>example:</strong>
         * <p>my-qwen3</p>
         */
        public Builder displayModelName(String displayModelName) {
            this.displayModelName = displayModelName;
            return this;
        }

        /**
         * <p>The image import status. The initial value is Importing after registration with an image.</p>
         * 
         * <strong>example:</strong>
         * <p>Importing</p>
         */
        public Builder imageImportStatus(String imageImportStatus) {
            this.imageImportStatus = imageImportStatus;
            return this;
        }

        /**
         * <p>The model registration ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder modelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The custom model registration key.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        public Builder modelName(String modelName) {
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The model type.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder modelType(String modelType) {
            this.modelType = modelType;
            return this;
        }

        /**
         * <p>The normalized OSS path.</p>
         * 
         * <strong>example:</strong>
         * <p>/my-model-bucket/models/qwen3</p>
         */
        public Builder ossPath(String ossPath) {
            this.ossPath = ossPath;
            return this;
        }

        /**
         * <p>The ID of the AI cache instance for the PFS source.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs-example</p>
         */
        public Builder pfsInstanceId(String pfsInstanceId) {
            this.pfsInstanceId = pfsInstanceId;
            return this;
        }

        /**
         * <p>The absolute weight directory for the PFS source.</p>
         * 
         * <strong>example:</strong>
         * <p>/weights/my-qwen</p>
         */
        public Builder pfsPath(String pfsPath) {
            this.pfsPath = pfsPath;
            return this;
        }

        /**
         * <p>The model name in the public weight directory.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.6-plus</p>
         */
        public Builder publicWeightId(String publicWeightId) {
            this.publicWeightId = publicWeightId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3AA6E0E4-1234-5678-90AB-1234567890AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The effective weight source.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public RegisterAIDBClusterCustomModelResponseBody build() {
            return new RegisterAIDBClusterCustomModelResponseBody(this);
        } 

    } 

}
