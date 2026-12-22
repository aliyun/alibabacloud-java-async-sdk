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
 * {@link CreateDerivedAtomicIndexRequest} extends {@link RequestModel}
 *
 * <p>CreateDerivedAtomicIndexRequest</p>
 */
public class CreateDerivedAtomicIndexRequest extends Request {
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

    private CreateDerivedAtomicIndexRequest(Builder builder) {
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

    public static CreateDerivedAtomicIndexRequest create() {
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

    public static final class Builder extends Request.Builder<CreateDerivedAtomicIndexRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(CreateDerivedAtomicIndexRequest request) {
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
         * <p>Required. Pass a JSON object. Example: {&quot;Name&quot;:&quot;avg_payment&quot;,&quot;DisplayName&quot;:&quot;Average payment amount&quot;,&quot;DataType&quot;:&quot;DOUBLE&quot;,&quot;DataDomainId&quot;:401,&quot;Expression&quot;:&quot;pay_amount / pay_order_count&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
         * <p>The operator user ID.</p>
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
         * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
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
        public CreateDerivedAtomicIndexRequest build() {
            return new CreateDerivedAtomicIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateDerivedAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>CreateDerivedAtomicIndexRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("DataType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Expression")
        @com.aliyun.core.annotation.Validation(required = true)
        private String expression;

        @com.aliyun.core.annotation.NameInMap("MetricDefinition")
        private String metricDefinition;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        private Command(Builder builder) {
            this.dataDomainId = builder.dataDomainId;
            this.dataType = builder.dataType;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.expression = builder.expression;
            this.metricDefinition = builder.metricDefinition;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
        }

        /**
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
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
         * @return metricDefinition
         */
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long dataDomainId; 
            private String dataType; 
            private String description; 
            private String displayName; 
            private String expression; 
            private String metricDefinition; 
            private String name; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.dataDomainId = model.dataDomainId;
                this.dataType = model.dataType;
                this.description = model.description;
                this.displayName = model.displayName;
                this.expression = model.expression;
                this.metricDefinition = model.metricDefinition;
                this.name = model.name;
            } 

            /**
             * <p>Required. The ID of the data domain in the business unit to which the target project belongs. Do not pass the project ID or business unit ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>Required. The data type of the metric result, such as BIGINT or DOUBLE. It must match the computing result and the project engine.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DOUBLE</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>Optional. The business meaning of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ab</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Required. The non-empty Chinese name. It is used for display in the product console and for name-based search.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Integration testing c21c3ac0ab</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Required. The formula written by using the English names of submitted atomic metrics in the same business unit, such as pay_amount / pay_order_count. Reference at least one metric. Do not pass @ID, the metric itself, or unsubmitted metrics.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa / 100</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>Optional. The business definition of the metric, such as &quot;Calculated based on the actual paid amount of orders, excluding refunds&quot;. It is not used for computation.</p>
             * 
             * <strong>example:</strong>
             * <p>Divide the value of atomic metric c21c3ac0aa by 100</p>
             */
            public Builder metricDefinition(String metricDefinition) {
                this.metricDefinition = metricDefinition;
                return this;
            }

            /**
             * <p>Required. The complete English name. Use a unique English name that complies with the naming conventions. The English name is used for subsequent expression references.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ab</p>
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
