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
 * {@link SetUserCreditLimitResponseBody} extends {@link TeaModel}
 *
 * <p>SetUserCreditLimitResponseBody</p>
 */
public class SetUserCreditLimitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private Result result;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private SetUserCreditLimitResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetUserCreditLimitResponseBody create() {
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

        private Builder(SetUserCreditLimitResponseBody model) {
            this.requestId = model.requestId;
            this.result = model.result;
            this.success = model.success;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D787E*****05DF8D885</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The response result.</p>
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

        public SetUserCreditLimitResponseBody build() {
            return new SetUserCreditLimitResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SetUserCreditLimitResponseBody} extends {@link TeaModel}
     *
     * <p>SetUserCreditLimitResponseBody</p>
     */
    public static class FailedList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FailReason")
        private String failReason;

        @com.aliyun.core.annotation.NameInMap("Nick")
        private String nick;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        private FailedList(Builder builder) {
            this.failReason = builder.failReason;
            this.nick = builder.nick;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FailedList create() {
            return builder().build();
        }

        /**
         * @return failReason
         */
        public String getFailReason() {
            return this.failReason;
        }

        /**
         * @return nick
         */
        public String getNick() {
            return this.nick;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String failReason; 
            private String nick; 
            private String userId; 

            private Builder() {
            } 

            private Builder(FailedList model) {
                this.failReason = model.failReason;
                this.nick = model.nick;
                this.userId = model.userId;
            } 

            /**
             * <p>The reason for the failure. Examples: the user is not in the organization or has expired, or a system exception occurred. Retry the operation.</p>
             * 
             * <strong>example:</strong>
             * <p>some ip in cidr has been allocated</p>
             */
            public Builder failReason(String failReason) {
                this.failReason = failReason;
                return this;
            }

            /**
             * <p>The nickname of the failed user. This value is null if the user record is not found.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder nick(String nick) {
                this.nick = nick;
                return this;
            }

            /**
             * <p>The Quick BI user ID of the failed user.</p>
             * 
             * <strong>example:</strong>
             * <p>asdasfa</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public FailedList build() {
                return new FailedList(this);
            } 

        } 

    }
    /**
     * 
     * {@link SetUserCreditLimitResponseBody} extends {@link TeaModel}
     *
     * <p>SetUserCreditLimitResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FailedList")
        private java.util.List<FailedList> failedList;

        @com.aliyun.core.annotation.NameInMap("SuccessCount")
        private Integer successCount;

        private Result(Builder builder) {
            this.failedList = builder.failedList;
            this.successCount = builder.successCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return failedList
         */
        public java.util.List<FailedList> getFailedList() {
            return this.failedList;
        }

        /**
         * @return successCount
         */
        public Integer getSuccessCount() {
            return this.successCount;
        }

        public static final class Builder {
            private java.util.List<FailedList> failedList; 
            private Integer successCount; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.failedList = model.failedList;
                this.successCount = model.successCount;
            } 

            /**
             * <p>The list of details for members whose settings failed. An empty array is returned if all settings succeed or the group is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder failedList(java.util.List<FailedList> failedList) {
                this.failedList = failedList;
                return this;
            }

            /**
             * <p>The number of members for whom the individual limit was successfully set. Returns 0 for a valid empty user group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder successCount(Integer successCount) {
                this.successCount = successCount;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
