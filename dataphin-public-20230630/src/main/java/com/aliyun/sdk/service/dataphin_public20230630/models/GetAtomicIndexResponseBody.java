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
 * {@link GetAtomicIndexResponseBody} extends {@link TeaModel}
 *
 * <p>GetAtomicIndexResponseBody</p>
 */
public class GetAtomicIndexResponseBody extends TeaModel {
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

    private GetAtomicIndexResponseBody(Builder builder) {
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

    public static GetAtomicIndexResponseBody create() {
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

        private Builder(GetAtomicIndexResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code. A value of OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The atomic metric details.</p>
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
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetAtomicIndexResponseBody build() {
            return new GetAtomicIndexResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>GetAtomicIndexResponseBody</p>
     */
    public static class AtomicIndexLogics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomIndexId")
        private Long atomIndexId;

        @com.aliyun.core.annotation.NameInMap("AtomIndexLogic")
        private String atomIndexLogic;

        @com.aliyun.core.annotation.NameInMap("AtomIndexLogicByBizUnitAndName")
        private String atomIndexLogicByBizUnitAndName;

        @com.aliyun.core.annotation.NameInMap("AtomIndexLogicByName")
        private String atomIndexLogicByName;

        @com.aliyun.core.annotation.NameInMap("BizProcessTimeColumnName")
        private String bizProcessTimeColumnName;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsAccSum")
        private Boolean isAccSum;

        @com.aliyun.core.annotation.NameInMap("LogicSourceIds")
        private java.util.List<Long> logicSourceIds;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("ModelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("ModelProjectId")
        private Long modelProjectId;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("ParentAtomicIndexIds")
        private java.util.List<Long> parentAtomicIndexIds;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private Integer periodType;

        @com.aliyun.core.annotation.NameInMap("SourcePathAttribute")
        private String sourcePathAttribute;

        @com.aliyun.core.annotation.NameInMap("TimeColumn")
        private Long timeColumn;

        @com.aliyun.core.annotation.NameInMap("TimeColumnName")
        private String timeColumnName;

        @com.aliyun.core.annotation.NameInMap("TimeFormat")
        private String timeFormat;

        @com.aliyun.core.annotation.NameInMap("UsedAttributes")
        private java.util.List<String> usedAttributes;

        @com.aliyun.core.annotation.NameInMap("UsedFields")
        private java.util.List<String> usedFields;

        private AtomicIndexLogics(Builder builder) {
            this.atomIndexId = builder.atomIndexId;
            this.atomIndexLogic = builder.atomIndexLogic;
            this.atomIndexLogicByBizUnitAndName = builder.atomIndexLogicByBizUnitAndName;
            this.atomIndexLogicByName = builder.atomIndexLogicByName;
            this.bizProcessTimeColumnName = builder.bizProcessTimeColumnName;
            this.id = builder.id;
            this.isAccSum = builder.isAccSum;
            this.logicSourceIds = builder.logicSourceIds;
            this.modelId = builder.modelId;
            this.modelName = builder.modelName;
            this.modelProjectId = builder.modelProjectId;
            this.modelType = builder.modelType;
            this.parentAtomicIndexIds = builder.parentAtomicIndexIds;
            this.periodType = builder.periodType;
            this.sourcePathAttribute = builder.sourcePathAttribute;
            this.timeColumn = builder.timeColumn;
            this.timeColumnName = builder.timeColumnName;
            this.timeFormat = builder.timeFormat;
            this.usedAttributes = builder.usedAttributes;
            this.usedFields = builder.usedFields;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AtomicIndexLogics create() {
            return builder().build();
        }

        /**
         * @return atomIndexId
         */
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        /**
         * @return atomIndexLogic
         */
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        /**
         * @return atomIndexLogicByBizUnitAndName
         */
        public String getAtomIndexLogicByBizUnitAndName() {
            return this.atomIndexLogicByBizUnitAndName;
        }

        /**
         * @return atomIndexLogicByName
         */
        public String getAtomIndexLogicByName() {
            return this.atomIndexLogicByName;
        }

        /**
         * @return bizProcessTimeColumnName
         */
        public String getBizProcessTimeColumnName() {
            return this.bizProcessTimeColumnName;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isAccSum
         */
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        /**
         * @return logicSourceIds
         */
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelProjectId
         */
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
        }

        /**
         * @return parentAtomicIndexIds
         */
        public java.util.List<Long> getParentAtomicIndexIds() {
            return this.parentAtomicIndexIds;
        }

        /**
         * @return periodType
         */
        public Integer getPeriodType() {
            return this.periodType;
        }

        /**
         * @return sourcePathAttribute
         */
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        /**
         * @return timeColumn
         */
        public Long getTimeColumn() {
            return this.timeColumn;
        }

        /**
         * @return timeColumnName
         */
        public String getTimeColumnName() {
            return this.timeColumnName;
        }

        /**
         * @return timeFormat
         */
        public String getTimeFormat() {
            return this.timeFormat;
        }

        /**
         * @return usedAttributes
         */
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        /**
         * @return usedFields
         */
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

        public static final class Builder {
            private Long atomIndexId; 
            private String atomIndexLogic; 
            private String atomIndexLogicByBizUnitAndName; 
            private String atomIndexLogicByName; 
            private String bizProcessTimeColumnName; 
            private Long id; 
            private Boolean isAccSum; 
            private java.util.List<Long> logicSourceIds; 
            private Long modelId; 
            private String modelName; 
            private Long modelProjectId; 
            private String modelType; 
            private java.util.List<Long> parentAtomicIndexIds; 
            private Integer periodType; 
            private String sourcePathAttribute; 
            private Long timeColumn; 
            private String timeColumnName; 
            private String timeFormat; 
            private java.util.List<String> usedAttributes; 
            private java.util.List<String> usedFields; 

            private Builder() {
            } 

            private Builder(AtomicIndexLogics model) {
                this.atomIndexId = model.atomIndexId;
                this.atomIndexLogic = model.atomIndexLogic;
                this.atomIndexLogicByBizUnitAndName = model.atomIndexLogicByBizUnitAndName;
                this.atomIndexLogicByName = model.atomIndexLogicByName;
                this.bizProcessTimeColumnName = model.bizProcessTimeColumnName;
                this.id = model.id;
                this.isAccSum = model.isAccSum;
                this.logicSourceIds = model.logicSourceIds;
                this.modelId = model.modelId;
                this.modelName = model.modelName;
                this.modelProjectId = model.modelProjectId;
                this.modelType = model.modelType;
                this.parentAtomicIndexIds = model.parentAtomicIndexIds;
                this.periodType = model.periodType;
                this.sourcePathAttribute = model.sourcePathAttribute;
                this.timeColumn = model.timeColumn;
                this.timeColumnName = model.timeColumnName;
                this.timeFormat = model.timeFormat;
                this.usedAttributes = model.usedAttributes;
                this.usedFields = model.usedFields;
            } 

            /**
             * <p>The ID of the associated atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder atomIndexId(Long atomIndexId) {
                this.atomIndexId = atomIndexId;
                return this;
            }

            /**
             * <p>The calculation logic of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder atomIndexLogic(String atomIndexLogic) {
                this.atomIndexLogic = atomIndexLogic;
                return this;
            }

            /**
             * <p>The calculation logic of the atomic metric represented by the business unit and name.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder atomIndexLogicByBizUnitAndName(String atomIndexLogicByBizUnitAndName) {
                this.atomIndexLogicByBizUnitAndName = atomIndexLogicByBizUnitAndName;
                return this;
            }

            /**
             * <p>The calculation logic of the atomic metric represented by the name.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder atomIndexLogicByName(String atomIndexLogicByName) {
                this.atomIndexLogicByName = atomIndexLogicByName;
                return this;
            }

            /**
             * <p>The name of the time column for the business process.</p>
             * 
             * <strong>example:</strong>
             * <p>col01</p>
             */
            public Builder bizProcessTimeColumnName(String bizProcessTimeColumnName) {
                this.bizProcessTimeColumnName = bizProcessTimeColumnName;
                return this;
            }

            /**
             * <p>The ID of the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>12791683</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether the calculation logic is accumulative.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isAccSum(Boolean isAccSum) {
                this.isAccSum = isAccSum;
                return this;
            }

            /**
             * <p>The list of source IDs for the calculation logic.</p>
             */
            public Builder logicSourceIds(java.util.List<Long> logicSourceIds) {
                this.logicSourceIds = logicSourceIds;
                return this;
            }

            /**
             * <p>The ID of the source model for the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>1978</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The name of the source model for the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>tf-testacc-name82671</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The ID of the project to which the source model of the calculation logic belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>2928938</p>
             */
            public Builder modelProjectId(Long modelProjectId) {
                this.modelProjectId = modelProjectId;
                return this;
            }

            /**
             * <p>The type of the source model for the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>55</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The list of parent atomic metric IDs.</p>
             */
            public Builder parentAtomicIndexIds(java.util.List<Long> parentAtomicIndexIds) {
                this.parentAtomicIndexIds = parentAtomicIndexIds;
                return this;
            }

            /**
             * <p>The code of the period type corresponding to the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodType(Integer periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The source attribute path of the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
             */
            public Builder sourcePathAttribute(String sourcePathAttribute) {
                this.sourcePathAttribute = sourcePathAttribute;
                return this;
            }

            /**
             * <p>The ID of the time column for the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>302</p>
             */
            public Builder timeColumn(Long timeColumn) {
                this.timeColumn = timeColumn;
                return this;
            }

            /**
             * <p>The name of the time column for the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>pay_time</p>
             */
            public Builder timeColumnName(String timeColumnName) {
                this.timeColumnName = timeColumnName;
                return this;
            }

            /**
             * <p>The format of the time column for the calculation logic.</p>
             * 
             * <strong>example:</strong>
             * <p>yyyyMMdd</p>
             */
            public Builder timeFormat(String timeFormat) {
                this.timeFormat = timeFormat;
                return this;
            }

            /**
             * <p>The list of attributes used by the calculation logic.</p>
             */
            public Builder usedAttributes(java.util.List<String> usedAttributes) {
                this.usedAttributes = usedAttributes;
                return this;
            }

            /**
             * <p>The list of fields used by the calculation logic.</p>
             */
            public Builder usedFields(java.util.List<String> usedFields) {
                this.usedFields = usedFields;
                return this;
            }

            public AtomicIndexLogics build() {
                return new AtomicIndexLogics(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>GetAtomicIndexResponseBody</p>
     */
    public static class BizEntity extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalProcessId")
        private String approvalProcessId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private String approvalStatus;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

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

        @com.aliyun.core.annotation.NameInMap("OnlineStatus")
        private String onlineStatus;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubdividedType")
        private String subdividedType;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private BizEntity(Builder builder) {
            this.approvalProcessId = builder.approvalProcessId;
            this.approvalStatus = builder.approvalStatus;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataDomainId = builder.dataDomainId;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.onlineStatus = builder.onlineStatus;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.status = builder.status;
            this.subdividedType = builder.subdividedType;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BizEntity create() {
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
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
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
         * @return onlineStatus
         */
        public String getOnlineStatus() {
            return this.onlineStatus;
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
            private String bizOwner; 
            private String bizOwnerName; 
            private Long bizUnitId; 
            private String cn; 
            private Long dataDomainId; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private String onlineStatus; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Integer status; 
            private String subdividedType; 
            private Long tenantId; 
            private String type; 

            private Builder() {
            } 

            private Builder(BizEntity model) {
                this.approvalProcessId = model.approvalProcessId;
                this.approvalStatus = model.approvalStatus;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataDomainId = model.dataDomainId;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.onlineStatus = model.onlineStatus;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.status = model.status;
                this.subdividedType = model.subdividedType;
                this.tenantId = model.tenantId;
                this.type = model.type;
            } 

            /**
             * <p>The approval process ID.</p>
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
             * <p>The identifier of the business owner.</p>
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
             * <p>The ID of the associated business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>支付事件</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The ID of the data domain to which the business entity belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>The identifier of the data owner.</p>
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
             * <p>The description of the business entity.</p>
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
             * <p>The ID of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The identifier of the last modifier.</p>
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
             * <p>The name of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aof</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The online status of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHED</p>
             */
            public Builder onlineStatus(String onlineStatus) {
                this.onlineStatus = onlineStatus;
                return this;
            }

            /**
             * <p>The identifier of the O&amp;M owner.</p>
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
             * <p>The identifier of the owner.</p>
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
             * <p>The status code of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subdivided type of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_EVENT</p>
             */
            public Builder subdividedType(String subdividedType) {
                this.subdividedType = subdividedType;
                return this;
            }

            /**
             * <p>The ID of the tenant.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The type of the business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_PROCESS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public BizEntity build() {
                return new BizEntity(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>GetAtomicIndexResponseBody</p>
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
             * <p>The identifier of the business owner.</p>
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
             * <p>The ID of the associated business unit.</p>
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
             * <p>The identifier of the data owner.</p>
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
             * <p>The full name of the data domain.</p>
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
             * <p>The identifier of the last modifier.</p>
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
             * <p>The name of the data endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The identifier of the O&amp;M owner.</p>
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
             * <p>The identifier of the owner.</p>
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
             * <p>The ID of the tenant.</p>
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
     * {@link GetAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>GetAtomicIndexResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalProcessId")
        private Long approvalProcessId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private String approvalStatus;

        @com.aliyun.core.annotation.NameInMap("AtomIndexLogic")
        private String atomIndexLogic;

        @com.aliyun.core.annotation.NameInMap("AtomIndexType")
        private String atomIndexType;

        @com.aliyun.core.annotation.NameInMap("AtomicIndexLogics")
        private java.util.List<AtomicIndexLogics> atomicIndexLogics;

        @com.aliyun.core.annotation.NameInMap("BizEntity")
        private BizEntity bizEntity;

        @com.aliyun.core.annotation.NameInMap("BizEntityId")
        private Long bizEntityId;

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

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataDomain")
        private DataDomain dataDomain;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsAccSum")
        private Boolean isAccSum;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("LogicSwitch")
        private Boolean logicSwitch;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private String modelType;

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

        @com.aliyun.core.annotation.NameInMap("ParentIds")
        private java.util.List<Long> parentIds;

        @com.aliyun.core.annotation.NameInMap("PeriodTypes")
        private java.util.List<Integer> periodTypes;

        @com.aliyun.core.annotation.NameInMap("ProjectCn")
        private String projectCn;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("SourceModelProjectId")
        private Long sourceModelProjectId;

        @com.aliyun.core.annotation.NameInMap("SourcePathAttribute")
        private String sourcePathAttribute;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("TimeColAttributeId")
        private Long timeColAttributeId;

        @com.aliyun.core.annotation.NameInMap("TimeColFormat")
        private String timeColFormat;

        @com.aliyun.core.annotation.NameInMap("UnitId")
        private Long unitId;

        @com.aliyun.core.annotation.NameInMap("UnitName")
        private String unitName;

        @com.aliyun.core.annotation.NameInMap("UnitType")
        private Long unitType;

        @com.aliyun.core.annotation.NameInMap("UsedAttributes")
        private java.util.List<String> usedAttributes;

        @com.aliyun.core.annotation.NameInMap("UsedFields")
        private java.util.List<String> usedFields;

        private Data(Builder builder) {
            this.approvalProcessId = builder.approvalProcessId;
            this.approvalStatus = builder.approvalStatus;
            this.atomIndexLogic = builder.atomIndexLogic;
            this.atomIndexType = builder.atomIndexType;
            this.atomicIndexLogics = builder.atomicIndexLogics;
            this.bizEntity = builder.bizEntity;
            this.bizEntityId = builder.bizEntityId;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitCn = builder.bizUnitCn;
            this.bizUnitId = builder.bizUnitId;
            this.bizUnitName = builder.bizUnitName;
            this.cn = builder.cn;
            this.dataDomain = builder.dataDomain;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.dataType = builder.dataType;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.isAccSum = builder.isAccSum;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.logicSwitch = builder.logicSwitch;
            this.modelId = builder.modelId;
            this.modelType = builder.modelType;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.parentIds = builder.parentIds;
            this.periodTypes = builder.periodTypes;
            this.projectCn = builder.projectCn;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.sourceModelProjectId = builder.sourceModelProjectId;
            this.sourcePathAttribute = builder.sourcePathAttribute;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
            this.timeColAttributeId = builder.timeColAttributeId;
            this.timeColFormat = builder.timeColFormat;
            this.unitId = builder.unitId;
            this.unitName = builder.unitName;
            this.unitType = builder.unitType;
            this.usedAttributes = builder.usedAttributes;
            this.usedFields = builder.usedFields;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return approvalProcessId
         */
        public Long getApprovalProcessId() {
            return this.approvalProcessId;
        }

        /**
         * @return approvalStatus
         */
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        /**
         * @return atomIndexLogic
         */
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        /**
         * @return atomIndexType
         */
        public String getAtomIndexType() {
            return this.atomIndexType;
        }

        /**
         * @return atomicIndexLogics
         */
        public java.util.List<AtomicIndexLogics> getAtomicIndexLogics() {
            return this.atomicIndexLogics;
        }

        /**
         * @return bizEntity
         */
        public BizEntity getBizEntity() {
            return this.bizEntity;
        }

        /**
         * @return bizEntityId
         */
        public Long getBizEntityId() {
            return this.bizEntityId;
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
         * @return cn
         */
        public String getCn() {
            return this.cn;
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
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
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
         * @return isAccSum
         */
        public Boolean getIsAccSum() {
            return this.isAccSum;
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
         * @return logicSwitch
         */
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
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
         * @return parentIds
         */
        public java.util.List<Long> getParentIds() {
            return this.parentIds;
        }

        /**
         * @return periodTypes
         */
        public java.util.List<Integer> getPeriodTypes() {
            return this.periodTypes;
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
         * @return sourceModelProjectId
         */
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        /**
         * @return sourcePathAttribute
         */
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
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

        /**
         * @return timeColAttributeId
         */
        public Long getTimeColAttributeId() {
            return this.timeColAttributeId;
        }

        /**
         * @return timeColFormat
         */
        public String getTimeColFormat() {
            return this.timeColFormat;
        }

        /**
         * @return unitId
         */
        public Long getUnitId() {
            return this.unitId;
        }

        /**
         * @return unitName
         */
        public String getUnitName() {
            return this.unitName;
        }

        /**
         * @return unitType
         */
        public Long getUnitType() {
            return this.unitType;
        }

        /**
         * @return usedAttributes
         */
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        /**
         * @return usedFields
         */
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

        public static final class Builder {
            private Long approvalProcessId; 
            private String approvalStatus; 
            private String atomIndexLogic; 
            private String atomIndexType; 
            private java.util.List<AtomicIndexLogics> atomicIndexLogics; 
            private BizEntity bizEntity; 
            private Long bizEntityId; 
            private String bizOwner; 
            private String bizOwnerName; 
            private String bizUnitCn; 
            private Long bizUnitId; 
            private String bizUnitName; 
            private String cn; 
            private DataDomain dataDomain; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String dataType; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private Boolean isAccSum; 
            private String lastModifier; 
            private String lastModifierName; 
            private Boolean logicSwitch; 
            private Long modelId; 
            private String modelType; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private java.util.List<Long> parentIds; 
            private java.util.List<Integer> periodTypes; 
            private String projectCn; 
            private Long projectId; 
            private String projectName; 
            private Long sourceModelProjectId; 
            private String sourcePathAttribute; 
            private Integer status; 
            private Long tenantId; 
            private Long timeColAttributeId; 
            private String timeColFormat; 
            private Long unitId; 
            private String unitName; 
            private Long unitType; 
            private java.util.List<String> usedAttributes; 
            private java.util.List<String> usedFields; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.approvalProcessId = model.approvalProcessId;
                this.approvalStatus = model.approvalStatus;
                this.atomIndexLogic = model.atomIndexLogic;
                this.atomIndexType = model.atomIndexType;
                this.atomicIndexLogics = model.atomicIndexLogics;
                this.bizEntity = model.bizEntity;
                this.bizEntityId = model.bizEntityId;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitCn = model.bizUnitCn;
                this.bizUnitId = model.bizUnitId;
                this.bizUnitName = model.bizUnitName;
                this.cn = model.cn;
                this.dataDomain = model.dataDomain;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.dataType = model.dataType;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.isAccSum = model.isAccSum;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.logicSwitch = model.logicSwitch;
                this.modelId = model.modelId;
                this.modelType = model.modelType;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.parentIds = model.parentIds;
                this.periodTypes = model.periodTypes;
                this.projectCn = model.projectCn;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.sourceModelProjectId = model.sourceModelProjectId;
                this.sourcePathAttribute = model.sourcePathAttribute;
                this.status = model.status;
                this.tenantId = model.tenantId;
                this.timeColAttributeId = model.timeColAttributeId;
                this.timeColFormat = model.timeColFormat;
                this.unitId = model.unitId;
                this.unitName = model.unitName;
                this.unitType = model.unitType;
                this.usedAttributes = model.usedAttributes;
                this.usedFields = model.usedFields;
            } 

            /**
             * <p>The approval ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder approvalProcessId(Long approvalProcessId) {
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
             * <p>The calculation logic of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder atomIndexLogic(String atomIndexLogic) {
                this.atomIndexLogic = atomIndexLogic;
                return this;
            }

            /**
             * <p>The atomic metric type. Valid values: PROTO (atomic metric) and DERIVED (derived atomic metric).</p>
             * 
             * <strong>example:</strong>
             * <p>PROTO</p>
             */
            public Builder atomIndexType(String atomIndexType) {
                this.atomIndexType = atomIndexType;
                return this;
            }

            /**
             * <p>The list of calculation logics for each period of the atomic metric.</p>
             */
            public Builder atomicIndexLogics(java.util.List<AtomicIndexLogics> atomicIndexLogics) {
                this.atomicIndexLogics = atomicIndexLogics;
                return this;
            }

            /**
             * <p>The business entity to which the atomic metric belongs.</p>
             */
            public Builder bizEntity(BizEntity bizEntity) {
                this.bizEntity = bizEntity;
                return this;
            }

            /**
             * <p>The ID of the associated business entity.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizEntityId(Long bizEntityId) {
                this.bizEntityId = bizEntityId;
                return this;
            }

            /**
             * <p>The identifier of the business owner.</p>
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
             * <p>The Chinese name of the associated business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>交易</p>
             */
            public Builder bizUnitCn(String bizUnitCn) {
                this.bizUnitCn = bizUnitCn;
                return this;
            }

            /**
             * <p>The ID of the associated business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The name of the associated business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>trade</p>
             */
            public Builder bizUnitName(String bizUnitName) {
                this.bizUnitName = bizUnitName;
                return this;
            }

            /**
             * <p>The Chinese name of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>支付笔数</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The data domain to which the atomic metric belongs.</p>
             */
            public Builder dataDomain(DataDomain dataDomain) {
                this.dataDomain = dataDomain;
                return this;
            }

            /**
             * <p>The identifier of the data owner.</p>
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
             * <p>The data type of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The description of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Description of payment count</p>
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
             * <p>The ID of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether the atomic metric is accumulative.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isAccSum(Boolean isAccSum) {
                this.isAccSum = isAccSum;
                return this;
            }

            /**
             * <p>The identifier of the last modifier.</p>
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
             * <p>The compute logic switch.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder logicSwitch(Boolean logicSwitch) {
                this.logicSwitch = logicSwitch;
                return this;
            }

            /**
             * <p>The ID of the source model.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The type of the source model.</p>
             * 
             * <strong>example:</strong>
             * <p>DWD</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The name of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The identifier of the O&amp;M owner.</p>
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
             * <p>The identifier of the owner.</p>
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
             * <p>The list of parent atomic metric IDs.</p>
             */
            public Builder parentIds(java.util.List<Long> parentIds) {
                this.parentIds = parentIds;
                return this;
            }

            /**
             * <p>The list of period type codes for the atomic metric.</p>
             */
            public Builder periodTypes(java.util.List<Integer> periodTypes) {
                this.periodTypes = periodTypes;
                return this;
            }

            /**
             * <p>The Chinese name of the associated project.</p>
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
             * <p>The name of the associated project.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The ID of the project to which the source model belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder sourceModelProjectId(Long sourceModelProjectId) {
                this.sourceModelProjectId = sourceModelProjectId;
                return this;
            }

            /**
             * <p>The source attribute path.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
             */
            public Builder sourcePathAttribute(String sourcePathAttribute) {
                this.sourcePathAttribute = sourcePathAttribute;
                return this;
            }

            /**
             * <p>The status code of the atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the tenant.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The attribute ID of the time column.</p>
             * 
             * <strong>example:</strong>
             * <p>302</p>
             */
            public Builder timeColAttributeId(Long timeColAttributeId) {
                this.timeColAttributeId = timeColAttributeId;
                return this;
            }

            /**
             * <p>The format of the time column.</p>
             * 
             * <strong>example:</strong>
             * <p>yyyyMMdd</p>
             */
            public Builder timeColFormat(String timeColFormat) {
                this.timeColFormat = timeColFormat;
                return this;
            }

            /**
             * <p>The ID of the measurement unit.</p>
             * 
             * <strong>example:</strong>
             * <p>8010</p>
             */
            public Builder unitId(Long unitId) {
                this.unitId = unitId;
                return this;
            }

            /**
             * <p>The name of the measurement unit.</p>
             * 
             * <strong>example:</strong>
             * <p>Yuan</p>
             */
            public Builder unitName(String unitName) {
                this.unitName = unitName;
                return this;
            }

            /**
             * <p>The measurement unit type code.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder unitType(Long unitType) {
                this.unitType = unitType;
                return this;
            }

            /**
             * <p>The list of attributes used by the atomic metric.</p>
             */
            public Builder usedAttributes(java.util.List<String> usedAttributes) {
                this.usedAttributes = usedAttributes;
                return this;
            }

            /**
             * <p>The list of fields used by the atomic metric.</p>
             */
            public Builder usedFields(java.util.List<String> usedFields) {
                this.usedFields = usedFields;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
