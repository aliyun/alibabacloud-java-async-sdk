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
         * <p>必填，以 JSON 对象传入。以下示例使用事件事实表。示例 {&quot;Name&quot;:&quot;pay_amount&quot;,&quot;DisplayName&quot;:&quot;支付金额&quot;,&quot;BizEntityId&quot;:202,&quot;DataType&quot;:&quot;DOUBLE&quot;,&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;SUM(amount)&quot;,&quot;IsAccSum&quot;:true}]}。示例中的 ID、名称和表达式请替换为实际值。</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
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
             * <p>必填，传基于本项来源字段的计算表达式，如 SUM(amount)。不要传完整 SELECT 语句。</p>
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
             * <p>每条计算逻辑必填，传布尔值 true 或 false，表示结果能否累加。不可用省略代替 false。</p>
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
             * <p>必填，业务对象选择其已关联的维度表，业务活动选择其已关联的事实表。传有查看权限的已提交逻辑表 ID。每种时效配置一条逻辑，不支持流式表。</p>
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
             * <p>事件事实表可省略。流程事实表必填，传该表已提交的事件时间字段 ID。维度表和快照事实表必填，传统计周期标识字段 ID，并填写 TimeFormat。</p>
             * 
             * <strong>example:</strong>
             * <p>223393</p>
             */
            public Builder timeColumnId(Long timeColumnId) {
                this.timeColumnId = timeColumnId;
                return this;
            }

            /**
             * <p>维度表和快照事实表必填，写与 TimeColumnId 中数据一致的时间格式，如 yyyyMMdd。事件、流程事实表可省略。</p>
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
             * <p>必填，传当前业务板块中已上线的业务对象或业务活动 ID。选择业务对象时使用维度表，选择业务活动时使用事实表。</p>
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
             * <p>必填，指标结果的数据类型，例如 BIGINT 或 DOUBLE。须与计算结果和项目引擎相符。</p>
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
             * <p>选填，填写业务含义。</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>必填，非空中文名，用于在产品界面展示和按名称检索。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>联调c21c3ac0aa</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>必填，传非空数组。每个时效只配置一次。每项都须指定 IsAccSum，包括 false。</p>
             * <p>This parameter is required.</p>
             */
            public Builder logics(java.util.List<Logics> logics) {
                this.logics = logics;
                return this;
            }

            /**
             * <p>选填，指标的业务口径说明，如“按订单实付金额统计，扣除退款”。不用于执行计算。</p>
             * 
             * <strong>example:</strong>
             * <p>汇总联调金额</p>
             */
            public Builder metricDefinition(String metricDefinition) {
                this.metricDefinition = metricDefinition;
                return this;
            }

            /**
             * <p>必填，传完整英文名。请使用符合命名规范的唯一英文名，后续表达式引用时使用英文名。</p>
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
