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
 * {@link GetReleasedCustomerListResponseBody} extends {@link TeaModel}
 *
 * <p>GetReleasedCustomerListResponseBody</p>
 */
public class GetReleasedCustomerListResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetReleasedCustomerListResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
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

    public static GetReleasedCustomerListResponseBody create() {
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
        private String accessDeniedDetail; 
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetReleasedCustomerListResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The details of the RAM permission denial.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The result code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The paginated data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code. This parameter is returned when permission verification fails.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message.</p>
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
         * <p>2103a30617045934095083027d88c5</p>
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

        public GetReleasedCustomerListResponseBody build() {
            return new GetReleasedCustomerListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetReleasedCustomerListResponseBody} extends {@link TeaModel}
     *
     * <p>GetReleasedCustomerListResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActualReleaseDate")
        private Long actualReleaseDate;

        @com.aliyun.core.annotation.NameInMap("ActualReleaseReason")
        private Integer actualReleaseReason;

        @com.aliyun.core.annotation.NameInMap("AssociationTime")
        private Long associationTime;

        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CashBalance")
        private String cashBalance;

        @com.aliyun.core.annotation.NameInMap("CustomerAccount")
        private String customerAccount;

        @com.aliyun.core.annotation.NameInMap("CustomerClassification")
        private String customerClassification;

        @com.aliyun.core.annotation.NameInMap("CustomerPk")
        private Long customerPk;

        @com.aliyun.core.annotation.NameInMap("CustomerRebateType")
        private Integer customerRebateType;

        @com.aliyun.core.annotation.NameInMap("FollowUpAccountNames")
        private String followUpAccountNames;

        @com.aliyun.core.annotation.NameInMap("PaymentNotificationStatus")
        private Integer paymentNotificationStatus;

        @com.aliyun.core.annotation.NameInMap("PendingInvoiceAmount")
        private String pendingInvoiceAmount;

        @com.aliyun.core.annotation.NameInMap("RealName")
        private String realName;

        @com.aliyun.core.annotation.NameInMap("ReportType")
        private Integer reportType;

        private List(Builder builder) {
            this.actualReleaseDate = builder.actualReleaseDate;
            this.actualReleaseReason = builder.actualReleaseReason;
            this.associationTime = builder.associationTime;
            this.businessRelationType = builder.businessRelationType;
            this.cashBalance = builder.cashBalance;
            this.customerAccount = builder.customerAccount;
            this.customerClassification = builder.customerClassification;
            this.customerPk = builder.customerPk;
            this.customerRebateType = builder.customerRebateType;
            this.followUpAccountNames = builder.followUpAccountNames;
            this.paymentNotificationStatus = builder.paymentNotificationStatus;
            this.pendingInvoiceAmount = builder.pendingInvoiceAmount;
            this.realName = builder.realName;
            this.reportType = builder.reportType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return actualReleaseDate
         */
        public Long getActualReleaseDate() {
            return this.actualReleaseDate;
        }

        /**
         * @return actualReleaseReason
         */
        public Integer getActualReleaseReason() {
            return this.actualReleaseReason;
        }

        /**
         * @return associationTime
         */
        public Long getAssociationTime() {
            return this.associationTime;
        }

        /**
         * @return businessRelationType
         */
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        /**
         * @return cashBalance
         */
        public String getCashBalance() {
            return this.cashBalance;
        }

        /**
         * @return customerAccount
         */
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        /**
         * @return customerClassification
         */
        public String getCustomerClassification() {
            return this.customerClassification;
        }

        /**
         * @return customerPk
         */
        public Long getCustomerPk() {
            return this.customerPk;
        }

        /**
         * @return customerRebateType
         */
        public Integer getCustomerRebateType() {
            return this.customerRebateType;
        }

        /**
         * @return followUpAccountNames
         */
        public String getFollowUpAccountNames() {
            return this.followUpAccountNames;
        }

        /**
         * @return paymentNotificationStatus
         */
        public Integer getPaymentNotificationStatus() {
            return this.paymentNotificationStatus;
        }

        /**
         * @return pendingInvoiceAmount
         */
        public String getPendingInvoiceAmount() {
            return this.pendingInvoiceAmount;
        }

        /**
         * @return realName
         */
        public String getRealName() {
            return this.realName;
        }

        /**
         * @return reportType
         */
        public Integer getReportType() {
            return this.reportType;
        }

        public static final class Builder {
            private Long actualReleaseDate; 
            private Integer actualReleaseReason; 
            private Long associationTime; 
            private Integer businessRelationType; 
            private String cashBalance; 
            private String customerAccount; 
            private String customerClassification; 
            private Long customerPk; 
            private Integer customerRebateType; 
            private String followUpAccountNames; 
            private Integer paymentNotificationStatus; 
            private String pendingInvoiceAmount; 
            private String realName; 
            private Integer reportType; 

            private Builder() {
            } 

            private Builder(List model) {
                this.actualReleaseDate = model.actualReleaseDate;
                this.actualReleaseReason = model.actualReleaseReason;
                this.associationTime = model.associationTime;
                this.businessRelationType = model.businessRelationType;
                this.cashBalance = model.cashBalance;
                this.customerAccount = model.customerAccount;
                this.customerClassification = model.customerClassification;
                this.customerPk = model.customerPk;
                this.customerRebateType = model.customerRebateType;
                this.followUpAccountNames = model.followUpAccountNames;
                this.paymentNotificationStatus = model.paymentNotificationStatus;
                this.pendingInvoiceAmount = model.pendingInvoiceAmount;
                this.realName = model.realName;
                this.reportType = model.reportType;
            } 

            /**
             * <p>The actual release time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1741008566000</p>
             */
            public Builder actualReleaseDate(Long actualReleaseDate) {
                this.actualReleaseDate = actualReleaseDate;
                return this;
            }

            /**
             * <p>The actual release reason. Valid values:</p>
             * <ul>
             * <li>2: No consumption in 60 days.</li>
             * <li>3: No consumption in the last 12 months.</li>
             * <li>4: No consumption in 90 days.</li>
             * <li>5: Consumption did not reach 10,000 CNY within 12 months after association.</li>
             * <li>6: Distribution relationship unbound through a ticket.</li>
             * <li>7: Customer account closed.</li>
             * <li>10: MaaS association consumption did not meet the standard within 30 days.</li>
             * <li>11: MaaS association consumption did not meet the standard within 60 days.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder actualReleaseReason(Integer actualReleaseReason) {
                this.actualReleaseReason = actualReleaseReason;
                return this;
            }

            /**
             * <p>The association time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1727789348000</p>
             */
            public Builder associationTime(Long associationTime) {
                this.associationTime = associationTime;
                return this;
            }

            /**
             * <p>The account association type. Valid values:</p>
             * <ul>
             * <li>1: Cloud association.</li>
             * <li>2: MaaS association.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder businessRelationType(Integer businessRelationType) {
                this.businessRelationType = businessRelationType;
                return this;
            }

            /**
             * <p>The cash balance of the account. The value is a string with two decimal places.</p>
             * 
             * <strong>example:</strong>
             * <p>1000.00</p>
             */
            public Builder cashBalance(String cashBalance) {
                this.cashBalance = cashBalance;
                return this;
            }

            /**
             * <p>The customer account.</p>
             * 
             * <strong>example:</strong>
             * <p>test_123</p>
             */
            public Builder customerAccount(String customerAccount) {
                this.customerAccount = customerAccount;
                return this;
            }

            /**
             * <p>The customer classification at the time of release. Valid values:</p>
             * <ul>
             * <li>1: Domestic channel.</li>
             * <li>2: Partner customer.</li>
             * <li>3: Customer associated after public pool open registration.</li>
             * <li>4: International customer.</li>
             * <li>5: Domestic direct sales.</li>
             * <li>6: Telesales.</li>
             * <li>7: Other.</li>
             * <li>8: Public pool.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder customerClassification(String customerClassification) {
                this.customerClassification = customerClassification;
                return this;
            }

            /**
             * <p>The account ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder customerPk(Long customerPk) {
                this.customerPk = customerPk;
                return this;
            }

            /**
             * <p>The transaction mode. Valid values:</p>
             * <ul>
             * <li>1: Domestic agency.</li>
             * <li>2: Domestic payment on behalf.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder customerRebateType(Integer customerRebateType) {
                this.customerRebateType = customerRebateType;
                return this;
            }

            /**
             * <p>The snapshot of the follow-up employee accounts. Multiple accounts are separated by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678,87654321</p>
             */
            public Builder followUpAccountNames(String followUpAccountNames) {
                this.followUpAccountNames = followUpAccountNames;
                return this;
            }

            /**
             * <p>The payment delegation notification status. This parameter is empty for MaaS associations. Valid values:</p>
             * <ul>
             * <li>0: Not pushed.</li>
             * <li>1: Pending effectiveness.</li>
             * <li>2: Effective.</li>
             * <li>3: Voided.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder paymentNotificationStatus(Integer paymentNotificationStatus) {
                this.paymentNotificationStatus = paymentNotificationStatus;
                return this;
            }

            /**
             * <p>The pending invoice amount. The value is a string with two decimal places.</p>
             * 
             * <strong>example:</strong>
             * <p>1000.00</p>
             */
            public Builder pendingInvoiceAmount(String pendingInvoiceAmount) {
                this.pendingInvoiceAmount = pendingInvoiceAmount;
                return this;
            }

            /**
             * <p>The real-name verification name.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder realName(String realName) {
                this.realName = realName;
                return this;
            }

            /**
             * <p>The report type. Valid values:</p>
             * <ul>
             * <li>1: Purely new customer.</li>
             * <li>2: Public pool without consumption.</li>
             * <li>3: Opportunity report.</li>
             * <li>4: Public pool with consumption.
             * For MaaS associations, valid values are 1 (Purely new customer) and 2 (Existing account customer).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder reportType(Integer reportType) {
                this.reportType = reportType;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetReleasedCustomerListResponseBody} extends {@link TeaModel}
     *
     * <p>GetReleasedCustomerListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("List")
        private java.util.List<List> list;

        @com.aliyun.core.annotation.NameInMap("PageNum")
        private Integer pageNum;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        @com.aliyun.core.annotation.NameInMap("TotalPages")
        private Integer totalPages;

        private Data(Builder builder) {
            this.list = builder.list;
            this.pageNum = builder.pageNum;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
            this.totalPages = builder.totalPages;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return list
         */
        public java.util.List<List> getList() {
            return this.list;
        }

        /**
         * @return pageNum
         */
        public Integer getPageNum() {
            return this.pageNum;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        /**
         * @return totalPages
         */
        public Integer getTotalPages() {
            return this.totalPages;
        }

        public static final class Builder {
            private java.util.List<List> list; 
            private Integer pageNum; 
            private Integer pageSize; 
            private Long total; 
            private Integer totalPages; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.list = model.list;
                this.pageNum = model.pageNum;
                this.pageSize = model.pageSize;
                this.total = model.total;
                this.totalPages = model.totalPages;
            } 

            /**
             * <p>The list of records.</p>
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * <p>The page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNum(Integer pageNum) {
                this.pageNum = pageNum;
                return this;
            }

            /**
             * <p>The number of records per page.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            /**
             * <p>The total number of pages.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder totalPages(Integer totalPages) {
                this.totalPages = totalPages;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
