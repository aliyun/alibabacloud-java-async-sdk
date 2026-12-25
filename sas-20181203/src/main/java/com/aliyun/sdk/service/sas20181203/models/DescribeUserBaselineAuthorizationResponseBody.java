// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeUserBaselineAuthorizationResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUserBaselineAuthorizationResponseBody</p>
 */
public class DescribeUserBaselineAuthorizationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UserBaselineAuthorization")
    private UserBaselineAuthorization userBaselineAuthorization;

    private DescribeUserBaselineAuthorizationResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.userBaselineAuthorization = builder.userBaselineAuthorization;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUserBaselineAuthorizationResponseBody create() {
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
     * @return userBaselineAuthorization
     */
    public UserBaselineAuthorization getUserBaselineAuthorization() {
        return this.userBaselineAuthorization;
    }

    public static final class Builder {
        private String requestId; 
        private UserBaselineAuthorization userBaselineAuthorization; 

        private Builder() {
        } 

        private Builder(DescribeUserBaselineAuthorizationResponseBody model) {
            this.requestId = model.requestId;
            this.userBaselineAuthorization = model.userBaselineAuthorization;
        } 

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * UserBaselineAuthorization.
         */
        public Builder userBaselineAuthorization(UserBaselineAuthorization userBaselineAuthorization) {
            this.userBaselineAuthorization = userBaselineAuthorization;
            return this;
        }

        public DescribeUserBaselineAuthorizationResponseBody build() {
            return new DescribeUserBaselineAuthorizationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeUserBaselineAuthorizationResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeUserBaselineAuthorizationResponseBody</p>
     */
    public static class UserBaselineAuthorization extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private UserBaselineAuthorization(Builder builder) {
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserBaselineAuthorization create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Integer status; 

            private Builder() {
            } 

            private Builder(UserBaselineAuthorization model) {
                this.status = model.status;
            } 

            /**
             * Status.
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public UserBaselineAuthorization build() {
                return new UserBaselineAuthorization(this);
            } 

        } 

    }
}
