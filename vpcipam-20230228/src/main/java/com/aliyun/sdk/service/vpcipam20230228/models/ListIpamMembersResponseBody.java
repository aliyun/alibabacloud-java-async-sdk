// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vpcipam20230228.models;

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
 * {@link ListIpamMembersResponseBody} extends {@link TeaModel}
 *
 * <p>ListIpamMembersResponseBody</p>
 */
public class ListIpamMembersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Count")
    private Long count;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("MemberInfos")
    private java.util.List<MemberInfos> memberInfos;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListIpamMembersResponseBody(Builder builder) {
        this.count = builder.count;
        this.maxResults = builder.maxResults;
        this.memberInfos = builder.memberInfos;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIpamMembersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public Long getCount() {
        return this.count;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return memberInfos
     */
    public java.util.List<MemberInfos> getMemberInfos() {
        return this.memberInfos;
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
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Long count; 
        private Integer maxResults; 
        private java.util.List<MemberInfos> memberInfos; 
        private String nextToken; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListIpamMembersResponseBody model) {
            this.count = model.count;
            this.maxResults = model.maxResults;
            this.memberInfos = model.memberInfos;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The number of entries returned in the paginated query.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The maximum number of entries to return for a paginated query. Valid values: 1 to 100. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The information about the members managed by the IPAM trusted service.</p>
         */
        public Builder memberInfos(java.util.List<MemberInfos> memberInfos) {
            this.memberInfos = memberInfos;
            return this;
        }

        /**
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If <strong>NextToken</strong> is empty, no subsequent query is available.</li>
         * <li>If <strong>NextToken</strong> returns a value, the value is the token used to start the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>B90776C8-F703-51D5-893A-AD1CA699D535</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries queried.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListIpamMembersResponseBody build() {
            return new ListIpamMembersResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIpamMembersResponseBody} extends {@link TeaModel}
     *
     * <p>ListIpamMembersResponseBody</p>
     */
    public static class MemberInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("MemberId")
        private String memberId;

        @com.aliyun.core.annotation.NameInMap("MemberType")
        private String memberType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private MemberInfos(Builder builder) {
            this.creationTime = builder.creationTime;
            this.memberId = builder.memberId;
            this.memberType = builder.memberType;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MemberInfos create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return memberId
         */
        public String getMemberId() {
            return this.memberId;
        }

        /**
         * @return memberType
         */
        public String getMemberType() {
            return this.memberType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String creationTime; 
            private String memberId; 
            private String memberType; 
            private String status; 

            private Builder() {
            } 

            private Builder(MemberInfos model) {
                this.creationTime = model.creationTime;
                this.memberId = model.memberId;
                this.memberType = model.memberType;
                this.status = model.status;
            } 

            /**
             * <p>The time when the member was added. The time is in the ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-07-11T07:18:07Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The ID of the member.</p>
             * <ul>
             * <li><p><strong>Folder ID</strong>: the ID of the folder.</p>
             * </li>
             * <li><p><strong>Account UID</strong>: the UID of member accounts in the resource directory.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>fd-ccccncASqa</p>
             */
            public Builder memberId(String memberId) {
                this.memberId = memberId;
                return this;
            }

            /**
             * <p>The type of the member. Valid values:</p>
             * <ul>
             * <li><p><strong>Folder</strong>: folder.</p>
             * </li>
             * <li><p><strong>Account</strong>: member accounts in the resource directory.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Folder</p>
             */
            public Builder memberType(String memberType) {
                this.memberType = memberType;
                return this;
            }

            /**
             * <p>The status of the member managed by the IPAM trusted service. Valid values:</p>
             * <ul>
             * <li><strong>Created</strong>: The member is managed.</li>
             * <li><strong>Deleted</strong>: The member is removed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Created</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public MemberInfos build() {
                return new MemberInfos(this);
            } 

        } 

    }
}
