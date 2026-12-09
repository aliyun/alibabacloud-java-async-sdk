// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link UploadNacosSkillViaOssRequest} extends {@link RequestModel}
 *
 * <p>UploadNacosSkillViaOssRequest</p>
 */
public class UploadNacosSkillViaOssRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CommitMsg")
    private String commitMsg;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NamespaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssObjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ossObjectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Overwrite")
    private Boolean overwrite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetVersion")
    private String targetVersion;

    private UploadNacosSkillViaOssRequest(Builder builder) {
        super(builder);
        this.commitMsg = builder.commitMsg;
        this.instanceId = builder.instanceId;
        this.namespaceId = builder.namespaceId;
        this.ossObjectName = builder.ossObjectName;
        this.overwrite = builder.overwrite;
        this.targetVersion = builder.targetVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UploadNacosSkillViaOssRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return commitMsg
     */
    public String getCommitMsg() {
        return this.commitMsg;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return namespaceId
     */
    public String getNamespaceId() {
        return this.namespaceId;
    }

    /**
     * @return ossObjectName
     */
    public String getOssObjectName() {
        return this.ossObjectName;
    }

    /**
     * @return overwrite
     */
    public Boolean getOverwrite() {
        return this.overwrite;
    }

    /**
     * @return targetVersion
     */
    public String getTargetVersion() {
        return this.targetVersion;
    }

    public static final class Builder extends Request.Builder<UploadNacosSkillViaOssRequest, Builder> {
        private String commitMsg; 
        private String instanceId; 
        private String namespaceId; 
        private String ossObjectName; 
        private Boolean overwrite; 
        private String targetVersion; 

        private Builder() {
            super();
        } 

        private Builder(UploadNacosSkillViaOssRequest request) {
            super(request);
            this.commitMsg = request.commitMsg;
            this.instanceId = request.instanceId;
            this.namespaceId = request.namespaceId;
            this.ossObjectName = request.ossObjectName;
            this.overwrite = request.overwrite;
            this.targetVersion = request.targetVersion;
        } 

        /**
         * <p>The commit message for the current skill upload.</p>
         * 
         * <strong>example:</strong>
         * <p>Upload customer service skill version 1.0.0</p>
         */
        public Builder commitMsg(String commitMsg) {
            this.putQueryParameter("CommitMsg", commitMsg);
            this.commitMsg = commitMsg;
            return this;
        }

        /**
         * <p>The ID of the Nacos instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mse-cn-0d9example</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The ID of the namespace in the destination Nacos instance. To use the default namespace, explicitly pass public.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder namespaceId(String namespaceId) {
            this.putQueryParameter("NamespaceId", namespaceId);
            this.namespaceId = namespaceId;
            return this;
        }

        /**
         * <p>The name of the OSS object that stores the skill ZIP file to be uploaded.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>skills/customer-service-skill.zip</p>
         */
        public Builder ossObjectName(String ossObjectName) {
            this.putQueryParameter("OssObjectName", ossObjectName);
            this.ossObjectName = ossObjectName;
            return this;
        }

        /**
         * <p>Specifies whether to overwrite an existing skill. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder overwrite(Boolean overwrite) {
            this.putQueryParameter("Overwrite", overwrite);
            this.overwrite = overwrite;
            return this;
        }

        /**
         * <p>Specifies the target version to upload. This parameter is optional and serves as a fallback when no version information is included in the ZIP file.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        public Builder targetVersion(String targetVersion) {
            this.putQueryParameter("TargetVersion", targetVersion);
            this.targetVersion = targetVersion;
            return this;
        }

        @Override
        public UploadNacosSkillViaOssRequest build() {
            return new UploadNacosSkillViaOssRequest(this);
        } 

    } 

}
