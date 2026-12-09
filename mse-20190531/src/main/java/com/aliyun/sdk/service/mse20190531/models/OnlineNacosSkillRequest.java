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
 * {@link OnlineNacosSkillRequest} extends {@link RequestModel}
 *
 * <p>OnlineNacosSkillRequest</p>
 */
public class OnlineNacosSkillRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NamespaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Scope")
    private String scope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkillName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkillVersion")
    private String skillVersion;

    private OnlineNacosSkillRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.namespaceId = builder.namespaceId;
        this.scope = builder.scope;
        this.skillName = builder.skillName;
        this.skillVersion = builder.skillVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OnlineNacosSkillRequest create() {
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
     * @return scope
     */
    public String getScope() {
        return this.scope;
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

    public static final class Builder extends Request.Builder<OnlineNacosSkillRequest, Builder> {
        private String instanceId; 
        private String namespaceId; 
        private String scope; 
        private String skillName; 
        private String skillVersion; 

        private Builder() {
            super();
        } 

        private Builder(OnlineNacosSkillRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.namespaceId = request.namespaceId;
            this.scope = request.scope;
            this.skillName = request.skillName;
            this.skillVersion = request.skillVersion;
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
         * <p>The ID of the namespace in the target Nacos instance. To use the default namespace, explicitly pass public.</p>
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
         * <p>The scope of the operation. Valid values: skill (the entire skill) and version (a specified version).</p>
         * 
         * <strong>example:</strong>
         * <p>version</p>
         */
        public Builder scope(String scope) {
            this.putQueryParameter("Scope", scope);
            this.scope = scope;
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
         * <p>The version number. This parameter is required when the scope is set to version.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.2</p>
         */
        public Builder skillVersion(String skillVersion) {
            this.putQueryParameter("SkillVersion", skillVersion);
            this.skillVersion = skillVersion;
            return this;
        }

        @Override
        public OnlineNacosSkillRequest build() {
            return new OnlineNacosSkillRequest(this);
        } 

    } 

}
