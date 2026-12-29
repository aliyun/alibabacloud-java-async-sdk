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
 * {@link GetDimTableResponseBody} extends {@link TeaModel}
 *
 * <p>GetDimTableResponseBody</p>
 */
public class GetDimTableResponseBody extends TeaModel {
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

    private GetDimTableResponseBody(Builder builder) {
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

    public static GetDimTableResponseBody create() {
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

        private Builder(GetDimTableResponseBody model) {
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
         * <p>The dimension table details.</p>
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

        public GetDimTableResponseBody build() {
            return new GetDimTableResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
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
             * <p>The ID of the associated dimension.</p>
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
             * <p>买家</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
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
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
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
             * <p>The ID of the business process to which the event belongs.</p>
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
             * <p>客户编号</p>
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
             * <p>Customer ID description</p>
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
             * <p>The ID of the dimension.</p>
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
             * <p>223397</p>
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
             * <p>Indicates whether the field has a not null constraint.</p>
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
             * <p>223396</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_id</p>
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
             * <p>The sequence of the partition.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionSeq(Integer partitionSeq) {
                this.partitionSeq = partitionSeq;
                return this;
            }

            /**
             * <p>The type of the time partition.</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The type code of the field.</p>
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
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class AttributeListDimRelationDTOList extends TeaModel {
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

        private AttributeListDimRelationDTOList(Builder builder) {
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

        public static AttributeListDimRelationDTOList create() {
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

            private Builder(AttributeListDimRelationDTOList model) {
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
             * <p>The ID of the associated dimension.</p>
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
             * <p>买家</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public AttributeListDimRelationDTOList build() {
                return new AttributeListDimRelationDTOList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class ChildDimsAttributeList extends TeaModel {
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
        private java.util.List<AttributeListDimRelationDTOList> dimRelationDTOList;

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

        private ChildDimsAttributeList(Builder builder) {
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

        public static ChildDimsAttributeList create() {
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
        public java.util.List<AttributeListDimRelationDTOList> getDimRelationDTOList() {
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
            private java.util.List<AttributeListDimRelationDTOList> dimRelationDTOList; 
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

            private Builder(ChildDimsAttributeList model) {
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
             * <p>The ID of the business process to which the event belongs.</p>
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
             * <p>客户编号</p>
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
             * <p>Customer ID description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The list of dimension relation information for the child dimension field.</p>
             */
            public Builder dimRelationDTOList(java.util.List<AttributeListDimRelationDTOList> dimRelationDTOList) {
                this.dimRelationDTOList = dimRelationDTOList;
                return this;
            }

            /**
             * <p>The ID of the dimension.</p>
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
             * <p>223397</p>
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
             * <p>Indicates whether the field has a not null constraint.</p>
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
             * <p>223396</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_id</p>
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
             * <p>The sequence of the partition.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionSeq(Integer partitionSeq) {
                this.partitionSeq = partitionSeq;
                return this;
            }

            /**
             * <p>The type of the time partition.</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The type code of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public ChildDimsAttributeList build() {
                return new ChildDimsAttributeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class ChildDims extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeList")
        private java.util.List<ChildDimsAttributeList> attributeList;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ChildDims(Builder builder) {
            this.attributeList = builder.attributeList;
            this.cn = builder.cn;
            this.modelId = builder.modelId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChildDims create() {
            return builder().build();
        }

        /**
         * @return attributeList
         */
        public java.util.List<ChildDimsAttributeList> getAttributeList() {
            return this.attributeList;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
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

        public static final class Builder {
            private java.util.List<ChildDimsAttributeList> attributeList; 
            private String cn; 
            private Long modelId; 
            private String name; 

            private Builder() {
            } 

            private Builder(ChildDims model) {
                this.attributeList = model.attributeList;
                this.cn = model.cn;
                this.modelId = model.modelId;
                this.name = model.name;
            } 

            /**
             * <p>The list of fields in the child dimension.</p>
             */
            public Builder attributeList(java.util.List<ChildDimsAttributeList> attributeList) {
                this.attributeList = attributeList;
                return this;
            }

            /**
             * <p>The Chinese name of the child dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>城市</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The ID of the child dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>406</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the child dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_city</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ChildDims build() {
                return new ChildDims(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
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
             * <p>The ID of the business unit.</p>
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
             * <p>The description of the data domain.</p>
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
             * <p>交易/支付</p>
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
             * <p>The ID of the data domain.</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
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
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class EnumDimensionValueList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("DimensionId")
        private Long dimensionId;

        @com.aliyun.core.annotation.NameInMap("EnumDesc")
        private String enumDesc;

        @com.aliyun.core.annotation.NameInMap("EnumValue")
        private String enumValue;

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

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private EnumDimensionValueList(Builder builder) {
            this.cn = builder.cn;
            this.des = builder.des;
            this.dimensionId = builder.dimensionId;
            this.enumDesc = builder.enumDesc;
            this.enumValue = builder.enumValue;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnumDimensionValueList create() {
            return builder().build();
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return dimensionId
         */
        public Long getDimensionId() {
            return this.dimensionId;
        }

        /**
         * @return enumDesc
         */
        public String getEnumDesc() {
            return this.enumDesc;
        }

        /**
         * @return enumValue
         */
        public String getEnumValue() {
            return this.enumValue;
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
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String cn; 
            private String des; 
            private Long dimensionId; 
            private String enumDesc; 
            private String enumValue; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private String owner; 
            private String ownerName; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(EnumDimensionValueList model) {
                this.cn = model.cn;
                this.des = model.des;
                this.dimensionId = model.dimensionId;
                this.enumDesc = model.enumDesc;
                this.enumValue = model.enumValue;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The Chinese name of the enumeration member.</p>
             * 
             * <strong>example:</strong>
             * <p>已支付</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The description of the enumeration member.</p>
             * 
             * <strong>example:</strong>
             * <p>Paid status description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The ID of the dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimensionId(Long dimensionId) {
                this.dimensionId = dimensionId;
                return this;
            }

            /**
             * <p>The description of the enumeration value.</p>
             * 
             * <strong>example:</strong>
             * <p>Paid</p>
             */
            public Builder enumDesc(String enumDesc) {
                this.enumDesc = enumDesc;
                return this;
            }

            /**
             * <p>The enumeration code.</p>
             * 
             * <strong>example:</strong>
             * <p>PAID</p>
             */
            public Builder enumValue(String enumValue) {
                this.enumValue = enumValue;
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
             * <p>The ID of the enumeration member.</p>
             * 
             * <strong>example:</strong>
             * <p>630</p>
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
             * <p>The English name of the enumeration member.</p>
             * 
             * <strong>example:</strong>
             * <p>paid</p>
             */
            public Builder name(String name) {
                this.name = name;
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public EnumDimensionValueList build() {
                return new EnumDimensionValueList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class LevelConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChildFieldName")
        private String childFieldName;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("DimensionList")
        private java.util.List<Long> dimensionList;

        @com.aliyun.core.annotation.NameInMap("EmptyLevelDefaultValue")
        private String emptyLevelDefaultValue;

        @com.aliyun.core.annotation.NameInMap("FilterCondition")
        private String filterCondition;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("HasLeaf")
        private Boolean hasLeaf;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("MaxLevel")
        private Integer maxLevel;

        @com.aliyun.core.annotation.NameInMap("MidTableName")
        private String midTableName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NamingFieldCn")
        private String namingFieldCn;

        @com.aliyun.core.annotation.NameInMap("NamingFieldName")
        private String namingFieldName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("ParentFieldName")
        private String parentFieldName;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("RootCondition")
        private String rootCondition;

        @com.aliyun.core.annotation.NameInMap("SourcePk")
        private String sourcePk;

        @com.aliyun.core.annotation.NameInMap("SourcePkCn")
        private String sourcePkCn;

        @com.aliyun.core.annotation.NameInMap("SourcePkDataType")
        private String sourcePkDataType;

        @com.aliyun.core.annotation.NameInMap("SourceTableName")
        private String sourceTableName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private LevelConfig(Builder builder) {
            this.childFieldName = builder.childFieldName;
            this.cn = builder.cn;
            this.des = builder.des;
            this.dimensionList = builder.dimensionList;
            this.emptyLevelDefaultValue = builder.emptyLevelDefaultValue;
            this.filterCondition = builder.filterCondition;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.hasLeaf = builder.hasLeaf;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.maxLevel = builder.maxLevel;
            this.midTableName = builder.midTableName;
            this.name = builder.name;
            this.namingFieldCn = builder.namingFieldCn;
            this.namingFieldName = builder.namingFieldName;
            this.owner = builder.owner;
            this.parentFieldName = builder.parentFieldName;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.rootCondition = builder.rootCondition;
            this.sourcePk = builder.sourcePk;
            this.sourcePkCn = builder.sourcePkCn;
            this.sourcePkDataType = builder.sourcePkDataType;
            this.sourceTableName = builder.sourceTableName;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LevelConfig create() {
            return builder().build();
        }

        /**
         * @return childFieldName
         */
        public String getChildFieldName() {
            return this.childFieldName;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return dimensionList
         */
        public java.util.List<Long> getDimensionList() {
            return this.dimensionList;
        }

        /**
         * @return emptyLevelDefaultValue
         */
        public String getEmptyLevelDefaultValue() {
            return this.emptyLevelDefaultValue;
        }

        /**
         * @return filterCondition
         */
        public String getFilterCondition() {
            return this.filterCondition;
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
         * @return hasLeaf
         */
        public Boolean getHasLeaf() {
            return this.hasLeaf;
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
         * @return maxLevel
         */
        public Integer getMaxLevel() {
            return this.maxLevel;
        }

        /**
         * @return midTableName
         */
        public String getMidTableName() {
            return this.midTableName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return namingFieldCn
         */
        public String getNamingFieldCn() {
            return this.namingFieldCn;
        }

        /**
         * @return namingFieldName
         */
        public String getNamingFieldName() {
            return this.namingFieldName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return parentFieldName
         */
        public String getParentFieldName() {
            return this.parentFieldName;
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
         * @return rootCondition
         */
        public String getRootCondition() {
            return this.rootCondition;
        }

        /**
         * @return sourcePk
         */
        public String getSourcePk() {
            return this.sourcePk;
        }

        /**
         * @return sourcePkCn
         */
        public String getSourcePkCn() {
            return this.sourcePkCn;
        }

        /**
         * @return sourcePkDataType
         */
        public String getSourcePkDataType() {
            return this.sourcePkDataType;
        }

        /**
         * @return sourceTableName
         */
        public String getSourceTableName() {
            return this.sourceTableName;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String childFieldName; 
            private String cn; 
            private String des; 
            private java.util.List<Long> dimensionList; 
            private String emptyLevelDefaultValue; 
            private String filterCondition; 
            private String gmtCreate; 
            private String gmtModified; 
            private Boolean hasLeaf; 
            private Long id; 
            private String lastModifier; 
            private Integer maxLevel; 
            private String midTableName; 
            private String name; 
            private String namingFieldCn; 
            private String namingFieldName; 
            private String owner; 
            private String parentFieldName; 
            private Long projectId; 
            private String projectName; 
            private String rootCondition; 
            private String sourcePk; 
            private String sourcePkCn; 
            private String sourcePkDataType; 
            private String sourceTableName; 
            private Integer status; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(LevelConfig model) {
                this.childFieldName = model.childFieldName;
                this.cn = model.cn;
                this.des = model.des;
                this.dimensionList = model.dimensionList;
                this.emptyLevelDefaultValue = model.emptyLevelDefaultValue;
                this.filterCondition = model.filterCondition;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.hasLeaf = model.hasLeaf;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.maxLevel = model.maxLevel;
                this.midTableName = model.midTableName;
                this.name = model.name;
                this.namingFieldCn = model.namingFieldCn;
                this.namingFieldName = model.namingFieldName;
                this.owner = model.owner;
                this.parentFieldName = model.parentFieldName;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.rootCondition = model.rootCondition;
                this.sourcePk = model.sourcePk;
                this.sourcePkCn = model.sourcePkCn;
                this.sourcePkDataType = model.sourcePkDataType;
                this.sourceTableName = model.sourceTableName;
                this.status = model.status;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The name of the child node field.</p>
             * 
             * <strong>example:</strong>
             * <p>id</p>
             */
            public Builder childFieldName(String childFieldName) {
                this.childFieldName = childFieldName;
                return this;
            }

            /**
             * <p>The Chinese name of the hierarchy configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>Region hierarchy</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The description of the hierarchy configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>Region hierarchy description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The list of dimensions.</p>
             */
            public Builder dimensionList(java.util.List<Long> dimensionList) {
                this.dimensionList = dimensionList;
                return this;
            }

            /**
             * <p>The default value for empty hierarchy levels.</p>
             * 
             * <strong>example:</strong>
             * <p>Uncategorized</p>
             */
            public Builder emptyLevelDefaultValue(String emptyLevelDefaultValue) {
                this.emptyLevelDefaultValue = emptyLevelDefaultValue;
                return this;
            }

            /**
             * <p>The filter condition for the hierarchy.</p>
             * 
             * <strong>example:</strong>
             * <p>level&gt;0</p>
             */
            public Builder filterCondition(String filterCondition) {
                this.filterCondition = filterCondition;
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
             * <p>Specifies whether the hierarchy includes leaf nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasLeaf(Boolean hasLeaf) {
                this.hasLeaf = hasLeaf;
                return this;
            }

            /**
             * <p>The ID of the hierarchy configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>631</p>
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
             * <p>The maximum number of levels.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder maxLevel(Integer maxLevel) {
                this.maxLevel = maxLevel;
                return this;
            }

            /**
             * <p>The name of the intermediate table for the hierarchy.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_geo_mid</p>
             */
            public Builder midTableName(String midTableName) {
                this.midTableName = midTableName;
                return this;
            }

            /**
             * <p>The English name of the hierarchy configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>region</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The Chinese name of the naming field.</p>
             * 
             * <strong>example:</strong>
             * <p>Region name</p>
             */
            public Builder namingFieldCn(String namingFieldCn) {
                this.namingFieldCn = namingFieldCn;
                return this;
            }

            /**
             * <p>The English name of the naming field.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder namingFieldName(String namingFieldName) {
                this.namingFieldName = namingFieldName;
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
             * <p>The name of the parent node field.</p>
             * 
             * <strong>example:</strong>
             * <p>parent_id</p>
             */
            public Builder parentFieldName(String parentFieldName) {
                this.parentFieldName = parentFieldName;
                return this;
            }

            /**
             * <p>The ID of the project.</p>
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
             * <p>The condition for the root node.</p>
             * 
             * <strong>example:</strong>
             * <p>parent_id=0</p>
             */
            public Builder rootCondition(String rootCondition) {
                this.rootCondition = rootCondition;
                return this;
            }

            /**
             * <p>The source primary key field.</p>
             * 
             * <strong>example:</strong>
             * <p>id</p>
             */
            public Builder sourcePk(String sourcePk) {
                this.sourcePk = sourcePk;
                return this;
            }

            /**
             * <p>The Chinese name of the source primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>Region code</p>
             */
            public Builder sourcePkCn(String sourcePkCn) {
                this.sourcePkCn = sourcePkCn;
                return this;
            }

            /**
             * <p>The data type of the source primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder sourcePkDataType(String sourcePkDataType) {
                this.sourcePkDataType = sourcePkDataType;
                return this;
            }

            /**
             * <p>The source table for the hierarchy.</p>
             * 
             * <strong>example:</strong>
             * <p>s_res_geo</p>
             */
            public Builder sourceTableName(String sourceTableName) {
                this.sourceTableName = sourceTableName;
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public LevelConfig build() {
                return new LevelConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class DimDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowRebuild")
        private Boolean allowRebuild;

        @com.aliyun.core.annotation.NameInMap("AssetOwnerId")
        private String assetOwnerId;

        @com.aliyun.core.annotation.NameInMap("AssetOwnerName")
        private String assetOwnerName;

        @com.aliyun.core.annotation.NameInMap("AttributeId")
        private Long attributeId;

        @com.aliyun.core.annotation.NameInMap("BizObjectId")
        private Long bizObjectId;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitCn")
        private String bizUnitCn;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("BizUnitName")
        private String bizUnitName;

        @com.aliyun.core.annotation.NameInMap("BridgeDimIds")
        private java.util.List<Long> bridgeDimIds;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("ColumnDataType")
        private String columnDataType;

        @com.aliyun.core.annotation.NameInMap("ComputeType")
        private String computeType;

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

        @com.aliyun.core.annotation.NameInMap("DesignArchiveLogic")
        private String designArchiveLogic;

        @com.aliyun.core.annotation.NameInMap("DesignGmtCreate")
        private String designGmtCreate;

        @com.aliyun.core.annotation.NameInMap("DesignGmtModified")
        private String designGmtModified;

        @com.aliyun.core.annotation.NameInMap("DesignIsArchive")
        private Boolean designIsArchive;

        @com.aliyun.core.annotation.NameInMap("DesignLastModifier")
        private String designLastModifier;

        @com.aliyun.core.annotation.NameInMap("DesignLifecycle")
        private Integer designLifecycle;

        @com.aliyun.core.annotation.NameInMap("DesignOwner")
        private String designOwner;

        @com.aliyun.core.annotation.NameInMap("DesignStatus")
        private String designStatus;

        @com.aliyun.core.annotation.NameInMap("DevOwnerId")
        private String devOwnerId;

        @com.aliyun.core.annotation.NameInMap("DevOwnerName")
        private String devOwnerName;

        @com.aliyun.core.annotation.NameInMap("DimColumnDesc")
        private String dimColumnDesc;

        @com.aliyun.core.annotation.NameInMap("DimColumnName")
        private String dimColumnName;

        @com.aliyun.core.annotation.NameInMap("DimensionPk")
        private String dimensionPk;

        @com.aliyun.core.annotation.NameInMap("DimensionPkCn")
        private String dimensionPkCn;

        @com.aliyun.core.annotation.NameInMap("DimensionPkDataType")
        private String dimensionPkDataType;

        @com.aliyun.core.annotation.NameInMap("DimensionPkId")
        private Long dimensionPkId;

        @com.aliyun.core.annotation.NameInMap("DimensionPkLogic")
        private String dimensionPkLogic;

        @com.aliyun.core.annotation.NameInMap("DimensionPkSourceTable")
        private String dimensionPkSourceTable;

        @com.aliyun.core.annotation.NameInMap("DimensionType")
        private String dimensionType;

        @com.aliyun.core.annotation.NameInMap("EnumDimensionValueList")
        private java.util.List<EnumDimensionValueList> enumDimensionValueList;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("HasProdDimTable")
        private Boolean hasProdDimTable;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsCompositePk")
        private Boolean isCompositePk;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("LevelConfig")
        private LevelConfig levelConfig;

        @com.aliyun.core.annotation.NameInMap("MainDimId")
        private Long mainDimId;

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

        @com.aliyun.core.annotation.NameInMap("ParentDimensionId")
        private Long parentDimensionId;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumnExist")
        private Boolean physicalColumnExist;

        @com.aliyun.core.annotation.NameInMap("ProjectCn")
        private String projectCn;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("RoleCnForIndex")
        private String roleCnForIndex;

        @com.aliyun.core.annotation.NameInMap("RoleForIndex")
        private String roleForIndex;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private DimDTO(Builder builder) {
            this.allowRebuild = builder.allowRebuild;
            this.assetOwnerId = builder.assetOwnerId;
            this.assetOwnerName = builder.assetOwnerName;
            this.attributeId = builder.attributeId;
            this.bizObjectId = builder.bizObjectId;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitCn = builder.bizUnitCn;
            this.bizUnitId = builder.bizUnitId;
            this.bizUnitName = builder.bizUnitName;
            this.bridgeDimIds = builder.bridgeDimIds;
            this.cn = builder.cn;
            this.columnDataType = builder.columnDataType;
            this.computeType = builder.computeType;
            this.dataDomain = builder.dataDomain;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.derivedIndexPartition = builder.derivedIndexPartition;
            this.des = builder.des;
            this.designArchiveLogic = builder.designArchiveLogic;
            this.designGmtCreate = builder.designGmtCreate;
            this.designGmtModified = builder.designGmtModified;
            this.designIsArchive = builder.designIsArchive;
            this.designLastModifier = builder.designLastModifier;
            this.designLifecycle = builder.designLifecycle;
            this.designOwner = builder.designOwner;
            this.designStatus = builder.designStatus;
            this.devOwnerId = builder.devOwnerId;
            this.devOwnerName = builder.devOwnerName;
            this.dimColumnDesc = builder.dimColumnDesc;
            this.dimColumnName = builder.dimColumnName;
            this.dimensionPk = builder.dimensionPk;
            this.dimensionPkCn = builder.dimensionPkCn;
            this.dimensionPkDataType = builder.dimensionPkDataType;
            this.dimensionPkId = builder.dimensionPkId;
            this.dimensionPkLogic = builder.dimensionPkLogic;
            this.dimensionPkSourceTable = builder.dimensionPkSourceTable;
            this.dimensionType = builder.dimensionType;
            this.enumDimensionValueList = builder.enumDimensionValueList;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.hasProdDimTable = builder.hasProdDimTable;
            this.id = builder.id;
            this.isCompositePk = builder.isCompositePk;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.levelConfig = builder.levelConfig;
            this.mainDimId = builder.mainDimId;
            this.name = builder.name;
            this.needPublish = builder.needPublish;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.parentDimensionId = builder.parentDimensionId;
            this.periodType = builder.periodType;
            this.physicalColumnExist = builder.physicalColumnExist;
            this.projectCn = builder.projectCn;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.roleCnForIndex = builder.roleCnForIndex;
            this.roleForIndex = builder.roleForIndex;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DimDTO create() {
            return builder().build();
        }

        /**
         * @return allowRebuild
         */
        public Boolean getAllowRebuild() {
            return this.allowRebuild;
        }

        /**
         * @return assetOwnerId
         */
        public String getAssetOwnerId() {
            return this.assetOwnerId;
        }

        /**
         * @return assetOwnerName
         */
        public String getAssetOwnerName() {
            return this.assetOwnerName;
        }

        /**
         * @return attributeId
         */
        public Long getAttributeId() {
            return this.attributeId;
        }

        /**
         * @return bizObjectId
         */
        public Long getBizObjectId() {
            return this.bizObjectId;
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
         * @return bizUnitName
         */
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        /**
         * @return bridgeDimIds
         */
        public java.util.List<Long> getBridgeDimIds() {
            return this.bridgeDimIds;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return columnDataType
         */
        public String getColumnDataType() {
            return this.columnDataType;
        }

        /**
         * @return computeType
         */
        public String getComputeType() {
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
         * @return designArchiveLogic
         */
        public String getDesignArchiveLogic() {
            return this.designArchiveLogic;
        }

        /**
         * @return designGmtCreate
         */
        public String getDesignGmtCreate() {
            return this.designGmtCreate;
        }

        /**
         * @return designGmtModified
         */
        public String getDesignGmtModified() {
            return this.designGmtModified;
        }

        /**
         * @return designIsArchive
         */
        public Boolean getDesignIsArchive() {
            return this.designIsArchive;
        }

        /**
         * @return designLastModifier
         */
        public String getDesignLastModifier() {
            return this.designLastModifier;
        }

        /**
         * @return designLifecycle
         */
        public Integer getDesignLifecycle() {
            return this.designLifecycle;
        }

        /**
         * @return designOwner
         */
        public String getDesignOwner() {
            return this.designOwner;
        }

        /**
         * @return designStatus
         */
        public String getDesignStatus() {
            return this.designStatus;
        }

        /**
         * @return devOwnerId
         */
        public String getDevOwnerId() {
            return this.devOwnerId;
        }

        /**
         * @return devOwnerName
         */
        public String getDevOwnerName() {
            return this.devOwnerName;
        }

        /**
         * @return dimColumnDesc
         */
        public String getDimColumnDesc() {
            return this.dimColumnDesc;
        }

        /**
         * @return dimColumnName
         */
        public String getDimColumnName() {
            return this.dimColumnName;
        }

        /**
         * @return dimensionPk
         */
        public String getDimensionPk() {
            return this.dimensionPk;
        }

        /**
         * @return dimensionPkCn
         */
        public String getDimensionPkCn() {
            return this.dimensionPkCn;
        }

        /**
         * @return dimensionPkDataType
         */
        public String getDimensionPkDataType() {
            return this.dimensionPkDataType;
        }

        /**
         * @return dimensionPkId
         */
        public Long getDimensionPkId() {
            return this.dimensionPkId;
        }

        /**
         * @return dimensionPkLogic
         */
        public String getDimensionPkLogic() {
            return this.dimensionPkLogic;
        }

        /**
         * @return dimensionPkSourceTable
         */
        public String getDimensionPkSourceTable() {
            return this.dimensionPkSourceTable;
        }

        /**
         * @return dimensionType
         */
        public String getDimensionType() {
            return this.dimensionType;
        }

        /**
         * @return enumDimensionValueList
         */
        public java.util.List<EnumDimensionValueList> getEnumDimensionValueList() {
            return this.enumDimensionValueList;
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
         * @return hasProdDimTable
         */
        public Boolean getHasProdDimTable() {
            return this.hasProdDimTable;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isCompositePk
         */
        public Boolean getIsCompositePk() {
            return this.isCompositePk;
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
         * @return levelConfig
         */
        public LevelConfig getLevelConfig() {
            return this.levelConfig;
        }

        /**
         * @return mainDimId
         */
        public Long getMainDimId() {
            return this.mainDimId;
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
         * @return parentDimensionId
         */
        public Long getParentDimensionId() {
            return this.parentDimensionId;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return physicalColumnExist
         */
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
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
         * @return roleCnForIndex
         */
        public String getRoleCnForIndex() {
            return this.roleCnForIndex;
        }

        /**
         * @return roleForIndex
         */
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private Boolean allowRebuild; 
            private String assetOwnerId; 
            private String assetOwnerName; 
            private Long attributeId; 
            private Long bizObjectId; 
            private String bizOwner; 
            private String bizOwnerName; 
            private String bizUnitCn; 
            private Long bizUnitId; 
            private String bizUnitName; 
            private java.util.List<Long> bridgeDimIds; 
            private String cn; 
            private String columnDataType; 
            private String computeType; 
            private DataDomain dataDomain; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String derivedIndexPartition; 
            private String des; 
            private String designArchiveLogic; 
            private String designGmtCreate; 
            private String designGmtModified; 
            private Boolean designIsArchive; 
            private String designLastModifier; 
            private Integer designLifecycle; 
            private String designOwner; 
            private String designStatus; 
            private String devOwnerId; 
            private String devOwnerName; 
            private String dimColumnDesc; 
            private String dimColumnName; 
            private String dimensionPk; 
            private String dimensionPkCn; 
            private String dimensionPkDataType; 
            private Long dimensionPkId; 
            private String dimensionPkLogic; 
            private String dimensionPkSourceTable; 
            private String dimensionType; 
            private java.util.List<EnumDimensionValueList> enumDimensionValueList; 
            private String gmtCreate; 
            private String gmtModified; 
            private Boolean hasProdDimTable; 
            private Long id; 
            private Boolean isCompositePk; 
            private String lastModifier; 
            private String lastModifierName; 
            private LevelConfig levelConfig; 
            private Long mainDimId; 
            private String name; 
            private Boolean needPublish; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Long parentDimensionId; 
            private String periodType; 
            private Boolean physicalColumnExist; 
            private String projectCn; 
            private Long projectId; 
            private String projectName; 
            private String roleCnForIndex; 
            private String roleForIndex; 
            private Integer status; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(DimDTO model) {
                this.allowRebuild = model.allowRebuild;
                this.assetOwnerId = model.assetOwnerId;
                this.assetOwnerName = model.assetOwnerName;
                this.attributeId = model.attributeId;
                this.bizObjectId = model.bizObjectId;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitCn = model.bizUnitCn;
                this.bizUnitId = model.bizUnitId;
                this.bizUnitName = model.bizUnitName;
                this.bridgeDimIds = model.bridgeDimIds;
                this.cn = model.cn;
                this.columnDataType = model.columnDataType;
                this.computeType = model.computeType;
                this.dataDomain = model.dataDomain;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.derivedIndexPartition = model.derivedIndexPartition;
                this.des = model.des;
                this.designArchiveLogic = model.designArchiveLogic;
                this.designGmtCreate = model.designGmtCreate;
                this.designGmtModified = model.designGmtModified;
                this.designIsArchive = model.designIsArchive;
                this.designLastModifier = model.designLastModifier;
                this.designLifecycle = model.designLifecycle;
                this.designOwner = model.designOwner;
                this.designStatus = model.designStatus;
                this.devOwnerId = model.devOwnerId;
                this.devOwnerName = model.devOwnerName;
                this.dimColumnDesc = model.dimColumnDesc;
                this.dimColumnName = model.dimColumnName;
                this.dimensionPk = model.dimensionPk;
                this.dimensionPkCn = model.dimensionPkCn;
                this.dimensionPkDataType = model.dimensionPkDataType;
                this.dimensionPkId = model.dimensionPkId;
                this.dimensionPkLogic = model.dimensionPkLogic;
                this.dimensionPkSourceTable = model.dimensionPkSourceTable;
                this.dimensionType = model.dimensionType;
                this.enumDimensionValueList = model.enumDimensionValueList;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.hasProdDimTable = model.hasProdDimTable;
                this.id = model.id;
                this.isCompositePk = model.isCompositePk;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.levelConfig = model.levelConfig;
                this.mainDimId = model.mainDimId;
                this.name = model.name;
                this.needPublish = model.needPublish;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.parentDimensionId = model.parentDimensionId;
                this.periodType = model.periodType;
                this.physicalColumnExist = model.physicalColumnExist;
                this.projectCn = model.projectCn;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.roleCnForIndex = model.roleCnForIndex;
                this.roleForIndex = model.roleForIndex;
                this.status = model.status;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>Specifies whether version upgrade is allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder allowRebuild(Boolean allowRebuild) {
                this.allowRebuild = allowRebuild;
                return this;
            }

            /**
             * <p>The ID of the asset owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder assetOwnerId(String assetOwnerId) {
                this.assetOwnerId = assetOwnerId;
                return this;
            }

            /**
             * <p>The name of the asset owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder assetOwnerName(String assetOwnerName) {
                this.assetOwnerName = assetOwnerName;
                return this;
            }

            /**
             * <p>The ID of the dimension mapping attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>223397</p>
             */
            public Builder attributeId(Long attributeId) {
                this.attributeId = attributeId;
                return this;
            }

            /**
             * <p>The business object ID.</p>
             * 
             * <strong>example:</strong>
             * <p>103</p>
             */
            public Builder bizObjectId(Long bizObjectId) {
                this.bizObjectId = bizObjectId;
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
             * <p>The ID of the business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The English name of the business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>trade</p>
             */
            public Builder bizUnitName(String bizUnitName) {
                this.bizUnitName = bizUnitName;
                return this;
            }

            /**
             * <p>The list of dimensions.</p>
             */
            public Builder bridgeDimIds(java.util.List<Long> bridgeDimIds) {
                this.bridgeDimIds = bridgeDimIds;
                return this;
            }

            /**
             * <p>The Chinese name of the dimension table.</p>
             * 
             * <strong>example:</strong>
             * <p>客户维度</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The type of the mapping column.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder columnDataType(String columnDataType) {
                this.columnDataType = columnDataType;
                return this;
            }

            /**
             * <p>The calculation method of the dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder computeType(String computeType) {
                this.computeType = computeType;
                return this;
            }

            /**
             * <p>The data domain information.</p>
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
             * <p>The partitioning policy for derived metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>bizdate</p>
             */
            public Builder derivedIndexPartition(String derivedIndexPartition) {
                this.derivedIndexPartition = derivedIndexPartition;
                return this;
            }

            /**
             * <p>The description of the dimension table.</p>
             * 
             * <strong>example:</strong>
             * <p>Customer dimension description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The archiving logic.</p>
             * 
             * <strong>example:</strong>
             * <p>ds&lt;&quot;20260101&quot;</p>
             */
            public Builder designArchiveLogic(String designArchiveLogic) {
                this.designArchiveLogic = designArchiveLogic;
                return this;
            }

            /**
             * <p>The design creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder designGmtCreate(String designGmtCreate) {
                this.designGmtCreate = designGmtCreate;
                return this;
            }

            /**
             * <p>The design modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder designGmtModified(String designGmtModified) {
                this.designGmtModified = designGmtModified;
                return this;
            }

            /**
             * <p>Specifies whether archiving is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder designIsArchive(Boolean designIsArchive) {
                this.designIsArchive = designIsArchive;
                return this;
            }

            /**
             * <p>The ID of the last design modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder designLastModifier(String designLastModifier) {
                this.designLastModifier = designLastModifier;
                return this;
            }

            /**
             * <p>The design lifecycle.</p>
             * 
             * <strong>example:</strong>
             * <p>365</p>
             */
            public Builder designLifecycle(Integer designLifecycle) {
                this.designLifecycle = designLifecycle;
                return this;
            }

            /**
             * <p>The ID of the design owner.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder designOwner(String designOwner) {
                this.designOwner = designOwner;
                return this;
            }

            /**
             * <p>The design status.</p>
             * 
             * <strong>example:</strong>
             * <p>SUBMITTED</p>
             */
            public Builder designStatus(String designStatus) {
                this.designStatus = designStatus;
                return this;
            }

            /**
             * <p>The development owner ID.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder devOwnerId(String devOwnerId) {
                this.devOwnerId = devOwnerId;
                return this;
            }

            /**
             * <p>The name of the development owner.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder devOwnerName(String devOwnerName) {
                this.devOwnerName = devOwnerName;
                return this;
            }

            /**
             * <p>The description of the dimension column.</p>
             * 
             * <strong>example:</strong>
             * <p>Customer identifier</p>
             */
            public Builder dimColumnDesc(String dimColumnDesc) {
                this.dimColumnDesc = dimColumnDesc;
                return this;
            }

            /**
             * <p>The name of the dimension column.</p>
             * 
             * <strong>example:</strong>
             * <p>customer_id</p>
             */
            public Builder dimColumnName(String dimColumnName) {
                this.dimColumnName = dimColumnName;
                return this;
            }

            /**
             * <p>The name of the dimension primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_id</p>
             */
            public Builder dimensionPk(String dimensionPk) {
                this.dimensionPk = dimensionPk;
                return this;
            }

            /**
             * <p>The Chinese name of the dimension primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>客户编号</p>
             */
            public Builder dimensionPkCn(String dimensionPkCn) {
                this.dimensionPkCn = dimensionPkCn;
                return this;
            }

            /**
             * <p>The data type of the primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dimensionPkDataType(String dimensionPkDataType) {
                this.dimensionPkDataType = dimensionPkDataType;
                return this;
            }

            /**
             * <p>The ID of the primary key attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>223397</p>
             */
            public Builder dimensionPkId(Long dimensionPkId) {
                this.dimensionPkId = dimensionPkId;
                return this;
            }

            /**
             * <p>The calculation logic of the primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT src.rpc_id</p>
             */
            public Builder dimensionPkLogic(String dimensionPkLogic) {
                this.dimensionPkLogic = dimensionPkLogic;
                return this;
            }

            /**
             * <p>The source table of the primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>s_res_geo</p>
             */
            public Builder dimensionPkSourceTable(String dimensionPkSourceTable) {
                this.dimensionPkSourceTable = dimensionPkSourceTable;
                return this;
            }

            /**
             * <p>The type of the dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder dimensionType(String dimensionType) {
                this.dimensionType = dimensionType;
                return this;
            }

            /**
             * <p>The list of dimension enumeration values.</p>
             */
            public Builder enumDimensionValueList(java.util.List<EnumDimensionValueList> enumDimensionValueList) {
                this.enumDimensionValueList = enumDimensionValueList;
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
             * <p>Specifies whether a production dimension already exists.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasProdDimTable(Boolean hasProdDimTable) {
                this.hasProdDimTable = hasProdDimTable;
                return this;
            }

            /**
             * <p>The ID of the dimension table.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether it is a composite primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isCompositePk(Boolean isCompositePk) {
                this.isCompositePk = isCompositePk;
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
             * <p>The dimension hierarchy configuration information.</p>
             */
            public Builder levelConfig(LevelConfig levelConfig) {
                this.levelConfig = levelConfig;
                return this;
            }

            /**
             * <p>The main dimension ID.</p>
             * 
             * <strong>example:</strong>
             * <p>401</p>
             */
            public Builder mainDimId(Long mainDimId) {
                this.mainDimId = mainDimId;
                return this;
            }

            /**
             * <p>The English name of the dimension table.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether publishing is required.</p>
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
             * <p>The parent dimension ID.</p>
             * 
             * <strong>example:</strong>
             * <p>405</p>
             */
            public Builder parentDimensionId(Long parentDimensionId) {
                this.parentDimensionId = parentDimensionId;
                return this;
            }

            /**
             * <p>The dimension calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>DAY</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>Specifies whether the physical column exists.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder physicalColumnExist(Boolean physicalColumnExist) {
                this.physicalColumnExist = physicalColumnExist;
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
             * <p>The ID of the project.</p>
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
             * <p>The Chinese name of the metric dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>买家</p>
             */
            public Builder roleCnForIndex(String roleCnForIndex) {
                this.roleCnForIndex = roleCnForIndex;
                return this;
            }

            /**
             * <p>The metric dimension role.</p>
             * 
             * <strong>example:</strong>
             * <p>buyer</p>
             */
            public Builder roleForIndex(String roleForIndex) {
                this.roleForIndex = roleForIndex;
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public DimDTO build() {
                return new DimDTO(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class ParentDimAttributeListDimRelationDTOList extends TeaModel {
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

        private ParentDimAttributeListDimRelationDTOList(Builder builder) {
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

        public static ParentDimAttributeListDimRelationDTOList create() {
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

            private Builder(ParentDimAttributeListDimRelationDTOList model) {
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
             * <p>The ID of the associated dimension.</p>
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
             * <p>买家</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public ParentDimAttributeListDimRelationDTOList build() {
                return new ParentDimAttributeListDimRelationDTOList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class ParentDimAttributeList extends TeaModel {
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
        private java.util.List<ParentDimAttributeListDimRelationDTOList> dimRelationDTOList;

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

        private ParentDimAttributeList(Builder builder) {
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

        public static ParentDimAttributeList create() {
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
        public java.util.List<ParentDimAttributeListDimRelationDTOList> getDimRelationDTOList() {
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
            private java.util.List<ParentDimAttributeListDimRelationDTOList> dimRelationDTOList; 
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

            private Builder(ParentDimAttributeList model) {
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
             * <p>The ID of the business process to which the event belongs.</p>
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
             * <p>客户编号</p>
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
             * <p>Customer ID description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The list of dimension relation information for the parent dimension field.</p>
             */
            public Builder dimRelationDTOList(java.util.List<ParentDimAttributeListDimRelationDTOList> dimRelationDTOList) {
                this.dimRelationDTOList = dimRelationDTOList;
                return this;
            }

            /**
             * <p>The ID of the dimension.</p>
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
             * <p>223397</p>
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
             * <p>Indicates whether the field has a not null constraint.</p>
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
             * <p>223396</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aon_id</p>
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
             * <p>The sequence of the partition.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionSeq(Integer partitionSeq) {
                this.partitionSeq = partitionSeq;
                return this;
            }

            /**
             * <p>The type of the time partition.</p>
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
             * <p>The ID of the tenant to which the item belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The type code of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public ParentDimAttributeList build() {
                return new ParentDimAttributeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class ParentDim extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeList")
        private java.util.List<ParentDimAttributeList> attributeList;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ParentDim(Builder builder) {
            this.attributeList = builder.attributeList;
            this.cn = builder.cn;
            this.modelId = builder.modelId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ParentDim create() {
            return builder().build();
        }

        /**
         * @return attributeList
         */
        public java.util.List<ParentDimAttributeList> getAttributeList() {
            return this.attributeList;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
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

        public static final class Builder {
            private java.util.List<ParentDimAttributeList> attributeList; 
            private String cn; 
            private Long modelId; 
            private String name; 

            private Builder() {
            } 

            private Builder(ParentDim model) {
                this.attributeList = model.attributeList;
                this.cn = model.cn;
                this.modelId = model.modelId;
                this.name = model.name;
            } 

            /**
             * <p>The list of fields of the parent dimension.</p>
             */
            public Builder attributeList(java.util.List<ParentDimAttributeList> attributeList) {
                this.attributeList = attributeList;
                return this;
            }

            /**
             * <p>The Chinese name of the parent dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>省份</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The parent dimension ID.</p>
             * 
             * <strong>example:</strong>
             * <p>405</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the parent dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_province</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ParentDim build() {
                return new ParentDim(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDimTableResponseBody} extends {@link TeaModel}
     *
     * <p>GetDimTableResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeList")
        private java.util.List<AttributeList> attributeList;

        @com.aliyun.core.annotation.NameInMap("ChildDims")
        private java.util.List<ChildDims> childDims;

        @com.aliyun.core.annotation.NameInMap("DimDTO")
        private DimDTO dimDTO;

        @com.aliyun.core.annotation.NameInMap("LogicalTableScheduleConfigJson")
        private String logicalTableScheduleConfigJson;

        @com.aliyun.core.annotation.NameInMap("ParentDim")
        private ParentDim parentDim;

        private Data(Builder builder) {
            this.attributeList = builder.attributeList;
            this.childDims = builder.childDims;
            this.dimDTO = builder.dimDTO;
            this.logicalTableScheduleConfigJson = builder.logicalTableScheduleConfigJson;
            this.parentDim = builder.parentDim;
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
         * @return childDims
         */
        public java.util.List<ChildDims> getChildDims() {
            return this.childDims;
        }

        /**
         * @return dimDTO
         */
        public DimDTO getDimDTO() {
            return this.dimDTO;
        }

        /**
         * @return logicalTableScheduleConfigJson
         */
        public String getLogicalTableScheduleConfigJson() {
            return this.logicalTableScheduleConfigJson;
        }

        /**
         * @return parentDim
         */
        public ParentDim getParentDim() {
            return this.parentDim;
        }

        public static final class Builder {
            private java.util.List<AttributeList> attributeList; 
            private java.util.List<ChildDims> childDims; 
            private DimDTO dimDTO; 
            private String logicalTableScheduleConfigJson; 
            private ParentDim parentDim; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.attributeList = model.attributeList;
                this.childDims = model.childDims;
                this.dimDTO = model.dimDTO;
                this.logicalTableScheduleConfigJson = model.logicalTableScheduleConfigJson;
                this.parentDim = model.parentDim;
            } 

            /**
             * <p>The list of fields in the dimension table.</p>
             */
            public Builder attributeList(java.util.List<AttributeList> attributeList) {
                this.attributeList = attributeList;
                return this;
            }

            /**
             * <p>The list of child dimensions.</p>
             */
            public Builder childDims(java.util.List<ChildDims> childDims) {
                this.childDims = childDims;
                return this;
            }

            /**
             * <p>The basic information about the dimension table.</p>
             */
            public Builder dimDTO(DimDTO dimDTO) {
                this.dimDTO = dimDTO;
                return this;
            }

            /**
             * <p>The scheduling configuration string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;modelId&quot;:223396,&quot;basicInfo&quot;:{&quot;logicalTableName&quot;:&quot;dim_c21c3ac0an&quot;,&quot;operatorType&quot;:&quot;ONE_SERVICE_SQL&quot;}}</p>
             */
            public Builder logicalTableScheduleConfigJson(String logicalTableScheduleConfigJson) {
                this.logicalTableScheduleConfigJson = logicalTableScheduleConfigJson;
                return this;
            }

            /**
             * <p>The parent dimension information.</p>
             */
            public Builder parentDim(ParentDim parentDim) {
                this.parentDim = parentDim;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
