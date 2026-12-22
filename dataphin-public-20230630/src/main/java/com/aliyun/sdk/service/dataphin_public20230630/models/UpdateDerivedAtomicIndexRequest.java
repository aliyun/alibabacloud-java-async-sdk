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
 * {@link UpdateDerivedAtomicIndexRequest} extends {@link RequestModel}
 *
 * <p>UpdateDerivedAtomicIndexRequest</p>
 */
public class UpdateDerivedAtomicIndexRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long atomicIndexId;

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

    private UpdateDerivedAtomicIndexRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.atomicIndexId = builder.atomicIndexId;
        this.command = builder.command;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDerivedAtomicIndexRequest create() {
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
     * @return atomicIndexId
     */
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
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

    public static final class Builder extends Request.Builder<UpdateDerivedAtomicIndexRequest, Builder> {
        private String regionId; 
        private Long atomicIndexId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDerivedAtomicIndexRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.atomicIndexId = request.atomicIndexId;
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
         * <p>Required. The ID of the derived atomic metric returned by CreateDerivedAtomicIndex.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223538</p>
         */
        public Builder atomicIndexId(Long atomicIndexId) {
            this.putQueryParameter("AtomicIndexId", atomicIndexId);
            this.atomicIndexId = atomicIndexId;
            return this;
        }

        /**
         * <p>Required. Pass a JSON object. Specify at least one field to modify. Unspecified fields retain their original values. Example: {&quot;Expression&quot;:&quot;pay_amount / pay_order_count&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
        public UpdateDerivedAtomicIndexRequest build() {
            return new UpdateDerivedAtomicIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateDerivedAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>UpdateDerivedAtomicIndexRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Expression")
        private String expression;

        @com.aliyun.core.annotation.NameInMap("MetricDefinition")
        private String metricDefinition;

        private Command(Builder builder) {
            this.dataDomainId = builder.dataDomainId;
            this.dataType = builder.dataType;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.expression = builder.expression;
            this.metricDefinition = builder.metricDefinition;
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

        public static final class Builder {
            private Long dataDomainId; 
            private String dataType; 
            private String description; 
            private String displayName; 
            private String expression; 
            private String metricDefinition; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.dataDomainId = model.dataDomainId;
                this.dataType = model.dataType;
                this.description = model.description;
                this.displayName = model.displayName;
                this.expression = model.expression;
                this.metricDefinition = model.metricDefinition;
            } 

            /**
             * <p>Optional. If omitted, the original data domain is retained. Pass the ID of the data domain in the business unit to which the target project belongs. Do not pass the project or business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>Optional. Cannot be empty if specified. The data type of the metric result, such as BIGINT or DOUBLE. Must match the calculation result and the project engine.</p>
             * 
             * <strong>example:</strong>
             * <p>DOUBLE</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>Optional. The business meaning. If omitted, the current description is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ab</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still provide other required parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>Edit c21c3ac0ab</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional. If omitted, the original formula is retained. Write the formula using the English names of submitted atomic metrics in the same business unit, such as pay_amount / pay_order_count. Reference at least one metric. Do not pass @ID, the metric itself, or unsubmitted metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa / 10</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>Optional. The business definition of the metric, such as &quot;Calculated based on the actual paid amount of orders, excluding refunds&quot;. Not used for calculation.</p>
             * 
             * <strong>example:</strong>
             * <p>Divide the value of atomic metric c21c3ac0aa by 10</p>
             */
            public Builder metricDefinition(String metricDefinition) {
                this.metricDefinition = metricDefinition;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
