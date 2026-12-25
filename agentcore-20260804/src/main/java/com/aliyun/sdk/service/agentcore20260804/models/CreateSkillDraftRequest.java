// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link CreateSkillDraftRequest} extends {@link RequestModel}
 *
 * <p>CreateSkillDraftRequest</p>
 */
public class CreateSkillDraftRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private CreateSkillDraftRequestBody body;

    private CreateSkillDraftRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSkillDraftRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return body
     */
    public CreateSkillDraftRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<CreateSkillDraftRequest, Builder> {
        private String workspaceId; 
        private CreateSkillDraftRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(CreateSkillDraftRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
        } 

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The request body.</p>
         */
        public Builder body(CreateSkillDraftRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public CreateSkillDraftRequest build() {
            return new CreateSkillDraftRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateSkillDraftRequest} extends {@link TeaModel}
     *
     * <p>CreateSkillDraftRequest</p>
     */
    public static class CreateSkillDraftRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("basedOnVersion")
        private String basedOnVersion;

        @com.aliyun.core.annotation.NameInMap("commitMsg")
        private String commitMsg;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("skillCard")
        private String skillCard;

        @com.aliyun.core.annotation.NameInMap("skillName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String skillName;

        @com.aliyun.core.annotation.NameInMap("targetVersion")
        private String targetVersion;

        private CreateSkillDraftRequestBody(Builder builder) {
            this.basedOnVersion = builder.basedOnVersion;
            this.commitMsg = builder.commitMsg;
            this.displayName = builder.displayName;
            this.skillCard = builder.skillCard;
            this.skillName = builder.skillName;
            this.targetVersion = builder.targetVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateSkillDraftRequestBody create() {
            return builder().build();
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
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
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

        public static final class Builder {
            private String basedOnVersion; 
            private String commitMsg; 
            private String displayName; 
            private String skillCard; 
            private String skillName; 
            private String targetVersion; 

            private Builder() {
            } 

            private Builder(CreateSkillDraftRequestBody model) {
                this.basedOnVersion = model.basedOnVersion;
                this.commitMsg = model.commitMsg;
                this.displayName = model.displayName;
                this.skillCard = model.skillCard;
                this.skillName = model.skillName;
                this.targetVersion = model.targetVersion;
            } 

            /**
             * <p>The version from which the draft is derived. If you leave this parameter empty, a new skill is created.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0.1</p>
             */
            public Builder basedOnVersion(String basedOnVersion) {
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
                this.commitMsg = commitMsg;
                return this;
            }

            /**
             * <p>The display name of the skill. This parameter is optional. The name can be up to 128 Unicode characters in length and cannot contain line breaks or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Code Review Assistant</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The JSON string of the skill card, which contains the complete skill information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;customer-service-skill&quot;,&quot;description&quot;:&quot;...&quot;}</p>
             */
            public Builder skillCard(String skillCard) {
                this.skillCard = skillCard;
                return this;
            }

            /**
             * <p>The skill name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>customer-service-skill</p>
             */
            public Builder skillName(String skillName) {
                this.skillName = skillName;
                return this;
            }

            /**
             * <p>The target version number of the draft. If you do not specify this parameter, the version number automatically increments.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0.2</p>
             */
            public Builder targetVersion(String targetVersion) {
                this.targetVersion = targetVersion;
                return this;
            }

            public CreateSkillDraftRequestBody build() {
                return new CreateSkillDraftRequestBody(this);
            } 

        } 

    }
}
