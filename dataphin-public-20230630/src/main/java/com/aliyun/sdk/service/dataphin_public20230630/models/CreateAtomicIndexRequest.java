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
 * {@link CreateAtomicIndexRequest} extends {@link RequestModel}
 *
 * <p>CreateAtomicIndexRequest</p>
 */
public class CreateAtomicIndexRequest extends Request {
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

    private CreateAtomicIndexRequest(Builder builder) {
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

    public static CreateAtomicIndexRequest create() {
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

    public static final class Builder extends Request.Builder<CreateAtomicIndexRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAtomicIndexRequest request) {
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
         * <p>Required. Pass as a JSON object. The following example uses an event fact table. Example: {&quot;Name&quot;:&quot;pay_amount&quot;,&quot;DisplayName&quot;:&quot;Payment amount&quot;,&quot;BizEntityId&quot;:202,&quot;DataType&quot;:&quot;DOUBLE&quot;,&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;SUM(amount)&quot;,&quot;IsAccSum&quot;:true}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
         * <p>Required. The positive integer ID of the destination project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to specify Env.</p>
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
        public CreateAtomicIndexRequest build() {
            return new CreateAtomicIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>CreateAtomicIndexRequest</p>
     */
    public static class Logics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Expression")
        @com.aliyun.core.annotation.Validation(required = true)
        private String expression;

        @com.aliyun.core.annotation.NameInMap("IsAccSum")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean isAccSum;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("TimeColumnId")
        private Long timeColumnId;

        @com.aliyun.core.annotation.NameInMap("TimeFormat")
        private String timeFormat;

        private Logics(Builder builder) {
            this.expression = builder.expression;
            this.isAccSum = builder.isAccSum;
            this.modelId = builder.modelId;
            this.timeColumnId = builder.timeColumnId;
            this.timeFormat = builder.timeFormat;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Logics create() {
            return builder().build();
        }

        /**
         * @return expression
         */
        public String getExpression() {
            return this.expression;
        }

        /**
         * @return isAccSum
         */
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return timeColumnId
         */
        public Long getTimeColumnId() {
            return this.timeColumnId;
        }

        /**
         * @return timeFormat
         */
        public String getTimeFormat() {
            return this.timeFormat;
        }

        public static final class Builder {
            private String expression; 
            private Boolean isAccSum; 
            private Long modelId; 
            private Long timeColumnId; 
            private String timeFormat; 

            private Builder() {
            } 

            private Builder(Logics model) {
                this.expression = model.expression;
                this.isAccSum = model.isAccSum;
                this.modelId = model.modelId;
                this.timeColumnId = model.timeColumnId;
                this.timeFormat = model.timeFormat;
            } 

            /**
             * <p>Required. The computing expression based on the source field of this item, such as SUM(amount). Do not pass a complete SELECT statement.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>SUM(rpc_amount)</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>Required for each computing logic. Pass a Boolean value of true or false to indicate whether the result can be accumulated. Do not omit this parameter instead of passing false.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isAccSum(Boolean isAccSum) {
                this.isAccSum = isAccSum;
                return this;
            }

            /**
             * <p>Required. Select the associated dimension table for a business object, and the associated fact table for a business activity. Pass the ID of a submitted logical table that you have view permissions for. Configure one logic for each time granularity. Streaming tables are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>Optional for event fact tables. Required for process fact tables. Pass the ID of the submitted event time field of the table. Required for dimension tables and snapshot fact tables. Pass the ID of the statistical period identifier field and specify TimeFormat.</p>
             * 
             * <strong>example:</strong>
             * <p>223393</p>
             */
            public Builder timeColumnId(Long timeColumnId) {
                this.timeColumnId = timeColumnId;
                return this;
            }

            /**
             * <p>Required for dimension tables and snapshot fact tables. Specify a time format that matches the data in TimeColumnId, such as yyyyMMdd. Optional for event and process fact tables.</p>
             * 
             * <strong>example:</strong>
             * <p>yyyy-MM-dd HH:mm:ss</p>
             */
            public Builder timeFormat(String timeFormat) {
                this.timeFormat = timeFormat;
                return this;
            }

            public Logics build() {
                return new Logics(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>CreateAtomicIndexRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizEntityId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long bizEntityId;

        @com.aliyun.core.annotation.NameInMap("DataType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Logics")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Logics> logics;

        @com.aliyun.core.annotation.NameInMap("MetricDefinition")
        private String metricDefinition;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        private Command(Builder builder) {
            this.bizEntityId = builder.bizEntityId;
            this.dataType = builder.dataType;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.logics = builder.logics;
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
         * @return bizEntityId
         */
        public Long getBizEntityId() {
            return this.bizEntityId;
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
         * @return logics
         */
        public java.util.List<Logics> getLogics() {
            return this.logics;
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
            private Long bizEntityId; 
            private String dataType; 
            private String description; 
            private String displayName; 
            private java.util.List<Logics> logics; 
            private String metricDefinition; 
            private String name; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.bizEntityId = model.bizEntityId;
                this.dataType = model.dataType;
                this.description = model.description;
                this.displayName = model.displayName;
                this.logics = model.logics;
                this.metricDefinition = model.metricDefinition;
                this.name = model.name;
            } 

            /**
             * <p>Required. The ID of the online business object or business activity in the current business unit. Dimension tables are used when a business object is selected, and fact tables are used when a business activity is selected.</p>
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
             * <p>Required. The data type of the metric result, such as BIGINT or DOUBLE. It must match the computing result and the project engine.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>Optional. The business meaning of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Required. A non-empty Chinese name used for display in the product console and search by name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Integration test c21c3ac0aa</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Required. A non-empty array. Configure each time granularity only once. You must specify IsAccSum for each item, including false.</p>
             * <p>This parameter is required.</p>
             */
            public Builder logics(java.util.List<Logics> logics) {
                this.logics = logics;
                return this;
            }

            /**
             * <p>Optional. The business definition of the metric, such as &quot;Calculated based on the actual paid amount of orders, excluding refunds&quot;. It is not used for execution.</p>
             * 
             * <strong>example:</strong>
             * <p>Total integration test amount</p>
             */
            public Builder metricDefinition(String metricDefinition) {
                this.metricDefinition = metricDefinition;
                return this;
            }

            /**
             * <p>Required. The full English name. Use a unique English name that complies with naming conventions. Use the English name for subsequent expression references.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa</p>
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
