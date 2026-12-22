// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20221216.models;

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
 * {@link CustomerQuotaRecordListResponseBody} extends {@link TeaModel}
 *
 * <p>CustomerQuotaRecordListResponseBody</p>
 */
public class CustomerQuotaRecordListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("PageNo")
    private Integer pageNo;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    private CustomerQuotaRecordListResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.msg = builder.msg;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CustomerQuotaRecordListResponseBody create() {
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
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return pageNo
     */
    public Integer getPageNo() {
        return this.pageNo;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Data> data; 
        private String msg; 
        private Integer pageNo; 
        private Integer pageSize; 
        private String requestId; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(CustomerQuotaRecordListResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.msg = model.msg;
            this.pageNo = model.pageNo;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The status code of the returned result. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of returned results.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The description of the returned result.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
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
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2103a0ae16849855284594613d874e</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public CustomerQuotaRecordListResponseBody build() {
            return new CustomerQuotaRecordListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CustomerQuotaRecordListResponseBody} extends {@link TeaModel}
     *
     * <p>CustomerQuotaRecordListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OperationSubmitType")
        private String operationSubmitType;

        @com.aliyun.core.annotation.NameInMap("OperationTime")
        private String operationTime;

        @com.aliyun.core.annotation.NameInMap("OperationTypeCode")
        private String operationTypeCode;

        @com.aliyun.core.annotation.NameInMap("OperationTypeDesc")
        private String operationTypeDesc;

        @com.aliyun.core.annotation.NameInMap("OperationUid")
        private String operationUid;

        @com.aliyun.core.annotation.NameInMap("UpdateAfterAmount")
        private String updateAfterAmount;

        @com.aliyun.core.annotation.NameInMap("UpdateAmount")
        private String updateAmount;

        @com.aliyun.core.annotation.NameInMap("UpdateBeforeAmount")
        private String updateBeforeAmount;

        private Data(Builder builder) {
            this.operationSubmitType = builder.operationSubmitType;
            this.operationTime = builder.operationTime;
            this.operationTypeCode = builder.operationTypeCode;
            this.operationTypeDesc = builder.operationTypeDesc;
            this.operationUid = builder.operationUid;
            this.updateAfterAmount = builder.updateAfterAmount;
            this.updateAmount = builder.updateAmount;
            this.updateBeforeAmount = builder.updateBeforeAmount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return operationSubmitType
         */
        public String getOperationSubmitType() {
            return this.operationSubmitType;
        }

        /**
         * @return operationTime
         */
        public String getOperationTime() {
            return this.operationTime;
        }

        /**
         * @return operationTypeCode
         */
        public String getOperationTypeCode() {
            return this.operationTypeCode;
        }

        /**
         * @return operationTypeDesc
         */
        public String getOperationTypeDesc() {
            return this.operationTypeDesc;
        }

        /**
         * @return operationUid
         */
        public String getOperationUid() {
            return this.operationUid;
        }

        /**
         * @return updateAfterAmount
         */
        public String getUpdateAfterAmount() {
            return this.updateAfterAmount;
        }

        /**
         * @return updateAmount
         */
        public String getUpdateAmount() {
            return this.updateAmount;
        }

        /**
         * @return updateBeforeAmount
         */
        public String getUpdateBeforeAmount() {
            return this.updateBeforeAmount;
        }

        public static final class Builder {
            private String operationSubmitType; 
            private String operationTime; 
            private String operationTypeCode; 
            private String operationTypeDesc; 
            private String operationUid; 
            private String updateAfterAmount; 
            private String updateAmount; 
            private String updateBeforeAmount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.operationSubmitType = model.operationSubmitType;
                this.operationTime = model.operationTime;
                this.operationTypeCode = model.operationTypeCode;
                this.operationTypeDesc = model.operationTypeDesc;
                this.operationUid = model.operationUid;
                this.updateAfterAmount = model.updateAfterAmount;
                this.updateAmount = model.updateAmount;
                this.updateBeforeAmount = model.updateBeforeAmount;
            } 

            /**
             * <p>The method used to initiate the operation, such as API or ACPN.</p>
             * 
             * <strong>example:</strong>
             * <p>ACPN</p>
             */
            public Builder operationSubmitType(String operationSubmitType) {
                this.operationSubmitType = operationSubmitType;
                return this;
            }

            /**
             * <p>The time when the operation was performed. Format: YYYY-MM-DD HH:mm:ss UTC+8.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-12-15 10:34:36 UTC+8</p>
             */
            public Builder operationTime(String operationTime) {
                this.operationTime = operationTime;
                return this;
            }

            /**
             * <p>The code of the change type. Valid values:</p>
             * <ul>
             * <li>all: All.</li>
             * <li>quota_create: Quota creation.</li>
             * <li>quota_amount_adjust: Quota amount adjustment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>quota_amount_adjust</p>
             */
            public Builder operationTypeCode(String operationTypeCode) {
                this.operationTypeCode = operationTypeCode;
                return this;
            }

            /**
             * <p>The description of the change type.</p>
             * 
             * <strong>example:</strong>
             * <p>Quota Adjustment</p>
             */
            public Builder operationTypeDesc(String operationTypeDesc) {
                this.operationTypeDesc = operationTypeDesc;
                return this;
            }

            /**
             * <p>The ID of the operator.</p>
             * 
             * <strong>example:</strong>
             * <p>5113766248601929</p>
             */
            public Builder operationUid(String operationUid) {
                this.operationUid = operationUid;
                return this;
            }

            /**
             * <p>The amount after the update.</p>
             * 
             * <strong>example:</strong>
             * <p>121.00</p>
             */
            public Builder updateAfterAmount(String updateAfterAmount) {
                this.updateAfterAmount = updateAfterAmount;
                return this;
            }

            /**
             * <p>The adjusted amount.</p>
             * 
             * <strong>example:</strong>
             * <p>-100.00</p>
             */
            public Builder updateAmount(String updateAmount) {
                this.updateAmount = updateAmount;
                return this;
            }

            /**
             * <p>The amount before the update.</p>
             * 
             * <strong>example:</strong>
             * <p>221.00</p>
             */
            public Builder updateBeforeAmount(String updateBeforeAmount) {
                this.updateBeforeAmount = updateBeforeAmount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
