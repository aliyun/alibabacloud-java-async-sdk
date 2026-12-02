// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QuerySmsSignListResponseBody} extends {@link TeaModel}
 *
 * <p>QuerySmsSignListResponseBody</p>
 */
public class QuerySmsSignListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SmsSignList")
    private java.util.List<SmsSignList> smsSignList;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private QuerySmsSignListResponseBody(Builder builder) {
        this.code = builder.code;
        this.currentPage = builder.currentPage;
        this.message = builder.message;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.smsSignList = builder.smsSignList;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySmsSignListResponseBody create() {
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
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return smsSignList
     */
    public java.util.List<SmsSignList> getSmsSignList() {
        return this.smsSignList;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private Integer currentPage; 
        private String message; 
        private Integer pageSize; 
        private String requestId; 
        private java.util.List<SmsSignList> smsSignList; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(QuerySmsSignListResponseBody model) {
            this.code = model.code;
            this.currentPage = model.currentPage;
            this.message = model.message;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.smsSignList = model.smsSignList;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The request status code. Valid values:</p>
         * <ul>
         * <li><p>OK: The request was successful.</p>
         * </li>
         * <li><p>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">Error codes</a>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The current page number. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The description of the status code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The number of signatures displayed per page. Default value: <strong>10</strong>. Valid values: <strong>1 to 50</strong>.</p>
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
         * <p>F655A8D5-B967-440B-8683-DAD6FF8DE990</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The result list.</p>
         */
        public Builder smsSignList(java.util.List<SmsSignList> smsSignList) {
            this.smsSignList = smsSignList;
            return this;
        }

        /**
         * <p>The total number of signatures.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public QuerySmsSignListResponseBody build() {
            return new QuerySmsSignListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QuerySmsSignListResponseBody} extends {@link TeaModel}
     *
     * <p>QuerySmsSignListResponseBody</p>
     */
    public static class Reason extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RejectDate")
        private String rejectDate;

        @com.aliyun.core.annotation.NameInMap("RejectInfo")
        private String rejectInfo;

        @com.aliyun.core.annotation.NameInMap("RejectSubInfo")
        private String rejectSubInfo;

        private Reason(Builder builder) {
            this.rejectDate = builder.rejectDate;
            this.rejectInfo = builder.rejectInfo;
            this.rejectSubInfo = builder.rejectSubInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Reason create() {
            return builder().build();
        }

        /**
         * @return rejectDate
         */
        public String getRejectDate() {
            return this.rejectDate;
        }

        /**
         * @return rejectInfo
         */
        public String getRejectInfo() {
            return this.rejectInfo;
        }

        /**
         * @return rejectSubInfo
         */
        public String getRejectSubInfo() {
            return this.rejectSubInfo;
        }

        public static final class Builder {
            private String rejectDate; 
            private String rejectInfo; 
            private String rejectSubInfo; 

            private Builder() {
            } 

            private Builder(Reason model) {
                this.rejectDate = model.rejectDate;
                this.rejectInfo = model.rejectInfo;
                this.rejectSubInfo = model.rejectSubInfo;
            } 

            /**
             * <p>The time when the signature was rejected, in the format of yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-06-04 13:35:10</p>
             */
            public Builder rejectDate(String rejectDate) {
                this.rejectDate = rejectDate;
                return this;
            }

            /**
             * <p>The reason for the rejection.</p>
             * 
             * <strong>example:</strong>
             * <p>The file cannot prove the authenticity of the information. Upload a new file.</p>
             */
            public Builder rejectInfo(String rejectInfo) {
                this.rejectInfo = rejectInfo;
                return this;
            }

            /**
             * <p>The remarks for the rejection.</p>
             * 
             * <strong>example:</strong>
             * <p>The file cannot prove the authenticity of the information. Upload a new file.</p>
             */
            public Builder rejectSubInfo(String rejectSubInfo) {
                this.rejectSubInfo = rejectSubInfo;
                return this;
            }

            public Reason build() {
                return new Reason(this);
            } 

        } 

    }
    /**
     * 
     * {@link QuerySmsSignListResponseBody} extends {@link TeaModel}
     *
     * <p>QuerySmsSignListResponseBody</p>
     */
    public static class SmsSignList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppIcpRecordId")
        private Long appIcpRecordId;

        @com.aliyun.core.annotation.NameInMap("AuditStatus")
        private String auditStatus;

        @com.aliyun.core.annotation.NameInMap("AuthorizationLetterId")
        private Long authorizationLetterId;

        @com.aliyun.core.annotation.NameInMap("BusinessType")
        private String businessType;

        @com.aliyun.core.annotation.NameInMap("CreateDate")
        private String createDate;

        @com.aliyun.core.annotation.NameInMap("OrderId")
        private String orderId;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private Reason reason;

        @com.aliyun.core.annotation.NameInMap("SignName")
        private String signName;

        @com.aliyun.core.annotation.NameInMap("TrademarkId")
        private Long trademarkId;

        @com.aliyun.core.annotation.NameInMap("authorizationLetterAuditPass")
        private Boolean authorizationLetterAuditPass;

        private SmsSignList(Builder builder) {
            this.appIcpRecordId = builder.appIcpRecordId;
            this.auditStatus = builder.auditStatus;
            this.authorizationLetterId = builder.authorizationLetterId;
            this.businessType = builder.businessType;
            this.createDate = builder.createDate;
            this.orderId = builder.orderId;
            this.reason = builder.reason;
            this.signName = builder.signName;
            this.trademarkId = builder.trademarkId;
            this.authorizationLetterAuditPass = builder.authorizationLetterAuditPass;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SmsSignList create() {
            return builder().build();
        }

        /**
         * @return appIcpRecordId
         */
        public Long getAppIcpRecordId() {
            return this.appIcpRecordId;
        }

        /**
         * @return auditStatus
         */
        public String getAuditStatus() {
            return this.auditStatus;
        }

        /**
         * @return authorizationLetterId
         */
        public Long getAuthorizationLetterId() {
            return this.authorizationLetterId;
        }

        /**
         * @return businessType
         */
        public String getBusinessType() {
            return this.businessType;
        }

        /**
         * @return createDate
         */
        public String getCreateDate() {
            return this.createDate;
        }

        /**
         * @return orderId
         */
        public String getOrderId() {
            return this.orderId;
        }

        /**
         * @return reason
         */
        public Reason getReason() {
            return this.reason;
        }

        /**
         * @return signName
         */
        public String getSignName() {
            return this.signName;
        }

        /**
         * @return trademarkId
         */
        public Long getTrademarkId() {
            return this.trademarkId;
        }

        /**
         * @return authorizationLetterAuditPass
         */
        public Boolean getAuthorizationLetterAuditPass() {
            return this.authorizationLetterAuditPass;
        }

        public static final class Builder {
            private Long appIcpRecordId; 
            private String auditStatus; 
            private Long authorizationLetterId; 
            private String businessType; 
            private String createDate; 
            private String orderId; 
            private Reason reason; 
            private String signName; 
            private Long trademarkId; 
            private Boolean authorizationLetterAuditPass; 

            private Builder() {
            } 

            private Builder(SmsSignList model) {
                this.appIcpRecordId = model.appIcpRecordId;
                this.auditStatus = model.auditStatus;
                this.authorizationLetterId = model.authorizationLetterId;
                this.businessType = model.businessType;
                this.createDate = model.createDate;
                this.orderId = model.orderId;
                this.reason = model.reason;
                this.signName = model.signName;
                this.trademarkId = model.trademarkId;
                this.authorizationLetterAuditPass = model.authorizationLetterAuditPass;
            } 

            /**
             * <p>The ID of the APP-ICP filing entity.</p>
             * 
             * <strong>example:</strong>
             * <p>1000001***123</p>
             */
            public Builder appIcpRecordId(Long appIcpRecordId) {
                this.appIcpRecordId = appIcpRecordId;
                return this;
            }

            /**
             * <p>The signature approval status. Valid values:</p>
             * <ul>
             * <li><p><strong>AUDIT_STATE_INIT</strong>: Under review.</p>
             * </li>
             * <li><p><strong>AUDIT_STATE_PASS</strong>: Approved.</p>
             * </li>
             * <li><p><strong>AUDIT_STATE_NOT_PASS</strong>: Rejected. Check the Reason response parameter for the rejection reason.</p>
             * </li>
             * <li><p><strong>AUDIT_STATE_CANCEL</strong>: Review canceled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AUDIT_STATE_NOT_PASS</p>
             */
            public Builder auditStatus(String auditStatus) {
                this.auditStatus = auditStatus;
                return this;
            }

            /**
             * <p>The ID of the authorization letter.</p>
             * 
             * <strong>example:</strong>
             * <p>1000********1234</p>
             */
            public Builder authorizationLetterId(Long authorizationLetterId) {
                this.authorizationLetterId = authorizationLetterId;
                return this;
            }

            /**
             * <p>The signature scenario type. Valid values:</p>
             * <ul>
             * <li><p>Verification code type.</p>
             * </li>
             * <li><p>General type.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Verification code type.</p>
             */
            public Builder businessType(String businessType) {
                this.businessType = businessType;
                return this;
            }

            /**
             * <p>The date and time when the SMS signature was created, in the format of yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-06-04 11:42:17</p>
             */
            public Builder createDate(String createDate) {
                this.createDate = createDate;
                return this;
            }

            /**
             * <p>The ticket number.</p>
             * <p>Reviewers use this parameter when querying reviews. Provide this ticket number if you need to expedite the review.</p>
             * 
             * <strong>example:</strong>
             * <p>2005098****</p>
             */
            public Builder orderId(String orderId) {
                this.orderId = orderId;
                return this;
            }

            /**
             * <p>The review remarks.</p>
             * <ul>
             * <li><p>If the review status is <strong>Approved</strong> or <strong>Under review</strong>, the Reason parameter displays &quot;No review remarks&quot;.</p>
             * </li>
             * <li><p>If the review status is <strong>Rejected</strong>, the Reason parameter displays the specific reason for rejection.</p>
             * </li>
             * </ul>
             */
            public Builder reason(Reason reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The signature name.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud.</p>
             */
            public Builder signName(String signName) {
                this.signName = signName;
                return this;
            }

            /**
             * <p>The ID of the trademark entity.</p>
             * 
             * <strong>example:</strong>
             * <p>1000009081***</p>
             */
            public Builder trademarkId(Long trademarkId) {
                this.trademarkId = trademarkId;
                return this;
            }

            /**
             * <p>The review status of the authorization letter. Valid values:</p>
             * <ul>
             * <li>true: Approved.</li>
             * <li>false: Not approved (includes all statuses other than approved).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder authorizationLetterAuditPass(Boolean authorizationLetterAuditPass) {
                this.authorizationLetterAuditPass = authorizationLetterAuditPass;
                return this;
            }

            public SmsSignList build() {
                return new SmsSignList(this);
            } 

        } 

    }
}
