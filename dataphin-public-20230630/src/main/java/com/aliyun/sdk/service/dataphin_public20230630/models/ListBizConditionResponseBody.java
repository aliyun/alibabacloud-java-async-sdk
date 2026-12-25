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
 * {@link ListBizConditionResponseBody} extends {@link TeaModel}
 *
 * <p>ListBizConditionResponseBody</p>
 */
public class ListBizConditionResponseBody extends TeaModel {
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

    private ListBizConditionResponseBody(Builder builder) {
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

    public static ListBizConditionResponseBody create() {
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

        private Builder(ListBizConditionResponseBody model) {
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
         * <p>The paginated results of business conditions. The record list is in Data.Data, and the total count is in Data.TotalCount.</p>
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

        public ListBizConditionResponseBody build() {
            return new ListBizConditionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListBizConditionResponseBody} extends {@link TeaModel}
     *
     * <p>ListBizConditionResponseBody</p>
     */
    public static class BizConditionLogics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdjunctWordLogic")
        private String adjunctWordLogic;

        @com.aliyun.core.annotation.NameInMap("AdjunctWordLogicId")
        private String adjunctWordLogicId;

        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private Long bizConditionId;

        @com.aliyun.core.annotation.NameInMap("BizConditionLogicTreeJson")
        private String bizConditionLogicTreeJson;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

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

        @com.aliyun.core.annotation.NameInMap("ParentBizConditionIds")
        private java.util.List<Long> parentBizConditionIds;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private Integer periodType;

        @com.aliyun.core.annotation.NameInMap("SourcePathAttribute")
        private String sourcePathAttribute;

        @com.aliyun.core.annotation.NameInMap("UsedAttributes")
        private java.util.List<String> usedAttributes;

        @com.aliyun.core.annotation.NameInMap("UsedFields")
        private java.util.List<String> usedFields;

        private BizConditionLogics(Builder builder) {
            this.adjunctWordLogic = builder.adjunctWordLogic;
            this.adjunctWordLogicId = builder.adjunctWordLogicId;
            this.bizConditionId = builder.bizConditionId;
            this.bizConditionLogicTreeJson = builder.bizConditionLogicTreeJson;
            this.id = builder.id;
            this.logicSourceIds = builder.logicSourceIds;
            this.modelId = builder.modelId;
            this.modelName = builder.modelName;
            this.modelProjectId = builder.modelProjectId;
            this.modelType = builder.modelType;
            this.parentBizConditionIds = builder.parentBizConditionIds;
            this.periodType = builder.periodType;
            this.sourcePathAttribute = builder.sourcePathAttribute;
            this.usedAttributes = builder.usedAttributes;
            this.usedFields = builder.usedFields;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BizConditionLogics create() {
            return builder().build();
        }

        /**
         * @return adjunctWordLogic
         */
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        /**
         * @return adjunctWordLogicId
         */
        public String getAdjunctWordLogicId() {
            return this.adjunctWordLogicId;
        }

        /**
         * @return bizConditionId
         */
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        /**
         * @return bizConditionLogicTreeJson
         */
        public String getBizConditionLogicTreeJson() {
            return this.bizConditionLogicTreeJson;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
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
         * @return parentBizConditionIds
         */
        public java.util.List<Long> getParentBizConditionIds() {
            return this.parentBizConditionIds;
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
            private String adjunctWordLogic; 
            private String adjunctWordLogicId; 
            private Long bizConditionId; 
            private String bizConditionLogicTreeJson; 
            private Long id; 
            private java.util.List<Long> logicSourceIds; 
            private Long modelId; 
            private String modelName; 
            private Long modelProjectId; 
            private String modelType; 
            private java.util.List<Long> parentBizConditionIds; 
            private Integer periodType; 
            private String sourcePathAttribute; 
            private java.util.List<String> usedAttributes; 
            private java.util.List<String> usedFields; 

            private Builder() {
            } 

            private Builder(BizConditionLogics model) {
                this.adjunctWordLogic = model.adjunctWordLogic;
                this.adjunctWordLogicId = model.adjunctWordLogicId;
                this.bizConditionId = model.bizConditionId;
                this.bizConditionLogicTreeJson = model.bizConditionLogicTreeJson;
                this.id = model.id;
                this.logicSourceIds = model.logicSourceIds;
                this.modelId = model.modelId;
                this.modelName = model.modelName;
                this.modelProjectId = model.modelProjectId;
                this.modelType = model.modelType;
                this.parentBizConditionIds = model.parentBizConditionIds;
                this.periodType = model.periodType;
                this.sourcePathAttribute = model.sourcePathAttribute;
                this.usedAttributes = model.usedAttributes;
                this.usedFields = model.usedFields;
            } 

            /**
             * <p>The filter condition applied to statistics when met. For composite conditions, refer to the itemized logic tree to view the relationships.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
             */
            public Builder adjunctWordLogic(String adjunctWordLogic) {
                this.adjunctWordLogic = adjunctWordLogic;
                return this;
            }

            /**
             * <p>A legacy reserved field. This value is not mapped for the current itemized logic. To query referenced business conditions, use ParentBizConditionIds or LogicSourceIds.</p>
             * 
             * <strong>example:</strong>
             * <p>701</p>
             */
            public Builder adjunctWordLogicId(String adjunctWordLogicId) {
                this.adjunctWordLogicId = adjunctWordLogicId;
                return this;
            }

            /**
             * <p>The business condition associated with the current logic. Pass this value as the Id parameter to GetBizCondition when querying the condition.</p>
             * 
             * <strong>example:</strong>
             * <p>223535</p>
             */
            public Builder bizConditionId(Long bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            /**
             * <p>The nested relationships of composite conditions, returned as a JSON string. Parse the string first, and then view the referenced conditions and logical relationships by branch.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;relation&quot;:&quot;OR&quot;,&quot;subLogics&quot;:[{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ax&quot;,&quot;subLogics&quot;:[]},{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ay&quot;,&quot;subLogics&quot;:[]}]}</p>
             */
            public Builder bizConditionLogicTreeJson(String bizConditionLogicTreeJson) {
                this.bizConditionLogicTreeJson = bizConditionLogicTreeJson;
                return this;
            }

            /**
             * <p>The ID used to distinguish multiple computing logics of the same object. This cannot be used as the ID of the object itself.</p>
             * 
             * <strong>example:</strong>
             * <p>223536</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The list of business condition IDs directly referenced by the computing logic. You can query each item by using GetBizCondition.</p>
             */
            public Builder logicSourceIds(java.util.List<Long> logicSourceIds) {
                this.logicSourceIds = logicSourceIds;
                return this;
            }

            /**
             * <p>Select GetDimTable or GetFactTable based on ModelType, and pass this value as ModelId. Composite logic may not have a single source.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The name of the source table used by the current computing logic. Combine this with ModelProjectId for location across projects.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The ProjectId used when querying the table referenced by this logic. This may differ from the project to which the metric or condition belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder modelProjectId(Long modelProjectId) {
                this.modelProjectId = modelProjectId;
                return this;
            }

            /**
             * <p>The type of the source logical table. DIM indicates a dimension table, and DWD indicates a fact table. This is used to select the source details operation.</p>
             * 
             * <strong>example:</strong>
             * <p>DWD</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The list of business condition IDs referenced by the composite logic. You can pass each item as the Id parameter to GetBizCondition to query the condition.</p>
             */
            public Builder parentBizConditionIds(java.util.List<Long> parentBizConditionIds) {
                this.parentBizConditionIds = parentBizConditionIds;
                return this;
            }

            /**
             * <p>The computing period type. Valid values:</p>
             * <ul>
             * <li>1: Day.</li>
             * <li>2: Hour.</li>
             * <li>3: Minute.
             * Select the corresponding computing logic based on the period.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodType(Integer periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read SourcePathAttribute on the business condition object.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
             */
            public Builder sourcePathAttribute(String sourcePathAttribute) {
                this.sourcePathAttribute = sourcePathAttribute;
                return this;
            }

            /**
             * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read UsedAttributes on the business condition object.</p>
             */
            public Builder usedAttributes(java.util.List<String> usedAttributes) {
                this.usedAttributes = usedAttributes;
                return this;
            }

            /**
             * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read UsedFields on the business condition object.</p>
             */
            public Builder usedFields(java.util.List<String> usedFields) {
                this.usedFields = usedFields;
                return this;
            }

            public BizConditionLogics build() {
                return new BizConditionLogics(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListBizConditionResponseBody} extends {@link TeaModel}
     *
     * <p>ListBizConditionResponseBody</p>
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
             * <p>The instance identity of the flow associated after entering the approval flow. This can be empty if no approval is initiated.</p>
             * 
             * <strong>example:</strong>
             * <p>901</p>
             */
            public Builder approvalProcessId(String approvalProcessId) {
                this.approvalProcessId = approvalProcessId;
                return this;
            }

            /**
             * <p>The approval status, returned when an approval record exists. Valid values:</p>
             * <ul>
             * <li>INIT: Initial.</li>
             * <li>APPROVING: Approving.</li>
             * <li>AGREE: Approved.</li>
             * <li>REJECT: Rejected.</li>
             * <li>FAILED: Failed.</li>
             * <li>REVOKE: Revoked.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>INIT</p>
             */
            public Builder approvalStatus(String approvalStatus) {
                this.approvalStatus = approvalStatus;
                return this;
            }

            /**
             * <p>The user identifier of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The identifier of the business segment to which the entity belongs. This can be used to limit the scope of list queries.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the business entity used for display in the interface. For the corresponding English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>支付事件</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The identifier of the data domain to which the entity belongs. This is used separately from the business segment ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>The user identifier of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the business entity. This can be empty if not filled in.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment event description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The unique identifier of the business entity within its scope.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user identifier of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier of the record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name that identifies the business entity. To display the Chinese name, use Cn.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aof</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The online status. Valid values:</p>
             * <ul>
             * <li>SUBMITTED: Submitted.</li>
             * <li>APPROVING: Under approval.</li>
             * <li>PUBLISHED: Online.</li>
             * <li>REJECT: Rejected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHED</p>
             */
            public Builder onlineStatus(String onlineStatus) {
                this.onlineStatus = onlineStatus;
                return this;
            }

            /**
             * <p>The user identifier of the person responsible for daily O&amp;M.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner of the record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner of the record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The status of the business entity. Valid values:</p>
             * <ul>
             * <li>0: Draft.</li>
             * <li>1: Submitting.</li>
             * <li>2: Submitted.</li>
             * <li>100: Developing.</li>
             * <li>200: Publishing.</li>
             * <li>201: Published.
             * For the online status, see OnlineStatus.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subdivided type of the entity. For business objects, valid values are NORMAL (Normal), ENUM (Enumeration), VIRTUAL (Virtual), and HIERARCHY (Hierarchy). For business activities, valid values are BIZ_EVENT (Event), BIZ_SNAPSHOT (Snapshot), and BIZ_PROCESS (Process).</p>
             * 
             * <strong>example:</strong>
             * <p>BIZ_EVENT</p>
             */
            public Builder subdividedType(String subdividedType) {
                this.subdividedType = subdividedType;
                return this;
            }

            /**
             * <p>The identifier of the tenant to which the record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The category of the business entity. Valid values:</p>
             * <ul>
             * <li>BIZ_OBJECT: Business object.</li>
             * <li>BIZ_PROCESS: Business activity.
             * For specific subtypes, see SubdividedType.</li>
             * </ul>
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
     * {@link ListBizConditionResponseBody} extends {@link TeaModel}
     *
     * <p>ListBizConditionResponseBody</p>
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
             * <p>The English abbreviation configured for the data domain. This can be used to identify the data domain part in naming.</p>
             * 
             * <strong>example:</strong>
             * <p>trd</p>
             */
            public Builder abbreviation(String abbreviation) {
                this.abbreviation = abbreviation;
                return this;
            }

            /**
             * <p>The user identifier of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The identifier of the business segment to which the entity belongs. This can be used to limit the scope of list queries.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name used to display the data domain in the interface. For the corresponding English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The user identifier of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the data domain. This field can be empty if not filled in.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The Chinese path that includes the name of the parent data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction/Payment</p>
             */
            public Builder fullCn(String fullCn) {
                this.fullCn = fullCn;
                return this;
            }

            /**
             * <p>The English path that includes the name of the parent data domain.</p>
             * 
             * <strong>example:</strong>
             * <p>trade/payment</p>
             */
            public Builder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The unique identifier of the data domain within its scope.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user identifier of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier of the record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name that identifies the data domain. To display the Chinese name, use Cn.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The user identifier of the person responsible for daily O&amp;M.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner of the record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner of the record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The ID of the direct parent data domain in a data domain hierarchy. Top-level data domains may not have a parent.</p>
             * 
             * <strong>example:</strong>
             * <p>102</p>
             */
            public Builder parentDataDomainId(Long parentDataDomainId) {
                this.parentDataDomainId = parentDataDomainId;
                return this;
            }

            /**
             * <p>The identifier of the tenant to which the record belongs.</p>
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
     * {@link ListBizConditionResponseBody} extends {@link TeaModel}
     *
     * <p>ListBizConditionResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdjunctWordLogic")
        private String adjunctWordLogic;

        @com.aliyun.core.annotation.NameInMap("BizConditionLogics")
        private java.util.List<BizConditionLogics> bizConditionLogics;

        @com.aliyun.core.annotation.NameInMap("BizConditionType")
        private Integer bizConditionType;

        @com.aliyun.core.annotation.NameInMap("BizEntity")
        private BizEntity bizEntity;

        @com.aliyun.core.annotation.NameInMap("BizEntityId")
        private Long bizEntityId;

        @com.aliyun.core.annotation.NameInMap("BizEntityType")
        private Long bizEntityType;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitCn")
        private String bizUnitCn;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataDomain")
        private DataDomain dataDomain;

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

        @com.aliyun.core.annotation.NameInMap("UsedAttributes")
        private java.util.List<String> usedAttributes;

        @com.aliyun.core.annotation.NameInMap("UsedFields")
        private java.util.List<String> usedFields;

        private DataData(Builder builder) {
            this.adjunctWordLogic = builder.adjunctWordLogic;
            this.bizConditionLogics = builder.bizConditionLogics;
            this.bizConditionType = builder.bizConditionType;
            this.bizEntity = builder.bizEntity;
            this.bizEntityId = builder.bizEntityId;
            this.bizEntityType = builder.bizEntityType;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitCn = builder.bizUnitCn;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataDomain = builder.dataDomain;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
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
            this.projectCn = builder.projectCn;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.sourceModelProjectId = builder.sourceModelProjectId;
            this.sourcePathAttribute = builder.sourcePathAttribute;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
            this.usedAttributes = builder.usedAttributes;
            this.usedFields = builder.usedFields;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return adjunctWordLogic
         */
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        /**
         * @return bizConditionLogics
         */
        public java.util.List<BizConditionLogics> getBizConditionLogics() {
            return this.bizConditionLogics;
        }

        /**
         * @return bizConditionType
         */
        public Integer getBizConditionType() {
            return this.bizConditionType;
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
         * @return bizEntityType
         */
        public Long getBizEntityType() {
            return this.bizEntityType;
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
            private String adjunctWordLogic; 
            private java.util.List<BizConditionLogics> bizConditionLogics; 
            private Integer bizConditionType; 
            private BizEntity bizEntity; 
            private Long bizEntityId; 
            private Long bizEntityType; 
            private String bizOwner; 
            private String bizOwnerName; 
            private String bizUnitCn; 
            private Long bizUnitId; 
            private String cn; 
            private DataDomain dataDomain; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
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
            private String projectCn; 
            private Long projectId; 
            private String projectName; 
            private Long sourceModelProjectId; 
            private String sourcePathAttribute; 
            private Integer status; 
            private Long tenantId; 
            private java.util.List<String> usedAttributes; 
            private java.util.List<String> usedFields; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.adjunctWordLogic = model.adjunctWordLogic;
                this.bizConditionLogics = model.bizConditionLogics;
                this.bizConditionType = model.bizConditionType;
                this.bizEntity = model.bizEntity;
                this.bizEntityId = model.bizEntityId;
                this.bizEntityType = model.bizEntityType;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitCn = model.bizUnitCn;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataDomain = model.dataDomain;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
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
                this.projectCn = model.projectCn;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.sourceModelProjectId = model.sourceModelProjectId;
                this.sourcePathAttribute = model.sourcePathAttribute;
                this.status = model.status;
                this.tenantId = model.tenantId;
                this.usedAttributes = model.usedAttributes;
                this.usedFields = model.usedFields;
            } 

            /**
             * <p>The filter condition applied to statistics when met. For composite conditions, refer to the itemized logic tree to view the relationships.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
             */
            public Builder adjunctWordLogic(String adjunctWordLogic) {
                this.adjunctWordLogic = adjunctWordLogic;
                return this;
            }

            /**
             * <p>The condition logic organized by computing period. For basic conditions, view the filter expression. For composite conditions, view the parent condition ID and the composite logic tree.</p>
             */
            public Builder bizConditionLogics(java.util.List<BizConditionLogics> bizConditionLogics) {
                this.bizConditionLogics = bizConditionLogics;
                return this;
            }

            /**
             * <p>The business condition type. Valid values:</p>
             * <ul>
             * <li>0: Basic business condition.</li>
             * <li>2: Composite business condition.
             * In legacy data, 1 indicates a derived business condition.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder bizConditionType(Integer bizConditionType) {
                this.bizConditionType = bizConditionType;
                return this;
            }

            /**
             * <p>The information about the associated business entity. Type distinguishes between business objects and business activities, and SubdividedType provides the subdivided type.</p>
             */
            public Builder bizEntity(BizEntity bizEntity) {
                this.bizEntity = bizEntity;
                return this;
            }

            /**
             * <p>The identifier of the associated business object or business activity. For the entity category, see BizEntity.Type.</p>
             * 
             * <strong>example:</strong>
             * <p>223386</p>
             */
            public Builder bizEntityId(Long bizEntityId) {
                this.bizEntityId = bizEntityId;
                return this;
            }

            /**
             * <p>The entity category code in legacy records. This field may be empty. To distinguish between business objects and business activities, read BizEntity.Type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder bizEntityType(Long bizEntityType) {
                this.bizEntityType = bizEntityType;
                return this;
            }

            /**
             * <p>The user identifier of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The Chinese name used to display the business unit to which the entity belongs. Use BizUnitId for queries.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction</p>
             */
            public Builder bizUnitCn(String bizUnitCn) {
                this.bizUnitCn = bizUnitCn;
                return this;
            }

            /**
             * <p>The identifier of the business segment to which the entity belongs. This can be used to limit the scope of list queries.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name used to display the business modifier in the interface. For the corresponding English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>Valid payment</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The information about the data domain to which the entity belongs, including the identifier and name of the current level and the identifier of the parent data domain. This can be used to locate the business ownership.</p>
             */
            public Builder dataDomain(DataDomain dataDomain) {
                this.dataDomain = dataDomain;
                return this;
            }

            /**
             * <p>The user identifier of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the business qualifier. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Valid payment description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The object ID used to query the details of the business qualifier. Pass this value to the Id parameter of GetBizCondition.</p>
             * 
             * <strong>example:</strong>
             * <p>223535</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user identifier of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier of the record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>Specifies whether calculation logic is configured. If the value is true, view the itemized logic by period. If the value is false, queries from the same source may not have available groups.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder logicSwitch(Boolean logicSwitch) {
                this.logicSwitch = logicSwitch;
                return this;
            }

            /**
             * <p>Select GetDimTable or GetFactTable based on ModelType, and pass this value as ModelId. Composite logic may not have a single source.</p>
             * 
             * <strong>example:</strong>
             * <p>223390</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The type of the source logical table. DIM indicates a dimension table, and DWD indicates a fact table. This is used to select the source details operation.</p>
             * 
             * <strong>example:</strong>
             * <p>DWD</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The English name of the business qualifier. To display the Chinese name, read the Cn field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ay</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The user identifier of the person responsible for daily O&amp;M.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner of the record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner of the record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The display name of the project to which the object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction development project</p>
             */
            public Builder projectCn(String projectCn) {
                this.projectCn = projectCn;
                return this;
            }

            /**
             * <p>The ID of the project to which the object belongs. Pass this value together with Env when querying the object.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The English name of the project to which the object belongs. Use the corresponding project ID when calling the details API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The project to which the source logical table belongs. Use this value together with ModelId when querying the source table.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder sourceModelProjectId(Long sourceModelProjectId) {
                this.sourceModelProjectId = sourceModelProjectId;
                return this;
            }

            /**
             * <p>The source path and attribute name of the logical reference. This field can be empty if no path is involved.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
             */
            public Builder sourcePathAttribute(String sourcePathAttribute) {
                this.sourcePathAttribute = sourcePathAttribute;
                return this;
            }

            /**
             * <p>The development status. Valid values: 0: Draft, 1: Submitting, 2: Submitted, and 100: Developing. Objects submitted in the development environment must be separately published to the production environment.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The identifier of the tenant to which the record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The list of attributes referenced by the calculation expression. This list is used to verify logical attribute dependencies.</p>
             */
            public Builder usedAttributes(java.util.List<String> usedAttributes) {
                this.usedAttributes = usedAttributes;
                return this;
            }

            /**
             * <p>The list of field names referenced by the calculation expression. The field names may contain the source table prefix, such as fct_c21c3ac0af.rpc_amount.</p>
             */
            public Builder usedFields(java.util.List<String> usedFields) {
                this.usedFields = usedFields;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListBizConditionResponseBody} extends {@link TeaModel}
     *
     * <p>ListBizConditionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<DataData> data;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.data = builder.data;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<DataData> getData() {
            return this.data;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<DataData> data; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.data = model.data;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The business condition records on the current page. The Id of each item can be used to query details. The last page may contain fewer records than the PageSize.</p>
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The total number of records that meet the conditions. If DoNotCount is set to true, do not rely on this value to determine the last page.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
