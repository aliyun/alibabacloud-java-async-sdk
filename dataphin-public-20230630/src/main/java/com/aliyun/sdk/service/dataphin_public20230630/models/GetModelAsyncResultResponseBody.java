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
 * {@link GetModelAsyncResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetModelAsyncResultResponseBody</p>
 */
public class GetModelAsyncResultResponseBody extends TeaModel {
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

    private GetModelAsyncResultResponseBody(Builder builder) {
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

    public static GetModelAsyncResultResponseBody create() {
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

        private Builder(GetModelAsyncResultResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, check this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The overall and itemized results of the operation. A successful request does not mean the original operation succeeded. Check Status first.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the current request. The success of the business operation depends on Success and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result description of the request. If the request fails, check this message together with Code and RequestId to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The tracking ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, you must still check Data.Status to determine the result of the original operation.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetModelAsyncResultResponseBody build() {
            return new GetModelAsyncResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetModelAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelAsyncResultResponseBody</p>
     */
    public static class ApprovalInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplyId")
        private Long applyId;

        @com.aliyun.core.annotation.NameInMap("ApprovalStatus")
        private String approvalStatus;

        @com.aliyun.core.annotation.NameInMap("ApprovalType")
        private String approvalType;

        @com.aliyun.core.annotation.NameInMap("FlowId")
        private Long flowId;

        private ApprovalInfo(Builder builder) {
            this.applyId = builder.applyId;
            this.approvalStatus = builder.approvalStatus;
            this.approvalType = builder.approvalType;
            this.flowId = builder.flowId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApprovalInfo create() {
            return builder().build();
        }

        /**
         * @return applyId
         */
        public Long getApplyId() {
            return this.applyId;
        }

        /**
         * @return approvalStatus
         */
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        /**
         * @return approvalType
         */
        public String getApprovalType() {
            return this.approvalType;
        }

        /**
         * @return flowId
         */
        public Long getFlowId() {
            return this.flowId;
        }

        public static final class Builder {
            private Long applyId; 
            private String approvalStatus; 
            private String approvalType; 
            private Long flowId; 

            private Builder() {
            } 

            private Builder(ApprovalInfo model) {
                this.applyId = model.applyId;
                this.approvalStatus = model.approvalStatus;
                this.approvalType = model.approvalType;
                this.flowId = model.flowId;
            } 

            /**
             * <p>The ID of the current approval application, used to locate the approval ticket. Do not use it as SubmissionId.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder applyId(Long applyId) {
                this.applyId = applyId;
                return this;
            }

            /**
             * <p>The approval status. Valid values:</p>
             * <ul>
             * <li>WAITING_APPROVAL: Pending approval.</li>
             * <li>APPROVED: Approved.</li>
             * <li>REJECTED: Rejected.</li>
             * <li>REVOKED: Revoked.</li>
             * <li>FAILED: Approval failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>APPROVED</p>
             */
            public Builder approvalStatus(String approvalStatus) {
                this.approvalStatus = approvalStatus;
                return this;
            }

            /**
             * <p>The approval type. A value of OBJECT_CODE_REVIEW indicates object code review.</p>
             * 
             * <strong>example:</strong>
             * <p>OBJECT_CODE_REVIEW</p>
             */
            public Builder approvalType(String approvalType) {
                this.approvalType = approvalType;
                return this;
            }

            /**
             * <p>The ID of the approval flow, used to locate the review process. To query the current operation, pass the original SubmissionId.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder flowId(Long flowId) {
                this.flowId = flowId;
                return this;
            }

            public ApprovalInfo build() {
                return new ApprovalInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetModelAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelAsyncResultResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("ObjectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Items(Builder builder) {
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.modelId = builder.modelId;
            this.objectId = builder.objectId;
            this.objectType = builder.objectType;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String errorCode; 
            private String errorMessage; 
            private Long modelId; 
            private String objectId; 
            private String objectType; 
            private String status; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.modelId = model.modelId;
                this.objectId = model.objectId;
                this.objectType = model.objectType;
                this.status = model.status;
            } 

            /**
             * <p>The error code for the item. If the value is NONE_DEPENDENCY, NODE_NOT_FOUND, or LACK_DEPENDENCY, check the upstream nodes and dependency configurations. For other errors, troubleshoot based on ErrorMessage.</p>
             * 
             * <strong>example:</strong>
             * <p>NONE_DEPENDENCY</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The details of the failure, interruption, or warning for the object. After fixing the issue, retry only for the objects that need processing.</p>
             * 
             * <strong>example:</strong>
             * <p>Configure at least one valid upstream dependency node for the current cycle</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The original object ID of the current operation. When operating on metrics or business filters, this is the corresponding metric or filter ID. For batch operations, use this field to match the input.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The ID string of the published object. This may be empty during submission, and multiple metrics may share the same published object. For offline or deletion operations, this corresponds to the model ID. Use ModelId to match the original input.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The object type. Valid values: DIM_LOGICAL_TABLE (dimension table), FCT_LOGICAL_TABLE (fact table), SUMMARY_LOGICAL_TABLE (aggregate table), ATOM_INDEX (atomic metric), BIZ_CONDITION (business filter), and DERIVED_INDEX (derived metric). Submitting an existing calculated metric may return CALC_DERIVED_INDEX. Submitting an existing expert mode metric may return DOMAIN_SUMMARY_TABLE or UNIT_SUMMARY_TABLE. Automatically calculated metrics created in batches are processed as DERIVED_INDEX.</p>
             * 
             * <strong>example:</strong>
             * <p>DIM_LOGICAL_TABLE</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>For offline, deletion, enumeration or virtual dimension submission, and derived metric submission, only RUNNING, SUCCESS, and FAILED are returned. Other submissions may also return WARNING or INTERRUPTED. Table submissions that involve approval may also return WAITING_APPROVAL, REJECTED, and REVOKED.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetModelAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelAsyncResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApprovalInfo")
        private ApprovalInfo approvalInfo;

        @com.aliyun.core.annotation.NameInMap("FailedCount")
        private Integer failedCount;

        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("PublishRequired")
        private Boolean publishRequired;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SuccessCount")
        private Integer successCount;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.approvalInfo = builder.approvalInfo;
            this.failedCount = builder.failedCount;
            this.items = builder.items;
            this.publishRequired = builder.publishRequired;
            this.status = builder.status;
            this.successCount = builder.successCount;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return approvalInfo
         */
        public ApprovalInfo getApprovalInfo() {
            return this.approvalInfo;
        }

        /**
         * @return failedCount
         */
        public Integer getFailedCount() {
            return this.failedCount;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return publishRequired
         */
        public Boolean getPublishRequired() {
            return this.publishRequired;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return successCount
         */
        public Integer getSuccessCount() {
            return this.successCount;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private ApprovalInfo approvalInfo; 
            private Integer failedCount; 
            private java.util.List<Items> items; 
            private Boolean publishRequired; 
            private String status; 
            private Integer successCount; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.approvalInfo = model.approvalInfo;
                this.failedCount = model.failedCount;
                this.items = model.items;
                this.publishRequired = model.publishRequired;
                this.status = model.status;
                this.successCount = model.successCount;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>Returned when a common dimension or fact table submission involves code review. Submissions of metrics and business filters, as well as offline and deletion operations, do not require approval. After approval is granted, you must still query the final status of the operation.</p>
             */
            public Builder approvalInfo(ApprovalInfo approvalInfo) {
                this.approvalInfo = approvalInfo;
                return this;
            }

            /**
             * <p>The number of failed objects, including those with FAILED, REJECTED, and REVOKED statuses. If the operation is not complete, the sum of successful and failed objects may be less than the total count.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder failedCount(Integer failedCount) {
                this.failedCount = failedCount;
                return this;
            }

            /**
             * <p>The details returned by operation object. For batch operations, match the input IDs by ModelId and check the status and errors item by item.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>Returned only for submission operations. A value of true indicates that the submission must still be published to the production environment after it succeeds. A value of false indicates that no separate publishing is required. Omitted for offline and deletion operations.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder publishRequired(Boolean publishRequired) {
                this.publishRequired = publishRequired;
                return this;
            }

            /**
             * <p>For a single object, this is consistent with the Status of the item in Items. Valid values: RUNNING, SUCCESS, and FAILED. Depending on the submission scenario, WARNING and INTERRUPTED may also be returned. For table submissions that involve approval, WAITING_APPROVAL, REJECTED, and REVOKED may also be returned. For multiple objects, only RUNNING (processing), SUCCESS (all successful), FAILED (all failed), or PARTIAL_SUCCESS (partially successful) is returned. Check the details by ModelId.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The number of successful objects, including those with SUCCESS and WARNING statuses. Check the warning messages.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder successCount(Integer successCount) {
                this.successCount = successCount;
                return this;
            }

            /**
             * <p>The number of objects involved in the current operation, including objects that have not finished processing.</p>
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
