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
 * {@link GetSummaryTableResponseBody} extends {@link TeaModel}
 *
 * <p>GetSummaryTableResponseBody</p>
 */
public class GetSummaryTableResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetSummaryTableResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSummaryTableResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetSummaryTableResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, use this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The basic information, granularity, and field structure of the specified aggregate table.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the current request. The success of the business operation is determined by the Success field and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The description of the request result. If the request fails, use this message together with Code and RequestId to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The trace ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetSummaryTableResponseBody build() {
            return new GetSummaryTableResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSummaryTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetSummaryTableResponseBody</p>
     */
    public static class Partitions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeId")
        private Long attributeId;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RefDimensionId")
        private Long refDimensionId;

        @com.aliyun.core.annotation.NameInMap("RefDimensionRole")
        private String refDimensionRole;

        @com.aliyun.core.annotation.NameInMap("RefDimensionRoleDisplayName")
        private String refDimensionRoleDisplayName;

        @com.aliyun.core.annotation.NameInMap("Sequence")
        private Integer sequence;

        @com.aliyun.core.annotation.NameInMap("TimePartitionType")
        private Integer timePartitionType;

        private Partitions(Builder builder) {
            this.attributeId = builder.attributeId;
            this.dataType = builder.dataType;
            this.displayName = builder.displayName;
            this.name = builder.name;
            this.refDimensionId = builder.refDimensionId;
            this.refDimensionRole = builder.refDimensionRole;
            this.refDimensionRoleDisplayName = builder.refDimensionRoleDisplayName;
            this.sequence = builder.sequence;
            this.timePartitionType = builder.timePartitionType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Partitions create() {
            return builder().build();
        }

        /**
         * @return attributeId
         */
        public Long getAttributeId() {
            return this.attributeId;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return refDimensionId
         */
        public Long getRefDimensionId() {
            return this.refDimensionId;
        }

        /**
         * @return refDimensionRole
         */
        public String getRefDimensionRole() {
            return this.refDimensionRole;
        }

        /**
         * @return refDimensionRoleDisplayName
         */
        public String getRefDimensionRoleDisplayName() {
            return this.refDimensionRoleDisplayName;
        }

        /**
         * @return sequence
         */
        public Integer getSequence() {
            return this.sequence;
        }

        /**
         * @return timePartitionType
         */
        public Integer getTimePartitionType() {
            return this.timePartitionType;
        }

        public static final class Builder {
            private Long attributeId; 
            private String dataType; 
            private String displayName; 
            private String name; 
            private Long refDimensionId; 
            private String refDimensionRole; 
            private String refDimensionRoleDisplayName; 
            private Integer sequence; 
            private Integer timePartitionType; 

            private Builder() {
            } 

            private Builder(Partitions model) {
                this.attributeId = model.attributeId;
                this.dataType = model.dataType;
                this.displayName = model.displayName;
                this.name = model.name;
                this.refDimensionId = model.refDimensionId;
                this.refDimensionRole = model.refDimensionRole;
                this.refDimensionRoleDisplayName = model.refDimensionRoleDisplayName;
                this.sequence = model.sequence;
                this.timePartitionType = model.timePartitionType;
            } 

            /**
             * <p>The ID of the logical field, which is used to identify a primary key or partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>223554</p>
             */
            public Builder attributeId(Long attributeId) {
                this.attributeId = attributeId;
                return this;
            }

            /**
             * <p>The data type of the field. The specific type depends on the computing engine and field definition.</p>
             * 
             * <strong>example:</strong>
             * <p>STRING</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The Chinese name of the partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>时间分区</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The English name of the partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>ds</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the associated dimension table. This field can be empty if no dimension table is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder refDimensionId(Long refDimensionId) {
                this.refDimensionId = refDimensionId;
                return this;
            }

            /**
             * <p>The English name of the role of the same dimension table in the current association.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder refDimensionRole(String refDimensionRole) {
                this.refDimensionRole = refDimensionRole;
                return this;
            }

            /**
             * <p>The Chinese name of the associated dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>关联普通维度</p>
             */
            public Builder refDimensionRoleDisplayName(String refDimensionRoleDisplayName) {
                this.refDimensionRoleDisplayName = refDimensionRoleDisplayName;
                return this;
            }

            /**
             * <p>The sequence of the field within its field group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sequence(Integer sequence) {
                this.sequence = sequence;
                return this;
            }

            /**
             * <p>The time partition type. Valid values: 1 (day), 2 (hour), and 3 (minute). This field can be empty for non-time partition fields.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder timePartitionType(Integer timePartitionType) {
                this.timePartitionType = timePartitionType;
                return this;
            }

            public Partitions build() {
                return new Partitions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSummaryTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetSummaryTableResponseBody</p>
     */
    public static class PhysicalColumns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("JoinDimId")
        private Long joinDimId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PartitionName")
        private String partitionName;

        @com.aliyun.core.annotation.NameInMap("SourceColumnName")
        private String sourceColumnName;

        @com.aliyun.core.annotation.NameInMap("SourceTableName")
        private String sourceTableName;

        private PhysicalColumns(Builder builder) {
            this.dataType = builder.dataType;
            this.displayName = builder.displayName;
            this.id = builder.id;
            this.joinDimId = builder.joinDimId;
            this.name = builder.name;
            this.partitionName = builder.partitionName;
            this.sourceColumnName = builder.sourceColumnName;
            this.sourceTableName = builder.sourceTableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PhysicalColumns create() {
            return builder().build();
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return joinDimId
         */
        public Long getJoinDimId() {
            return this.joinDimId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return partitionName
         */
        public String getPartitionName() {
            return this.partitionName;
        }

        /**
         * @return sourceColumnName
         */
        public String getSourceColumnName() {
            return this.sourceColumnName;
        }

        /**
         * @return sourceTableName
         */
        public String getSourceTableName() {
            return this.sourceTableName;
        }

        public static final class Builder {
            private String dataType; 
            private String displayName; 
            private Long id; 
            private Long joinDimId; 
            private String name; 
            private String partitionName; 
            private String sourceColumnName; 
            private String sourceTableName; 

            private Builder() {
            } 

            private Builder(PhysicalColumns model) {
                this.dataType = model.dataType;
                this.displayName = model.displayName;
                this.id = model.id;
                this.joinDimId = model.joinDimId;
                this.name = model.name;
                this.partitionName = model.partitionName;
                this.sourceColumnName = model.sourceColumnName;
                this.sourceTableName = model.sourceTableName;
            } 

            /**
             * <p>The data type of the field. The specific type depends on the computing engine and field definition.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The Chinese name of the physical column.</p>
             * 
             * <strong>example:</strong>
             * <p>联调金额</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The ID of the physical column, used to identify the physical field.</p>
             * 
             * <strong>example:</strong>
             * <p>223522</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the dimension table associated with the physical column. This field is empty if no association exists.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder joinDimId(Long joinDimId) {
                this.joinDimId = joinDimId;
                return this;
            }

            /**
             * <p>The English name of the physical column.</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_amount</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The name of the corresponding partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>ds</p>
             */
            public Builder partitionName(String partitionName) {
                this.partitionName = partitionName;
                return this;
            }

            /**
             * <p>The name of the source column for the physical column.</p>
             * 
             * <strong>example:</strong>
             * <p>rpc_amount</p>
             */
            public Builder sourceColumnName(String sourceColumnName) {
                this.sourceColumnName = sourceColumnName;
                return this;
            }

            /**
             * <p>The name of the source table for the physical column.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af</p>
             */
            public Builder sourceTableName(String sourceTableName) {
                this.sourceTableName = sourceTableName;
                return this;
            }

            public PhysicalColumns build() {
                return new PhysicalColumns(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSummaryTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetSummaryTableResponseBody</p>
     */
    public static class PrimaryKeys extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeId")
        private Long attributeId;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RefDimensionId")
        private Long refDimensionId;

        @com.aliyun.core.annotation.NameInMap("RefDimensionRole")
        private String refDimensionRole;

        @com.aliyun.core.annotation.NameInMap("RefDimensionRoleDisplayName")
        private String refDimensionRoleDisplayName;

        @com.aliyun.core.annotation.NameInMap("Sequence")
        private Integer sequence;

        @com.aliyun.core.annotation.NameInMap("TimePartitionType")
        private Integer timePartitionType;

        private PrimaryKeys(Builder builder) {
            this.attributeId = builder.attributeId;
            this.dataType = builder.dataType;
            this.displayName = builder.displayName;
            this.name = builder.name;
            this.refDimensionId = builder.refDimensionId;
            this.refDimensionRole = builder.refDimensionRole;
            this.refDimensionRoleDisplayName = builder.refDimensionRoleDisplayName;
            this.sequence = builder.sequence;
            this.timePartitionType = builder.timePartitionType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrimaryKeys create() {
            return builder().build();
        }

        /**
         * @return attributeId
         */
        public Long getAttributeId() {
            return this.attributeId;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return refDimensionId
         */
        public Long getRefDimensionId() {
            return this.refDimensionId;
        }

        /**
         * @return refDimensionRole
         */
        public String getRefDimensionRole() {
            return this.refDimensionRole;
        }

        /**
         * @return refDimensionRoleDisplayName
         */
        public String getRefDimensionRoleDisplayName() {
            return this.refDimensionRoleDisplayName;
        }

        /**
         * @return sequence
         */
        public Integer getSequence() {
            return this.sequence;
        }

        /**
         * @return timePartitionType
         */
        public Integer getTimePartitionType() {
            return this.timePartitionType;
        }

        public static final class Builder {
            private Long attributeId; 
            private String dataType; 
            private String displayName; 
            private String name; 
            private Long refDimensionId; 
            private String refDimensionRole; 
            private String refDimensionRoleDisplayName; 
            private Integer sequence; 
            private Integer timePartitionType; 

            private Builder() {
            } 

            private Builder(PrimaryKeys model) {
                this.attributeId = model.attributeId;
                this.dataType = model.dataType;
                this.displayName = model.displayName;
                this.name = model.name;
                this.refDimensionId = model.refDimensionId;
                this.refDimensionRole = model.refDimensionRole;
                this.refDimensionRoleDisplayName = model.refDimensionRoleDisplayName;
                this.sequence = model.sequence;
                this.timePartitionType = model.timePartitionType;
            } 

            /**
             * <p>The ID of the logical field, which is used to identify a primary key or partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>223555</p>
             */
            public Builder attributeId(Long attributeId) {
                this.attributeId = attributeId;
                return this;
            }

            /**
             * <p>The data type of the field. The specific type depends on the computing engine and field definition.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The Chinese name of the primary key field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_主键</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The English name of the primary key field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the associated dimension table. This field can be empty if no dimension table is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder refDimensionId(Long refDimensionId) {
                this.refDimensionId = refDimensionId;
                return this;
            }

            /**
             * <p>The English name of the role of the same dimension table in the current association.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder refDimensionRole(String refDimensionRole) {
                this.refDimensionRole = refDimensionRole;
                return this;
            }

            /**
             * <p>The Chinese name of the associated dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>关联普通维度</p>
             */
            public Builder refDimensionRoleDisplayName(String refDimensionRoleDisplayName) {
                this.refDimensionRoleDisplayName = refDimensionRoleDisplayName;
                return this;
            }

            /**
             * <p>The sequence of the field within its field group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sequence(Integer sequence) {
                this.sequence = sequence;
                return this;
            }

            /**
             * <p>The time partition type. Valid values: 1 (day), 2 (hour), and 3 (minute). This field can be empty for non-time partition fields.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder timePartitionType(Integer timePartitionType) {
                this.timePartitionType = timePartitionType;
                return this;
            }

            public PrimaryKeys build() {
                return new PrimaryKeys(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSummaryTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetSummaryTableResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DevStatus")
        private String devStatus;

        @com.aliyun.core.annotation.NameInMap("DimIds")
        private java.util.List<Long> dimIds;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("GranularityDisplayName")
        private String granularityDisplayName;

        @com.aliyun.core.annotation.NameInMap("GranularityId")
        private Long granularityId;

        @com.aliyun.core.annotation.NameInMap("GranularityName")
        private String granularityName;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("ModelLifecycle")
        private Integer modelLifecycle;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Partitions")
        private java.util.List<Partitions> partitions;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumns")
        private java.util.List<PhysicalColumns> physicalColumns;

        @com.aliyun.core.annotation.NameInMap("PrimaryKeys")
        private java.util.List<PrimaryKeys> primaryKeys;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        private Data(Builder builder) {
            this.bizUnitId = builder.bizUnitId;
            this.description = builder.description;
            this.devStatus = builder.devStatus;
            this.dimIds = builder.dimIds;
            this.displayName = builder.displayName;
            this.granularityDisplayName = builder.granularityDisplayName;
            this.granularityId = builder.granularityId;
            this.granularityName = builder.granularityName;
            this.modelId = builder.modelId;
            this.modelLifecycle = builder.modelLifecycle;
            this.name = builder.name;
            this.partitions = builder.partitions;
            this.periodType = builder.periodType;
            this.physicalColumns = builder.physicalColumns;
            this.primaryKeys = builder.primaryKeys;
            this.projectId = builder.projectId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return devStatus
         */
        public String getDevStatus() {
            return this.devStatus;
        }

        /**
         * @return dimIds
         */
        public java.util.List<Long> getDimIds() {
            return this.dimIds;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return granularityDisplayName
         */
        public String getGranularityDisplayName() {
            return this.granularityDisplayName;
        }

        /**
         * @return granularityId
         */
        public Long getGranularityId() {
            return this.granularityId;
        }

        /**
         * @return granularityName
         */
        public String getGranularityName() {
            return this.granularityName;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return modelLifecycle
         */
        public Integer getModelLifecycle() {
            return this.modelLifecycle;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return partitions
         */
        public java.util.List<Partitions> getPartitions() {
            return this.partitions;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return physicalColumns
         */
        public java.util.List<PhysicalColumns> getPhysicalColumns() {
            return this.physicalColumns;
        }

        /**
         * @return primaryKeys
         */
        public java.util.List<PrimaryKeys> getPrimaryKeys() {
            return this.primaryKeys;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        public static final class Builder {
            private Long bizUnitId; 
            private String description; 
            private String devStatus; 
            private java.util.List<Long> dimIds; 
            private String displayName; 
            private String granularityDisplayName; 
            private Long granularityId; 
            private String granularityName; 
            private Long modelId; 
            private Integer modelLifecycle; 
            private String name; 
            private java.util.List<Partitions> partitions; 
            private String periodType; 
            private java.util.List<PhysicalColumns> physicalColumns; 
            private java.util.List<PrimaryKeys> primaryKeys; 
            private Long projectId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.bizUnitId = model.bizUnitId;
                this.description = model.description;
                this.devStatus = model.devStatus;
                this.dimIds = model.dimIds;
                this.displayName = model.displayName;
                this.granularityDisplayName = model.granularityDisplayName;
                this.granularityId = model.granularityId;
                this.granularityName = model.granularityName;
                this.modelId = model.modelId;
                this.modelLifecycle = model.modelLifecycle;
                this.name = model.name;
                this.partitions = model.partitions;
                this.periodType = model.periodType;
                this.physicalColumns = model.physicalColumns;
                this.primaryKeys = model.primaryKeys;
                this.projectId = model.projectId;
            } 

            /**
             * <p>The ID of the business unit to which the aggregate table belongs. Use this value when calling GetSummaryTable.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The business description of the aggregate table.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily aggregation of derived metrics for the joint debugging object</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The development status of the aggregate table. Valid values: DRAFT (draft), DEVELOPING (developing), and SUBMITTED (submitted).</p>
             * 
             * <strong>example:</strong>
             * <p>SUBMITTED</p>
             */
            public Builder devStatus(String devStatus) {
                this.devStatus = devStatus;
                return this;
            }

            /**
             * <p>The array of dimension table IDs that make up the statistical granularity.</p>
             */
            public Builder dimIds(java.util.List<Long> dimIds) {
                this.dimIds = dimIds;
                return this;
            }

            /**
             * <p>The Chinese name of the aggregate table.</p>
             * 
             * <strong>example:</strong>
             * <p>联调对象c21c3ac0an_天_汇总表_天</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The Chinese name of the statistical granularity.</p>
             * 
             * <strong>example:</strong>
             * <p>联调对象c21c3ac0an_天</p>
             */
            public Builder granularityDisplayName(String granularityDisplayName) {
                this.granularityDisplayName = granularityDisplayName;
                return this;
            }

            /**
             * <p>The ID of the statistical granularity. You can use this ID to identify aggregate tables of the same granularity. Do not use it as a ModelId.</p>
             * 
             * <strong>example:</strong>
             * <p>223551</p>
             */
            public Builder granularityId(Long granularityId) {
                this.granularityId = granularityId;
                return this;
            }

            /**
             * <p>The English name of the statistical granularity.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_df</p>
             */
            public Builder granularityName(String granularityName) {
                this.granularityName = granularityName;
                return this;
            }

            /**
             * <p>The ID of the aggregate table. You can use this ID together with BizUnitId and Env to query details, or use it with ProjectId when taking the table offline or deleting it.</p>
             * 
             * <strong>example:</strong>
             * <p>223553</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The lifecycle settings of the aggregate table. This field is empty if not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>36000</p>
             */
            public Builder modelLifecycle(Integer modelLifecycle) {
                this.modelLifecycle = modelLifecycle;
                return this;
            }

            /**
             * <p>The English name of the aggregate table.</p>
             * 
             * <strong>example:</strong>
             * <p>dws_c21c3ac0aon</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of partition fields. For the time partition type, see TimePartitionType.</p>
             */
            public Builder partitions(java.util.List<Partitions> partitions) {
                this.partitions = partitions;
                return this;
            }

            /**
             * <p>The period type of the aggregate table. Valid values: DAY (day), HOUR (hour), and MINUTE (minute).</p>
             * 
             * <strong>example:</strong>
             * <p>DAY</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The physical columns and source mappings of the current aggregate table.</p>
             */
            public Builder physicalColumns(java.util.List<PhysicalColumns> physicalColumns) {
                this.physicalColumns = physicalColumns;
                return this;
            }

            /**
             * <p>The list of primary key fields of the aggregate table. The field order is identified by Sequence.</p>
             */
            public Builder primaryKeys(java.util.List<PrimaryKeys> primaryKeys) {
                this.primaryKeys = primaryKeys;
                return this;
            }

            /**
             * <p>The ID of the project to which the aggregate table belongs. Use this value when calling OfflineSummaryTable, DeleteSummaryTable, and the subsequent GetModelAsyncResult.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
