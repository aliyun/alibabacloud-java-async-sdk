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
 * {@link SetUserCreditLimitRequest} extends {@link RequestModel}
 *
 * <p>SetUserCreditLimitRequest</p>
 */
public class SetUserCreditLimitRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreditLimit")
    private Double creditLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserGroupIds")
    private String userGroupIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserIds")
    private String userIds;

    private SetUserCreditLimitRequest(Builder builder) {
        super(builder);
        this.creditLimit = builder.creditLimit;
        this.userGroupIds = builder.userGroupIds;
        this.userIds = builder.userIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetUserCreditLimitRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return creditLimit
     */
    public Double getCreditLimit() {
        return this.creditLimit;
    }

    /**
     * @return userGroupIds
     */
    public String getUserGroupIds() {
        return this.userGroupIds;
    }

    /**
     * @return userIds
     */
    public String getUserIds() {
        return this.userIds;
    }

    public static final class Builder extends Request.Builder<SetUserCreditLimitRequest, Builder> {
        private Double creditLimit; 
        private String userGroupIds; 
        private String userIds; 

        private Builder() {
            super();
        } 

        private Builder(SetUserCreditLimitRequest request) {
            super(request);
            this.creditLimit = request.creditLimit;
            this.userGroupIds = request.userGroupIds;
            this.userIds = request.userIds;
        } 

        /**
         * <p>The individual credit limit. Valid values:</p>
         * <ul>
         * <li>Not specified: No limit is set for the individual.</li>
         * <li>0: The account is locked.</li>
         * <li>Greater than 0: A specific limit that does not exceed the total quota of the organization. Negative values are invalid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder creditLimit(Double creditLimit) {
            this.putQueryParameter("CreditLimit", creditLimit);
            this.creditLimit = creditLimit;
            return this;
        }

        /**
         * <p>The list of target user group IDs, separated by commas. Members of child user groups are recursively included.</p>
         * 
         * <strong>example:</strong>
         * <p>asdasa</p>
         */
        public Builder userGroupIds(String userGroupIds) {
            this.putQueryParameter("UserGroupIds", userGroupIds);
            this.userGroupIds = userGroupIds;
            return this;
        }

        /**
         * <p>The list of target user IDs, separated by commas. You must specify at least one of UserIds and UserGroupIds. If both are specified, the union of the two is used.</p>
         * 
         * <strong>example:</strong>
         * <p>sasdasda</p>
         */
        public Builder userIds(String userIds) {
            this.putQueryParameter("UserIds", userIds);
            this.userIds = userIds;
            return this;
        }

        @Override
        public SetUserCreditLimitRequest build() {
            return new SetUserCreditLimitRequest(this);
        } 

    } 

}
