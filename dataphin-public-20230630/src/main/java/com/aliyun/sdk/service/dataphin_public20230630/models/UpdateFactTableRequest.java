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
         * <p>必填，以 JSON 对象传入。至少填写一项要修改的内容，未传的字段保留原值。以下示例会替换全部上游依赖。示例 {&quot;Schedule&quot;:{&quot;UpstreamNodes&quot;:[{&quot;NodeId&quot;:&quot;node_123&quot;}]}}。示例中的 ID、名称和表达式请替换为实际值。</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
            return this;
        }

        /**
         * <p>必填，传事实表的 ModelId，可取自 CreateFactTable 或 ListLogicalTables 的 FACT 行。</p>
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
         * <p>必填，操作所在的租户 ID。项目、业务板块及引用的模型必须属于该租户。后续查询和提交使用同一租户。</p>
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
         * <p>选填，实际操作用户的 ID 字符串。操作后查询异步结果时，须保持操作用户一致。</p>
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
         * <p>必填，传目标项目的正整数 ID。基础模式操作生产环境，标准模式操作开发环境，无需另传 Env。</p>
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
             * <p>每个 Dependencies 元素必填，填写 Sources 中已定义的 AliasName，如 src。匹配时忽略大小写。</p>
             * 
             * <strong>example:</strong>
             * <p>src</p>
             */
            public Builder aliasName(String aliasName) {
                this.aliasName = aliasName;
                return this;
            }

            /**
             * <p>每个 Dependencies 元素必填，非空的来源字段名数组，如 [&quot;order_id&quot;,&quot;amount&quot;]。填写源字段名，不含别名前缀，不接受空白项。</p>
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
             * <p>RelationType=USE_DEFAULT 时必填且不可为空白，用于未匹配的维度值。KEEP_ORIGINAL 时可省略。</p>
             * 
             * <strong>example:</strong>
             * <p>-1</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>选填。TIME_ALIGN 按时间对齐，默认使用此项。MAXPT_ALIGN 使用最新分区。引用小时维度时只允许小时或分钟表按时间对齐，引用分钟维度时只允许分钟表按时间对齐。</p>
             * 
             * <strong>example:</strong>
             * <p>TIME_ALIGN</p>
             */
            public Builder partitionMappingType(String partitionMappingType) {
                this.partitionMappingType = partitionMappingType;
                return this;
            }

            /**
             * <p>每条关联必填，传有查看权限的被引用维度表 ModelId。可从 ListLogicalTables 的 DIM 结果中选取。</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder refDimId(Long refDimId) {
                this.refDimId = refDimId;
                return this;
            }

            /**
             * <p>选填，未匹配到维度值时的处理方式。KEEP_ORIGINAL 保留原值，默认使用此项。USE_DEFAULT 使用指定默认值，须同时传 DefaultValue。</p>
             * 
             * <strong>example:</strong>
             * <p>USE_DEFAULT</p>
             */
            public Builder relationType(String relationType) {
                this.relationType = relationType;
                return this;
            }

            /**
             * <p>每条关联必填，传非空维度角色标识，如 buyer。引用同一维度的不同业务角色应分别命名。</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>选填，角色中文名，如买家。用于展示，不能代替 Role。</p>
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
             * <p>普通字段可选 REF（普通属性，新增默认值）、MEASURE（度量）。事件表和流程表另支持 EVENT_TIME（事件时间）。仅流程表支持 BIZ_PROCESS_BEGIN_TIME（开始时间）和 BIZ_PROCESS_END_TIME（结束时间）。仅快照表支持 SNAP_TIME（快照时间）。保留系统分区时省略此项。主键用 PrimaryKey 标识。</p>
             * 
             * <strong>example:</strong>
             * <p>REF</p>
             */
            public Builder attributeType(String attributeType) {
                this.attributeType = attributeType;
                return this;
            }

            /**
             * <p>仅流程事实表的 EVENT_TIME 字段使用。新增该类字段时必填，已有字段可沿用原值，传已上线的事件业务活动 ID。其他字段不要传。</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizProcessId(Long bizProcessId) {
                this.bizProcessId = bizProcessId;
                return this;
            }

            /**
             * <p>新增字段必填，传计算引擎支持的数据类型，例如 BIGINT 或 STRING。修改已有字段时可省略，不可更改系统分区字段类型。</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>本字段读取的来源字段清单。每项对应一个来源别名。传入时全量替换，[] 清空，省略保留。修改来源别名时同步更新这里的引用。</p>
             */
            public Builder dependencies(java.util.List<Dependencies> dependencies) {
                this.dependencies = dependencies;
                return this;
            }

            /**
             * <p>选填，字段含义或使用说明，仅作用于当前字段。省略保留原值。</p>
             * 
             * <strong>example:</strong>
             * <p>关联普通维度的主键</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>选填，字段中文名。更新已有字段时省略保留原值。</p>
             * 
             * <strong>example:</strong>
             * <p>关联普通维度</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>目标字段的计算或取值表达式，如 src.order_id。引用来源字段时，别名须与 Sources 对应，并在 Dependencies 中列出用到的字段。省略保留原表达式。</p>
             * 
             * <strong>example:</strong>
             * <p>src.rpc_dim_id</p>
             */
            public Builder fieldLogicFragment(String fieldLogicFragment) {
                this.fieldLogicFragment = fieldLogicFragment;
                return this;
            }

            /**
             * <p>修改已有字段时必填，传草稿详情中的字段 ID，每个 ID 只能出现一次。新增字段省略 Id。不能用数组下标或字段名称代替 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>223521</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>新增字段必填，已有字段省略沿用原名。表内字段名不区分大小写且必须唯一，不可重命名系统分区字段。</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_dim_id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>是否分区字段。系统分区必须保留原 ID，不可改为普通字段。分区字段不能设为主键或关联维度。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder partition(Boolean partition) {
                this.partition = partition;
                return this;
            }

            /**
             * <p>是否主键。分区字段不可设为主键。新增时省略为 false，已有字段省略时保留原值。事实表最多一个主键。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder primaryKey(Boolean primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * <p>非分区字段可关联维度。传入时完整替换，省略保留，[] 移除所有关联。分区字段不可传非空关联。</p>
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
             * <p>提供 DependencyPeriod 时必填。CURRENT_PERIOD 表示当日，LAST_PERIOD 表示前一日，LAST_N_PERIOD 表示前 N 日，LAST_24_HOUR 表示本次定时运行时间之前的 24 小时。自依赖不可选 CURRENT_PERIOD。项目根节点沿用 CURRENT_PERIOD。</p>
             * 
             * <strong>example:</strong>
             * <p>CURRENT_PERIOD</p>
             */
            public Builder dependencyPeriodType(String dependencyPeriodType) {
                this.dependencyPeriodType = dependencyPeriodType;
                return this;
            }

            /**
             * <p>DependencyPeriodType=LAST_N_PERIOD 时必填，按天传偏移量，例如 3 表示向前偏移 3 天。与产品界面一致，建议传 1 至 15 的整数。其他类型省略。</p>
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
             * <p>是否需要手动补充产出任务。为 true 且缺少 NodeId 时，保留来源表名并核实上游。按已知 NodeId 手动关联时可省略。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder addManually(Boolean addManually) {
                this.addManually = addManually;
                return this;
            }

            /**
             * <p>是否为自动解析所得的依赖。复用结果时保留原值。手工指定 NodeId 时可直接省略，默认为 false。没有 NodeId 时默认 true。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder autoParse(Boolean autoParse) {
                this.autoParse = autoParse;
                return this;
            }

            /**
             * <p>节点业务类型。SCRIPT 表示脚本节点，LOGICAL_TABLE 表示逻辑表节点。手动指定 NodeId 时可省略，若填写必须与节点实际类型相符。</p>
             * 
             * <strong>example:</strong>
             * <p>SCRIPT</p>
             */
            public Builder bizType(String bizType) {
                this.bizType = bizType;
                return this;
            }

            /**
             * <p>依赖的上游字段名数组。只依赖表时可以是空数组。填写时各字段名不可为空白。</p>
             */
            public Builder dependFields(java.util.List<String> dependFields) {
                this.dependFields = dependFields;
                return this;
            }

            /**
             * <p>依赖哪个调度周期的上游实例。省略时按调度配置补齐。指定时必须填写 DependencyPeriodType，手动自依赖不能指向本周期。</p>
             */
            public Builder dependencyPeriod(DependencyPeriod dependencyPeriod) {
                this.dependencyPeriod = dependencyPeriod;
                return this;
            }

            /**
             * <p>上游实例选择策略。ALL 选全部，FIRST 选第一个，LAST 选最后一个，NEAR 选不早于下游的最近一个，NEAR_LAST 选不晚于下游的最近一个。根节点用 LAST，其他上游可省略以使用默认配置。</p>
             * 
             * <strong>example:</strong>
             * <p>LAST</p>
             */
            public Builder dependencyStrategy(String dependencyStrategy) {
                this.dependencyStrategy = dependencyStrategy;
                return this;
            }

            /**
             * <p>触发条件。逻辑表上游使用 ALL_SUCCESS（全部成功）。对允许修改触发条件的脚本上游，还可用 ALL_FAILED（全部最终失败）或 ALL_COMPLETED（全部到达终态）。省略时使用默认配置。</p>
             * 
             * <strong>example:</strong>
             * <p>ALL_SUCCESS</p>
             */
            public Builder edgeDependencyStrategy(String edgeDependencyStrategy) {
                this.edgeDependencyStrategy = edgeDependencyStrategy;
                return this;
            }

            /**
             * <p>受该依赖影响的当前表字段名数组。手动添加依赖时省略表示影响当前表所有非分区字段，数组元素不能是空白字符串。</p>
             */
            public Builder effectFields(java.util.List<String> effectFields) {
                this.effectFields = effectFields;
                return this;
            }

            /**
             * <p>调度节点的字符串 ID。手动指定上游时填写，可取解析结果或 RootNode.NodeId。解析不到产出任务时可为空，此时须保留 AddManually=true 和非空的 NodeOutputTableName。</p>
             * 
             * <strong>example:</strong>
             * <p>n_8189818084404887553</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>调度节点名称，用于展示和排查依赖。手工录入可省略，不能用节点名称代替 NodeId。</p>
             * 
             * <strong>example:</strong>
             * <p>virtual_root_node_8189818084404887552</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>节点的调度输出名称。复用解析结果时保留，手动按 NodeId 关联时可省略。</p>
             * 
             * <strong>example:</strong>
             * <p>virtual_root_node_8189818084404887552</p>
             */
            public Builder nodeOutputName(String nodeOutputName) {
                this.nodeOutputName = nodeOutputName;
                return this;
            }

            /**
             * <p>节点产出的表名。逻辑表节点须能确定单张表，格式为 库名.表名，不要用逗号拼接多张表。未解析出节点 ID 时必填。</p>
             * 
             * <strong>example:</strong>
             * <p>odps_vvp_dev.ods_payment</p>
             */
            public Builder nodeOutputTableName(String nodeOutputTableName) {
                this.nodeOutputTableName = nodeOutputTableName;
                return this;
            }

            /**
             * <p>调度系统提供的节点类型标识，随具体任务类型变化。手动关联时只需传 NodeId，无需自行填写类型。</p>
             * 
             * <strong>example:</strong>
             * <p>DATA_PROCESS</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>是否依赖当前表自身。手动传 true 时 NodeId 必须是本表输出节点，且不可使用 CURRENT_PERIOD。普通外部依赖可省略。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder selfDepend(Boolean selfDepend) {
                this.selfDepend = selfDepend;
                return this;
            }

            /**
             * <p>是否为有效依赖。保存时省略默认为 true。解析结果为 false 时先检查节点，不能仅修改标记来修复缺失的上游。</p>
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
             * <p>选填。调整运行时间时填写 Cron 表达式，须与逻辑表已有的数据时效和项目调度规则一致。例如日表每天凌晨 2 点运行可传 0 0 2 * * ?。仅调整资源组或上游依赖时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>0 0 0 * * ?</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>选填，调度资源组 ID 字符串。使用当前项目有权使用的资源组 ID，省略保留现有配置。</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>选填。保存草稿时，省略或传 null 保留现有依赖，传 [] 清空全部依赖，传非空数组全量替换。可使用 ParseLogicalTableDependency 返回的 Data.UpstreamNodes，也可按 NodeId 手动配置或与解析结果合并。提交时至少需要一个有效的本周期上游节点（DependencyPeriod.DependencyPeriodType=CURRENT_PERIOD）。仅配置跨周期依赖可能导致提交失败，错误码为 NONE_DEPENDENCY。若没有本周期业务上游且 Data.RootNode 可用，可将其作为本周期依赖加入数组，并保留所需的跨周期节点。项目根节点只能使用 CURRENT_PERIOD。</p>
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
             * <p>传入来源字段时必填，填写实际列类型，例如 BIGINT。它描述来源列，目标字段的类型请填 Attributes[].DataType。</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>传入来源字段时必填，使用表或 SQL 返回的实际列名，不含来源别名。</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_dim_id</p>
             */
            public Builder fieldName(String fieldName) {
                this.fieldName = fieldName;
                return this;
            }

            /**
             * <p>选填，true 表示来源分区字段。省略按普通字段处理。此标记只作用于来源列。</p>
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
             * <p>每个来源必填，表内别名不区分大小写且必须唯一。例如 src。用于 FieldLogicFragment 和 Dependencies 中的来源引用。</p>
             * 
             * <strong>example:</strong>
             * <p>src</p>
             */
            public Builder aliasName(String aliasName) {
                this.aliasName = aliasName;
                return this;
            }

            /**
             * <p>SourceTableType=CUSTOM_SQL 时必填，传可执行的来源查询 SQL，输出列需与字段映射一致。直接引用表时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT CAST(1 AS BIGINT) AS rpc_id, CAST(1 AS BIGINT) AS rpc_dim_id, CAST(&quot;2026-12-19 00:00:00&quot; AS TIMESTAMP) AS rpc_time, CAST(10 AS BIGINT) AS rpc_amount</p>
             */
            public Builder customSql(String customSql) {
                this.customSql = customSql;
                return this;
            }

            /**
             * <p>选填，来源过滤条件。来源为分区表时，按项目提交规则配置必要的分区过滤。仅作用于这一项来源。</p>
             * 
             * <strong>example:</strong>
             * <p>ds = &quot;${bizdate}&quot;</p>
             */
            public Builder filterClauses(String filterClauses) {
                this.filterClauses = filterClauses;
                return this;
            }

            /**
             * <p>SourceTableType 为 PHYSICAL_TABLE 或 LOGICAL_TABLE 时必填，填写来源表全名，如库名.表名。CUSTOM_SQL 时可省略。</p>
             * 
             * <strong>example:</strong>
             * <p>odps_vvp_dev.ods_payment</p>
             */
            public Builder fullTableName(String fullTableName) {
                this.fullTableName = fullTableName;
                return this;
            }

            /**
             * <p>每个来源必填，显式传 true 或 false。非空 Sources 中必须恰有一个主来源，其余为 false。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder primary(Boolean primary) {
                this.primary = primary;
                return this;
            }

            /**
             * <p>逻辑表有主键时，每个来源都要填写，包括唯一的主来源（Primary=true）。无主键时省略。填写当前来源中与逻辑表主键关联的字段名，不带别名，字段类型须与主键兼容。物理表和逻辑表填写来源列名，自定义 SQL 填写查询结果列名。例如主来源用 src.id、从来源用 ext.geo_id 关联时，分别填 id 和 geo_id。接口不会从 Attributes 中的 FieldLogicFragment 或 Dependencies 自动推导此值。</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_id</p>
             */
            public Builder refMainSourceFieldName(String refMainSourceFieldName) {
                this.refMainSourceFieldName = refMainSourceFieldName;
                return this;
            }

            /**
             * <p>选填，当前来源的字段元数据。指定后按数组顺序保存，分区字段按出现顺序单独从 1 编号。每项都要填写 FieldName 和 DataType。</p>
             */
            public Builder sourceTableFields(java.util.List<SourceTableFields> sourceTableFields) {
                this.sourceTableFields = sourceTableFields;
                return this;
            }

            /**
             * <p>每个来源必填。PHYSICAL_TABLE 为物理表，LOGICAL_TABLE 为逻辑表，CUSTOM_SQL 为自定义 SQL。前两种填 FullTableName，最后一种填 CustomSql。</p>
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
             * <p>选填。省略保留字段，传入时必须是完整非空列表，遗漏的普通字段会被删除。保留系统分区的 ID、名称和类型。非分区和分区字段分别按数组相对顺序从 1 编号。事实表最多一个主键。</p>
             */
            public Builder attributes(java.util.List<Attributes> attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>选填，填写业务含义。省略时保留当前描述。可传空字符串清空，最多 1000 个字符。</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a编辑f</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>选填，新的中文名。只修改中文名时也须保留其他必填参数。最多 128 个字符。</p>
             * 
             * <strong>example:</strong>
             * <p>联调c21c3ac0af</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>选填，按需更新已有调度配置，省略的子字段保留原值。</p>
             */
            public Builder schedule(Schedule schedule) {
                this.schedule = schedule;
                return this;
            }

            /**
             * <p>选填，省略保留，传入时全量替换。[] 清空全部来源，须同时清理字段中的来源引用。非空时每项填写 Primary 且恰有一个 true。</p>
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
