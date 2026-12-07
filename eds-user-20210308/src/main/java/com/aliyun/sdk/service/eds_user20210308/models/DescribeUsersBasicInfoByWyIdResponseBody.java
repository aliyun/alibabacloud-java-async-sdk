// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link DescribeUsersBasicInfoByWyIdResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUsersBasicInfoByWyIdResponseBody</p>
 */
public class DescribeUsersBasicInfoByWyIdResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UsersBasicInfo")
    private java.util.List<UsersBasicInfo> usersBasicInfo;

    private DescribeUsersBasicInfoByWyIdResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.usersBasicInfo = builder.usersBasicInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUsersBasicInfoByWyIdResponseBody create() {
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
     * @return usersBasicInfo
     */
    public java.util.List<UsersBasicInfo> getUsersBasicInfo() {
        return this.usersBasicInfo;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<UsersBasicInfo> usersBasicInfo; 

        private Builder() {
        } 

        private Builder(DescribeUsersBasicInfoByWyIdResponseBody model) {
            this.requestId = model.requestId;
            this.usersBasicInfo = model.usersBasicInfo;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of basic user information.</p>
         */
        public Builder usersBasicInfo(java.util.List<UsersBasicInfo> usersBasicInfo) {
            this.usersBasicInfo = usersBasicInfo;
            return this;
        }

        public DescribeUsersBasicInfoByWyIdResponseBody build() {
            return new DescribeUsersBasicInfoByWyIdResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeUsersBasicInfoByWyIdResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeUsersBasicInfoByWyIdResponseBody</p>
     */
    public static class UsersBasicInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountType")
        private String accountType;

        @com.aliyun.core.annotation.NameInMap("AliUid")
        private Long aliUid;

        @com.aliyun.core.annotation.NameInMap("DomainName")
        private String domainName;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        @com.aliyun.core.annotation.NameInMap("WyId")
        private String wyId;

        private UsersBasicInfo(Builder builder) {
            this.accountType = builder.accountType;
            this.aliUid = builder.aliUid;
            this.domainName = builder.domainName;
            this.endUserId = builder.endUserId;
            this.wyId = builder.wyId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UsersBasicInfo create() {
            return builder().build();
        }

        /**
         * @return accountType
         */
        public String getAccountType() {
            return this.accountType;
        }

        /**
         * @return aliUid
         */
        public Long getAliUid() {
            return this.aliUid;
        }

        /**
         * @return domainName
         */
        public String getDomainName() {
            return this.domainName;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        /**
         * @return wyId
         */
        public String getWyId() {
            return this.wyId;
        }

        public static final class Builder {
            private String accountType; 
            private Long aliUid; 
            private String domainName; 
            private String endUserId; 
            private String wyId; 

            private Builder() {
            } 

            private Builder(UsersBasicInfo model) {
                this.accountType = model.accountType;
                this.aliUid = model.aliUid;
                this.domainName = model.domainName;
                this.endUserId = model.endUserId;
                this.wyId = model.wyId;
            } 

            /**
             * <p>The account type of the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Simple</p>
             */
            public Builder accountType(String accountType) {
                this.accountType = accountType;
                return this;
            }

            /**
             * <p>The Alibaba Cloud account ID to which the account belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>176839936483****</p>
             */
            public Builder aliUid(Long aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>ad.example.com</p>
             */
            public Builder domainName(String domainName) {
                this.domainName = domainName;
                return this;
            }

            /**
             * <p>The username of the Wuying account.</p>
             * 
             * <strong>example:</strong>
             * <p>alice</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            /**
             * <p>The globally unique ID of the Wuying account.</p>
             * 
             * <strong>example:</strong>
             * <p>41fd1254d8f7****</p>
             */
            public Builder wyId(String wyId) {
                this.wyId = wyId;
                return this;
            }

            public UsersBasicInfo build() {
                return new UsersBasicInfo(this);
            } 

        } 

    }
}
