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
 * {@link UpdateFactTableRequest} extends {@link RequestModel}
 *
 * <p>UpdateFactTableRequest</p>
 */
public class UpdateFactTableRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Command")
    @com.aliyun.core.annotation.Validation(required = true)
    private Command command;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long modelId;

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

    private UpdateFactTableRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.command = builder.command;
        this.modelId = builder.modelId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateFactTableRequest create() {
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
     * @return modelId
     */
    public Long getModelId() {
        return this.modelId;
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

    public static final class Builder extends Request.Builder<UpdateFactTableRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long modelId; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateFactTableRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.command = request.command;
            this.modelId = request.modelId;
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
         * <p>Required. The command passed as a JSON object. Specify at least one item to be modified. Unspecified fields retain their original values. The following example replaces all upstream dependencies. Example: {&quot;Schedule&quot;:{&quot;UpstreamNodes&quot;:[{&quot;NodeId&quot;:&quot;node_123&quot;}]}}. Replace the IDs, names, and expressions in the example with actual values.</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
            return this;
        }

        /**
         * <p>Required. The model ID of the fact table. You can obtain this value from the CreateFactTable operation or the FACT row in the response of the ListLogicalTables operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        public Builder modelId(Long modelId) {
            this.putQueryParameter("ModelId", modelId);
            this.modelId = modelId;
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
         * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to specify the Env parameter.</p>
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
        public UpdateFactTableRequest build() {
            return new UpdateFactTableRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class Dependencies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliasName")
        private String aliasName;

        @com.aliyun.core.annotation.NameInMap("FieldNames")
        private java.util.List<String> fieldNames;

        private Dependencies(Builder builder) {
            this.aliasName = builder.aliasName;
            this.fieldNames = builder.fieldNames;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dependencies create() {
            return builder().build();
        }

        /**
         * @return aliasName
         */
        public String getAliasName() {
            return this.aliasName;
        }

        /**
         * @return fieldNames
         */
        public java.util.List<String> getFieldNames() {
            return this.fieldNames;
        }

        public static final class Builder {
            private String aliasName; 
            private java.util.List<String> fieldNames; 

            private Builder() {
            } 

            private Builder(Dependencies model) {
                this.aliasName = model.aliasName;
                this.fieldNames = model.fieldNames;
            } 

            /**
             * <p>Required for each Dependencies element. The AliasName defined in Sources, such as src. Matching is case-insensitive.</p>
             * 
             * <strong>example:</strong>
             * <p>src</p>
             */
            public Builder aliasName(String aliasName) {
                this.aliasName = aliasName;
                return this;
            }

            /**
             * <p>Required for each Dependencies element. A non-empty array of source field names, such as [&quot;order_id&quot;,&quot;amount&quot;]. Specify the source field names without alias prefixes. Empty items are not accepted.</p>
             */
            public Builder fieldNames(java.util.List<String> fieldNames) {
                this.fieldNames = fieldNames;
                return this;
            }

            public Dependencies build() {
                return new Dependencies(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class Relations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("PartitionMappingType")
        private String partitionMappingType;

        @com.aliyun.core.annotation.NameInMap("RefDimId")
        private Long refDimId;

        @com.aliyun.core.annotation.NameInMap("RelationType")
        private String relationType;

        @com.aliyun.core.annotation.NameInMap("Role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("RoleDisplayName")
        private String roleDisplayName;

        private Relations(Builder builder) {
            this.defaultValue = builder.defaultValue;
            this.partitionMappingType = builder.partitionMappingType;
            this.refDimId = builder.refDimId;
            this.relationType = builder.relationType;
            this.role = builder.role;
            this.roleDisplayName = builder.roleDisplayName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Relations create() {
            return builder().build();
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return partitionMappingType
         */
        public String getPartitionMappingType() {
            return this.partitionMappingType;
        }

        /**
         * @return refDimId
         */
        public Long getRefDimId() {
            return this.refDimId;
        }

        /**
         * @return relationType
         */
        public String getRelationType() {
            return this.relationType;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return roleDisplayName
         */
        public String getRoleDisplayName() {
            return this.roleDisplayName;
        }

        public static final class Builder {
            private String defaultValue; 
            private String partitionMappingType; 
            private Long refDimId; 
            private String relationType; 
            private String role; 
            private String roleDisplayName; 

            private Builder() {
            } 

            private Builder(Relations model) {
                this.defaultValue = model.defaultValue;
                this.partitionMappingType = model.partitionMappingType;
                this.refDimId = model.refDimId;
                this.relationType = model.relationType;
                this.role = model.role;
                this.roleDisplayName = model.roleDisplayName;
            } 

            /**
             * <p>Required and cannot be empty when RelationType is set to USE_DEFAULT. Used for unmatched dimension values. Can be omitted when RelationType is set to KEEP_ORIGINAL.</p>
             * 
             * <strong>example:</strong>
             * <p>-1</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>Optional. The partition mapping type. Valid values:</p>
             * <ul>
             * <li>TIME_ALIGN: Aligns by time. This is the default value.</li>
             * <li>MAXPT_ALIGN: Uses the latest partition.
             * When referencing an hourly dimension, only hourly or minute tables can be aligned by time. When referencing a minute dimension, only minute tables can be aligned by time.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TIME_ALIGN</p>
             */
            public Builder partitionMappingType(String partitionMappingType) {
                this.partitionMappingType = partitionMappingType;
                return this;
            }

            /**
             * <p>Required for each relation. The model ID of the referenced dimension table that you have view permissions for. You can select it from the DIM results of the ListLogicalTables operation.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder refDimId(Long refDimId) {
                this.refDimId = refDimId;
                return this;
            }

            /**
             * <p>Optional. The processing method when a dimension value is not matched. Valid values:</p>
             * <ul>
             * <li>KEEP_ORIGINAL: Retains the original value. This is the default value.</li>
             * <li>USE_DEFAULT: Uses the specified default value. You must also specify DefaultValue.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>USE_DEFAULT</p>
             */
            public Builder relationType(String relationType) {
                this.relationType = relationType;
                return this;
            }

            /**
             * <p>Required for each relation. A non-empty dimension role identifier, such as buyer. Different business roles referencing the same dimension should be named separately.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>Optional. The Chinese name of the role, such as 买家. Used for display purposes only and cannot replace Role.</p>
             * 
             * <strong>example:</strong>
             * <p>关联普通维度</p>
             */
            public Builder roleDisplayName(String roleDisplayName) {
                this.roleDisplayName = roleDisplayName;
                return this;
            }

            public Relations build() {
                return new Relations(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class Attributes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeType")
        private String attributeType;

        @com.aliyun.core.annotation.NameInMap("BizProcessId")
        private Long bizProcessId;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Dependencies")
        private java.util.List<Dependencies> dependencies;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("FieldLogicFragment")
        private String fieldLogicFragment;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Partition")
        private Boolean partition;

        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private Boolean primaryKey;

        @com.aliyun.core.annotation.NameInMap("Relations")
        private java.util.List<Relations> relations;

        private Attributes(Builder builder) {
            this.attributeType = builder.attributeType;
            this.bizProcessId = builder.bizProcessId;
            this.dataType = builder.dataType;
            this.dependencies = builder.dependencies;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.fieldLogicFragment = builder.fieldLogicFragment;
            this.id = builder.id;
            this.name = builder.name;
            this.partition = builder.partition;
            this.primaryKey = builder.primaryKey;
            this.relations = builder.relations;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Attributes create() {
            return builder().build();
        }

        /**
         * @return attributeType
         */
        public String getAttributeType() {
            return this.attributeType;
        }

        /**
         * @return bizProcessId
         */
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return dependencies
         */
        public java.util.List<Dependencies> getDependencies() {
            return this.dependencies;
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
         * @return fieldLogicFragment
         */
        public String getFieldLogicFragment() {
            return this.fieldLogicFragment;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return partition
         */
        public Boolean getPartition() {
            return this.partition;
        }

        /**
         * @return primaryKey
         */
        public Boolean getPrimaryKey() {
            return this.primaryKey;
        }

        /**
         * @return relations
         */
        public java.util.List<Relations> getRelations() {
            return this.relations;
        }

        public static final class Builder {
            private String attributeType; 
            private Long bizProcessId; 
            private String dataType; 
            private java.util.List<Dependencies> dependencies; 
            private String description; 
            private String displayName; 
            private String fieldLogicFragment; 
            private Long id; 
            private String name; 
            private Boolean partition; 
            private Boolean primaryKey; 
            private java.util.List<Relations> relations; 

            private Builder() {
            } 

            private Builder(Attributes model) {
                this.attributeType = model.attributeType;
                this.bizProcessId = model.bizProcessId;
                this.dataType = model.dataType;
                this.dependencies = model.dependencies;
                this.description = model.description;
                this.displayName = model.displayName;
                this.fieldLogicFragment = model.fieldLogicFragment;
                this.id = model.id;
                this.name = model.name;
                this.partition = model.partition;
                this.primaryKey = model.primaryKey;
                this.relations = model.relations;
            } 

            /**
             * <p>The attribute type for common fields. Valid values:</p>
             * <ul>
             * <li>REF: Common attribute. This is the default value for new fields.</li>
             * <li>MEASURE: Measure.</li>
             * <li>EVENT_TIME: Event time. Supported by event and process tables.</li>
             * <li>BIZ_PROCESS_BEGIN_TIME: Start time. Supported only by process tables.</li>
             * <li>BIZ_PROCESS_END_TIME: End time. Supported only by process tables.</li>
             * <li>SNAP_TIME: Snapshot time. Supported only by snapshot tables.
             * Omit this parameter when retaining system partitions. Primary keys are identified by the PrimaryKey parameter.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>REF</p>
             */
            public Builder attributeType(String attributeType) {
                this.attributeType = attributeType;
                return this;
            }

            /**
             * <p>Used only for the EVENT_TIME field of process fact tables. Required when adding such a field. For existing fields, you can retain the original value. Pass the ID of an online event business process. Do not pass this parameter for other fields.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizProcessId(Long bizProcessId) {
                this.bizProcessId = bizProcessId;
                return this;
            }

            /**
             * <p>Required for new fields. The data type supported by the computing engine, such as BIGINT or STRING. Can be omitted when modifying existing fields. You cannot change the data type of system partition fields.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The list of source fields read by this field. Each item corresponds to a source alias. If specified, the list is fully replaced. Pass [] to clear it. If omitted, the original list is retained. When modifying a source alias, update the references here accordingly.</p>
             */
            public Builder dependencies(java.util.List<Dependencies> dependencies) {
                this.dependencies = dependencies;
                return this;
            }

            /**
             * <p>Optional. The meaning or usage instructions of the field, applicable only to the current field. If omitted, the original value is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>Primary key of the associated common dimension</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The Chinese name of the field. If omitted when updating an existing field, the original value is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>关联普通维度</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The calculation or value retrieval expression for the target field, such as src.order_id. When referencing source fields, the alias must correspond to Sources, and the referenced fields must be listed in Dependencies. If omitted, the original expression is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>src.rpc_dim_id</p>
             */
            public Builder fieldLogicFragment(String fieldLogicFragment) {
                this.fieldLogicFragment = fieldLogicFragment;
                return this;
            }

            /**
             * <p>Required when modifying an existing field. The field ID from the draft details. Each ID can appear only once. Omit Id for new fields. You cannot use array subscripts or field names instead of IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>223521</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Required for new fields. Omit for existing fields to retain the original name. Field names in the table are case-insensitive and must be unique. You cannot rename system partition fields.</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_dim_id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the field is a partition field. System partitions must retain their original IDs and cannot be changed to common fields. Partition fields cannot be set as primary keys or associated with dimensions.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder partition(Boolean partition) {
                this.partition = partition;
                return this;
            }

            /**
             * <p>Specifies whether the field is a primary key. Partition fields cannot be set as primary keys. If omitted for new fields, the default value is false. If omitted for existing fields, the original value is retained. A fact table can have at most one primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder primaryKey(Boolean primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * <p>Non-partition fields can be associated with dimensions. If specified, the list is fully replaced. If omitted, the original list is retained. Pass [] to remove all associations. Partition fields cannot have non-empty associations.</p>
             */
            public Builder relations(java.util.List<Relations> relations) {
                this.relations = relations;
                return this;
            }

            public Attributes build() {
                return new Attributes(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class DependencyPeriod extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DependencyPeriodType")
        private String dependencyPeriodType;

        @com.aliyun.core.annotation.NameInMap("PeriodOffset")
        private Integer periodOffset;

        private DependencyPeriod(Builder builder) {
            this.dependencyPeriodType = builder.dependencyPeriodType;
            this.periodOffset = builder.periodOffset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DependencyPeriod create() {
            return builder().build();
        }

        /**
         * @return dependencyPeriodType
         */
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        /**
         * @return periodOffset
         */
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

        public static final class Builder {
            private String dependencyPeriodType; 
            private Integer periodOffset; 

            private Builder() {
            } 

            private Builder(DependencyPeriod model) {
                this.dependencyPeriodType = model.dependencyPeriodType;
                this.periodOffset = model.periodOffset;
            } 

            /**
             * <p>Required when DependencyPeriod is provided. CURRENT_PERIOD indicates the current day. LAST_PERIOD indicates the previous day. LAST_N_PERIOD indicates the previous N days. LAST_24_HOUR indicates the 24 hours before the current scheduled run time. CURRENT_PERIOD cannot be selected for self-dependencies. The project root node uses CURRENT_PERIOD.</p>
             * 
             * <strong>example:</strong>
             * <p>CURRENT_PERIOD</p>
             */
            public Builder dependencyPeriodType(String dependencyPeriodType) {
                this.dependencyPeriodType = dependencyPeriodType;
                return this;
            }

            /**
             * <p>Required when DependencyPeriodType is LAST_N_PERIOD. Pass the offset in days. For example, 3 indicates an offset of 3 days backward. To align with the product console, we recommend passing an integer from 1 to 15. This parameter can be omitted for other types.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodOffset(Integer periodOffset) {
                this.periodOffset = periodOffset;
                return this;
            }

            public DependencyPeriod build() {
                return new DependencyPeriod(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class UpstreamNodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddManually")
        private Boolean addManually;

        @com.aliyun.core.annotation.NameInMap("AutoParse")
        private Boolean autoParse;

        @com.aliyun.core.annotation.NameInMap("BizType")
        private String bizType;

        @com.aliyun.core.annotation.NameInMap("DependFields")
        private java.util.List<String> dependFields;

        @com.aliyun.core.annotation.NameInMap("DependencyPeriod")
        private DependencyPeriod dependencyPeriod;

        @com.aliyun.core.annotation.NameInMap("DependencyStrategy")
        private String dependencyStrategy;

        @com.aliyun.core.annotation.NameInMap("EdgeDependencyStrategy")
        private String edgeDependencyStrategy;

        @com.aliyun.core.annotation.NameInMap("EffectFields")
        private java.util.List<String> effectFields;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("NodeOutputName")
        private String nodeOutputName;

        @com.aliyun.core.annotation.NameInMap("NodeOutputTableName")
        private String nodeOutputTableName;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("SelfDepend")
        private Boolean selfDepend;

        @com.aliyun.core.annotation.NameInMap("Valid")
        private Boolean valid;

        private UpstreamNodes(Builder builder) {
            this.addManually = builder.addManually;
            this.autoParse = builder.autoParse;
            this.bizType = builder.bizType;
            this.dependFields = builder.dependFields;
            this.dependencyPeriod = builder.dependencyPeriod;
            this.dependencyStrategy = builder.dependencyStrategy;
            this.edgeDependencyStrategy = builder.edgeDependencyStrategy;
            this.effectFields = builder.effectFields;
            this.nodeId = builder.nodeId;
            this.nodeName = builder.nodeName;
            this.nodeOutputName = builder.nodeOutputName;
            this.nodeOutputTableName = builder.nodeOutputTableName;
            this.nodeType = builder.nodeType;
            this.selfDepend = builder.selfDepend;
            this.valid = builder.valid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpstreamNodes create() {
            return builder().build();
        }

        /**
         * @return addManually
         */
        public Boolean getAddManually() {
            return this.addManually;
        }

        /**
         * @return autoParse
         */
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        /**
         * @return bizType
         */
        public String getBizType() {
            return this.bizType;
        }

        /**
         * @return dependFields
         */
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        /**
         * @return dependencyPeriod
         */
        public DependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        /**
         * @return dependencyStrategy
         */
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        /**
         * @return edgeDependencyStrategy
         */
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        /**
         * @return effectFields
         */
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return nodeOutputName
         */
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        /**
         * @return nodeOutputTableName
         */
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return selfDepend
         */
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        /**
         * @return valid
         */
        public Boolean getValid() {
            return this.valid;
        }

        public static final class Builder {
            private Boolean addManually; 
            private Boolean autoParse; 
            private String bizType; 
            private java.util.List<String> dependFields; 
            private DependencyPeriod dependencyPeriod; 
            private String dependencyStrategy; 
            private String edgeDependencyStrategy; 
            private java.util.List<String> effectFields; 
            private String nodeId; 
            private String nodeName; 
            private String nodeOutputName; 
            private String nodeOutputTableName; 
            private String nodeType; 
            private Boolean selfDepend; 
            private Boolean valid; 

            private Builder() {
            } 

            private Builder(UpstreamNodes model) {
                this.addManually = model.addManually;
                this.autoParse = model.autoParse;
                this.bizType = model.bizType;
                this.dependFields = model.dependFields;
                this.dependencyPeriod = model.dependencyPeriod;
                this.dependencyStrategy = model.dependencyStrategy;
                this.edgeDependencyStrategy = model.edgeDependencyStrategy;
                this.effectFields = model.effectFields;
                this.nodeId = model.nodeId;
                this.nodeName = model.nodeName;
                this.nodeOutputName = model.nodeOutputName;
                this.nodeOutputTableName = model.nodeOutputTableName;
                this.nodeType = model.nodeType;
                this.selfDepend = model.selfDepend;
                this.valid = model.valid;
            } 

            /**
             * <p>Specifies whether to manually supplement the output task. When this parameter is set to true and NodeId is missing, the source table name is retained and the upstream node must be verified. This parameter can be omitted when manually associating a node by a known NodeId.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder addManually(Boolean addManually) {
                this.addManually = addManually;
                return this;
            }

            /**
             * <p>Specifies whether the dependency is obtained through automatic parsing. Retain the original value when reusing results. This parameter can be omitted when manually specifying NodeId, and the default value is false. If NodeId is not provided, the default value is true.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder autoParse(Boolean autoParse) {
                this.autoParse = autoParse;
                return this;
            }

            /**
             * <p>The business type of the node. SCRIPT indicates a script node, and LOGICAL_TABLE indicates a logical table node. This parameter can be omitted when manually specifying NodeId. If specified, it must match the actual type of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>SCRIPT</p>
             */
            public Builder bizType(String bizType) {
                this.bizType = bizType;
                return this;
            }

            /**
             * <p>The array of upstream field names that the node depends on. This can be an empty array if the dependency is only on the table. When specified, field names cannot be blank.</p>
             */
            public Builder dependFields(java.util.List<String> dependFields) {
                this.dependFields = dependFields;
                return this;
            }

            /**
             * <p>The scheduling period of the upstream instance that the node depends on. If omitted, it is populated based on the scheduling configuration. If specified, DependencyPeriodType must be provided. A manual self-dependency cannot point to the current period.</p>
             */
            public Builder dependencyPeriod(DependencyPeriod dependencyPeriod) {
                this.dependencyPeriod = dependencyPeriod;
                return this;
            }

            /**
             * <p>The selection policy for upstream instances. ALL selects all instances. FIRST selects the first instance. LAST selects the last instance. NEAR selects the nearest instance that is not earlier than the downstream instance. NEAR_LAST selects the nearest instance that is not later than the downstream instance. Use LAST for the root node. This parameter can be omitted for other upstream nodes to use the default configurations.</p>
             * 
             * <strong>example:</strong>
             * <p>LAST</p>
             */
            public Builder dependencyStrategy(String dependencyStrategy) {
                this.dependencyStrategy = dependencyStrategy;
                return this;
            }

            /**
             * <p>The trigger condition. Use ALL_SUCCESS (all successful) for logical table upstream nodes. For script upstream nodes that allow modifying the trigger condition, ALL_FAILED (all ultimately failed) or ALL_COMPLETED (all reached the desired state) are also available. If omitted, the default configurations are used.</p>
             * 
             * <strong>example:</strong>
             * <p>ALL_SUCCESS</p>
             */
            public Builder edgeDependencyStrategy(String edgeDependencyStrategy) {
                this.edgeDependencyStrategy = edgeDependencyStrategy;
                return this;
            }

            /**
             * <p>The array of current table field names affected by this dependency. When manually adding a dependency, omitting this parameter indicates that all non-partition fields of the current table are affected. Array elements cannot be blank strings.</p>
             */
            public Builder effectFields(java.util.List<String> effectFields) {
                this.effectFields = effectFields;
                return this;
            }

            /**
             * <p>The string ID of the scheduling node. Specify this parameter when manually configuring an upstream node. You can use the parsed result or RootNode.NodeId. This parameter can be empty if the output task cannot be parsed. In this case, you must retain AddManually=true and a non-empty NodeOutputTableName.</p>
             * 
             * <strong>example:</strong>
             * <p>n_8189818084404887553</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The name of the scheduling node, used for display and dependency troubleshooting. This parameter can be omitted for manual entry. You cannot use the node name to replace NodeId.</p>
             * 
             * <strong>example:</strong>
             * <p>virtual_root_node_8189818084404887552</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The scheduling output name of the node. Retain this parameter when reusing parsed results. It can be omitted when manually associating a node by NodeId.</p>
             * 
             * <strong>example:</strong>
             * <p>virtual_root_node_8189818084404887552</p>
             */
            public Builder nodeOutputName(String nodeOutputName) {
                this.nodeOutputName = nodeOutputName;
                return this;
            }

            /**
             * <p>The name of the table generated by the node. For a logical table node, a single table must be identified in the format of database_name.table_name. Do not concatenate multiple tables with commas. This parameter is required when the node ID is not parsed.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_vvp_dev.ods_payment</p>
             */
            public Builder nodeOutputTableName(String nodeOutputTableName) {
                this.nodeOutputTableName = nodeOutputTableName;
                return this;
            }

            /**
             * <p>The node type identifier provided by the scheduling system, which varies with the specific task type. When manually associating a node, you only need to pass NodeId. You do not need to specify the type.</p>
             * 
             * <strong>example:</strong>
             * <p>DATA_PROCESS</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>Specifies whether the node depends on the current table itself. When manually passing true, NodeId must be the output node of the current table, and CURRENT_PERIOD cannot be used. This parameter can be omitted for regular external dependencies.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder selfDepend(Boolean selfDepend) {
                this.selfDepend = selfDepend;
                return this;
            }

            /**
             * <p>Specifies whether the dependency is valid. If omitted during saving, the default value is true. If the parsing result is false, check the node first. You cannot fix a missing upstream node by simply modifying this flag.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder valid(Boolean valid) {
                this.valid = valid;
                return this;
            }

            public UpstreamNodes build() {
                return new UpstreamNodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class Schedule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CronExpression")
        private String cronExpression;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("UpstreamNodes")
        private java.util.List<UpstreamNodes> upstreamNodes;

        private Schedule(Builder builder) {
            this.cronExpression = builder.cronExpression;
            this.resourceGroupId = builder.resourceGroupId;
            this.upstreamNodes = builder.upstreamNodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Schedule create() {
            return builder().build();
        }

        /**
         * @return cronExpression
         */
        public String getCronExpression() {
            return this.cronExpression;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return upstreamNodes
         */
        public java.util.List<UpstreamNodes> getUpstreamNodes() {
            return this.upstreamNodes;
        }

        public static final class Builder {
            private String cronExpression; 
            private String resourceGroupId; 
            private java.util.List<UpstreamNodes> upstreamNodes; 

            private Builder() {
            } 

            private Builder(Schedule model) {
                this.cronExpression = model.cronExpression;
                this.resourceGroupId = model.resourceGroupId;
                this.upstreamNodes = model.upstreamNodes;
            } 

            /**
             * <p>Optional. The cron expression used to adjust the run time. It must be consistent with the existing data timeliness and project scheduling rules of the logical table. For example, to run a daily table at 02:00 every day, pass 0 0 2 * * ?. This parameter can be omitted when only adjusting the resource group or upstream dependencies.</p>
             * 
             * <strong>example:</strong>
             * <p>0 0 0 * * ?</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>Optional. The character string ID of the scheduling resource group. Use the ID of a resource group that the current project has permissions to use. If omitted, the existing configuration is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>Optional. When saving a draft, omitting this parameter or passing null retains the existing dependencies. Passing an empty array clears all dependencies. Passing a non-empty array fully replaces the dependencies. You can use the Data.UpstreamNodes returned by ParseLogicalTableDependency, manually configure dependencies by NodeId, or merge manual configurations with parsed results. When submitting, at least one valid upstream node for the current period (DependencyPeriod.DependencyPeriodType=CURRENT_PERIOD) is required. Configuring only cross-period dependencies may cause submission to fail with the error code NONE_DEPENDENCY. If there is no business upstream node for the current period and Data.RootNode is available, you can add it to the array as a current-period dependency while retaining the required cross-period nodes. The project root node can only use CURRENT_PERIOD.</p>
             */
            public Builder upstreamNodes(java.util.List<UpstreamNodes> upstreamNodes) {
                this.upstreamNodes = upstreamNodes;
                return this;
            }

            public Schedule build() {
                return new Schedule(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class SourceTableFields extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("FieldName")
        private String fieldName;

        @com.aliyun.core.annotation.NameInMap("IsPartition")
        private Boolean isPartition;

        private SourceTableFields(Builder builder) {
            this.dataType = builder.dataType;
            this.fieldName = builder.fieldName;
            this.isPartition = builder.isPartition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SourceTableFields create() {
            return builder().build();
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return fieldName
         */
        public String getFieldName() {
            return this.fieldName;
        }

        /**
         * @return isPartition
         */
        public Boolean getIsPartition() {
            return this.isPartition;
        }

        public static final class Builder {
            private String dataType; 
            private String fieldName; 
            private Boolean isPartition; 

            private Builder() {
            } 

            private Builder(SourceTableFields model) {
                this.dataType = model.dataType;
                this.fieldName = model.fieldName;
                this.isPartition = model.isPartition;
            } 

            /**
             * <p>Required when passing source fields. Specify the actual column type, such as BIGINT. This describes the source column. For the target field type, specify Attributes[].DataType.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>Required when passing source fields. Use the actual column name returned by the table or SQL statement, excluding the source alias.</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_dim_id</p>
             */
            public Builder fieldName(String fieldName) {
                this.fieldName = fieldName;
                return this;
            }

            /**
             * <p>Optional. Specifies whether the field is a source partition field. A value of true indicates a partition field. If omitted, the field is processed as a regular field. This flag applies only to source columns.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isPartition(Boolean isPartition) {
                this.isPartition = isPartition;
                return this;
            }

            public SourceTableFields build() {
                return new SourceTableFields(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class Sources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliasName")
        private String aliasName;

        @com.aliyun.core.annotation.NameInMap("CustomSql")
        private String customSql;

        @com.aliyun.core.annotation.NameInMap("FilterClauses")
        private String filterClauses;

        @com.aliyun.core.annotation.NameInMap("FullTableName")
        private String fullTableName;

        @com.aliyun.core.annotation.NameInMap("Primary")
        private Boolean primary;

        @com.aliyun.core.annotation.NameInMap("RefMainSourceFieldName")
        private String refMainSourceFieldName;

        @com.aliyun.core.annotation.NameInMap("SourceTableFields")
        private java.util.List<SourceTableFields> sourceTableFields;

        @com.aliyun.core.annotation.NameInMap("SourceTableType")
        private String sourceTableType;

        private Sources(Builder builder) {
            this.aliasName = builder.aliasName;
            this.customSql = builder.customSql;
            this.filterClauses = builder.filterClauses;
            this.fullTableName = builder.fullTableName;
            this.primary = builder.primary;
            this.refMainSourceFieldName = builder.refMainSourceFieldName;
            this.sourceTableFields = builder.sourceTableFields;
            this.sourceTableType = builder.sourceTableType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sources create() {
            return builder().build();
        }

        /**
         * @return aliasName
         */
        public String getAliasName() {
            return this.aliasName;
        }

        /**
         * @return customSql
         */
        public String getCustomSql() {
            return this.customSql;
        }

        /**
         * @return filterClauses
         */
        public String getFilterClauses() {
            return this.filterClauses;
        }

        /**
         * @return fullTableName
         */
        public String getFullTableName() {
            return this.fullTableName;
        }

        /**
         * @return primary
         */
        public Boolean getPrimary() {
            return this.primary;
        }

        /**
         * @return refMainSourceFieldName
         */
        public String getRefMainSourceFieldName() {
            return this.refMainSourceFieldName;
        }

        /**
         * @return sourceTableFields
         */
        public java.util.List<SourceTableFields> getSourceTableFields() {
            return this.sourceTableFields;
        }

        /**
         * @return sourceTableType
         */
        public String getSourceTableType() {
            return this.sourceTableType;
        }

        public static final class Builder {
            private String aliasName; 
            private String customSql; 
            private String filterClauses; 
            private String fullTableName; 
            private Boolean primary; 
            private String refMainSourceFieldName; 
            private java.util.List<SourceTableFields> sourceTableFields; 
            private String sourceTableType; 

            private Builder() {
            } 

            private Builder(Sources model) {
                this.aliasName = model.aliasName;
                this.customSql = model.customSql;
                this.filterClauses = model.filterClauses;
                this.fullTableName = model.fullTableName;
                this.primary = model.primary;
                this.refMainSourceFieldName = model.refMainSourceFieldName;
                this.sourceTableFields = model.sourceTableFields;
                this.sourceTableType = model.sourceTableType;
            } 

            /**
             * <p>Required for each source. The alias is case-insensitive and must be unique within the table, such as src. It is used for source references in FieldLogicFragment and Dependencies.</p>
             * 
             * <strong>example:</strong>
             * <p>src</p>
             */
            public Builder aliasName(String aliasName) {
                this.aliasName = aliasName;
                return this;
            }

            /**
             * <p>Required when SourceTableType is CUSTOM_SQL. Pass an executable source query SQL statement. The output columns must match the field mapping. This parameter can be omitted when a table is directly referenced.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT CAST(1 AS BIGINT) AS rpc_id, CAST(1 AS BIGINT) AS rpc_dim_id, CAST(&quot;2026-12-19 00:00:00&quot; AS TIMESTAMP) AS rpc_time, CAST(10 AS BIGINT) AS rpc_amount</p>
             */
            public Builder customSql(String customSql) {
                this.customSql = customSql;
                return this;
            }

            /**
             * <p>Optional. The filter conditions for the source. If the source is a partitioned table, configure the necessary partition filters according to the project submission rules. This applies only to this specific source.</p>
             * 
             * <strong>example:</strong>
             * <p>ds = &quot;${bizdate}&quot;</p>
             */
            public Builder filterClauses(String filterClauses) {
                this.filterClauses = filterClauses;
                return this;
            }

            /**
             * <p>Required when SourceTableType is PHYSICAL_TABLE or LOGICAL_TABLE. Specify the full name of the source table, such as database_name.table_name. This parameter can be omitted when SourceTableType is CUSTOM_SQL.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_vvp_dev.ods_payment</p>
             */
            public Builder fullTableName(String fullTableName) {
                this.fullTableName = fullTableName;
                return this;
            }

            /**
             * <p>Required for each source. Explicitly pass true or false. In a non-empty Sources array, exactly one primary source must exist, and the rest must be set to false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder primary(Boolean primary) {
                this.primary = primary;
                return this;
            }

            /**
             * <p>When a secondary source needs to reference a field from the primary source, specify the name of the referenced primary source field. This parameter can be omitted for the primary source.</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_id</p>
             */
            public Builder refMainSourceFieldName(String refMainSourceFieldName) {
                this.refMainSourceFieldName = refMainSourceFieldName;
                return this;
            }

            /**
             * <p>Optional. The field metadata of the current source. If specified, the fields are saved in the array order. Partition fields are numbered separately starting from 1 based on their order of appearance. Each item must include FieldName and DataType.</p>
             */
            public Builder sourceTableFields(java.util.List<SourceTableFields> sourceTableFields) {
                this.sourceTableFields = sourceTableFields;
                return this;
            }

            /**
             * <p>Required for each source. PHYSICAL_TABLE indicates a physical table, LOGICAL_TABLE indicates a logical table, and CUSTOM_SQL indicates custom SQL. For the first two types, specify FullTableName. For the last type, specify CustomSql.</p>
             * 
             * <strong>example:</strong>
             * <p>CUSTOM_SQL</p>
             */
            public Builder sourceTableType(String sourceTableType) {
                this.sourceTableType = sourceTableType;
                return this;
            }

            public Sources build() {
                return new Sources(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateFactTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateFactTableRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Attributes")
        private java.util.List<Attributes> attributes;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Schedule")
        private Schedule schedule;

        @com.aliyun.core.annotation.NameInMap("Sources")
        private java.util.List<Sources> sources;

        private Command(Builder builder) {
            this.attributes = builder.attributes;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.schedule = builder.schedule;
            this.sources = builder.sources;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
        }

        /**
         * @return attributes
         */
        public java.util.List<Attributes> getAttributes() {
            return this.attributes;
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
         * @return schedule
         */
        public Schedule getSchedule() {
            return this.schedule;
        }

        /**
         * @return sources
         */
        public java.util.List<Sources> getSources() {
            return this.sources;
        }

        public static final class Builder {
            private java.util.List<Attributes> attributes; 
            private String description; 
            private String displayName; 
            private Schedule schedule; 
            private java.util.List<Sources> sources; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.attributes = model.attributes;
                this.description = model.description;
                this.displayName = model.displayName;
                this.schedule = model.schedule;
                this.sources = model.sources;
            } 

            /**
             * <p>Optional. If omitted, the fields are retained. If specified, it must be a complete and non-empty list. Omitted common fields will be deleted. Retain the ID, name, and type of system partitions. Non-partition and partition fields are numbered starting from 1 based on their relative order in the array. A fact table can have at most one primary key.</p>
             */
            public Builder attributes(java.util.List<Attributes> attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>Optional. The business meaning. If omitted, the current description is retained. You can pass an empty string to clear it. Maximum length: 1,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a edit f</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters. Maximum length: 128 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>联调c21c3ac0af</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional. Updates the existing scheduling configuration as needed. Omitted sub-fields retain their original values.</p>
             */
            public Builder schedule(Schedule schedule) {
                this.schedule = schedule;
                return this;
            }

            /**
             * <p>Optional. If omitted, the existing value is retained. If provided, it fully replaces the existing value. An empty array clears all sources, and you must also clear source references in fields. If the array is not empty, each item must specify Primary, and exactly one item must be set to true.</p>
             */
            public Builder sources(java.util.List<Sources> sources) {
                this.sources = sources;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
