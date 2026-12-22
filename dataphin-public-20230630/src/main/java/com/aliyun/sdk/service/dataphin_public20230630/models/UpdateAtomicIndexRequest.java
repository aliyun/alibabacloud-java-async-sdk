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
 * {@link UpdateAtomicIndexRequest} extends {@link RequestModel}
 *
 * <p>UpdateAtomicIndexRequest</p>
 */
public class UpdateAtomicIndexRequest extends Request {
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

    private UpdateAtomicIndexRequest(Builder builder) {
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

    public static UpdateAtomicIndexRequest create() {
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

    public static final class Builder extends Request.Builder<UpdateAtomicIndexRequest, Builder> {
        private String regionId; 
        private Long atomicIndexId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAtomicIndexRequest request) {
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
         * <p>Required. The ID of the native atomic metric returned by CreateAtomicIndex.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        public Builder atomicIndexId(Long atomicIndexId) {
            this.putQueryParameter("AtomicIndexId", atomicIndexId);
            this.atomicIndexId = atomicIndexId;
            return this;
        }

        /**
         * <p>Required. Pass the value as a JSON object. Specify at least one item to be modified. Unpassed fields retain their original values. The following example uses an event fact table. Example: {&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;SUM(net_amount)&quot;,&quot;IsAccSum&quot;:true}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
        public UpdateAtomicIndexRequest build() {
            return new UpdateAtomicIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>UpdateAtomicIndexRequest</p>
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
             * <p>Required. The calculation expression based on the source field of this item, such as SUM(amount). Do not pass a complete SELECT statement.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>COUNT(rpc_amount)</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>Required for each calculation logic. Pass the Boolean value true or false to specify whether the result can be accumulated. Do not omit this parameter instead of passing false.</p>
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
             * <p>Required. For a business object, select its associated dimension table. For a business activity, select its associated fact table. Pass the ID of a submitted logical table that you have view permissions for. Configure one logic for each time granularity. Streaming tables are not supported.</p>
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
             * <p>Optional for event fact tables. Required for process fact tables. Pass the ID of the submitted event time field of the table. Required for dimension tables and snapshot fact tables. Pass the ID of the statistical period identifier field, and specify TimeFormat.</p>
             * 
             * <strong>example:</strong>
             * <p>223393</p>
             */
            public Builder timeColumnId(Long timeColumnId) {
                this.timeColumnId = timeColumnId;
                return this;
            }

            /**
             * <p>Required for dimension tables and snapshot fact tables. Specify the time format consistent with the data in TimeColumnId, such as yyyyMMdd. Optional for event and process fact tables.</p>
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
     * {@link UpdateAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>UpdateAtomicIndexRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Logics")
        private java.util.List<Logics> logics;

        @com.aliyun.core.annotation.NameInMap("MetricDefinition")
        private String metricDefinition;

        private Command(Builder builder) {
            this.dataType = builder.dataType;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.logics = builder.logics;
            this.metricDefinition = builder.metricDefinition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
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

        public static final class Builder {
            private String dataType; 
            private String description; 
            private String displayName; 
            private java.util.List<Logics> logics; 
            private String metricDefinition; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.dataType = model.dataType;
                this.description = model.description;
                this.displayName = model.displayName;
                this.logics = model.logics;
                this.metricDefinition = model.metricDefinition;
            } 

            /**
             * <p>Optional. Cannot be blank if specified. The data type of the metric result, such as BIGINT or DOUBLE. It must match the calculation result and the project engine.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>Optional. The business meaning. If omitted, the current description is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>Edit c21c3ac0aa</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional. If omitted, the original value is retained. If provided, it must be non-empty and completely replace the logic for each time granularity. Configure each time granularity only once. You must specify IsAccSum for each item, including false.</p>
             */
            public Builder logics(java.util.List<Logics> logics) {
                this.logics = logics;
                return this;
            }

            /**
             * <p>Optional. The business caliber description of the metric, such as &quot;Statistics based on the actual paid amount of orders, excluding refunds&quot;. It is not used for calculation.</p>
             * 
             * <strong>example:</strong>
             * <p>Count the number of records with non-null joint debugging amounts</p>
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
