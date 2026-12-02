// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.smc20190601.models;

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
 * {@link ListAccessTokensResponseBody} extends {@link TeaModel}
 *
 * <p>ListAccessTokensResponseBody</p>
 */
public class ListAccessTokensResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessTokens")
    private AccessTokens accessTokens;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListAccessTokensResponseBody(Builder builder) {
        this.accessTokens = builder.accessTokens;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAccessTokensResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessTokens
     */
    public AccessTokens getAccessTokens() {
        return this.accessTokens;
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

    public static final class Builder {
        private AccessTokens accessTokens; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAccessTokensResponseBody model) {
            this.accessTokens = model.accessTokens;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * AccessTokens.
         */
        public Builder accessTokens(AccessTokens accessTokens) {
            this.accessTokens = accessTokens;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values:</p>
         * <ul>
         * <li>10</li>
         * <li>20</li>
         * <li>50</li>
         * </ul>
         * <p>Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>E2DA3097-79B9-53AE-B0DF-281DC54F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of migration sources.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAccessTokensResponseBody build() {
            return new ListAccessTokensResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAccessTokensResponseBody} extends {@link TeaModel}
     *
     * <p>ListAccessTokensResponseBody</p>
     */
    public static class AccessToken extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessTokenId")
        private String accessTokenId;

        @com.aliyun.core.annotation.NameInMap("Count")
        private String count;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RegisteredCount")
        private String registeredCount;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TimeToLiveInDays")
        private String timeToLiveInDays;

        private AccessToken(Builder builder) {
            this.accessTokenId = builder.accessTokenId;
            this.count = builder.count;
            this.creationTime = builder.creationTime;
            this.description = builder.description;
            this.name = builder.name;
            this.registeredCount = builder.registeredCount;
            this.status = builder.status;
            this.timeToLiveInDays = builder.timeToLiveInDays;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessToken create() {
            return builder().build();
        }

        /**
         * @return accessTokenId
         */
        public String getAccessTokenId() {
            return this.accessTokenId;
        }

        /**
         * @return count
         */
        public String getCount() {
            return this.count;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return registeredCount
         */
        public String getRegisteredCount() {
            return this.registeredCount;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return timeToLiveInDays
         */
        public String getTimeToLiveInDays() {
            return this.timeToLiveInDays;
        }

        public static final class Builder {
            private String accessTokenId; 
            private String count; 
            private String creationTime; 
            private String description; 
            private String name; 
            private String registeredCount; 
            private String status; 
            private String timeToLiveInDays; 

            private Builder() {
            } 

            private Builder(AccessToken model) {
                this.accessTokenId = model.accessTokenId;
                this.count = model.count;
                this.creationTime = model.creationTime;
                this.description = model.description;
                this.name = model.name;
                this.registeredCount = model.registeredCount;
                this.status = model.status;
                this.timeToLiveInDays = model.timeToLiveInDays;
            } 

            /**
             * AccessTokenId.
             */
            public Builder accessTokenId(String accessTokenId) {
                this.accessTokenId = accessTokenId;
                return this;
            }

            /**
             * Count.
             */
            public Builder count(String count) {
                this.count = count;
                return this;
            }

            /**
             * CreationTime.
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * RegisteredCount.
             */
            public Builder registeredCount(String registeredCount) {
                this.registeredCount = registeredCount;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * TimeToLiveInDays.
             */
            public Builder timeToLiveInDays(String timeToLiveInDays) {
                this.timeToLiveInDays = timeToLiveInDays;
                return this;
            }

            public AccessToken build() {
                return new AccessToken(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAccessTokensResponseBody} extends {@link TeaModel}
     *
     * <p>ListAccessTokensResponseBody</p>
     */
    public static class AccessTokens extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessToken")
        private java.util.List<AccessToken> accessToken;

        private AccessTokens(Builder builder) {
            this.accessToken = builder.accessToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessTokens create() {
            return builder().build();
        }

        /**
         * @return accessToken
         */
        public java.util.List<AccessToken> getAccessToken() {
            return this.accessToken;
        }

        public static final class Builder {
            private java.util.List<AccessToken> accessToken; 

            private Builder() {
            } 

            private Builder(AccessTokens model) {
                this.accessToken = model.accessToken;
            } 

            /**
             * AccessToken.
             */
            public Builder accessToken(java.util.List<AccessToken> accessToken) {
                this.accessToken = accessToken;
                return this;
            }

            public AccessTokens build() {
                return new AccessTokens(this);
            } 

        } 

    }
}
