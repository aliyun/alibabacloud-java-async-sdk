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
 * {@link GetCustomerReportListResponseBody} extends {@link TeaModel}
 *
 * <p>GetCustomerReportListResponseBody</p>
 */
public class GetCustomerReportListResponseBody extends TeaModel {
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

    private GetCustomerReportListResponseBody(Builder builder) {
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

    public static GetCustomerReportListResponseBody create() {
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

        private Builder(GetCustomerReportListResponseBody model) {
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

        public GetCustomerReportListResponseBody build() {
            return new GetCustomerReportListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCustomerReportListResponseBody} extends {@link TeaModel}
     *
     * <p>GetCustomerReportListResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplyType")
        private Integer applyType;

        @com.aliyun.core.annotation.NameInMap("AssociationTime")
        private Long associationTime;

        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CustomerAccount")
        private String customerAccount;

        @com.aliyun.core.annotation.NameInMap("CustomerPk")
        private Long customerPk;

        @com.aliyun.core.annotation.NameInMap("Phone")
        private String phone;

        @com.aliyun.core.annotation.NameInMap("RealName")
        private String realName;

        @com.aliyun.core.annotation.NameInMap("RecordId")
        private Long recordId;

        @com.aliyun.core.annotation.NameInMap("RegistrationTime")
        private Long registrationTime;

        @com.aliyun.core.annotation.NameInMap("ReportInvalidTime")
        private Long reportInvalidTime;

        @com.aliyun.core.annotation.NameInMap("ReportName")
        private String reportName;

        @com.aliyun.core.annotation.NameInMap("ReportStatus")
        private Integer reportStatus;

        @com.aliyun.core.annotation.NameInMap("ReportTime")
        private Long reportTime;

        @com.aliyun.core.annotation.NameInMap("SceneType")
        private Integer sceneType;

        @com.aliyun.core.annotation.NameInMap("SubmittedByAccount")
        private String submittedByAccount;

        @com.aliyun.core.annotation.NameInMap("SubmittedByName")
        private String submittedByName;

        private List(Builder builder) {
            this.applyType = builder.applyType;
            this.associationTime = builder.associationTime;
            this.businessRelationType = builder.businessRelationType;
            this.customerAccount = builder.customerAccount;
            this.customerPk = builder.customerPk;
            this.phone = builder.phone;
            this.realName = builder.realName;
            this.recordId = builder.recordId;
            this.registrationTime = builder.registrationTime;
            this.reportInvalidTime = builder.reportInvalidTime;
            this.reportName = builder.reportName;
            this.reportStatus = builder.reportStatus;
            this.reportTime = builder.reportTime;
            this.sceneType = builder.sceneType;
            this.submittedByAccount = builder.submittedByAccount;
            this.submittedByName = builder.submittedByName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return applyType
         */
        public Integer getApplyType() {
            return this.applyType;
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
         * @return customerPk
         */
        public Long getCustomerPk() {
            return this.customerPk;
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
         * @return recordId
         */
        public Long getRecordId() {
            return this.recordId;
        }

        /**
         * @return registrationTime
         */
        public Long getRegistrationTime() {
            return this.registrationTime;
        }

        /**
         * @return reportInvalidTime
         */
        public Long getReportInvalidTime() {
            return this.reportInvalidTime;
        }

        /**
         * @return reportName
         */
        public String getReportName() {
            return this.reportName;
        }

        /**
         * @return reportStatus
         */
        public Integer getReportStatus() {
            return this.reportStatus;
        }

        /**
         * @return reportTime
         */
        public Long getReportTime() {
            return this.reportTime;
        }

        /**
         * @return sceneType
         */
        public Integer getSceneType() {
            return this.sceneType;
        }

        /**
         * @return submittedByAccount
         */
        public String getSubmittedByAccount() {
            return this.submittedByAccount;
        }

        /**
         * @return submittedByName
         */
        public String getSubmittedByName() {
            return this.submittedByName;
        }

        public static final class Builder {
            private Integer applyType; 
            private Long associationTime; 
            private Integer businessRelationType; 
            private String customerAccount; 
            private Long customerPk; 
            private String phone; 
            private String realName; 
            private Long recordId; 
            private Long registrationTime; 
            private Long reportInvalidTime; 
            private String reportName; 
            private Integer reportStatus; 
            private Long reportTime; 
            private Integer sceneType; 
            private String submittedByAccount; 
            private String submittedByName; 

            private Builder() {
            } 

            private Builder(List model) {
                this.applyType = model.applyType;
                this.associationTime = model.associationTime;
                this.businessRelationType = model.businessRelationType;
                this.customerAccount = model.customerAccount;
                this.customerPk = model.customerPk;
                this.phone = model.phone;
                this.realName = model.realName;
                this.recordId = model.recordId;
                this.registrationTime = model.registrationTime;
                this.reportInvalidTime = model.reportInvalidTime;
                this.reportName = model.reportName;
                this.reportStatus = model.reportStatus;
                this.reportTime = model.reportTime;
                this.sceneType = model.sceneType;
                this.submittedByAccount = model.submittedByAccount;
                this.submittedByName = model.submittedByName;
            } 

            /**
             * <p>The application type. Valid values:</p>
             * <ul>
             * <li>1: Customer registration.</li>
             * <li>2: Multi-account association.</li>
             * <li>3: QR code registration.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder applyType(Integer applyType) {
                this.applyType = applyType;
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
             * <li>3: Cloud and MaaS association.</li>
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
             * <p>The phone number used for filing.</p>
             * 
             * <strong>example:</strong>
             * <p>138****0000</p>
             */
            public Builder phone(String phone) {
                this.phone = phone;
                return this;
            }

            /**
             * <p>The name used for real-name verification.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder realName(String realName) {
                this.realName = realName;
                return this;
            }

            /**
             * <p>The ID of the filing record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder recordId(Long recordId) {
                this.recordId = recordId;
                return this;
            }

            /**
             * <p>The registration time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1727789348000</p>
             */
            public Builder registrationTime(Long registrationTime) {
                this.registrationTime = registrationTime;
                return this;
            }

            /**
             * <p>The expiration time of the filing. The value is a millisecond timestamp. This parameter is empty for associated records.</p>
             * 
             * <strong>example:</strong>
             * <p>1741008566000</p>
             */
            public Builder reportInvalidTime(Long reportInvalidTime) {
                this.reportInvalidTime = reportInvalidTime;
                return this;
            }

            /**
             * <p>The name of the registration.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San customer registration</p>
             */
            public Builder reportName(String reportName) {
                this.reportName = reportName;
                return this;
            }

            /**
             * <p>The registration status. Valid values:</p>
             * <ul>
             * <li>1: Applied.</li>
             * <li>2: Invalidated.</li>
             * <li>3: Associated.</li>
             * <li>4: Registered.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder reportStatus(Integer reportStatus) {
                this.reportStatus = reportStatus;
                return this;
            }

            /**
             * <p>The filing time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1727789348000</p>
             */
            public Builder reportTime(Long reportTime) {
                this.reportTime = reportTime;
                return this;
            }

            /**
             * <p>The registration type. Valid values:</p>
             * <ul>
             * <li>1: Purely new (for cloud association or MaaS association).</li>
             * <li>2: Public pool without consumption (for cloud association) or customer with an existing account (for MaaS association).</li>
             * <li>3: Public pool with consumption (for cloud association).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sceneType(Integer sceneType) {
                this.sceneType = sceneType;
                return this;
            }

            /**
             * <p>The account of the submitter. This is the logon name of the Alibaba Cloud account or the RAM user account.</p>
             * 
             * <strong>example:</strong>
             * <p>test_123</p>
             */
            public Builder submittedByAccount(String submittedByAccount) {
                this.submittedByAccount = submittedByAccount;
                return this;
            }

            /**
             * <p>The name of the submitter. This is the name of the RAM user. This parameter is empty if the submission is made by using the partner&quot;s Alibaba Cloud account.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder submittedByName(String submittedByName) {
                this.submittedByName = submittedByName;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCustomerReportListResponseBody} extends {@link TeaModel}
     *
     * <p>GetCustomerReportListResponseBody</p>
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
             * <p>10</p>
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
             * <p>10</p>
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
