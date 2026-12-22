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
 * {@link BatchCreateDerivedIndexesRequest} extends {@link RequestModel}
 *
 * <p>BatchCreateDerivedIndexesRequest</p>
 */
public class BatchCreateDerivedIndexesRequest extends Request {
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

    private BatchCreateDerivedIndexesRequest(Builder builder) {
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

    public static BatchCreateDerivedIndexesRequest create() {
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

    public static final class Builder extends Request.Builder<BatchCreateDerivedIndexesRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(BatchCreateDerivedIndexesRequest request) {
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
         * <p>Required. The JSON object. The following example uses a common atomic metric and a business condition to calculate statistics across the entire table. Example: {&quot;Items&quot;:[{&quot;Name&quot;:&quot;paid_amount_1d&quot;,&quot;DisplayName&quot;:&quot;Payment amount in the last day&quot;,&quot;AtomicIndexId&quot;:501,&quot;StatPeriodId&quot;:601,&quot;Parents&quot;:[{&quot;AtomicIndexId&quot;:501,&quot;BizConditionId&quot;:701}]}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
        public BatchCreateDerivedIndexesRequest build() {
            return new BatchCreateDerivedIndexesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchCreateDerivedIndexesRequest} extends {@link TeaModel}
     *
     * <p>BatchCreateDerivedIndexesRequest</p>
     */
    public static class Dimensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModelId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Role")
        private String role;

        private Dimensions(Builder builder) {
            this.modelId = builder.modelId;
            this.path = builder.path;
            this.role = builder.role;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dimensions create() {
            return builder().build();
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        public static final class Builder {
            private Long modelId; 
            private String path; 
            private String role; 

            private Builder() {
            } 

            private Builder(Dimensions model) {
                this.modelId = model.modelId;
                this.path = model.path;
                this.role = model.role;
            } 

            /**
             * <p>Required for each dimension. The dimension table ID, which is obtained from Dimensions[].ModelId of the current source.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>Optional. The path. Copy Paths[].Path from the source as is. This parameter is required only when the path cannot be uniquely determined by ModelId and Role. Do not concatenate the path manually.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>Optional. The role. Use the original value of the corresponding Paths[].Role. Pass this parameter to eliminate ambiguity when a dimension has multiple roles. You cannot use the Chinese name of the role.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            public Dimensions build() {
                return new Dimensions(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateDerivedIndexesRequest} extends {@link TeaModel}
     *
     * <p>BatchCreateDerivedIndexesRequest</p>
     */
    public static class Parents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private Long bizConditionId;

        @com.aliyun.core.annotation.NameInMap("Dimensions")
        private java.util.List<Dimensions> dimensions;

        private Parents(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.bizConditionId = builder.bizConditionId;
            this.dimensions = builder.dimensions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parents create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        /**
         * @return bizConditionId
         */
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        /**
         * @return dimensions
         */
        public java.util.List<Dimensions> getDimensions() {
            return this.dimensions;
        }

        public static final class Builder {
            private Long atomicIndexId; 
            private Long bizConditionId; 
            private java.util.List<Dimensions> dimensions; 

            private Builder() {
            } 

            private Builder(Parents model) {
                this.atomicIndexId = model.atomicIndexId;
                this.bizConditionId = model.bizConditionId;
                this.dimensions = model.dimensions;
            } 

            /**
             * <p>Required for each source. The corresponding Parents[].AtomicIndexId returned by GetDerivedIndexOptions. The same source can only appear once. For derived atomic metrics, you must specify the actual source IDs separately.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>Optional. The business condition ID. You can select at most one business condition for each source. You can only use the BizConditionId from the BizConditions list of the same source. If omitted, no condition is applied to the source.</p>
             * 
             * <strong>example:</strong>
             * <p>223532</p>
             */
            public Builder bizConditionId(Long bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            /**
             * <p>Optional. The dimensions. If omitted or set to [], it indicates that this source is not divided by dimension. For multiple sources, you must select the same combination of dimensions and roles. The same dimension and role cannot be repeated.</p>
             */
            public Builder dimensions(java.util.List<Dimensions> dimensions) {
                this.dimensions = dimensions;
                return this;
            }

            public Parents build() {
                return new Parents(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateDerivedIndexesRequest} extends {@link TeaModel}
     *
     * <p>BatchCreateDerivedIndexesRequest</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("MetricDefinition")
        private String metricDefinition;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Parents")
        private java.util.List<Parents> parents;

        @com.aliyun.core.annotation.NameInMap("StatPeriodId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long statPeriodId;

        private Items(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.metricDefinition = builder.metricDefinition;
            this.name = builder.name;
            this.parents = builder.parents;
            this.statPeriodId = builder.statPeriodId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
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

        /**
         * @return parents
         */
        public java.util.List<Parents> getParents() {
            return this.parents;
        }

        /**
         * @return statPeriodId
         */
        public Long getStatPeriodId() {
            return this.statPeriodId;
        }

        public static final class Builder {
            private Long atomicIndexId; 
            private String description; 
            private String displayName; 
            private String metricDefinition; 
            private String name; 
            private java.util.List<Parents> parents; 
            private Long statPeriodId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.atomicIndexId = model.atomicIndexId;
                this.description = model.description;
                this.displayName = model.displayName;
                this.metricDefinition = model.metricDefinition;
                this.name = model.name;
                this.parents = model.parents;
                this.statPeriodId = model.statPeriodId;
            } 

            /**
             * <p>Required. The ID of the submitted atomic metric to be calculated for this item. It must be consistent with the input parameter of GetDerivedIndexOptions. You can select a native or derived atomic metric.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>Optional. The business meaning of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ad</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Required. The non-empty Chinese display name. It is used for display in the product console and for name-based search.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>联调c21c3ac0ad</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional. The business definition description of the metric, such as &quot;Calculated based on the actual payment amount of orders, excluding refunds&quot;. It is not used to execute calculations.</p>
             * 
             * <strong>example:</strong>
             * <p>Calculate the metric value for the last day by common dimension</p>
             */
            public Builder metricDefinition(String metricDefinition) {
                this.metricDefinition = metricDefinition;
                return this;
            }

            /**
             * <p>Required. The full English name. Each derived metric must be named individually. Use different names within the same batch.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ad</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Optional. The parent items. If omitted or set to [], it indicates full-table statistics without conditions. Fill in the items separately according to the sources returned by GetDerivedIndexOptions. When selecting dimensions, the dimension IDs and role sets of all sources must be consistent, but the statistical paths can be different.</p>
             */
            public Builder parents(java.util.List<Parents> parents) {
                this.parents = parents;
                return this;
            }

            /**
             * <p>Required. The statistical period ID obtained from ListStatPeriods. It must be consistent with the period used to query candidate configurations for this item. Do not pass enumeration names such as DAY.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>120024</p>
             */
            public Builder statPeriodId(Long statPeriodId) {
                this.statPeriodId = statPeriodId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchCreateDerivedIndexesRequest} extends {@link TeaModel}
     *
     * <p>BatchCreateDerivedIndexesRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        private Command(Builder builder) {
            this.items = builder.items;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        public static final class Builder {
            private java.util.List<Items> items; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.items = model.items;
            } 

            /**
             * <p>Required. The non-empty array of derived metric definitions. The array cannot contain null values. All items are written to the same project. Each item independently selects an atomic metric and a statistical period. The data type inherits the data type of the selected atomic metric. The results correspond to the input by array index.</p>
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
