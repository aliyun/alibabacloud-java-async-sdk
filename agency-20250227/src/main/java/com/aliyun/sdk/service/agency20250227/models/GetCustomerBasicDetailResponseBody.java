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
 * {@link GetCustomerBasicDetailResponseBody} extends {@link TeaModel}
 *
 * <p>GetCustomerBasicDetailResponseBody</p>
 */
public class GetCustomerBasicDetailResponseBody extends TeaModel {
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

    private GetCustomerBasicDetailResponseBody(Builder builder) {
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

    public static GetCustomerBasicDetailResponseBody create() {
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

        private Builder(GetCustomerBasicDetailResponseBody model) {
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
         * <p>The basic details of the customer.</p>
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

        public GetCustomerBasicDetailResponseBody build() {
            return new GetCustomerBasicDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCustomerBasicDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetCustomerBasicDetailResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssociationTime")
        private Long associationTime;

        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CustomerAccount")
        private String customerAccount;

        @com.aliyun.core.annotation.NameInMap("CustomerClassification")
        private String customerClassification;

        @com.aliyun.core.annotation.NameInMap("CustomerPk")
        private Long customerPk;

        @com.aliyun.core.annotation.NameInMap("CustomerRebateType")
        private Integer customerRebateType;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("GlobalConsumptionTag")
        private String globalConsumptionTag;

        @com.aliyun.core.annotation.NameInMap("MaasConsumptionTag")
        private String maasConsumptionTag;

        @com.aliyun.core.annotation.NameInMap("PaymentNotificationStatus")
        private Integer paymentNotificationStatus;

        @com.aliyun.core.annotation.NameInMap("Phone")
        private String phone;

        @com.aliyun.core.annotation.NameInMap("RealName")
        private String realName;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("ReportType")
        private Integer reportType;

        private Data(Builder builder) {
            this.associationTime = builder.associationTime;
            this.businessRelationType = builder.businessRelationType;
            this.customerAccount = builder.customerAccount;
            this.customerClassification = builder.customerClassification;
            this.customerPk = builder.customerPk;
            this.customerRebateType = builder.customerRebateType;
            this.email = builder.email;
            this.globalConsumptionTag = builder.globalConsumptionTag;
            this.maasConsumptionTag = builder.maasConsumptionTag;
            this.paymentNotificationStatus = builder.paymentNotificationStatus;
            this.phone = builder.phone;
            this.realName = builder.realName;
            this.remark = builder.remark;
            this.reportType = builder.reportType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return globalConsumptionTag
         */
        public String getGlobalConsumptionTag() {
            return this.globalConsumptionTag;
        }

        /**
         * @return maasConsumptionTag
         */
        public String getMaasConsumptionTag() {
            return this.maasConsumptionTag;
        }

        /**
         * @return paymentNotificationStatus
         */
        public Integer getPaymentNotificationStatus() {
            return this.paymentNotificationStatus;
        }

        /**
         * @return phone
         */
        public String getPhone() {
            return this.phone;
        }

        /**
         * @return realName
         */
        public String getRealName() {
            return this.realName;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return reportType
         */
        public Integer getReportType() {
            return this.reportType;
        }

        public static final class Builder {
            private Long associationTime; 
            private Integer businessRelationType; 
            private String customerAccount; 
            private String customerClassification; 
            private Long customerPk; 
            private Integer customerRebateType; 
            private String email; 
            private String globalConsumptionTag; 
            private String maasConsumptionTag; 
            private Integer paymentNotificationStatus; 
            private String phone; 
            private String realName; 
            private String remark; 
            private Integer reportType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.associationTime = model.associationTime;
                this.businessRelationType = model.businessRelationType;
                this.customerAccount = model.customerAccount;
                this.customerClassification = model.customerClassification;
                this.customerPk = model.customerPk;
                this.customerRebateType = model.customerRebateType;
                this.email = model.email;
                this.globalConsumptionTag = model.globalConsumptionTag;
                this.maasConsumptionTag = model.maasConsumptionTag;
                this.paymentNotificationStatus = model.paymentNotificationStatus;
                this.phone = model.phone;
                this.realName = model.realName;
                this.remark = model.remark;
                this.reportType = model.reportType;
            } 

            /**
             * <p>The association date. The value is a millisecond timestamp and is returned only for strong associations.</p>
             * 
             * <strong>example:</strong>
             * <p>1727789348000</p>
             */
            public Builder associationTime(Long associationTime) {
                this.associationTime = associationTime;
                return this;
            }

            /**
             * <p>The account association type. Valid values: 1: Cloud association. 2: MaaS association.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder businessRelationType(Integer businessRelationType) {
                this.businessRelationType = businessRelationType;
                return this;
            }

            /**
             * <p>The logon name.</p>
             * 
             * <strong>example:</strong>
             * <p>test_123</p>
             */
            public Builder customerAccount(String customerAccount) {
                this.customerAccount = customerAccount;
                return this;
            }

            /**
             * <p>The customer classification. Valid values: 1: Domestic channel. 2: Partner customer. 3: Customer associated after public pool open reporting. 4: International customer. 5: Domestic direct sales. 6: Telesales. 7: Other. 8: Public pool.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder customerClassification(String customerClassification) {
                this.customerClassification = customerClassification;
                return this;
            }

            /**
             * <p>The account ID (customer UID).</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder customerPk(Long customerPk) {
                this.customerPk = customerPk;
                return this;
            }

            /**
             * <p>The transaction mode. Valid values: 1: Domestic agency. 2: Domestic payment delegation. This parameter is returned only for strong associations.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder customerRebateType(Integer customerRebateType) {
                this.customerRebateType = customerRebateType;
                return this;
            }

            /**
             * <p>The email address. This parameter is returned only when the association is strong and the account has a value.</p>
             * 
             * <strong>example:</strong>
             * <p>test****@example.com</p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The global consumption tag. Valid values: Top customer, Key customer, Mid-tier customer, and Other customer. This parameter is returned only for cloud associations.</p>
             * 
             * <strong>example:</strong>
             * <p>Top customer</p>
             */
            public Builder globalConsumptionTag(String globalConsumptionTag) {
                this.globalConsumptionTag = globalConsumptionTag;
                return this;
            }

            /**
             * <p>The MaaS consumption tag. Valid values: MaaS key customer and MaaS other customer. This parameter is returned only for MaaS associations.</p>
             * 
             * <strong>example:</strong>
             * <p>MaaS key customer</p>
             */
            public Builder maasConsumptionTag(String maasConsumptionTag) {
                this.maasConsumptionTag = maasConsumptionTag;
                return this;
            }

            /**
             * <p>The payment delegation notification status. Valid values: 0: Not pushed. 1: Pending effectiveness. 2: Effective. 3: Voided. This parameter is returned only for cloud associations.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder paymentNotificationStatus(Integer paymentNotificationStatus) {
                this.paymentNotificationStatus = paymentNotificationStatus;
                return this;
            }

            /**
             * <p>The secure phone number. This parameter is returned only when the association is strong and the account has a value.</p>
             * 
             * <strong>example:</strong>
             * <p>138****0000</p>
             */
            public Builder phone(String phone) {
                this.phone = phone;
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
             * <p>The remark. This field is not exposed externally.</p>
             * 
             * <strong>example:</strong>
             * <p>Key follow-up customer</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The report type. Valid values for cloud association: 1: Purely new. 2: Public pool without consumption. 3: Opportunity report. 4: Public pool with consumption. Valid values for MaaS association: 1: Purely new. 2: Existing account customer.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder reportType(Integer reportType) {
                this.reportType = reportType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
