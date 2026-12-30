// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ListGatewayQuotaRuleSubjectPackageOperationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListGatewayQuotaRuleSubjectPackageOperationsResponseBody</p>
 */
public class ListGatewayQuotaRuleSubjectPackageOperationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListGatewayQuotaRuleSubjectPackageOperationsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGatewayQuotaRuleSubjectPackageOperationsResponseBody create() {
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListGatewayQuotaRuleSubjectPackageOperationsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The paginated results of add-on package operation records.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>B1E6DA5D-B4CC-57B2-A4D5-8E0900000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody build() {
            return new ListGatewayQuotaRuleSubjectPackageOperationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListGatewayQuotaRuleSubjectPackageOperationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGatewayQuotaRuleSubjectPackageOperationsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("afterQuota")
        private String afterQuota;

        @com.aliyun.core.annotation.NameInMap("beforeQuota")
        private String beforeQuota;

        @com.aliyun.core.annotation.NameInMap("delta")
        private String delta;

        @com.aliyun.core.annotation.NameInMap("operationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("operationTime")
        private Long operationTime;

        @com.aliyun.core.annotation.NameInMap("operationType")
        private String operationType;

        @com.aliyun.core.annotation.NameInMap("operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("periodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("previousPeriodType")
        private String previousPeriodType;

        @com.aliyun.core.annotation.NameInMap("previousWindowEnd")
        private Long previousWindowEnd;

        @com.aliyun.core.annotation.NameInMap("previousWindowStart")
        private Long previousWindowStart;

        @com.aliyun.core.annotation.NameInMap("remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("resetReason")
        private String resetReason;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("windowEnd")
        private Long windowEnd;

        @com.aliyun.core.annotation.NameInMap("windowStart")
        private Long windowStart;

        private Items(Builder builder) {
            this.afterQuota = builder.afterQuota;
            this.beforeQuota = builder.beforeQuota;
            this.delta = builder.delta;
            this.operationId = builder.operationId;
            this.operationTime = builder.operationTime;
            this.operationType = builder.operationType;
            this.operator = builder.operator;
            this.periodType = builder.periodType;
            this.previousPeriodType = builder.previousPeriodType;
            this.previousWindowEnd = builder.previousWindowEnd;
            this.previousWindowStart = builder.previousWindowStart;
            this.remark = builder.remark;
            this.resetReason = builder.resetReason;
            this.status = builder.status;
            this.windowEnd = builder.windowEnd;
            this.windowStart = builder.windowStart;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return afterQuota
         */
        public String getAfterQuota() {
            return this.afterQuota;
        }

        /**
         * @return beforeQuota
         */
        public String getBeforeQuota() {
            return this.beforeQuota;
        }

        /**
         * @return delta
         */
        public String getDelta() {
            return this.delta;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return operationTime
         */
        public Long getOperationTime() {
            return this.operationTime;
        }

        /**
         * @return operationType
         */
        public String getOperationType() {
            return this.operationType;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return previousPeriodType
         */
        public String getPreviousPeriodType() {
            return this.previousPeriodType;
        }

        /**
         * @return previousWindowEnd
         */
        public Long getPreviousWindowEnd() {
            return this.previousWindowEnd;
        }

        /**
         * @return previousWindowStart
         */
        public Long getPreviousWindowStart() {
            return this.previousWindowStart;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return resetReason
         */
        public String getResetReason() {
            return this.resetReason;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return windowEnd
         */
        public Long getWindowEnd() {
            return this.windowEnd;
        }

        /**
         * @return windowStart
         */
        public Long getWindowStart() {
            return this.windowStart;
        }

        public static final class Builder {
            private String afterQuota; 
            private String beforeQuota; 
            private String delta; 
            private String operationId; 
            private Long operationTime; 
            private String operationType; 
            private String operator; 
            private String periodType; 
            private String previousPeriodType; 
            private Long previousWindowEnd; 
            private Long previousWindowStart; 
            private String remark; 
            private String resetReason; 
            private String status; 
            private Long windowEnd; 
            private Long windowStart; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.afterQuota = model.afterQuota;
                this.beforeQuota = model.beforeQuota;
                this.delta = model.delta;
                this.operationId = model.operationId;
                this.operationTime = model.operationTime;
                this.operationType = model.operationType;
                this.operator = model.operator;
                this.periodType = model.periodType;
                this.previousPeriodType = model.previousPeriodType;
                this.previousWindowEnd = model.previousWindowEnd;
                this.previousWindowStart = model.previousWindowStart;
                this.remark = model.remark;
                this.resetReason = model.resetReason;
                this.status = model.status;
                this.windowEnd = model.windowEnd;
                this.windowStart = model.windowStart;
            } 

            /**
             * <p>The configured quota of the add-on package after the operation, in credits. This value includes the used quota.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder afterQuota(String afterQuota) {
                this.afterQuota = afterQuota;
                return this;
            }

            /**
             * <p>The configured quota of the add-on package before the operation, in credits.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder beforeQuota(String beforeQuota) {
                this.beforeQuota = beforeQuota;
                return this;
            }

            /**
             * <p>The number of credits added in this operation. The value is 0 for a reset.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder delta(String delta) {
                this.delta = delta;
                return this;
            }

            /**
             * <p>The operation record ID. Idempotent retries return the same ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>The time when the operation was accepted. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797314400</p>
             */
            public Builder operationTime(Long operationTime) {
                this.operationTime = operationTime;
                return this;
            }

            /**
             * <p>The operation type. RECHARGE indicates a top-up. RESET indicates a reset.</p>
             * 
             * <strong>example:</strong>
             * <p>RECHARGE</p>
             */
            public Builder operationType(String operationType) {
                this.operationType = operationType;
                return this;
            }

            /**
             * <p>The ID of the operator. The caller UID is returned for Alibaba Cloud accounts and RAM users. The role ID is returned for STS calls.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000000000000</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The cycle type to which the operation belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The cycle type before the reset. This parameter is returned only when the operation type is RESET.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder previousPeriodType(String previousPeriodType) {
                this.previousPeriodType = previousPeriodType;
                return this;
            }

            /**
             * <p>The end time of the cycle before the reset. The value is a UNIX timestamp in seconds. This parameter is returned only when the operation type is RESET.</p>
             * 
             * <strong>example:</strong>
             * <p>1797350400</p>
             */
            public Builder previousWindowEnd(Long previousWindowEnd) {
                this.previousWindowEnd = previousWindowEnd;
                return this;
            }

            /**
             * <p>The start time of the cycle before the reset. The value is a UNIX timestamp in seconds. This parameter is returned only when the operation type is RESET.</p>
             * 
             * <strong>example:</strong>
             * <p>1797264000</p>
             */
            public Builder previousWindowStart(Long previousWindowStart) {
                this.previousWindowStart = previousWindowStart;
                return this;
            }

            /**
             * <p>The top-up remark.</p>
             * 
             * <strong>example:</strong>
             * <p>Temporary test quota increase</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The reset source. MANUAL_RESET indicates a manual reset. ENABLE_CLEAR_HISTORY indicates that historical usage is cleared upon enabling. This parameter is returned only when the operation type is RESET.</p>
             * 
             * <strong>example:</strong>
             * <p>MANUAL_RESET</p>
             */
            public Builder resetReason(String resetReason) {
                this.resetReason = resetReason;
                return this;
            }

            /**
             * <p>The delivery status. Pending indicates that the operation is to be delivered. Unknown indicates that the result is to be verified. Effective indicates that the operation is delivered and confirmed. ExpiredBeforeApply indicates that the operation expired before taking effect.</p>
             * 
             * <strong>example:</strong>
             * <p>Effective</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The end time of the cycle to which the operation belongs. The value is a UNIX timestamp in seconds. After the cycle is reset, the original record still returns the original cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>1797350400</p>
             */
            public Builder windowEnd(Long windowEnd) {
                this.windowEnd = windowEnd;
                return this;
            }

            /**
             * <p>The start time of the cycle to which the operation belongs. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797264000</p>
             */
            public Builder windowStart(Long windowStart) {
                this.windowStart = windowStart;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGatewayQuotaRuleSubjectPackageOperationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGatewayQuotaRuleSubjectPackageOperationsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("totalSize")
        private Long totalSize;

        private Data(Builder builder) {
            this.items = builder.items;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalSize = builder.totalSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return pageNumber
         */
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalSize
         */
        public Long getTotalSize() {
            return this.totalSize;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Long totalSize; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalSize = model.totalSize;
            } 

            /**
             * <p>The operation records on the current page.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Integer pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of operation records for the current package.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder totalSize(Long totalSize) {
                this.totalSize = totalSize;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
