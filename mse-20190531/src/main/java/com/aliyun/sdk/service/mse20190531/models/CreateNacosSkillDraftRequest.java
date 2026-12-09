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
 * {@link CreateNacosSkillDraftRequest} extends {@link RequestModel}
 *
 * <p>CreateNacosSkillDraftRequest</p>
 */
public class CreateNacosSkillDraftRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BasedOnVersion")
    private String basedOnVersion;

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
    @com.aliyun.core.annotation.NameInMap("SkillCard")
    private String skillCard;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkillName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetVersion")
    private String targetVersion;

    private CreateNacosSkillDraftRequest(Builder builder) {
        super(builder);
        this.basedOnVersion = builder.basedOnVersion;
        this.commitMsg = builder.commitMsg;
        this.instanceId = builder.instanceId;
        this.namespaceId = builder.namespaceId;
        this.skillCard = builder.skillCard;
        this.skillName = builder.skillName;
        this.targetVersion = builder.targetVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNacosSkillDraftRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return basedOnVersion
     */
    public String getBasedOnVersion() {
        return this.basedOnVersion;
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
     * @return skillCard
     */
    public String getSkillCard() {
        return this.skillCard;
    }

    /**
     * @return skillName
     */
    public String getSkillName() {
        return this.skillName;
    }

    /**
     * @return targetVersion
     */
    public String getTargetVersion() {
        return this.targetVersion;
    }

    public static final class Builder extends Request.Builder<CreateNacosSkillDraftRequest, Builder> {
        private String basedOnVersion; 
        private String commitMsg; 
        private String instanceId; 
        private String namespaceId; 
        private String skillCard; 
        private String skillName; 
        private String targetVersion; 

        private Builder() {
            super();
        } 

        private Builder(CreateNacosSkillDraftRequest request) {
            super(request);
            this.basedOnVersion = request.basedOnVersion;
            this.commitMsg = request.commitMsg;
            this.instanceId = request.instanceId;
            this.namespaceId = request.namespaceId;
            this.skillCard = request.skillCard;
            this.skillName = request.skillName;
            this.targetVersion = request.targetVersion;
        } 

        /**
         * <p>The version based on which the skill is forked. If you do not specify this parameter, a new skill is created.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.1</p>
         */
        public Builder basedOnVersion(String basedOnVersion) {
            this.putQueryParameter("BasedOnVersion", basedOnVersion);
            this.basedOnVersion = basedOnVersion;
            return this;
        }

        /**
         * <p>The commit message.</p>
         * 
         * <strong>example:</strong>
         * <p>Initial version</p>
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
         * <p>The ID of the namespace in the specified Nacos instance. To use the default namespace, explicitly specify public.</p>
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
         * <p>The JSON string of the skill card, which contains the complete skill information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;customer-service-skill&quot;,&quot;description&quot;:&quot;...&quot;}</p>
         */
        public Builder skillCard(String skillCard) {
            this.putQueryParameter("SkillCard", skillCard);
            this.skillCard = skillCard;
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
         * <p>The specified draft version number. If you do not specify this parameter, the version number is automatically incremented.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.2</p>
         */
        public Builder targetVersion(String targetVersion) {
            this.putQueryParameter("TargetVersion", targetVersion);
            this.targetVersion = targetVersion;
            return this;
        }

        @Override
        public CreateNacosSkillDraftRequest build() {
            return new CreateNacosSkillDraftRequest(this);
        } 

    } 

}
