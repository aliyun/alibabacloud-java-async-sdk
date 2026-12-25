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
 * {@link GetFactTableResponseBody} extends {@link TeaModel}
 *
 * <p>GetFactTableResponseBody</p>
 */
public class GetFactTableResponseBody extends TeaModel {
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

    private GetFactTableResponseBody(Builder builder) {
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

    public static GetFactTableResponseBody create() {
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

        private Builder(GetFactTableResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code. OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The query result for the fact table details, including the field list, fact table information, and scheduling configuration.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetFactTableResponseBody build() {
            return new GetFactTableResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class DimRelationDTOList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeDefaultValue")
        private String attributeDefaultValue;

        @com.aliyun.core.annotation.NameInMap("AttributeId")
        private Long attributeId;

        @com.aliyun.core.annotation.NameInMap("DimId")
        private Long dimId;

        @com.aliyun.core.annotation.NameInMap("HaveDenepency")
        private Boolean haveDenepency;

        @com.aliyun.core.annotation.NameInMap("RefBizObjectId")
        private Long refBizObjectId;

        @com.aliyun.core.annotation.NameInMap("RefDimId")
        private Long refDimId;

        @com.aliyun.core.annotation.NameInMap("RefDimRole")
        private String refDimRole;

        @com.aliyun.core.annotation.NameInMap("RefDimRoleCn")
        private String refDimRoleCn;

        @com.aliyun.core.annotation.NameInMap("RefDimensionPartitionMappingType")
        private String refDimensionPartitionMappingType;

        @com.aliyun.core.annotation.NameInMap("RelationType")
        private Integer relationType;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private DimRelationDTOList(Builder builder) {
            this.attributeDefaultValue = builder.attributeDefaultValue;
            this.attributeId = builder.attributeId;
            this.dimId = builder.dimId;
            this.haveDenepency = builder.haveDenepency;
            this.refBizObjectId = builder.refBizObjectId;
            this.refDimId = builder.refDimId;
            this.refDimRole = builder.refDimRole;
            this.refDimRoleCn = builder.refDimRoleCn;
            this.refDimensionPartitionMappingType = builder.refDimensionPartitionMappingType;
            this.relationType = builder.relationType;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DimRelationDTOList create() {
            return builder().build();
        }

        /**
         * @return attributeDefaultValue
         */
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        /**
         * @return attributeId
         */
        public Long getAttributeId() {
            return this.attributeId;
        }

        /**
         * @return dimId
         */
        public Long getDimId() {
            return this.dimId;
        }

        /**
         * @return haveDenepency
         */
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        /**
         * @return refBizObjectId
         */
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        /**
         * @return refDimId
         */
        public Long getRefDimId() {
            return this.refDimId;
        }

        /**
         * @return refDimRole
         */
        public String getRefDimRole() {
            return this.refDimRole;
        }

        /**
         * @return refDimRoleCn
         */
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        /**
         * @return refDimensionPartitionMappingType
         */
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        /**
         * @return relationType
         */
        public Integer getRelationType() {
            return this.relationType;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String attributeDefaultValue; 
            private Long attributeId; 
            private Long dimId; 
            private Boolean haveDenepency; 
            private Long refBizObjectId; 
            private Long refDimId; 
            private String refDimRole; 
            private String refDimRoleCn; 
            private String refDimensionPartitionMappingType; 
            private Integer relationType; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(DimRelationDTOList model) {
                this.attributeDefaultValue = model.attributeDefaultValue;
                this.attributeId = model.attributeId;
                this.dimId = model.dimId;
                this.haveDenepency = model.haveDenepency;
                this.refBizObjectId = model.refBizObjectId;
                this.refDimId = model.refDimId;
                this.refDimRole = model.refDimRole;
                this.refDimRoleCn = model.refDimRoleCn;
                this.refDimensionPartitionMappingType = model.refDimensionPartitionMappingType;
                this.relationType = model.relationType;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The default value for the association.</p>
             * 
             * <strong>example:</strong>
             * <p>-1</p>
             */
            public Builder attributeDefaultValue(String attributeDefaultValue) {
                this.attributeDefaultValue = attributeDefaultValue;
                return this;
            }

            /**
             * <p>The ID of the logical attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder attributeId(Long attributeId) {
                this.attributeId = attributeId;
                return this;
            }

            /**
             * <p>The ID of the dimension to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimId(Long dimId) {
                this.dimId = dimId;
                return this;
            }

            /**
             * <p>Indicates whether a dependency exists.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder haveDenepency(Boolean haveDenepency) {
                this.haveDenepency = haveDenepency;
                return this;
            }

            /**
             * <p>The ID of the referenced business object.</p>
             * 
             * <strong>example:</strong>
             * <p>103</p>
             */
            public Builder refBizObjectId(Long refBizObjectId) {
                this.refBizObjectId = refBizObjectId;
                return this;
            }

            /**
             * <p>The ID of the referenced dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder refDimId(Long refDimId) {
                this.refDimId = refDimId;
                return this;
            }

            /**
             * <p>The associated dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>buyer</p>
             */
            public Builder refDimRole(String refDimRole) {
                this.refDimRole = refDimRole;
                return this;
            }

            /**
             * <p>The Chinese name of the associated dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>Buyer</p>
             */
            public Builder refDimRoleCn(String refDimRoleCn) {
                this.refDimRoleCn = refDimRoleCn;
                return this;
            }

            /**
             * <p>The mapping method for the dimension partition.</p>
             * 
             * <strong>example:</strong>
             * <p>TIME_ALIGN</p>
             */
            public Builder refDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
                this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
                return this;
            }

            /**
             * <p>The handling method for unmatched associations.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder relationType(Integer relationType) {
                this.relationType = relationType;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public DimRelationDTOList build() {
                return new DimRelationDTOList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class AttributeList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeDataType")
        private String attributeDataType;

        @com.aliyun.core.annotation.NameInMap("AttributeIsPartition")
        private Boolean attributeIsPartition;

        @com.aliyun.core.annotation.NameInMap("AttributeLogic")
        private String attributeLogic;

        @com.aliyun.core.annotation.NameInMap("AttributeScope")
        private String attributeScope;

        @com.aliyun.core.annotation.NameInMap("AttributeSeq")
        private Integer attributeSeq;

        @com.aliyun.core.annotation.NameInMap("AttributeType")
        private Integer attributeType;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizProcessId")
        private Long bizProcessId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("DimRelationDTOList")
        private java.util.List<DimRelationDTOList> dimRelationDTOList;

        @com.aliyun.core.annotation.NameInMap("DimensionId")
        private Long dimensionId;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("HasChildDependence")
        private Boolean hasChildDependence;

        @com.aliyun.core.annotation.NameInMap("HasOnline")
        private Boolean hasOnline;

        @com.aliyun.core.annotation.NameInMap("HotVal")
        private Float hotVal;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsFk")
        private Boolean isFk;

        @com.aliyun.core.annotation.NameInMap("IsNotNull")
        private Boolean isNotNull;

        @com.aliyun.core.annotation.NameInMap("IsPhysical")
        private Boolean isPhysical;

        @com.aliyun.core.annotation.NameInMap("IsPk")
        private Boolean isPk;

        @com.aliyun.core.annotation.NameInMap("IsRepeat")
        private Boolean isRepeat;

        @com.aliyun.core.annotation.NameInMap("IsUnique")
        private Boolean isUnique;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("PartitionSeq")
        private Integer partitionSeq;

        @com.aliyun.core.annotation.NameInMap("PartitionType")
        private Integer partitionType;

        @com.aliyun.core.annotation.NameInMap("Recommend")
        private Boolean recommend;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Table")
        private String table;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private AttributeList(Builder builder) {
            this.attributeDataType = builder.attributeDataType;
            this.attributeIsPartition = builder.attributeIsPartition;
            this.attributeLogic = builder.attributeLogic;
            this.attributeScope = builder.attributeScope;
            this.attributeSeq = builder.attributeSeq;
            this.attributeType = builder.attributeType;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizProcessId = builder.bizProcessId;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.dimRelationDTOList = builder.dimRelationDTOList;
            this.dimensionId = builder.dimensionId;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.hasChildDependence = builder.hasChildDependence;
            this.hasOnline = builder.hasOnline;
            this.hotVal = builder.hotVal;
            this.id = builder.id;
            this.isFk = builder.isFk;
            this.isNotNull = builder.isNotNull;
            this.isPhysical = builder.isPhysical;
            this.isPk = builder.isPk;
            this.isRepeat = builder.isRepeat;
            this.isUnique = builder.isUnique;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.modelId = builder.modelId;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.partitionSeq = builder.partitionSeq;
            this.partitionType = builder.partitionType;
            this.recommend = builder.recommend;
            this.remark = builder.remark;
            this.status = builder.status;
            this.table = builder.table;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttributeList create() {
            return builder().build();
        }

        /**
         * @return attributeDataType
         */
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        /**
         * @return attributeIsPartition
         */
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        /**
         * @return attributeLogic
         */
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        /**
         * @return attributeScope
         */
        public String getAttributeScope() {
            return this.attributeScope;
        }

        /**
         * @return attributeSeq
         */
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        /**
         * @return attributeType
         */
        public Integer getAttributeType() {
            return this.attributeType;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizProcessId
         */
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return dimRelationDTOList
         */
        public java.util.List<DimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        /**
         * @return dimensionId
         */
        public Long getDimensionId() {
            return this.dimensionId;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return hasChildDependence
         */
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        /**
         * @return hasOnline
         */
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        /**
         * @return hotVal
         */
        public Float getHotVal() {
            return this.hotVal;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isFk
         */
        public Boolean getIsFk() {
            return this.isFk;
        }

        /**
         * @return isNotNull
         */
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        /**
         * @return isPhysical
         */
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        /**
         * @return isPk
         */
        public Boolean getIsPk() {
            return this.isPk;
        }

        /**
         * @return isRepeat
         */
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        /**
         * @return isUnique
         */
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return partitionSeq
         */
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        /**
         * @return partitionType
         */
        public Integer getPartitionType() {
            return this.partitionType;
        }

        /**
         * @return recommend
         */
        public Boolean getRecommend() {
            return this.recommend;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private String attributeDataType; 
            private Boolean attributeIsPartition; 
            private String attributeLogic; 
            private String attributeScope; 
            private Integer attributeSeq; 
            private Integer attributeType; 
            private String bizOwner; 
            private String bizOwnerName; 
            private Long bizProcessId; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private java.util.List<DimRelationDTOList> dimRelationDTOList; 
            private Long dimensionId; 
            private String gmtCreate; 
            private String gmtModified; 
            private Boolean hasChildDependence; 
            private Boolean hasOnline; 
            private Float hotVal; 
            private Long id; 
            private Boolean isFk; 
            private Boolean isNotNull; 
            private Boolean isPhysical; 
            private Boolean isPk; 
            private Boolean isRepeat; 
            private Boolean isUnique; 
            private String lastModifier; 
            private String lastModifierName; 
            private Long modelId; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Integer partitionSeq; 
            private Integer partitionType; 
            private Boolean recommend; 
            private String remark; 
            private Integer status; 
            private String table; 
            private Long tenantId; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(AttributeList model) {
                this.attributeDataType = model.attributeDataType;
                this.attributeIsPartition = model.attributeIsPartition;
                this.attributeLogic = model.attributeLogic;
                this.attributeScope = model.attributeScope;
                this.attributeSeq = model.attributeSeq;
                this.attributeType = model.attributeType;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizProcessId = model.bizProcessId;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.dimRelationDTOList = model.dimRelationDTOList;
                this.dimensionId = model.dimensionId;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.hasChildDependence = model.hasChildDependence;
                this.hasOnline = model.hasOnline;
                this.hotVal = model.hotVal;
                this.id = model.id;
                this.isFk = model.isFk;
                this.isNotNull = model.isNotNull;
                this.isPhysical = model.isPhysical;
                this.isPk = model.isPk;
                this.isRepeat = model.isRepeat;
                this.isUnique = model.isUnique;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.modelId = model.modelId;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.partitionSeq = model.partitionSeq;
                this.partitionType = model.partitionType;
                this.recommend = model.recommend;
                this.remark = model.remark;
                this.status = model.status;
                this.table = model.table;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The data type of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder attributeDataType(String attributeDataType) {
                this.attributeDataType = attributeDataType;
                return this;
            }

            /**
             * <p>Indicates whether the field is a partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder attributeIsPartition(Boolean attributeIsPartition) {
                this.attributeIsPartition = attributeIsPartition;
                return this;
            }

            /**
             * <p>The calculation logic of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>src.id</p>
             */
            public Builder attributeLogic(String attributeLogic) {
                this.attributeLogic = attributeLogic;
                return this;
            }

            /**
             * <p>The scope of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder attributeScope(String attributeScope) {
                this.attributeScope = attributeScope;
                return this;
            }

            /**
             * <p>The order of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder attributeSeq(Integer attributeSeq) {
                this.attributeSeq = attributeSeq;
                return this;
            }

            /**
             * <p>The code of the attribute type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder attributeType(Integer attributeType) {
                this.attributeType = attributeType;
                return this;
            }

            /**
             * <p>The ID of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The name of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The ID of the business activity to which the event belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizProcessId(Long bizProcessId) {
                this.bizProcessId = bizProcessId;
                return this;
            }

            /**
             * <p>The Chinese name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment number</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The ID of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The name of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The description of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment number description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The list of dimension association information for the field.</p>
             */
            public Builder dimRelationDTOList(java.util.List<DimRelationDTOList> dimRelationDTOList) {
                this.dimRelationDTOList = dimRelationDTOList;
                return this;
            }

            /**
             * <p>The dimension ID.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimensionId(Long dimensionId) {
                this.dimensionId = dimensionId;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>Indicates whether a downstream dependency exists.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder hasChildDependence(Boolean hasChildDependence) {
                this.hasChildDependence = hasChildDependence;
                return this;
            }

            /**
             * <p>Indicates whether online attributes exist.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasOnline(Boolean hasOnline) {
                this.hasOnline = hasOnline;
                return this;
            }

            /**
             * <p>The popularity of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder hotVal(Float hotVal) {
                this.hotVal = hotVal;
                return this;
            }

            /**
             * <p>The ID of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>223391</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the field is a foreign key.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isFk(Boolean isFk) {
                this.isFk = isFk;
                return this;
            }

            /**
             * <p>Indicates whether the field has a non-null constraint.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isNotNull(Boolean isNotNull) {
                this.isNotNull = isNotNull;
                return this;
            }

            /**
             * <p>Indicates whether the field is a physical field.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPhysical(Boolean isPhysical) {
                this.isPhysical = isPhysical;
                return this;
            }

            /**
             * <p>Indicates whether the field is a primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPk(Boolean isPk) {
                this.isPk = isPk;
                return this;
            }

            /**
             * <p>Indicates whether the field is duplicated with the parent dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isRepeat(Boolean isRepeat) {
                this.isRepeat = isRepeat;
                return this;
            }

            /**
             * <p>Indicates whether the field has a unique constraint.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isUnique(Boolean isUnique) {
                this.isUnique = isUnique;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The ID of the model to which the field belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aof_id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The name of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The partition sequence.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionSeq(Integer partitionSeq) {
                this.partitionSeq = partitionSeq;
                return this;
            }

            /**
             * <p>The time partition type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionType(Integer partitionType) {
                this.partitionType = partitionType;
                return this;
            }

            /**
             * <p>Indicates whether the field is a recommended field.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder recommend(Boolean recommend) {
                this.recommend = recommend;
                return this;
            }

            /**
             * <p>The remark of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>Associated by customer code</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The validation status of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The name of the source table.</p>
             * 
             * <strong>example:</strong>
             * <p>s_res_geo</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The dimension attribute type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public AttributeList build() {
                return new AttributeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class ContainedBizEvents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalProcessId")
        private String approvalProcessId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private String approvalStatus;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("Deleting")
        private Boolean deleting;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Offlining")
        private Boolean offlining;

        @com.aliyun.core.annotation.NameInMap("OnlineStatus")
        private String onlineStatus;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("Publishing")
        private Boolean publishing;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubdividedType")
        private String subdividedType;

        @com.aliyun.core.annotation.NameInMap("Submitting")
        private Boolean submitting;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private ContainedBizEvents(Builder builder) {
            this.approvalProcessId = builder.approvalProcessId;
            this.approvalStatus = builder.approvalStatus;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataDomainId = builder.dataDomainId;
            this.deleting = builder.deleting;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.offlining = builder.offlining;
            this.onlineStatus = builder.onlineStatus;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.publishing = builder.publishing;
            this.status = builder.status;
            this.subdividedType = builder.subdividedType;
            this.submitting = builder.submitting;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContainedBizEvents create() {
            return builder().build();
        }

        /**
         * @return approvalProcessId
         */
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        /**
         * @return approvalStatus
         */
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        /**
         * @return deleting
         */
        public Boolean getDeleting() {
            return this.deleting;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return offlining
         */
        public Boolean getOfflining() {
            return this.offlining;
        }

        /**
         * @return onlineStatus
         */
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return publishing
         */
        public Boolean getPublishing() {
            return this.publishing;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return subdividedType
         */
        public String getSubdividedType() {
            return this.subdividedType;
        }

        /**
         * @return submitting
         */
        public Boolean getSubmitting() {
            return this.submitting;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String approvalProcessId; 
            private String approvalStatus; 
            private Long bizUnitId; 
            private String cn; 
            private Long dataDomainId; 
            private Boolean deleting; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private Boolean offlining; 
            private String onlineStatus; 
            private String owner; 
            private String ownerName; 
            private Boolean publishing; 
            private Integer status; 
            private String subdividedType; 
            private Boolean submitting; 
            private Long tenantId; 
            private String type; 

            private Builder() {
            } 

            private Builder(ContainedBizEvents model) {
                this.approvalProcessId = model.approvalProcessId;
                this.approvalStatus = model.approvalStatus;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataDomainId = model.dataDomainId;
                this.deleting = model.deleting;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.offlining = model.offlining;
                this.onlineStatus = model.onlineStatus;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.publishing = model.publishing;
                this.status = model.status;
                this.subdividedType = model.subdividedType;
                this.submitting = model.submitting;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the approval process.</p>
             * 
             * <strong>example:</strong>
             * <p>901</p>
             */
            public Builder approvalProcessId(String approvalProcessId) {
                this.approvalProcessId = approvalProcessId;
                return this;
            }

            /**
             * <p>The approval status.</p>
             * 
             * <strong>example:</strong>
             * <p>INIT</p>
             */
            public Builder approvalStatus(String approvalStatus) {
                this.approvalStatus = approvalStatus;
                return this;
            }

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the contained business event.</p>
             * 
             * <strong>example:</strong>
             * <p>支付</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The data domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder deleting(Boolean deleting) {
                this.deleting = deleting;
                return this;
            }

            /**
             * <p>The description of the contained business event.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the contained business event.</p>
             * 
             * <strong>example:</strong>
             * <p>105</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the contained business event.</p>
             * 
             * <strong>example:</strong>
             * <p>pay</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether the business event is going offline.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder offlining(Boolean offlining) {
                this.offlining = offlining;
                return this;
            }

            /**
             * <p>The online status.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHED</p>
             */
            public Builder onlineStatus(String onlineStatus) {
                this.onlineStatus = onlineStatus;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being published.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder publishing(Boolean publishing) {
                this.publishing = publishing;
                return this;
            }

            /**
             * <p>The status of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subdivision type of the entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_EVENT</p>
             */
            public Builder subdividedType(String subdividedType) {
                this.subdividedType = subdividedType;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder submitting(Boolean submitting) {
                this.submitting = submitting;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The category of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_PROCESS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ContainedBizEvents build() {
                return new ContainedBizEvents(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class PrecursorBizProcesses extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalProcessId")
        private String approvalProcessId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private String approvalStatus;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("Deleting")
        private Boolean deleting;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Offlining")
        private Boolean offlining;

        @com.aliyun.core.annotation.NameInMap("OnlineStatus")
        private String onlineStatus;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("Publishing")
        private Boolean publishing;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubdividedType")
        private String subdividedType;

        @com.aliyun.core.annotation.NameInMap("Submitting")
        private Boolean submitting;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private PrecursorBizProcesses(Builder builder) {
            this.approvalProcessId = builder.approvalProcessId;
            this.approvalStatus = builder.approvalStatus;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataDomainId = builder.dataDomainId;
            this.deleting = builder.deleting;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.offlining = builder.offlining;
            this.onlineStatus = builder.onlineStatus;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.publishing = builder.publishing;
            this.status = builder.status;
            this.subdividedType = builder.subdividedType;
            this.submitting = builder.submitting;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrecursorBizProcesses create() {
            return builder().build();
        }

        /**
         * @return approvalProcessId
         */
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        /**
         * @return approvalStatus
         */
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        /**
         * @return deleting
         */
        public Boolean getDeleting() {
            return this.deleting;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return offlining
         */
        public Boolean getOfflining() {
            return this.offlining;
        }

        /**
         * @return onlineStatus
         */
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return publishing
         */
        public Boolean getPublishing() {
            return this.publishing;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return subdividedType
         */
        public String getSubdividedType() {
            return this.subdividedType;
        }

        /**
         * @return submitting
         */
        public Boolean getSubmitting() {
            return this.submitting;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String approvalProcessId; 
            private String approvalStatus; 
            private Long bizUnitId; 
            private String cn; 
            private Long dataDomainId; 
            private Boolean deleting; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private Boolean offlining; 
            private String onlineStatus; 
            private String owner; 
            private String ownerName; 
            private Boolean publishing; 
            private Integer status; 
            private String subdividedType; 
            private Boolean submitting; 
            private Long tenantId; 
            private String type; 

            private Builder() {
            } 

            private Builder(PrecursorBizProcesses model) {
                this.approvalProcessId = model.approvalProcessId;
                this.approvalStatus = model.approvalStatus;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataDomainId = model.dataDomainId;
                this.deleting = model.deleting;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.offlining = model.offlining;
                this.onlineStatus = model.onlineStatus;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.publishing = model.publishing;
                this.status = model.status;
                this.subdividedType = model.subdividedType;
                this.submitting = model.submitting;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the approval process.</p>
             * 
             * <strong>example:</strong>
             * <p>901</p>
             */
            public Builder approvalProcessId(String approvalProcessId) {
                this.approvalProcessId = approvalProcessId;
                return this;
            }

            /**
             * <p>The approval status.</p>
             * 
             * <strong>example:</strong>
             * <p>INIT</p>
             */
            public Builder approvalStatus(String approvalStatus) {
                this.approvalStatus = approvalStatus;
                return this;
            }

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the precursor business process.</p>
             * 
             * <strong>example:</strong>
             * <p>下单</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The data domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder deleting(Boolean deleting) {
                this.deleting = deleting;
                return this;
            }

            /**
             * <p>The description of the precursor business process.</p>
             * 
             * <strong>example:</strong>
             * <p>Order placement description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the precursor business process.</p>
             * 
             * <strong>example:</strong>
             * <p>106</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the precursor business process.</p>
             * 
             * <strong>example:</strong>
             * <p>order</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether the business event is going offline.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder offlining(Boolean offlining) {
                this.offlining = offlining;
                return this;
            }

            /**
             * <p>The online status.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHED</p>
             */
            public Builder onlineStatus(String onlineStatus) {
                this.onlineStatus = onlineStatus;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being published.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder publishing(Boolean publishing) {
                this.publishing = publishing;
                return this;
            }

            /**
             * <p>The status of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subdivision type of the entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_EVENT</p>
             */
            public Builder subdividedType(String subdividedType) {
                this.subdividedType = subdividedType;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder submitting(Boolean submitting) {
                this.submitting = submitting;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The category of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_PROCESS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public PrecursorBizProcesses build() {
                return new PrecursorBizProcesses(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class RefRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalProcessId")
        private String approvalProcessId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private String approvalStatus;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("Deleting")
        private Boolean deleting;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Offlining")
        private Boolean offlining;

        @com.aliyun.core.annotation.NameInMap("OnlineStatus")
        private String onlineStatus;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("Publishing")
        private Boolean publishing;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubdividedType")
        private String subdividedType;

        @com.aliyun.core.annotation.NameInMap("Submitting")
        private Boolean submitting;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private RefRelations(Builder builder) {
            this.approvalProcessId = builder.approvalProcessId;
            this.approvalStatus = builder.approvalStatus;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataDomainId = builder.dataDomainId;
            this.deleting = builder.deleting;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.offlining = builder.offlining;
            this.onlineStatus = builder.onlineStatus;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.publishing = builder.publishing;
            this.status = builder.status;
            this.subdividedType = builder.subdividedType;
            this.submitting = builder.submitting;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RefRelations create() {
            return builder().build();
        }

        /**
         * @return approvalProcessId
         */
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        /**
         * @return approvalStatus
         */
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        /**
         * @return deleting
         */
        public Boolean getDeleting() {
            return this.deleting;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return offlining
         */
        public Boolean getOfflining() {
            return this.offlining;
        }

        /**
         * @return onlineStatus
         */
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return publishing
         */
        public Boolean getPublishing() {
            return this.publishing;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return subdividedType
         */
        public String getSubdividedType() {
            return this.subdividedType;
        }

        /**
         * @return submitting
         */
        public Boolean getSubmitting() {
            return this.submitting;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String approvalProcessId; 
            private String approvalStatus; 
            private Long bizUnitId; 
            private String cn; 
            private Long dataDomainId; 
            private Boolean deleting; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private Boolean offlining; 
            private String onlineStatus; 
            private String owner; 
            private String ownerName; 
            private Boolean publishing; 
            private Integer status; 
            private String subdividedType; 
            private Boolean submitting; 
            private Long tenantId; 
            private String type; 

            private Builder() {
            } 

            private Builder(RefRelations model) {
                this.approvalProcessId = model.approvalProcessId;
                this.approvalStatus = model.approvalStatus;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataDomainId = model.dataDomainId;
                this.deleting = model.deleting;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.offlining = model.offlining;
                this.onlineStatus = model.onlineStatus;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.publishing = model.publishing;
                this.status = model.status;
                this.subdividedType = model.subdividedType;
                this.submitting = model.submitting;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the approval process.</p>
             * 
             * <strong>example:</strong>
             * <p>901</p>
             */
            public Builder approvalProcessId(String approvalProcessId) {
                this.approvalProcessId = approvalProcessId;
                return this;
            }

            /**
             * <p>The approval status.</p>
             * 
             * <strong>example:</strong>
             * <p>INIT</p>
             */
            public Builder approvalStatus(String approvalStatus) {
                this.approvalStatus = approvalStatus;
                return this;
            }

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the referenced entity.</p>
             * 
             * <strong>example:</strong>
             * <p>客户</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The data domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder deleting(Boolean deleting) {
                this.deleting = deleting;
                return this;
            }

            /**
             * <p>The description of the referenced entity.</p>
             * 
             * <strong>example:</strong>
             * <p>Customer description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the referenced entity.</p>
             * 
             * <strong>example:</strong>
             * <p>107</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the referenced entity.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether the business event is going offline.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder offlining(Boolean offlining) {
                this.offlining = offlining;
                return this;
            }

            /**
             * <p>The online status.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHED</p>
             */
            public Builder onlineStatus(String onlineStatus) {
                this.onlineStatus = onlineStatus;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being published.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder publishing(Boolean publishing) {
                this.publishing = publishing;
                return this;
            }

            /**
             * <p>The status of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subdivision type of the entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_EVENT</p>
             */
            public Builder subdividedType(String subdividedType) {
                this.subdividedType = subdividedType;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder submitting(Boolean submitting) {
                this.submitting = submitting;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The category of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_PROCESS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public RefRelations build() {
                return new RefRelations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class BizProcessDTOS extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalProcessId")
        private String approvalProcessId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private Integer approvalStatus;

        @com.aliyun.core.annotation.NameInMap("BizUnitCn")
        private String bizUnitCn;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("ContainedBizEvents")
        private java.util.List<ContainedBizEvents> containedBizEvents;

        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("Deleting")
        private Boolean deleting;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("HasDependcy")
        private Boolean hasDependcy;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NodeCns")
        private java.util.List<String> nodeCns;

        @com.aliyun.core.annotation.NameInMap("NodeNames")
        private java.util.List<String> nodeNames;

        @com.aliyun.core.annotation.NameInMap("Nodes")
        private java.util.List<Long> nodes;

        @com.aliyun.core.annotation.NameInMap("Offlining")
        private Boolean offlining;

        @com.aliyun.core.annotation.NameInMap("OnlineStatus")
        private Integer onlineStatus;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("PrecursorBizProcesses")
        private java.util.List<PrecursorBizProcesses> precursorBizProcesses;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("Publishing")
        private Boolean publishing;

        @com.aliyun.core.annotation.NameInMap("RefFactTableCount")
        private Integer refFactTableCount;

        @com.aliyun.core.annotation.NameInMap("RefRelations")
        private java.util.List<RefRelations> refRelations;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubmitComment")
        private String submitComment;

        @com.aliyun.core.annotation.NameInMap("Submitting")
        private Boolean submitting;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private BizProcessDTOS(Builder builder) {
            this.approvalProcessId = builder.approvalProcessId;
            this.approvalStatus = builder.approvalStatus;
            this.bizUnitCn = builder.bizUnitCn;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.containedBizEvents = builder.containedBizEvents;
            this.dataDomainId = builder.dataDomainId;
            this.deleting = builder.deleting;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.hasDependcy = builder.hasDependcy;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.nodeCns = builder.nodeCns;
            this.nodeNames = builder.nodeNames;
            this.nodes = builder.nodes;
            this.offlining = builder.offlining;
            this.onlineStatus = builder.onlineStatus;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.precursorBizProcesses = builder.precursorBizProcesses;
            this.projectId = builder.projectId;
            this.publishing = builder.publishing;
            this.refFactTableCount = builder.refFactTableCount;
            this.refRelations = builder.refRelations;
            this.status = builder.status;
            this.submitComment = builder.submitComment;
            this.submitting = builder.submitting;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BizProcessDTOS create() {
            return builder().build();
        }

        /**
         * @return approvalProcessId
         */
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        /**
         * @return approvalStatus
         */
        public Integer getApprovalStatus() {
            return this.approvalStatus;
        }

        /**
         * @return bizUnitCn
         */
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return containedBizEvents
         */
        public java.util.List<ContainedBizEvents> getContainedBizEvents() {
            return this.containedBizEvents;
        }

        /**
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        /**
         * @return deleting
         */
        public Boolean getDeleting() {
            return this.deleting;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return hasDependcy
         */
        public Boolean getHasDependcy() {
            return this.hasDependcy;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nodeCns
         */
        public java.util.List<String> getNodeCns() {
            return this.nodeCns;
        }

        /**
         * @return nodeNames
         */
        public java.util.List<String> getNodeNames() {
            return this.nodeNames;
        }

        /**
         * @return nodes
         */
        public java.util.List<Long> getNodes() {
            return this.nodes;
        }

        /**
         * @return offlining
         */
        public Boolean getOfflining() {
            return this.offlining;
        }

        /**
         * @return onlineStatus
         */
        public Integer getOnlineStatus() {
            return this.onlineStatus;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return precursorBizProcesses
         */
        public java.util.List<PrecursorBizProcesses> getPrecursorBizProcesses() {
            return this.precursorBizProcesses;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return publishing
         */
        public Boolean getPublishing() {
            return this.publishing;
        }

        /**
         * @return refFactTableCount
         */
        public Integer getRefFactTableCount() {
            return this.refFactTableCount;
        }

        /**
         * @return refRelations
         */
        public java.util.List<RefRelations> getRefRelations() {
            return this.refRelations;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return submitComment
         */
        public String getSubmitComment() {
            return this.submitComment;
        }

        /**
         * @return submitting
         */
        public Boolean getSubmitting() {
            return this.submitting;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private String approvalProcessId; 
            private Integer approvalStatus; 
            private String bizUnitCn; 
            private Long bizUnitId; 
            private String cn; 
            private java.util.List<ContainedBizEvents> containedBizEvents; 
            private Long dataDomainId; 
            private Boolean deleting; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Boolean hasDependcy; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private java.util.List<String> nodeCns; 
            private java.util.List<String> nodeNames; 
            private java.util.List<Long> nodes; 
            private Boolean offlining; 
            private Integer onlineStatus; 
            private String owner; 
            private String ownerName; 
            private java.util.List<PrecursorBizProcesses> precursorBizProcesses; 
            private Long projectId; 
            private Boolean publishing; 
            private Integer refFactTableCount; 
            private java.util.List<RefRelations> refRelations; 
            private Integer status; 
            private String submitComment; 
            private Boolean submitting; 
            private Long tenantId; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(BizProcessDTOS model) {
                this.approvalProcessId = model.approvalProcessId;
                this.approvalStatus = model.approvalStatus;
                this.bizUnitCn = model.bizUnitCn;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.containedBizEvents = model.containedBizEvents;
                this.dataDomainId = model.dataDomainId;
                this.deleting = model.deleting;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.hasDependcy = model.hasDependcy;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.nodeCns = model.nodeCns;
                this.nodeNames = model.nodeNames;
                this.nodes = model.nodes;
                this.offlining = model.offlining;
                this.onlineStatus = model.onlineStatus;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.precursorBizProcesses = model.precursorBizProcesses;
                this.projectId = model.projectId;
                this.publishing = model.publishing;
                this.refFactTableCount = model.refFactTableCount;
                this.refRelations = model.refRelations;
                this.status = model.status;
                this.submitComment = model.submitComment;
                this.submitting = model.submitting;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the approval process.</p>
             * 
             * <strong>example:</strong>
             * <p>901</p>
             */
            public Builder approvalProcessId(String approvalProcessId) {
                this.approvalProcessId = approvalProcessId;
                return this;
            }

            /**
             * <p>The approval status code.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder approvalStatus(Integer approvalStatus) {
                this.approvalStatus = approvalStatus;
                return this;
            }

            /**
             * <p>The Chinese name of the business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>交易</p>
             */
            public Builder bizUnitCn(String bizUnitCn) {
                this.bizUnitCn = bizUnitCn;
                return this;
            }

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the business process.</p>
             * 
             * <strong>example:</strong>
             * <p>支付事件</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The list of business events contained in the business process.</p>
             */
            public Builder containedBizEvents(java.util.List<ContainedBizEvents> containedBizEvents) {
                this.containedBizEvents = containedBizEvents;
                return this;
            }

            /**
             * <p>The data domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder deleting(Boolean deleting) {
                this.deleting = deleting;
                return this;
            }

            /**
             * <p>The description of the business process.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment event description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>Indicates whether the business process has dependents.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasDependcy(Boolean hasDependcy) {
                this.hasDependcy = hasDependcy;
                return this;
            }

            /**
             * <p>The ID of the business process.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the business process.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aof</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of Chinese names of the nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder nodeCns(java.util.List<String> nodeCns) {
                this.nodeCns = nodeCns;
                return this;
            }

            /**
             * <p>The node names.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder nodeNames(java.util.List<String> nodeNames) {
                this.nodeNames = nodeNames;
                return this;
            }

            /**
             * <p>The list of node IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder nodes(java.util.List<Long> nodes) {
                this.nodes = nodes;
                return this;
            }

            /**
             * <p>Indicates whether the business event is going offline.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder offlining(Boolean offlining) {
                this.offlining = offlining;
                return this;
            }

            /**
             * <p>The online status code.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder onlineStatus(Integer onlineStatus) {
                this.onlineStatus = onlineStatus;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The list of precursor business processes.</p>
             */
            public Builder precursorBizProcesses(java.util.List<PrecursorBizProcesses> precursorBizProcesses) {
                this.precursorBizProcesses = precursorBizProcesses;
                return this;
            }

            /**
             * <p>The ID of the associated project.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being published.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder publishing(Boolean publishing) {
                this.publishing = publishing;
                return this;
            }

            /**
             * <p>The number of referenced fact tables.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder refFactTableCount(Integer refFactTableCount) {
                this.refFactTableCount = refFactTableCount;
                return this;
            }

            /**
             * <p>The list of referenced entities for the business process.</p>
             */
            public Builder refRelations(java.util.List<RefRelations> refRelations) {
                this.refRelations = refRelations;
                return this;
            }

            /**
             * <p>The status of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The submission comment.</p>
             * 
             * <strong>example:</strong>
             * <p>Add payment event</p>
             */
            public Builder submitComment(String submitComment) {
                this.submitComment = submitComment;
                return this;
            }

            /**
             * <p>Indicates whether the business event is being submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder submitting(Boolean submitting) {
                this.submitting = submitting;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The type of the business activity.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public BizProcessDTOS build() {
                return new BizProcessDTOS(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class DataDomain extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Abbreviation")
        private String abbreviation;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("FullCn")
        private String fullCn;

        @com.aliyun.core.annotation.NameInMap("FullName")
        private String fullName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("ParentDataDomainId")
        private Long parentDataDomainId;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private DataDomain(Builder builder) {
            this.abbreviation = builder.abbreviation;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.fullCn = builder.fullCn;
            this.fullName = builder.fullName;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.parentDataDomainId = builder.parentDataDomainId;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDomain create() {
            return builder().build();
        }

        /**
         * @return abbreviation
         */
        public String getAbbreviation() {
            return this.abbreviation;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return fullCn
         */
        public String getFullCn() {
            return this.fullCn;
        }

        /**
         * @return fullName
         */
        public String getFullName() {
            return this.fullName;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return parentDataDomainId
         */
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String abbreviation; 
            private String bizOwner; 
            private String bizOwnerName; 
            private Long bizUnitId; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private String fullCn; 
            private String fullName; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Long parentDataDomainId; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(DataDomain model) {
                this.abbreviation = model.abbreviation;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.fullCn = model.fullCn;
                this.fullName = model.fullName;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.parentDataDomainId = model.parentDataDomainId;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The abbreviation of the data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>trd</p>
             */
            public Builder abbreviation(String abbreviation) {
                this.abbreviation = abbreviation;
                return this;
            }

            /**
             * <p>The ID of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The name of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>交易</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The ID of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The name of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The data domain description.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The full Chinese name of the data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction/Payment</p>
             */
            public Builder fullCn(String fullCn) {
                this.fullCn = fullCn;
                return this;
            }

            /**
             * <p>The full English name of the data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>trade/payment</p>
             */
            public Builder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The data domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The name of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The ID of the parent data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>102</p>
             */
            public Builder parentDataDomainId(Long parentDataDomainId) {
                this.parentDataDomainId = parentDataDomainId;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public DataDomain build() {
                return new DataDomain(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class MainTable extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Desc")
        private String desc;

        @com.aliyun.core.annotation.NameInMap("Guid")
        private String guid;

        @com.aliyun.core.annotation.NameInMap("IsParamView")
        private Boolean isParamView;

        @com.aliyun.core.annotation.NameInMap("LastModifierTime")
        private Long lastModifierTime;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("TableId")
        private String tableId;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("TableType")
        private Integer tableType;

        private MainTable(Builder builder) {
            this.desc = builder.desc;
            this.guid = builder.guid;
            this.isParamView = builder.isParamView;
            this.lastModifierTime = builder.lastModifierTime;
            this.projectId = builder.projectId;
            this.tableId = builder.tableId;
            this.tableName = builder.tableName;
            this.tableType = builder.tableType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MainTable create() {
            return builder().build();
        }

        /**
         * @return desc
         */
        public String getDesc() {
            return this.desc;
        }

        /**
         * @return guid
         */
        public String getGuid() {
            return this.guid;
        }

        /**
         * @return isParamView
         */
        public Boolean getIsParamView() {
            return this.isParamView;
        }

        /**
         * @return lastModifierTime
         */
        public Long getLastModifierTime() {
            return this.lastModifierTime;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return tableId
         */
        public String getTableId() {
            return this.tableId;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return tableType
         */
        public Integer getTableType() {
            return this.tableType;
        }

        public static final class Builder {
            private String desc; 
            private String guid; 
            private Boolean isParamView; 
            private Long lastModifierTime; 
            private Long projectId; 
            private String tableId; 
            private String tableName; 
            private Integer tableType; 

            private Builder() {
            } 

            private Builder(MainTable model) {
                this.desc = model.desc;
                this.guid = model.guid;
                this.isParamView = model.isParamView;
                this.lastModifierTime = model.lastModifierTime;
                this.projectId = model.projectId;
                this.tableId = model.tableId;
                this.tableName = model.tableName;
                this.tableType = model.tableType;
            } 

            /**
             * <p>The main table description.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment details</p>
             */
            public Builder desc(String desc) {
                this.desc = desc;
                return this;
            }

            /**
             * <p>The globally unique identifier of the main table.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project_dev.payment</p>
             */
            public Builder guid(String guid) {
                this.guid = guid;
                return this;
            }

            /**
             * <p>Indicates whether it is a parameterized view.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isParamView(Boolean isParamView) {
                this.isParamView = isParamView;
                return this;
            }

            /**
             * <p>The modification timestamp of the main table.</p>
             * 
             * <strong>example:</strong>
             * <p>1797559200000</p>
             */
            public Builder lastModifierTime(Long lastModifierTime) {
                this.lastModifierTime = lastModifierTime;
                return this;
            }

            /**
             * <p>The ID of the associated project.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The ID of the source main table.</p>
             * 
             * <strong>example:</strong>
             * <p>920</p>
             */
            public Builder tableId(String tableId) {
                this.tableId = tableId;
                return this;
            }

            /**
             * <p>The name of the main table.</p>
             * 
             * <strong>example:</strong>
             * <p>payment</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The type of the source logical table.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder tableType(Integer tableType) {
                this.tableType = tableType;
                return this;
            }

            public MainTable build() {
                return new MainTable(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class PkAttributeDimRelationDTOList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeDefaultValue")
        private String attributeDefaultValue;

        @com.aliyun.core.annotation.NameInMap("AttributeId")
        private Long attributeId;

        @com.aliyun.core.annotation.NameInMap("DimId")
        private Long dimId;

        @com.aliyun.core.annotation.NameInMap("HaveDenepency")
        private Boolean haveDenepency;

        @com.aliyun.core.annotation.NameInMap("RefBizObjectId")
        private Long refBizObjectId;

        @com.aliyun.core.annotation.NameInMap("RefDimId")
        private Long refDimId;

        @com.aliyun.core.annotation.NameInMap("RefDimRole")
        private String refDimRole;

        @com.aliyun.core.annotation.NameInMap("RefDimRoleCn")
        private String refDimRoleCn;

        @com.aliyun.core.annotation.NameInMap("RefDimensionPartitionMappingType")
        private String refDimensionPartitionMappingType;

        @com.aliyun.core.annotation.NameInMap("RelationType")
        private Integer relationType;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private PkAttributeDimRelationDTOList(Builder builder) {
            this.attributeDefaultValue = builder.attributeDefaultValue;
            this.attributeId = builder.attributeId;
            this.dimId = builder.dimId;
            this.haveDenepency = builder.haveDenepency;
            this.refBizObjectId = builder.refBizObjectId;
            this.refDimId = builder.refDimId;
            this.refDimRole = builder.refDimRole;
            this.refDimRoleCn = builder.refDimRoleCn;
            this.refDimensionPartitionMappingType = builder.refDimensionPartitionMappingType;
            this.relationType = builder.relationType;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PkAttributeDimRelationDTOList create() {
            return builder().build();
        }

        /**
         * @return attributeDefaultValue
         */
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        /**
         * @return attributeId
         */
        public Long getAttributeId() {
            return this.attributeId;
        }

        /**
         * @return dimId
         */
        public Long getDimId() {
            return this.dimId;
        }

        /**
         * @return haveDenepency
         */
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        /**
         * @return refBizObjectId
         */
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        /**
         * @return refDimId
         */
        public Long getRefDimId() {
            return this.refDimId;
        }

        /**
         * @return refDimRole
         */
        public String getRefDimRole() {
            return this.refDimRole;
        }

        /**
         * @return refDimRoleCn
         */
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        /**
         * @return refDimensionPartitionMappingType
         */
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        /**
         * @return relationType
         */
        public Integer getRelationType() {
            return this.relationType;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String attributeDefaultValue; 
            private Long attributeId; 
            private Long dimId; 
            private Boolean haveDenepency; 
            private Long refBizObjectId; 
            private Long refDimId; 
            private String refDimRole; 
            private String refDimRoleCn; 
            private String refDimensionPartitionMappingType; 
            private Integer relationType; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(PkAttributeDimRelationDTOList model) {
                this.attributeDefaultValue = model.attributeDefaultValue;
                this.attributeId = model.attributeId;
                this.dimId = model.dimId;
                this.haveDenepency = model.haveDenepency;
                this.refBizObjectId = model.refBizObjectId;
                this.refDimId = model.refDimId;
                this.refDimRole = model.refDimRole;
                this.refDimRoleCn = model.refDimRoleCn;
                this.refDimensionPartitionMappingType = model.refDimensionPartitionMappingType;
                this.relationType = model.relationType;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The default value for the association.</p>
             * 
             * <strong>example:</strong>
             * <p>-1</p>
             */
            public Builder attributeDefaultValue(String attributeDefaultValue) {
                this.attributeDefaultValue = attributeDefaultValue;
                return this;
            }

            /**
             * <p>The ID of the logical attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder attributeId(Long attributeId) {
                this.attributeId = attributeId;
                return this;
            }

            /**
             * <p>The ID of the dimension to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimId(Long dimId) {
                this.dimId = dimId;
                return this;
            }

            /**
             * <p>Indicates whether a dependency exists.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder haveDenepency(Boolean haveDenepency) {
                this.haveDenepency = haveDenepency;
                return this;
            }

            /**
             * <p>The ID of the referenced business object.</p>
             * 
             * <strong>example:</strong>
             * <p>103</p>
             */
            public Builder refBizObjectId(Long refBizObjectId) {
                this.refBizObjectId = refBizObjectId;
                return this;
            }

            /**
             * <p>The ID of the referenced dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder refDimId(Long refDimId) {
                this.refDimId = refDimId;
                return this;
            }

            /**
             * <p>The associated dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>buyer</p>
             */
            public Builder refDimRole(String refDimRole) {
                this.refDimRole = refDimRole;
                return this;
            }

            /**
             * <p>The Chinese name of the associated dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>Buyer</p>
             */
            public Builder refDimRoleCn(String refDimRoleCn) {
                this.refDimRoleCn = refDimRoleCn;
                return this;
            }

            /**
             * <p>The mapping method for the dimension partition.</p>
             * 
             * <strong>example:</strong>
             * <p>TIME_ALIGN</p>
             */
            public Builder refDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
                this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
                return this;
            }

            /**
             * <p>The handling method for unmatched associations.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder relationType(Integer relationType) {
                this.relationType = relationType;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public PkAttributeDimRelationDTOList build() {
                return new PkAttributeDimRelationDTOList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class PkAttribute extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeDataType")
        private String attributeDataType;

        @com.aliyun.core.annotation.NameInMap("AttributeIsPartition")
        private Boolean attributeIsPartition;

        @com.aliyun.core.annotation.NameInMap("AttributeLogic")
        private String attributeLogic;

        @com.aliyun.core.annotation.NameInMap("AttributeScope")
        private String attributeScope;

        @com.aliyun.core.annotation.NameInMap("AttributeSeq")
        private Integer attributeSeq;

        @com.aliyun.core.annotation.NameInMap("AttributeType")
        private Integer attributeType;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizProcessId")
        private Long bizProcessId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("DimRelationDTOList")
        private java.util.List<PkAttributeDimRelationDTOList> dimRelationDTOList;

        @com.aliyun.core.annotation.NameInMap("DimensionId")
        private Long dimensionId;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("HasChildDependence")
        private Boolean hasChildDependence;

        @com.aliyun.core.annotation.NameInMap("HasOnline")
        private Boolean hasOnline;

        @com.aliyun.core.annotation.NameInMap("HotVal")
        private Float hotVal;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsFk")
        private Boolean isFk;

        @com.aliyun.core.annotation.NameInMap("IsNotNull")
        private Boolean isNotNull;

        @com.aliyun.core.annotation.NameInMap("IsPhysical")
        private Boolean isPhysical;

        @com.aliyun.core.annotation.NameInMap("IsPk")
        private Boolean isPk;

        @com.aliyun.core.annotation.NameInMap("IsRepeat")
        private Boolean isRepeat;

        @com.aliyun.core.annotation.NameInMap("IsUnique")
        private Boolean isUnique;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("PartitionSeq")
        private Integer partitionSeq;

        @com.aliyun.core.annotation.NameInMap("PartitionType")
        private Integer partitionType;

        @com.aliyun.core.annotation.NameInMap("Recommend")
        private Boolean recommend;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Table")
        private String table;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private PkAttribute(Builder builder) {
            this.attributeDataType = builder.attributeDataType;
            this.attributeIsPartition = builder.attributeIsPartition;
            this.attributeLogic = builder.attributeLogic;
            this.attributeScope = builder.attributeScope;
            this.attributeSeq = builder.attributeSeq;
            this.attributeType = builder.attributeType;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizProcessId = builder.bizProcessId;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.dimRelationDTOList = builder.dimRelationDTOList;
            this.dimensionId = builder.dimensionId;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.hasChildDependence = builder.hasChildDependence;
            this.hasOnline = builder.hasOnline;
            this.hotVal = builder.hotVal;
            this.id = builder.id;
            this.isFk = builder.isFk;
            this.isNotNull = builder.isNotNull;
            this.isPhysical = builder.isPhysical;
            this.isPk = builder.isPk;
            this.isRepeat = builder.isRepeat;
            this.isUnique = builder.isUnique;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.modelId = builder.modelId;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.partitionSeq = builder.partitionSeq;
            this.partitionType = builder.partitionType;
            this.recommend = builder.recommend;
            this.remark = builder.remark;
            this.status = builder.status;
            this.table = builder.table;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PkAttribute create() {
            return builder().build();
        }

        /**
         * @return attributeDataType
         */
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        /**
         * @return attributeIsPartition
         */
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        /**
         * @return attributeLogic
         */
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        /**
         * @return attributeScope
         */
        public String getAttributeScope() {
            return this.attributeScope;
        }

        /**
         * @return attributeSeq
         */
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        /**
         * @return attributeType
         */
        public Integer getAttributeType() {
            return this.attributeType;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizProcessId
         */
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return dimRelationDTOList
         */
        public java.util.List<PkAttributeDimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        /**
         * @return dimensionId
         */
        public Long getDimensionId() {
            return this.dimensionId;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return hasChildDependence
         */
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        /**
         * @return hasOnline
         */
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        /**
         * @return hotVal
         */
        public Float getHotVal() {
            return this.hotVal;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isFk
         */
        public Boolean getIsFk() {
            return this.isFk;
        }

        /**
         * @return isNotNull
         */
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        /**
         * @return isPhysical
         */
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        /**
         * @return isPk
         */
        public Boolean getIsPk() {
            return this.isPk;
        }

        /**
         * @return isRepeat
         */
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        /**
         * @return isUnique
         */
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return partitionSeq
         */
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        /**
         * @return partitionType
         */
        public Integer getPartitionType() {
            return this.partitionType;
        }

        /**
         * @return recommend
         */
        public Boolean getRecommend() {
            return this.recommend;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private String attributeDataType; 
            private Boolean attributeIsPartition; 
            private String attributeLogic; 
            private String attributeScope; 
            private Integer attributeSeq; 
            private Integer attributeType; 
            private String bizOwner; 
            private String bizOwnerName; 
            private Long bizProcessId; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private java.util.List<PkAttributeDimRelationDTOList> dimRelationDTOList; 
            private Long dimensionId; 
            private String gmtCreate; 
            private String gmtModified; 
            private Boolean hasChildDependence; 
            private Boolean hasOnline; 
            private Float hotVal; 
            private Long id; 
            private Boolean isFk; 
            private Boolean isNotNull; 
            private Boolean isPhysical; 
            private Boolean isPk; 
            private Boolean isRepeat; 
            private Boolean isUnique; 
            private String lastModifier; 
            private String lastModifierName; 
            private Long modelId; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Integer partitionSeq; 
            private Integer partitionType; 
            private Boolean recommend; 
            private String remark; 
            private Integer status; 
            private String table; 
            private Long tenantId; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(PkAttribute model) {
                this.attributeDataType = model.attributeDataType;
                this.attributeIsPartition = model.attributeIsPartition;
                this.attributeLogic = model.attributeLogic;
                this.attributeScope = model.attributeScope;
                this.attributeSeq = model.attributeSeq;
                this.attributeType = model.attributeType;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizProcessId = model.bizProcessId;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.dimRelationDTOList = model.dimRelationDTOList;
                this.dimensionId = model.dimensionId;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.hasChildDependence = model.hasChildDependence;
                this.hasOnline = model.hasOnline;
                this.hotVal = model.hotVal;
                this.id = model.id;
                this.isFk = model.isFk;
                this.isNotNull = model.isNotNull;
                this.isPhysical = model.isPhysical;
                this.isPk = model.isPk;
                this.isRepeat = model.isRepeat;
                this.isUnique = model.isUnique;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.modelId = model.modelId;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.partitionSeq = model.partitionSeq;
                this.partitionType = model.partitionType;
                this.recommend = model.recommend;
                this.remark = model.remark;
                this.status = model.status;
                this.table = model.table;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The data type of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder attributeDataType(String attributeDataType) {
                this.attributeDataType = attributeDataType;
                return this;
            }

            /**
             * <p>Indicates whether the field is a partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder attributeIsPartition(Boolean attributeIsPartition) {
                this.attributeIsPartition = attributeIsPartition;
                return this;
            }

            /**
             * <p>The calculation logic of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>src.id</p>
             */
            public Builder attributeLogic(String attributeLogic) {
                this.attributeLogic = attributeLogic;
                return this;
            }

            /**
             * <p>The scope of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder attributeScope(String attributeScope) {
                this.attributeScope = attributeScope;
                return this;
            }

            /**
             * <p>The order of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder attributeSeq(Integer attributeSeq) {
                this.attributeSeq = attributeSeq;
                return this;
            }

            /**
             * <p>The code of the attribute type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder attributeType(Integer attributeType) {
                this.attributeType = attributeType;
                return this;
            }

            /**
             * <p>The ID of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The name of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The ID of the business activity to which the event belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizProcessId(Long bizProcessId) {
                this.bizProcessId = bizProcessId;
                return this;
            }

            /**
             * <p>The Chinese name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment number</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The ID of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The name of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The description of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment number description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The list of dimension association information for the primary key field.</p>
             */
            public Builder dimRelationDTOList(java.util.List<PkAttributeDimRelationDTOList> dimRelationDTOList) {
                this.dimRelationDTOList = dimRelationDTOList;
                return this;
            }

            /**
             * <p>The dimension ID.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimensionId(Long dimensionId) {
                this.dimensionId = dimensionId;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>Indicates whether a downstream dependency exists.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder hasChildDependence(Boolean hasChildDependence) {
                this.hasChildDependence = hasChildDependence;
                return this;
            }

            /**
             * <p>Indicates whether online attributes exist.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasOnline(Boolean hasOnline) {
                this.hasOnline = hasOnline;
                return this;
            }

            /**
             * <p>The popularity of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder hotVal(Float hotVal) {
                this.hotVal = hotVal;
                return this;
            }

            /**
             * <p>The ID of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>223391</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the field is a foreign key.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isFk(Boolean isFk) {
                this.isFk = isFk;
                return this;
            }

            /**
             * <p>Indicates whether the field has a non-null constraint.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isNotNull(Boolean isNotNull) {
                this.isNotNull = isNotNull;
                return this;
            }

            /**
             * <p>Indicates whether the field is a physical field.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPhysical(Boolean isPhysical) {
                this.isPhysical = isPhysical;
                return this;
            }

            /**
             * <p>Indicates whether the field is a primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPk(Boolean isPk) {
                this.isPk = isPk;
                return this;
            }

            /**
             * <p>Indicates whether the field is duplicated with the parent dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isRepeat(Boolean isRepeat) {
                this.isRepeat = isRepeat;
                return this;
            }

            /**
             * <p>Indicates whether the field has a unique constraint.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isUnique(Boolean isUnique) {
                this.isUnique = isUnique;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The ID of the model to which the field belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aof_id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The name of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The partition sequence.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionSeq(Integer partitionSeq) {
                this.partitionSeq = partitionSeq;
                return this;
            }

            /**
             * <p>The time partition type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionType(Integer partitionType) {
                this.partitionType = partitionType;
                return this;
            }

            /**
             * <p>Indicates whether the field is a recommended field.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder recommend(Boolean recommend) {
                this.recommend = recommend;
                return this;
            }

            /**
             * <p>The remark of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>Associated by customer code</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The validation status of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The name of the source table.</p>
             * 
             * <strong>example:</strong>
             * <p>s_res_geo</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The dimension attribute type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public PkAttribute build() {
                return new PkAttribute(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class FactTableDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowRebuild")
        private Boolean allowRebuild;

        @com.aliyun.core.annotation.NameInMap("BizEndCondition")
        private String bizEndCondition;

        @com.aliyun.core.annotation.NameInMap("BizMainTable")
        private String bizMainTable;

        @com.aliyun.core.annotation.NameInMap("BizMainTableCondition")
        private String bizMainTableCondition;

        @com.aliyun.core.annotation.NameInMap("BizMainTableLogic")
        private String bizMainTableLogic;

        @com.aliyun.core.annotation.NameInMap("BizMainTableLogicName")
        private String bizMainTableLogicName;

        @com.aliyun.core.annotation.NameInMap("BizMainTableType")
        private Integer bizMainTableType;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizProcessDTOS")
        private java.util.List<BizProcessDTOS> bizProcessDTOS;

        @com.aliyun.core.annotation.NameInMap("BizProcessIds")
        private java.util.List<Long> bizProcessIds;

        @com.aliyun.core.annotation.NameInMap("BizTimeColumn")
        private String bizTimeColumn;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("ComputeType")
        private Integer computeType;

        @com.aliyun.core.annotation.NameInMap("DataDomain")
        private DataDomain dataDomain;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("DerivedIndexPartition")
        private String derivedIndexPartition;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("HasEventTimeAttribute")
        private Boolean hasEventTimeAttribute;

        @com.aliyun.core.annotation.NameInMap("HasProd")
        private Boolean hasProd;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsBizMainTableParamView")
        private Boolean isBizMainTableParamView;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("MainTable")
        private MainTable mainTable;

        @com.aliyun.core.annotation.NameInMap("ModelLifecycle")
        private Integer modelLifecycle;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private Integer modelType;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NeedPublish")
        private Boolean needPublish;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private Integer periodType;

        @com.aliyun.core.annotation.NameInMap("PkAttribute")
        private PkAttribute pkAttribute;

        @com.aliyun.core.annotation.NameInMap("ProjectCn")
        private String projectCn;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SuffixType")
        private Integer suffixType;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private FactTableDTO(Builder builder) {
            this.allowRebuild = builder.allowRebuild;
            this.bizEndCondition = builder.bizEndCondition;
            this.bizMainTable = builder.bizMainTable;
            this.bizMainTableCondition = builder.bizMainTableCondition;
            this.bizMainTableLogic = builder.bizMainTableLogic;
            this.bizMainTableLogicName = builder.bizMainTableLogicName;
            this.bizMainTableType = builder.bizMainTableType;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizProcessDTOS = builder.bizProcessDTOS;
            this.bizProcessIds = builder.bizProcessIds;
            this.bizTimeColumn = builder.bizTimeColumn;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.computeType = builder.computeType;
            this.dataDomain = builder.dataDomain;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.derivedIndexPartition = builder.derivedIndexPartition;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.hasEventTimeAttribute = builder.hasEventTimeAttribute;
            this.hasProd = builder.hasProd;
            this.id = builder.id;
            this.isBizMainTableParamView = builder.isBizMainTableParamView;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.mainTable = builder.mainTable;
            this.modelLifecycle = builder.modelLifecycle;
            this.modelType = builder.modelType;
            this.name = builder.name;
            this.needPublish = builder.needPublish;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.periodType = builder.periodType;
            this.pkAttribute = builder.pkAttribute;
            this.projectCn = builder.projectCn;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.status = builder.status;
            this.suffixType = builder.suffixType;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FactTableDTO create() {
            return builder().build();
        }

        /**
         * @return allowRebuild
         */
        public Boolean getAllowRebuild() {
            return this.allowRebuild;
        }

        /**
         * @return bizEndCondition
         */
        public String getBizEndCondition() {
            return this.bizEndCondition;
        }

        /**
         * @return bizMainTable
         */
        public String getBizMainTable() {
            return this.bizMainTable;
        }

        /**
         * @return bizMainTableCondition
         */
        public String getBizMainTableCondition() {
            return this.bizMainTableCondition;
        }

        /**
         * @return bizMainTableLogic
         */
        public String getBizMainTableLogic() {
            return this.bizMainTableLogic;
        }

        /**
         * @return bizMainTableLogicName
         */
        public String getBizMainTableLogicName() {
            return this.bizMainTableLogicName;
        }

        /**
         * @return bizMainTableType
         */
        public Integer getBizMainTableType() {
            return this.bizMainTableType;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizProcessDTOS
         */
        public java.util.List<BizProcessDTOS> getBizProcessDTOS() {
            return this.bizProcessDTOS;
        }

        /**
         * @return bizProcessIds
         */
        public java.util.List<Long> getBizProcessIds() {
            return this.bizProcessIds;
        }

        /**
         * @return bizTimeColumn
         */
        public String getBizTimeColumn() {
            return this.bizTimeColumn;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return computeType
         */
        public Integer getComputeType() {
            return this.computeType;
        }

        /**
         * @return dataDomain
         */
        public DataDomain getDataDomain() {
            return this.dataDomain;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return derivedIndexPartition
         */
        public String getDerivedIndexPartition() {
            return this.derivedIndexPartition;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return hasEventTimeAttribute
         */
        public Boolean getHasEventTimeAttribute() {
            return this.hasEventTimeAttribute;
        }

        /**
         * @return hasProd
         */
        public Boolean getHasProd() {
            return this.hasProd;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isBizMainTableParamView
         */
        public Boolean getIsBizMainTableParamView() {
            return this.isBizMainTableParamView;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return mainTable
         */
        public MainTable getMainTable() {
            return this.mainTable;
        }

        /**
         * @return modelLifecycle
         */
        public Integer getModelLifecycle() {
            return this.modelLifecycle;
        }

        /**
         * @return modelType
         */
        public Integer getModelType() {
            return this.modelType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return needPublish
         */
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return periodType
         */
        public Integer getPeriodType() {
            return this.periodType;
        }

        /**
         * @return pkAttribute
         */
        public PkAttribute getPkAttribute() {
            return this.pkAttribute;
        }

        /**
         * @return projectCn
         */
        public String getProjectCn() {
            return this.projectCn;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return suffixType
         */
        public Integer getSuffixType() {
            return this.suffixType;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private Boolean allowRebuild; 
            private String bizEndCondition; 
            private String bizMainTable; 
            private String bizMainTableCondition; 
            private String bizMainTableLogic; 
            private String bizMainTableLogicName; 
            private Integer bizMainTableType; 
            private String bizOwner; 
            private String bizOwnerName; 
            private java.util.List<BizProcessDTOS> bizProcessDTOS; 
            private java.util.List<Long> bizProcessIds; 
            private String bizTimeColumn; 
            private Long bizUnitId; 
            private String cn; 
            private Integer computeType; 
            private DataDomain dataDomain; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String derivedIndexPartition; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Boolean hasEventTimeAttribute; 
            private Boolean hasProd; 
            private Long id; 
            private Boolean isBizMainTableParamView; 
            private String lastModifier; 
            private String lastModifierName; 
            private MainTable mainTable; 
            private Integer modelLifecycle; 
            private Integer modelType; 
            private String name; 
            private Boolean needPublish; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Integer periodType; 
            private PkAttribute pkAttribute; 
            private String projectCn; 
            private Long projectId; 
            private String projectName; 
            private Integer status; 
            private Integer suffixType; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(FactTableDTO model) {
                this.allowRebuild = model.allowRebuild;
                this.bizEndCondition = model.bizEndCondition;
                this.bizMainTable = model.bizMainTable;
                this.bizMainTableCondition = model.bizMainTableCondition;
                this.bizMainTableLogic = model.bizMainTableLogic;
                this.bizMainTableLogicName = model.bizMainTableLogicName;
                this.bizMainTableType = model.bizMainTableType;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizProcessDTOS = model.bizProcessDTOS;
                this.bizProcessIds = model.bizProcessIds;
                this.bizTimeColumn = model.bizTimeColumn;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.computeType = model.computeType;
                this.dataDomain = model.dataDomain;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.derivedIndexPartition = model.derivedIndexPartition;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.hasEventTimeAttribute = model.hasEventTimeAttribute;
                this.hasProd = model.hasProd;
                this.id = model.id;
                this.isBizMainTableParamView = model.isBizMainTableParamView;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.mainTable = model.mainTable;
                this.modelLifecycle = model.modelLifecycle;
                this.modelType = model.modelType;
                this.name = model.name;
                this.needPublish = model.needPublish;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.periodType = model.periodType;
                this.pkAttribute = model.pkAttribute;
                this.projectCn = model.projectCn;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.status = model.status;
                this.suffixType = model.suffixType;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>Indicates whether a version upgrade is allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder allowRebuild(Boolean allowRebuild) {
                this.allowRebuild = allowRebuild;
                return this;
            }

            /**
             * <p>The business end condition.</p>
             * 
             * <strong>example:</strong>
             * <p>status=&quot;DONE&quot;</p>
             */
            public Builder bizEndCondition(String bizEndCondition) {
                this.bizEndCondition = bizEndCondition;
                return this;
            }

            /**
             * <p>The name of the business main table.</p>
             * 
             * <strong>example:</strong>
             * <p>payment</p>
             */
            public Builder bizMainTable(String bizMainTable) {
                this.bizMainTable = bizMainTable;
                return this;
            }

            /**
             * <p>The filter condition for the business main table.</p>
             * 
             * <strong>example:</strong>
             * <p>amount&gt;0</p>
             */
            public Builder bizMainTableCondition(String bizMainTableCondition) {
                this.bizMainTableCondition = bizMainTableCondition;
                return this;
            }

            /**
             * <p>The query statement for the main table.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT * FROM payment</p>
             */
            public Builder bizMainTableLogic(String bizMainTableLogic) {
                this.bizMainTableLogic = bizMainTableLogic;
                return this;
            }

            /**
             * <p>The alias for the main table query.</p>
             * 
             * <strong>example:</strong>
             * <p>payment_src</p>
             */
            public Builder bizMainTableLogicName(String bizMainTableLogicName) {
                this.bizMainTableLogicName = bizMainTableLogicName;
                return this;
            }

            /**
             * <p>The type of the business main table.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder bizMainTableType(Integer bizMainTableType) {
                this.bizMainTableType = bizMainTableType;
                return this;
            }

            /**
             * <p>The ID of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The name of the business owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The list of business process information associated with the fact table.</p>
             */
            public Builder bizProcessDTOS(java.util.List<BizProcessDTOS> bizProcessDTOS) {
                this.bizProcessDTOS = bizProcessDTOS;
                return this;
            }

            /**
             * <p>The list of business activity IDs associated with the fact table.</p>
             */
            public Builder bizProcessIds(java.util.List<Long> bizProcessIds) {
                this.bizProcessIds = bizProcessIds;
                return this;
            }

            /**
             * <p>The business time column.</p>
             * 
             * <strong>example:</strong>
             * <p>pay_time</p>
             */
            public Builder bizTimeColumn(String bizTimeColumn) {
                this.bizTimeColumn = bizTimeColumn;
                return this;
            }

            /**
             * <p>The business unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the fact table.</p>
             * 
             * <strong>example:</strong>
             * <p>支付事实表</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The calculation method of the fact table.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder computeType(Integer computeType) {
                this.computeType = computeType;
                return this;
            }

            /**
             * <p>The information about the data domain to which the fact table belongs.</p>
             */
            public Builder dataDomain(DataDomain dataDomain) {
                this.dataDomain = dataDomain;
                return this;
            }

            /**
             * <p>The ID of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The name of the data owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The partitioning strategy for derived metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>bizdate</p>
             */
            public Builder derivedIndexPartition(String derivedIndexPartition) {
                this.derivedIndexPartition = derivedIndexPartition;
                return this;
            }

            /**
             * <p>The fact table description.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment fact table description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The last modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>Indicates whether an event time field is included.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasEventTimeAttribute(Boolean hasEventTimeAttribute) {
                this.hasEventTimeAttribute = hasEventTimeAttribute;
                return this;
            }

            /**
             * <p>Indicates whether a production version is available.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasProd(Boolean hasProd) {
                this.hasProd = hasProd;
                return this;
            }

            /**
             * <p>The ID of the fact table.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether the main table is a parameterized view.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isBizMainTableParamView(Boolean isBizMainTableParamView) {
                this.isBizMainTableParamView = isBizMainTableParamView;
                return this;
            }

            /**
             * <p>The ID of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the last modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The main table information of the fact table.</p>
             */
            public Builder mainTable(MainTable mainTable) {
                this.mainTable = mainTable;
                return this;
            }

            /**
             * <p>The lifecycle of the fact table.</p>
             * 
             * <strong>example:</strong>
             * <p>365</p>
             */
            public Builder modelLifecycle(Integer modelLifecycle) {
                this.modelLifecycle = modelLifecycle;
                return this;
            }

            /**
             * <p>The model type of the fact table.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder modelType(Integer modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The English name of the fact table.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether publishing is required.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder needPublish(Boolean needPublish) {
                this.needPublish = needPublish;
                return this;
            }

            /**
             * <p>The ID of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The name of the O&amp;M owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The ID of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The calculation period type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodType(Integer periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The primary key field information of the fact table.</p>
             */
            public Builder pkAttribute(PkAttribute pkAttribute) {
                this.pkAttribute = pkAttribute;
                return this;
            }

            /**
             * <p>The Chinese name of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction development project</p>
             */
            public Builder projectCn(String projectCn) {
                this.projectCn = projectCn;
                return this;
            }

            /**
             * <p>The ID of the associated project.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The English name of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The development status.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The suffix type of the table name.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder suffixType(Integer suffixType) {
                this.suffixType = suffixType;
                return this;
            }

            /**
             * <p>The ID of the tenant to which it belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public FactTableDTO build() {
                return new FactTableDTO(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFactTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetFactTableResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeList")
        private java.util.List<AttributeList> attributeList;

        @com.aliyun.core.annotation.NameInMap("FactTableDTO")
        private FactTableDTO factTableDTO;

        @com.aliyun.core.annotation.NameInMap("LogicalTableScheduleConfigJson")
        private String logicalTableScheduleConfigJson;

        private Data(Builder builder) {
            this.attributeList = builder.attributeList;
            this.factTableDTO = builder.factTableDTO;
            this.logicalTableScheduleConfigJson = builder.logicalTableScheduleConfigJson;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return attributeList
         */
        public java.util.List<AttributeList> getAttributeList() {
            return this.attributeList;
        }

        /**
         * @return factTableDTO
         */
        public FactTableDTO getFactTableDTO() {
            return this.factTableDTO;
        }

        /**
         * @return logicalTableScheduleConfigJson
         */
        public String getLogicalTableScheduleConfigJson() {
            return this.logicalTableScheduleConfigJson;
        }

        public static final class Builder {
            private java.util.List<AttributeList> attributeList; 
            private FactTableDTO factTableDTO; 
            private String logicalTableScheduleConfigJson; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.attributeList = model.attributeList;
                this.factTableDTO = model.factTableDTO;
                this.logicalTableScheduleConfigJson = model.logicalTableScheduleConfigJson;
            } 

            /**
             * <p>The list of fields in the fact table.</p>
             */
            public Builder attributeList(java.util.List<AttributeList> attributeList) {
                this.attributeList = attributeList;
                return this;
            }

            /**
             * <p>The fact table information.</p>
             */
            public Builder factTableDTO(FactTableDTO factTableDTO) {
                this.factTableDTO = factTableDTO;
                return this;
            }

            /**
             * <p>The scheduling configuration string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;modelId&quot;:223390,&quot;basicInfo&quot;:{&quot;logicalTableName&quot;:&quot;fct_c21c3ac0af&quot;,&quot;operatorType&quot;:&quot;ONE_SERVICE_SQL&quot;}}</p>
             */
            public Builder logicalTableScheduleConfigJson(String logicalTableScheduleConfigJson) {
                this.logicalTableScheduleConfigJson = logicalTableScheduleConfigJson;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
