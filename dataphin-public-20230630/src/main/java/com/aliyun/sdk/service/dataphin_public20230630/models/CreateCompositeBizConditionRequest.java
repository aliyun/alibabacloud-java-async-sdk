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
 * {@link CreateCompositeBizConditionRequest} extends {@link RequestModel}
 *
 * <p>CreateCompositeBizConditionRequest</p>
 */
public class CreateCompositeBizConditionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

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

    private CreateCompositeBizConditionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.command = builder.command;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCompositeBizConditionRequest create() {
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

    public static final class Builder extends Request.Builder<CreateCompositeBizConditionRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(CreateCompositeBizConditionRequest request) {
            super(request);
            this.regionId = request.regionId;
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
         * <p>Required. Pass this parameter as a JSON object. Example: {&quot;Name&quot;:&quot;paid_online&quot;,&quot;DisplayName&quot;:&quot;Paid online&quot;,&quot;BizEntityId&quot;:202,&quot;Expression&quot;:&quot;is_paid AND is_online&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
         * <p>Required. The positive integer ID of the target project. In Basic mode, this operates on the production environment. In Standard mode, this operates on the development environment. You do not need to pass the Env parameter.</p>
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
        public CreateCompositeBizConditionRequest build() {
            return new CreateCompositeBizConditionRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateCompositeBizConditionRequest} extends {@link TeaModel}
     *
     * <p>CreateCompositeBizConditionRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizEntityId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long bizEntityId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Expression")
        @com.aliyun.core.annotation.Validation(required = true)
        private String expression;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        private Command(Builder builder) {
            this.bizEntityId = builder.bizEntityId;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.expression = builder.expression;
            this.name = builder.name;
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

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long bizEntityId; 
            private String description; 
            private String displayName; 
            private String expression; 
            private String name; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.bizEntityId = model.bizEntityId;
                this.description = model.description;
                this.displayName = model.displayName;
                this.expression = model.expression;
                this.name = model.name;
            } 

            /**
             * <p>Required. The ID of the online business object or business activity in the current business unit. All conditions referenced in the expression must belong to this entity.</p>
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
             * <p>Optional. The business meaning of the condition.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0az</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Required. A non-empty Chinese name used for display in the product console and for name-based searches.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Integration test c21c3ac0az</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Required. At least two unique, submitted condition English names that belong to the same entity, separated by spaces. Use only AND or only OR, such as is_paid AND is_online. Names are limited to 1 to 64 letters, digits, and underscores, and are case-insensitive. Do not mix operators, use parentheses, use NOT, or reference the condition itself. All conditions must share exactly one set of common source tables and timeliness.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ax AND c21c3ac0ay</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>Required. The complete English name. Use a unique English name that complies with naming conventions. The English name is used for subsequent expression references.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0az</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
