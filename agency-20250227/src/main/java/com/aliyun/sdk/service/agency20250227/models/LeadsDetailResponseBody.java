// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link LeadsDetailResponseBody} extends {@link TeaModel}
 *
 * <p>LeadsDetailResponseBody</p>
 */
public class LeadsDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private LeadsDetailResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.msg = builder.msg;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LeadsDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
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
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String msg; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(LeadsDetailResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The detailed information about the access denial when RAM permissions are missing.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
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
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The message. This parameter is the same as Message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A0FA67-A598-54F4-95F5-F57AE19E6D5C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public LeadsDetailResponseBody build() {
            return new LeadsDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link LeadsDetailResponseBody} extends {@link TeaModel}
     *
     * <p>LeadsDetailResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssignedEmpId")
        private String assignedEmpId;

        @com.aliyun.core.annotation.NameInMap("AssignedEmpName")
        private String assignedEmpName;

        @com.aliyun.core.annotation.NameInMap("Cid")
        private Long cid;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtLastOperate")
        private Long gmtLastOperate;

        @com.aliyun.core.annotation.NameInMap("GmtProtectionEnd")
        private Long gmtProtectionEnd;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LeadsName")
        private String leadsName;

        @com.aliyun.core.annotation.NameInMap("LeadsStatus")
        private Integer leadsStatus;

        @com.aliyun.core.annotation.NameInMap("LeadsTag")
        private String leadsTag;

        @com.aliyun.core.annotation.NameInMap("LeadsType")
        private Integer leadsType;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        @com.aliyun.core.annotation.NameInMap("RecommendReason")
        private String recommendReason;

        private Data(Builder builder) {
            this.assignedEmpId = builder.assignedEmpId;
            this.assignedEmpName = builder.assignedEmpName;
            this.cid = builder.cid;
            this.customerName = builder.customerName;
            this.gmtCreate = builder.gmtCreate;
            this.gmtLastOperate = builder.gmtLastOperate;
            this.gmtProtectionEnd = builder.gmtProtectionEnd;
            this.id = builder.id;
            this.leadsName = builder.leadsName;
            this.leadsStatus = builder.leadsStatus;
            this.leadsTag = builder.leadsTag;
            this.leadsType = builder.leadsType;
            this.operatorName = builder.operatorName;
            this.recommendReason = builder.recommendReason;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return assignedEmpId
         */
        public String getAssignedEmpId() {
            return this.assignedEmpId;
        }

        /**
         * @return assignedEmpName
         */
        public String getAssignedEmpName() {
            return this.assignedEmpName;
        }

        /**
         * @return cid
         */
        public Long getCid() {
            return this.cid;
        }

        /**
         * @return customerName
         */
        public String getCustomerName() {
            return this.customerName;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtLastOperate
         */
        public Long getGmtLastOperate() {
            return this.gmtLastOperate;
        }

        /**
         * @return gmtProtectionEnd
         */
        public Long getGmtProtectionEnd() {
            return this.gmtProtectionEnd;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return leadsName
         */
        public String getLeadsName() {
            return this.leadsName;
        }

        /**
         * @return leadsStatus
         */
        public Integer getLeadsStatus() {
            return this.leadsStatus;
        }

        /**
         * @return leadsTag
         */
        public String getLeadsTag() {
            return this.leadsTag;
        }

        /**
         * @return leadsType
         */
        public Integer getLeadsType() {
            return this.leadsType;
        }

        /**
         * @return operatorName
         */
        public String getOperatorName() {
            return this.operatorName;
        }

        /**
         * @return recommendReason
         */
        public String getRecommendReason() {
            return this.recommendReason;
        }

        public static final class Builder {
            private String assignedEmpId; 
            private String assignedEmpName; 
            private Long cid; 
            private String customerName; 
            private Long gmtCreate; 
            private Long gmtLastOperate; 
            private Long gmtProtectionEnd; 
            private Long id; 
            private String leadsName; 
            private Integer leadsStatus; 
            private String leadsTag; 
            private Integer leadsType; 
            private String operatorName; 
            private String recommendReason; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.assignedEmpId = model.assignedEmpId;
                this.assignedEmpName = model.assignedEmpName;
                this.cid = model.cid;
                this.customerName = model.customerName;
                this.gmtCreate = model.gmtCreate;
                this.gmtLastOperate = model.gmtLastOperate;
                this.gmtProtectionEnd = model.gmtProtectionEnd;
                this.id = model.id;
                this.leadsName = model.leadsName;
                this.leadsStatus = model.leadsStatus;
                this.leadsTag = model.leadsTag;
                this.leadsType = model.leadsType;
                this.operatorName = model.operatorName;
                this.recommendReason = model.recommendReason;
            } 

            /**
             * <p>The ID of the assigned employee.</p>
             * 
             * <strong>example:</strong>
             * <p>12231</p>
             */
            public Builder assignedEmpId(String assignedEmpId) {
                this.assignedEmpId = assignedEmpId;
                return this;
            }

            /**
             * <p>The name of the assigned employee.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder assignedEmpName(String assignedEmpName) {
                this.assignedEmpName = assignedEmpName;
                return this;
            }

            /**
             * <p>The customer CID.</p>
             */
            public Builder cid(Long cid) {
                this.cid = cid;
                return this;
            }

            /**
             * <p>The customer name.</p>
             * 
             * <strong>example:</strong>
             * <p>XXXX Co., Ltd</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The creation time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1556529050000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time of the last operation. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1556529050000</p>
             */
            public Builder gmtLastOperate(Long gmtLastOperate) {
                this.gmtLastOperate = gmtLastOperate;
                return this;
            }

            /**
             * <p>The end time of the protection period. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1556529050000</p>
             */
            public Builder gmtProtectionEnd(Long gmtProtectionEnd) {
                this.gmtProtectionEnd = gmtProtectionEnd;
                return this;
            }

            /**
             * <p>The lead ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1231</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The lead name.</p>
             * 
             * <strong>example:</strong>
             * <p>MaaS-Customers who called Qwen series models on Model Studio in the last 30 days-Enterprise</p>
             */
            public Builder leadsName(String leadsName) {
                this.leadsName = leadsName;
                return this;
            }

            /**
             * <p>The lead status. Valid values: 1: Pending. 2: Following up. 3: No interest. 4: Interested. 5: Expired.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder leadsStatus(Integer leadsStatus) {
                this.leadsStatus = leadsStatus;
                return this;
            }

            /**
             * <p>The lead tag.</p>
             * 
             * <strong>example:</strong>
             * <p>maas</p>
             */
            public Builder leadsTag(String leadsTag) {
                this.leadsTag = leadsTag;
                return this;
            }

            /**
             * <p>The lead type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder leadsType(Integer leadsType) {
                this.leadsType = leadsType;
                return this;
            }

            /**
             * <p>The name of the last operator.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder operatorName(String operatorName) {
                this.operatorName = operatorName;
                return this;
            }

            /**
             * <p>The recommendation reason.</p>
             * 
             * <strong>example:</strong>
             * <p>The customer is an unassociated enterprise in the public pool and has called Qwen series models on the Model Studio platform in the last 30 days. Follow up on the customer&quot;s MaaS-related requirements</p>
             */
            public Builder recommendReason(String recommendReason) {
                this.recommendReason = recommendReason;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
