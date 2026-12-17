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
 * {@link IntelligenceDetailResponseBody} extends {@link TeaModel}
 *
 * <p>IntelligenceDetailResponseBody</p>
 */
public class IntelligenceDetailResponseBody extends TeaModel {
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

    private IntelligenceDetailResponseBody(Builder builder) {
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

    public static IntelligenceDetailResponseBody create() {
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

        private Builder(IntelligenceDetailResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the access denial when the RAM user lacks the required permissions.</p>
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
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9C14ADFE-DF0A-54D4-8BD5-45D0839246B4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public IntelligenceDetailResponseBody build() {
            return new IntelligenceDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link IntelligenceDetailResponseBody} extends {@link TeaModel}
     *
     * <p>IntelligenceDetailResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountName")
        private String accountName;

        @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
        private Integer businessRelationType;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("EmployeeAccountName")
        private String employeeAccountName;

        @com.aliyun.core.annotation.NameInMap("FeedbackInfo")
        private String feedbackInfo;

        @com.aliyun.core.annotation.NameInMap("FeedbackOperator")
        private String feedbackOperator;

        @com.aliyun.core.annotation.NameInMap("FeedbackStatus")
        private String feedbackStatus;

        @com.aliyun.core.annotation.NameInMap("FeedbackTime")
        private String feedbackTime;

        @com.aliyun.core.annotation.NameInMap("FollowDays")
        private Integer followDays;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private Long groupId;

        @com.aliyun.core.annotation.NameInMap("GroupStatus")
        private Integer groupStatus;

        @com.aliyun.core.annotation.NameInMap("IntelligenceCount")
        private Integer intelligenceCount;

        @com.aliyun.core.annotation.NameInMap("LatestIntelligenceTime")
        private String latestIntelligenceTime;

        @com.aliyun.core.annotation.NameInMap("OpportunityId")
        private String opportunityId;

        @com.aliyun.core.annotation.NameInMap("OpportunityName")
        private String opportunityName;

        @com.aliyun.core.annotation.NameInMap("PartnerPk")
        private Long partnerPk;

        @com.aliyun.core.annotation.NameInMap("Uid")
        private Long uid;

        private Data(Builder builder) {
            this.accountName = builder.accountName;
            this.businessRelationType = builder.businessRelationType;
            this.customerName = builder.customerName;
            this.employeeAccountName = builder.employeeAccountName;
            this.feedbackInfo = builder.feedbackInfo;
            this.feedbackOperator = builder.feedbackOperator;
            this.feedbackStatus = builder.feedbackStatus;
            this.feedbackTime = builder.feedbackTime;
            this.followDays = builder.followDays;
            this.gmtCreate = builder.gmtCreate;
            this.groupId = builder.groupId;
            this.groupStatus = builder.groupStatus;
            this.intelligenceCount = builder.intelligenceCount;
            this.latestIntelligenceTime = builder.latestIntelligenceTime;
            this.opportunityId = builder.opportunityId;
            this.opportunityName = builder.opportunityName;
            this.partnerPk = builder.partnerPk;
            this.uid = builder.uid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accountName
         */
        public String getAccountName() {
            return this.accountName;
        }

        /**
         * @return businessRelationType
         */
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        /**
         * @return customerName
         */
        public String getCustomerName() {
            return this.customerName;
        }

        /**
         * @return employeeAccountName
         */
        public String getEmployeeAccountName() {
            return this.employeeAccountName;
        }

        /**
         * @return feedbackInfo
         */
        public String getFeedbackInfo() {
            return this.feedbackInfo;
        }

        /**
         * @return feedbackOperator
         */
        public String getFeedbackOperator() {
            return this.feedbackOperator;
        }

        /**
         * @return feedbackStatus
         */
        public String getFeedbackStatus() {
            return this.feedbackStatus;
        }

        /**
         * @return feedbackTime
         */
        public String getFeedbackTime() {
            return this.feedbackTime;
        }

        /**
         * @return followDays
         */
        public Integer getFollowDays() {
            return this.followDays;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return groupId
         */
        public Long getGroupId() {
            return this.groupId;
        }

        /**
         * @return groupStatus
         */
        public Integer getGroupStatus() {
            return this.groupStatus;
        }

        /**
         * @return intelligenceCount
         */
        public Integer getIntelligenceCount() {
            return this.intelligenceCount;
        }

        /**
         * @return latestIntelligenceTime
         */
        public String getLatestIntelligenceTime() {
            return this.latestIntelligenceTime;
        }

        /**
         * @return opportunityId
         */
        public String getOpportunityId() {
            return this.opportunityId;
        }

        /**
         * @return opportunityName
         */
        public String getOpportunityName() {
            return this.opportunityName;
        }

        /**
         * @return partnerPk
         */
        public Long getPartnerPk() {
            return this.partnerPk;
        }

        /**
         * @return uid
         */
        public Long getUid() {
            return this.uid;
        }

        public static final class Builder {
            private String accountName; 
            private Integer businessRelationType; 
            private String customerName; 
            private String employeeAccountName; 
            private String feedbackInfo; 
            private String feedbackOperator; 
            private String feedbackStatus; 
            private String feedbackTime; 
            private Integer followDays; 
            private String gmtCreate; 
            private Long groupId; 
            private Integer groupStatus; 
            private Integer intelligenceCount; 
            private String latestIntelligenceTime; 
            private String opportunityId; 
            private String opportunityName; 
            private Long partnerPk; 
            private Long uid; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accountName = model.accountName;
                this.businessRelationType = model.businessRelationType;
                this.customerName = model.customerName;
                this.employeeAccountName = model.employeeAccountName;
                this.feedbackInfo = model.feedbackInfo;
                this.feedbackOperator = model.feedbackOperator;
                this.feedbackStatus = model.feedbackStatus;
                this.feedbackTime = model.feedbackTime;
                this.followDays = model.followDays;
                this.gmtCreate = model.gmtCreate;
                this.groupId = model.groupId;
                this.groupStatus = model.groupStatus;
                this.intelligenceCount = model.intelligenceCount;
                this.latestIntelligenceTime = model.latestIntelligenceTime;
                this.opportunityId = model.opportunityId;
                this.opportunityName = model.opportunityName;
                this.partnerPk = model.partnerPk;
                this.uid = model.uid;
            } 

            /**
             * <p>The Alibaba Cloud logon name of the customer that corresponds to the UID.</p>
             * 
             * <strong>example:</strong>
             * <p>admin</p>
             */
            public Builder accountName(String accountName) {
                this.accountName = accountName;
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
             * <p>The name of the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>XXXX Co., Ltd</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The names of the employees following up. Multiple names are separated by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder employeeAccountName(String employeeAccountName) {
                this.employeeAccountName = employeeAccountName;
                return this;
            }

            /**
             * <p>The latest feedback information.</p>
             * 
             * <strong>example:</strong>
             * <p>Contacted the customer. The customer is interested. An order has been placed</p>
             */
            public Builder feedbackInfo(String feedbackInfo) {
                this.feedbackInfo = feedbackInfo;
                return this;
            }

            /**
             * <p>The operator who provided the most recent feedback.</p>
             * 
             * <strong>example:</strong>
             * <p>abc</p>
             */
            public Builder feedbackOperator(String feedbackOperator) {
                this.feedbackOperator = feedbackOperator;
                return this;
            }

            /**
             * <p>The feedback status.</p>
             */
            public Builder feedbackStatus(String feedbackStatus) {
                this.feedbackStatus = feedbackStatus;
                return this;
            }

            /**
             * <p>The time of the first feedback.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-07 10:27:46</p>
             */
            public Builder feedbackTime(String feedbackTime) {
                this.feedbackTime = feedbackTime;
                return this;
            }

            /**
             * <p>The follow-up duration in working days. This value is calculated only when GroupStatus is 2. Otherwise, the value is null.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder followDays(Integer followDays) {
                this.followDays = followDays;
                return this;
            }

            /**
             * <p>The creation time of the group.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-07 10:27:46</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The ID of the group.</p>
             * 
             * <strong>example:</strong>
             * <p>12331</p>
             */
            public Builder groupId(Long groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>The group status. Valid values: 1: Unprocessed. 2: Following up. 3: Not interested. 4: Interested. 5: Invalidated.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder groupStatus(Integer groupStatus) {
                this.groupStatus = groupStatus;
                return this;
            }

            /**
             * <p>The number of intelligence items in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder intelligenceCount(Integer intelligenceCount) {
                this.intelligenceCount = intelligenceCount;
                return this;
            }

            /**
             * <p>The time of the latest intelligence. This field is used for sorting the list.</p>
             */
            public Builder latestIntelligenceTime(String latestIntelligenceTime) {
                this.latestIntelligenceTime = latestIntelligenceTime;
                return this;
            }

            /**
             * <p>The ID of the opportunity associated with the feedback.</p>
             * 
             * <strong>example:</strong>
             * <p>202610121123</p>
             */
            public Builder opportunityId(String opportunityId) {
                this.opportunityId = opportunityId;
                return this;
            }

            /**
             * <p>The name of the opportunity associated with the feedback.</p>
             * 
             * <strong>example:</strong>
             * <p>Cloud migration opportunity</p>
             */
            public Builder opportunityName(String opportunityName) {
                this.opportunityName = opportunityName;
                return this;
            }

            /**
             * <p>The partner PK.</p>
             * 
             * <strong>example:</strong>
             * <p>123453267812</p>
             */
            public Builder partnerPk(Long partnerPk) {
                this.partnerPk = partnerPk;
                return this;
            }

            /**
             * <p>The customer UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1647668856741998</p>
             */
            public Builder uid(Long uid) {
                this.uid = uid;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
