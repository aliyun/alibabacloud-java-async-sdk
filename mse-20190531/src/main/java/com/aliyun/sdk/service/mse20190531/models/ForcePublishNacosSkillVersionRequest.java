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
 * {@link ForcePublishNacosSkillVersionRequest} extends {@link RequestModel}
 *
 * <p>ForcePublishNacosSkillVersionRequest</p>
 */
public class ForcePublishNacosSkillVersionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NamespaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkillName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkillVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UpdateLatestLabel")
    private Boolean updateLatestLabel;

    private ForcePublishNacosSkillVersionRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.namespaceId = builder.namespaceId;
        this.skillName = builder.skillName;
        this.skillVersion = builder.skillVersion;
        this.updateLatestLabel = builder.updateLatestLabel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ForcePublishNacosSkillVersionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return skillName
     */
    public String getSkillName() {
        return this.skillName;
    }

    /**
     * @return skillVersion
     */
    public String getSkillVersion() {
        return this.skillVersion;
    }

    /**
     * @return updateLatestLabel
     */
    public Boolean getUpdateLatestLabel() {
        return this.updateLatestLabel;
    }

    public static final class Builder extends Request.Builder<ForcePublishNacosSkillVersionRequest, Builder> {
        private String instanceId; 
        private String namespaceId; 
        private String skillName; 
        private String skillVersion; 
        private Boolean updateLatestLabel; 

        private Builder() {
            super();
        } 

        private Builder(ForcePublishNacosSkillVersionRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.namespaceId = request.namespaceId;
            this.skillName = request.skillName;
            this.skillVersion = request.skillVersion;
            this.updateLatestLabel = request.updateLatestLabel;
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
         * <p>The ID of the namespace in the target Nacos instance. To use the default namespace, explicitly set this parameter to public.</p>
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
         * <p>The name of the skill.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service-skill</p>
         */
        public Builder skillName(String skillName) {
            this.putQueryParameter("SkillName", skillName);
            this.skillName = skillName;
            return this;
        }

        /**
         * <p>The version number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.2</p>
         */
        public Builder skillVersion(String skillVersion) {
            this.putQueryParameter("SkillVersion", skillVersion);
            this.skillVersion = skillVersion;
            return this;
        }

        /**
         * <p>Specifies whether to update the latest label.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder updateLatestLabel(Boolean updateLatestLabel) {
            this.putQueryParameter("UpdateLatestLabel", updateLatestLabel);
            this.updateLatestLabel = updateLatestLabel;
            return this;
        }

        @Override
        public ForcePublishNacosSkillVersionRequest build() {
            return new ForcePublishNacosSkillVersionRequest(this);
        } 

    } 

}
