// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415.models;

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
 * {@link ListVpcEndpointServiceUsersResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcEndpointServiceUsersResponseBody</p>
 */
public class ListVpcEndpointServiceUsersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private String totalCount;

    @com.aliyun.core.annotation.NameInMap("UserARNs")
    private java.util.List<UserARNs> userARNs;

    @com.aliyun.core.annotation.NameInMap("UserListType")
    private String userListType;

    @com.aliyun.core.annotation.NameInMap("Users")
    private java.util.List<Users> users;

    private ListVpcEndpointServiceUsersResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.userARNs = builder.userARNs;
        this.userListType = builder.userListType;
        this.users = builder.users;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcEndpointServiceUsersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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
    public String getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return userARNs
     */
    public java.util.List<UserARNs> getUserARNs() {
        return this.userARNs;
    }

    /**
     * @return userListType
     */
    public String getUserListType() {
        return this.userListType;
    }

    /**
     * @return users
     */
    public java.util.List<Users> getUsers() {
        return this.users;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private String totalCount; 
        private java.util.List<UserARNs> userARNs; 
        private String userListType; 
        private java.util.List<Users> users; 

        private Builder() {
        } 

        private Builder(ListVpcEndpointServiceUsersResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.userARNs = model.userARNs;
            this.userListType = model.userListType;
            this.users = model.users;
        } 

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If <strong>NextToken</strong> is empty, no next query is required.</li>
         * <li>If <strong>NextToken</strong> has a return value, the value indicates the token for the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0ED8D006-F706-4D23-88ED-E11ED28DCAC0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder totalCount(String totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The list of service whitelist entries in the Alibaba Cloud account ARN format. This parameter is returned only when UserListType is set to UserARNs.</p>
         */
        public Builder userARNs(java.util.List<UserARNs> userARNs) {
            this.userARNs = userARNs;
            return this;
        }

        /**
         * <p>The type of the service whitelist. Valid values:</p>
         * <ul>
         * <li>Users: Returns only the Users list.</li>
         * <li>UserARNs: Returns only the UserARNs list.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Users</p>
         */
        public Builder userListType(String userListType) {
            this.userListType = userListType;
            return this;
        }

        /**
         * <p>The list of service whitelist entries in the Alibaba Cloud account UID format. This parameter is returned only when UserListType is set to Users or left empty.</p>
         */
        public Builder users(java.util.List<Users> users) {
            this.users = users;
            return this;
        }

        public ListVpcEndpointServiceUsersResponseBody build() {
            return new ListVpcEndpointServiceUsersResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcEndpointServiceUsersResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointServiceUsersResponseBody</p>
     */
    public static class UserARNs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UserARN")
        private String userARN;

        private UserARNs(Builder builder) {
            this.userARN = builder.userARN;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserARNs create() {
            return builder().build();
        }

        /**
         * @return userARN
         */
        public String getUserARN() {
            return this.userARN;
        }

        public static final class Builder {
            private String userARN; 

            private Builder() {
            } 

            private Builder(UserARNs model) {
                this.userARN = model.userARN;
            } 

            /**
             * <p>The user whitelist entry in the ARN format.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram:<em>::</em></p>
             */
            public Builder userARN(String userARN) {
                this.userARN = userARN;
                return this;
            }

            public UserARNs build() {
                return new UserARNs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcEndpointServiceUsersResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointServiceUsersResponseBody</p>
     */
    public static class Users extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UserId")
        private Long userId;

        private Users(Builder builder) {
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Users create() {
            return builder().build();
        }

        /**
         * @return userId
         */
        public Long getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private Long userId; 

            private Builder() {
            } 

            private Builder(Users model) {
                this.userId = model.userId;
            } 

            /**
             * <p>The Alibaba Cloud account ID in the service whitelist.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678</p>
             */
            public Builder userId(Long userId) {
                this.userId = userId;
                return this;
            }

            public Users build() {
                return new Users(this);
            } 

        } 

    }
}
