// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.quickbi_public20220101.models;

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
 * {@link QueryUserCreditUsageResponseBody} extends {@link TeaModel}
 *
 * <p>QueryUserCreditUsageResponseBody</p>
 */
public class QueryUserCreditUsageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private Result result;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private QueryUserCreditUsageResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryUserCreditUsageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public Result getResult() {
        return this.result;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String requestId; 
        private Result result; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(QueryUserCreditUsageResponseBody model) {
            this.requestId = model.requestId;
            this.result = model.result;
            this.success = model.success;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DC4E1E63-B337-44F8-8C22-6F00DF67E2C3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The actual result returned by the service.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder result(Result result) {
            this.result = result;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QueryUserCreditUsageResponseBody build() {
            return new QueryUserCreditUsageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryUserCreditUsageResponseBody} extends {@link TeaModel}
     *
     * <p>QueryUserCreditUsageResponseBody</p>
     */
    public static class Records extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConsumeProgress")
        private Double consumeProgress;

        @com.aliyun.core.annotation.NameInMap("CreditLimit")
        private Double creditLimit;

        @com.aliyun.core.annotation.NameInMap("Nick")
        private String nick;

        @com.aliyun.core.annotation.NameInMap("RemainingCredit")
        private Double remainingCredit;

        @com.aliyun.core.annotation.NameInMap("UsedCredit")
        private Double usedCredit;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("YunAccount")
        private String yunAccount;

        private Records(Builder builder) {
            this.consumeProgress = builder.consumeProgress;
            this.creditLimit = builder.creditLimit;
            this.nick = builder.nick;
            this.remainingCredit = builder.remainingCredit;
            this.usedCredit = builder.usedCredit;
            this.userId = builder.userId;
            this.yunAccount = builder.yunAccount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Records create() {
            return builder().build();
        }

        /**
         * @return consumeProgress
         */
        public Double getConsumeProgress() {
            return this.consumeProgress;
        }

        /**
         * @return creditLimit
         */
        public Double getCreditLimit() {
            return this.creditLimit;
        }

        /**
         * @return nick
         */
        public String getNick() {
            return this.nick;
        }

        /**
         * @return remainingCredit
         */
        public Double getRemainingCredit() {
            return this.remainingCredit;
        }

        /**
         * @return usedCredit
         */
        public Double getUsedCredit() {
            return this.usedCredit;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return yunAccount
         */
        public String getYunAccount() {
            return this.yunAccount;
        }

        public static final class Builder {
            private Double consumeProgress; 
            private Double creditLimit; 
            private String nick; 
            private Double remainingCredit; 
            private Double usedCredit; 
            private String userId; 
            private String yunAccount; 

            private Builder() {
            } 

            private Builder(Records model) {
                this.consumeProgress = model.consumeProgress;
                this.creditLimit = model.creditLimit;
                this.nick = model.nick;
                this.remainingCredit = model.remainingCredit;
                this.usedCredit = model.usedCredit;
                this.userId = model.userId;
                this.yunAccount = model.yunAccount;
            } 

            /**
             * <p>The current consumption progress, represented as a decimal ratio without a cap. If a limit exists, the value is the used credit divided by the limit, rounded to four decimal places. If there is no limit, the value is null. If the account is locked, the value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder consumeProgress(Double consumeProgress) {
                this.consumeProgress = consumeProgress;
                return this;
            }

            /**
             * <p>The current effective credit consumption limit for the user. Valid values:</p>
             * <ul>
             * <li>null: No limit.</li>
             * <li>0: Locked (consumption is prohibited).</li>
             * <li>Greater than 0: The specific limit value.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder creditLimit(Double creditLimit) {
                this.creditLimit = creditLimit;
                return this;
            }

            /**
             * <p>The username, which is the nickname of the organization member.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder nick(String nick) {
                this.nick = nick;
                return this;
            }

            /**
             * <p>The remaining available credit within the current usage cycle. If there is no limit, the value is null.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder remainingCredit(Double remainingCredit) {
                this.remainingCredit = remainingCredit;
                return this;
            }

            /**
             * <p>The credit actually consumed within the current usage cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder usedCredit(Double usedCredit) {
                this.usedCredit = usedCredit;
                return this;
            }

            /**
             * <p>The Quick BI user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>asdasf</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The user account name.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder yunAccount(String yunAccount) {
                this.yunAccount = yunAccount;
                return this;
            }

            public Records build() {
                return new Records(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryUserCreditUsageResponseBody} extends {@link TeaModel}
     *
     * <p>QueryUserCreditUsageResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HasMore")
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("PageNum")
        private Integer pageNum;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Records")
        private java.util.List<Records> records;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        private Result(Builder builder) {
            this.hasMore = builder.hasMore;
            this.pageNum = builder.pageNum;
            this.pageSize = builder.pageSize;
            this.records = builder.records;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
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
         * @return records
         */
        public java.util.List<Records> getRecords() {
            return this.records;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Boolean hasMore; 
            private Integer pageNum; 
            private Integer pageSize; 
            private java.util.List<Records> records; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.hasMore = model.hasMore;
                this.pageNum = model.pageNum;
                this.pageSize = model.pageSize;
                this.records = model.records;
                this.total = model.total;
            } 

            /**
             * <p>Indicates whether more pages exist.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNum(Integer pageNum) {
                this.pageNum = pageNum;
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
             * <p>The list of credit usage details for members on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder records(java.util.List<Records> records) {
                this.records = records;
                return this;
            }

            /**
             * <p>The total number of members that meet the filter conditions. If no valid credit cycle pool exists, 0 is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>492</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
