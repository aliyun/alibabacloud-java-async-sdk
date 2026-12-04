// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link QueryMailAddressByParamResponseBody} extends {@link TeaModel}
 *
 * <p>QueryMailAddressByParamResponseBody</p>
 */
public class QueryMailAddressByParamResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    private QueryMailAddressByParamResponseBody(Builder builder) {
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.data = builder.data;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryMailAddressByParamResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    public static final class Builder {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 
        private Data data; 

        private Builder() {
        } 

        private Builder(QueryMailAddressByParamResponseBody model) {
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.data = model.data;
        } 

        /**
         * <p>The page number.</p>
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
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>95A7D497-F8DD-4834-B81E-C1783236E55F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        public QueryMailAddressByParamResponseBody build() {
            return new QueryMailAddressByParamResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryMailAddressByParamResponseBody} extends {@link TeaModel}
     *
     * <p>QueryMailAddressByParamResponseBody</p>
     */
    public static class MailAddress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountName")
        private String accountName;

        @com.aliyun.core.annotation.NameInMap("AccountStatus")
        private String accountStatus;

        @com.aliyun.core.annotation.NameInMap("AddressType")
        private String addressType;

        @com.aliyun.core.annotation.NameInMap("ConfigSetId")
        private String configSetId;

        @com.aliyun.core.annotation.NameInMap("ConfigSetName")
        private String configSetName;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DailyCount")
        private String dailyCount;

        @com.aliyun.core.annotation.NameInMap("DailyReqCount")
        private String dailyReqCount;

        @com.aliyun.core.annotation.NameInMap("DomainStatus")
        private String domainStatus;

        @com.aliyun.core.annotation.NameInMap("MailAddressId")
        private String mailAddressId;

        @com.aliyun.core.annotation.NameInMap("MailAddressVerificationStatus")
        private String mailAddressVerificationStatus;

        @com.aliyun.core.annotation.NameInMap("MonthCount")
        private String monthCount;

        @com.aliyun.core.annotation.NameInMap("MonthReqCount")
        private String monthReqCount;

        @com.aliyun.core.annotation.NameInMap("ReplyAddress")
        private String replyAddress;

        @com.aliyun.core.annotation.NameInMap("ReplyStatus")
        private String replyStatus;

        @com.aliyun.core.annotation.NameInMap("SenderAddress")
        private String senderAddress;

        @com.aliyun.core.annotation.NameInMap("Sendtype")
        private String sendtype;

        private MailAddress(Builder builder) {
            this.accountName = builder.accountName;
            this.accountStatus = builder.accountStatus;
            this.addressType = builder.addressType;
            this.configSetId = builder.configSetId;
            this.configSetName = builder.configSetName;
            this.createTime = builder.createTime;
            this.dailyCount = builder.dailyCount;
            this.dailyReqCount = builder.dailyReqCount;
            this.domainStatus = builder.domainStatus;
            this.mailAddressId = builder.mailAddressId;
            this.mailAddressVerificationStatus = builder.mailAddressVerificationStatus;
            this.monthCount = builder.monthCount;
            this.monthReqCount = builder.monthReqCount;
            this.replyAddress = builder.replyAddress;
            this.replyStatus = builder.replyStatus;
            this.senderAddress = builder.senderAddress;
            this.sendtype = builder.sendtype;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MailAddress create() {
            return builder().build();
        }

        /**
         * @return accountName
         */
        public String getAccountName() {
            return this.accountName;
        }

        /**
         * @return accountStatus
         */
        public String getAccountStatus() {
            return this.accountStatus;
        }

        /**
         * @return addressType
         */
        public String getAddressType() {
            return this.addressType;
        }

        /**
         * @return configSetId
         */
        public String getConfigSetId() {
            return this.configSetId;
        }

        /**
         * @return configSetName
         */
        public String getConfigSetName() {
            return this.configSetName;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return dailyCount
         */
        public String getDailyCount() {
            return this.dailyCount;
        }

        /**
         * @return dailyReqCount
         */
        public String getDailyReqCount() {
            return this.dailyReqCount;
        }

        /**
         * @return domainStatus
         */
        public String getDomainStatus() {
            return this.domainStatus;
        }

        /**
         * @return mailAddressId
         */
        public String getMailAddressId() {
            return this.mailAddressId;
        }

        /**
         * @return mailAddressVerificationStatus
         */
        public String getMailAddressVerificationStatus() {
            return this.mailAddressVerificationStatus;
        }

        /**
         * @return monthCount
         */
        public String getMonthCount() {
            return this.monthCount;
        }

        /**
         * @return monthReqCount
         */
        public String getMonthReqCount() {
            return this.monthReqCount;
        }

        /**
         * @return replyAddress
         */
        public String getReplyAddress() {
            return this.replyAddress;
        }

        /**
         * @return replyStatus
         */
        public String getReplyStatus() {
            return this.replyStatus;
        }

        /**
         * @return senderAddress
         */
        public String getSenderAddress() {
            return this.senderAddress;
        }

        /**
         * @return sendtype
         */
        public String getSendtype() {
            return this.sendtype;
        }

        public static final class Builder {
            private String accountName; 
            private String accountStatus; 
            private String addressType; 
            private String configSetId; 
            private String configSetName; 
            private String createTime; 
            private String dailyCount; 
            private String dailyReqCount; 
            private String domainStatus; 
            private String mailAddressId; 
            private String mailAddressVerificationStatus; 
            private String monthCount; 
            private String monthReqCount; 
            private String replyAddress; 
            private String replyStatus; 
            private String senderAddress; 
            private String sendtype; 

            private Builder() {
            } 

            private Builder(MailAddress model) {
                this.accountName = model.accountName;
                this.accountStatus = model.accountStatus;
                this.addressType = model.addressType;
                this.configSetId = model.configSetId;
                this.configSetName = model.configSetName;
                this.createTime = model.createTime;
                this.dailyCount = model.dailyCount;
                this.dailyReqCount = model.dailyReqCount;
                this.domainStatus = model.domainStatus;
                this.mailAddressId = model.mailAddressId;
                this.mailAddressVerificationStatus = model.mailAddressVerificationStatus;
                this.monthCount = model.monthCount;
                this.monthReqCount = model.monthReqCount;
                this.replyAddress = model.replyAddress;
                this.replyStatus = model.replyStatus;
                this.senderAddress = model.senderAddress;
                this.sendtype = model.sendtype;
            } 

            /**
             * AccountName.
             */
            public Builder accountName(String accountName) {
                this.accountName = accountName;
                return this;
            }

            /**
             * AccountStatus.
             */
            public Builder accountStatus(String accountStatus) {
                this.accountStatus = accountStatus;
                return this;
            }

            /**
             * AddressType.
             */
            public Builder addressType(String addressType) {
                this.addressType = addressType;
                return this;
            }

            /**
             * ConfigSetId.
             */
            public Builder configSetId(String configSetId) {
                this.configSetId = configSetId;
                return this;
            }

            /**
             * ConfigSetName.
             */
            public Builder configSetName(String configSetName) {
                this.configSetName = configSetName;
                return this;
            }

            /**
             * CreateTime.
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * DailyCount.
             */
            public Builder dailyCount(String dailyCount) {
                this.dailyCount = dailyCount;
                return this;
            }

            /**
             * DailyReqCount.
             */
            public Builder dailyReqCount(String dailyReqCount) {
                this.dailyReqCount = dailyReqCount;
                return this;
            }

            /**
             * DomainStatus.
             */
            public Builder domainStatus(String domainStatus) {
                this.domainStatus = domainStatus;
                return this;
            }

            /**
             * MailAddressId.
             */
            public Builder mailAddressId(String mailAddressId) {
                this.mailAddressId = mailAddressId;
                return this;
            }

            /**
             * MailAddressVerificationStatus.
             */
            public Builder mailAddressVerificationStatus(String mailAddressVerificationStatus) {
                this.mailAddressVerificationStatus = mailAddressVerificationStatus;
                return this;
            }

            /**
             * MonthCount.
             */
            public Builder monthCount(String monthCount) {
                this.monthCount = monthCount;
                return this;
            }

            /**
             * MonthReqCount.
             */
            public Builder monthReqCount(String monthReqCount) {
                this.monthReqCount = monthReqCount;
                return this;
            }

            /**
             * ReplyAddress.
             */
            public Builder replyAddress(String replyAddress) {
                this.replyAddress = replyAddress;
                return this;
            }

            /**
             * ReplyStatus.
             */
            public Builder replyStatus(String replyStatus) {
                this.replyStatus = replyStatus;
                return this;
            }

            /**
             * SenderAddress.
             */
            public Builder senderAddress(String senderAddress) {
                this.senderAddress = senderAddress;
                return this;
            }

            /**
             * Sendtype.
             */
            public Builder sendtype(String sendtype) {
                this.sendtype = sendtype;
                return this;
            }

            public MailAddress build() {
                return new MailAddress(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryMailAddressByParamResponseBody} extends {@link TeaModel}
     *
     * <p>QueryMailAddressByParamResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mailAddress")
        private java.util.List<MailAddress> mailAddress;

        private Data(Builder builder) {
            this.mailAddress = builder.mailAddress;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return mailAddress
         */
        public java.util.List<MailAddress> getMailAddress() {
            return this.mailAddress;
        }

        public static final class Builder {
            private java.util.List<MailAddress> mailAddress; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.mailAddress = model.mailAddress;
            } 

            /**
             * mailAddress.
             */
            public Builder mailAddress(java.util.List<MailAddress> mailAddress) {
                this.mailAddress = mailAddress;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
