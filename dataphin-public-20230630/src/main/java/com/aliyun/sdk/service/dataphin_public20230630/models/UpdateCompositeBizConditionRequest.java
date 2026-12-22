// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link UpdateCompositeBizConditionRequest} extends {@link RequestModel}
 *
 * <p>UpdateCompositeBizConditionRequest</p>
 */
public class UpdateCompositeBizConditionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizConditionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bizConditionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Command")
    @com.aliyun.core.annotation.Validation(required = true)
    private Command command;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private UpdateCompositeBizConditionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizConditionId = builder.bizConditionId;
        this.command = builder.command;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCompositeBizConditionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizConditionId
     */
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    /**
     * @return command
     */
    public Command getCommand() {
        return this.command;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<UpdateCompositeBizConditionRequest, Builder> {
        private String regionId; 
        private Long bizConditionId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCompositeBizConditionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizConditionId = request.bizConditionId;
            this.command = request.command;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Required. The ID of the composite business condition. You can obtain this ID from CreateCompositeBizCondition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223544</p>
         */
        public Builder bizConditionId(Long bizConditionId) {
            this.putQueryParameter("BizConditionId", bizConditionId);
            this.bizConditionId = bizConditionId;
            return this;
        }

        /**
         * <p>Required. Pass this parameter as a JSON object. You must provide at least one change in addition to BizEntityId. Example: {&quot;BizEntityId&quot;:202,&quot;Expression&quot;:&quot;is_paid AND is_online&quot;}. Replace the ID, name, and expression in the example with actual values.</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to pass Env separately.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public UpdateCompositeBizConditionRequest build() {
            return new UpdateCompositeBizConditionRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateCompositeBizConditionRequest} extends {@link TeaModel}
     *
     * <p>UpdateCompositeBizConditionRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizEntityId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long bizEntityId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Expression")
        private String expression;

        private Command(Builder builder) {
            this.bizEntityId = builder.bizEntityId;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.expression = builder.expression;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
        }

        /**
         * @return bizEntityId
         */
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return expression
         */
        public String getExpression() {
            return this.expression;
        }

        public static final class Builder {
            private Long bizEntityId; 
            private String description; 
            private String displayName; 
            private String expression; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.bizEntityId = model.bizEntityId;
                this.description = model.description;
                this.displayName = model.displayName;
                this.expression = model.expression;
            } 

            /**
             * <p>Required. The ID of the online business object or business activity in the current business unit. You must pass the original ID even if you only modify the description. You can switch entities only when the status is DRAFT. When switching, you must also pass a new Expression.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizEntityId(Long bizEntityId) {
                this.bizEntityId = bizEntityId;
                return this;
            }

            /**
             * <p>Optional. The business meaning. If omitted, the current description is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0az</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>Edit c21c3ac0az</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional when modifying only basic information. Required when switching business entities. Specify at least two submitted, unique English names of conditions that belong to the same entity, separated by spaces. Use only AND or only OR, such as is_paid AND is_online. Each name must be 1 to 64 characters in length and can contain only letters, digits, and underscores. It is case-insensitive. Do not mix operators, use parentheses, use NOT, or reference the condition itself. All conditions must have exactly one set of common source tables and validity periods.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ax OR c21c3ac0ay</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
