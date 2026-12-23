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
 * {@link UpdateSkillMetaRequest} extends {@link RequestModel}
 *
 * <p>UpdateSkillMetaRequest</p>
 */
public class UpdateSkillMetaRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("skillName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private UpdateSkillMetaRequestBody body;

    private UpdateSkillMetaRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.skillName = builder.skillName;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSkillMetaRequest create() {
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
     * @return skillName
     */
    public String getSkillName() {
        return this.skillName;
    }

    /**
     * @return body
     */
    public UpdateSkillMetaRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UpdateSkillMetaRequest, Builder> {
        private String workspaceId; 
        private String skillName; 
        private UpdateSkillMetaRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSkillMetaRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.skillName = request.skillName;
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
         * <p>The skill name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service-skill</p>
         */
        public Builder skillName(String skillName) {
            this.putPathParameter("skillName", skillName);
            this.skillName = skillName;
            return this;
        }

        /**
         * <p>The request body.</p>
         */
        public Builder body(UpdateSkillMetaRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public UpdateSkillMetaRequest build() {
            return new UpdateSkillMetaRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateSkillMetaRequest} extends {@link TeaModel}
     *
     * <p>UpdateSkillMetaRequest</p>
     */
    public static class UpdateSkillMetaRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        private UpdateSkillMetaRequestBody(Builder builder) {
            this.displayName = builder.displayName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpdateSkillMetaRequestBody create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        public static final class Builder {
            private String displayName; 

            private Builder() {
            } 

            private Builder(UpdateSkillMetaRequestBody model) {
                this.displayName = model.displayName;
            } 

            /**
             * <p>The display name of the skill. The name can be up to 128 Unicode characters in length and cannot contain line breaks or control characters. Pass an empty string to clear the display name. If you do not pass this parameter, the display name is not modified. You must provide at least one updatable field.</p>
             * 
             * <strong>example:</strong>
             * <p>Code Review Assistant</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            public UpdateSkillMetaRequestBody build() {
                return new UpdateSkillMetaRequestBody(this);
            } 

        } 

    }
}
