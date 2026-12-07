// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link DescribeUnusualDesktopUserResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUnusualDesktopUserResponseBody</p>
 */
public class DescribeUnusualDesktopUserResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("UnusualDesktopUsers")
    private java.util.List<UnusualDesktopUsers> unusualDesktopUsers;

    private DescribeUnusualDesktopUserResponseBody(Builder builder) {
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.unusualDesktopUsers = builder.unusualDesktopUsers;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUnusualDesktopUserResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
    public Integer getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return unusualDesktopUsers
     */
    public java.util.List<UnusualDesktopUsers> getUnusualDesktopUsers() {
        return this.unusualDesktopUsers;
    }

    public static final class Builder {
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 
        private java.util.List<UnusualDesktopUsers> unusualDesktopUsers; 

        private Builder() {
        } 

        private Builder(DescribeUnusualDesktopUserResponseBody model) {
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.unusualDesktopUsers = model.unusualDesktopUsers;
        } 

        /**
         * <p>The token used to start the next query. If this parameter is empty, no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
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
         * <p>The total number of query results.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The list of resources associated with unavailable AD domain accounts, including the resource ID, name, workspace information, and the names of the unavailable AD domain accounts.</p>
         */
        public Builder unusualDesktopUsers(java.util.List<UnusualDesktopUsers> unusualDesktopUsers) {
            this.unusualDesktopUsers = unusualDesktopUsers;
            return this;
        }

        public DescribeUnusualDesktopUserResponseBody build() {
            return new DescribeUnusualDesktopUserResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeUnusualDesktopUserResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeUnusualDesktopUserResponseBody</p>
     */
    public static class UnusualDesktopUsers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
        private String officeSiteId;

        @com.aliyun.core.annotation.NameInMap("OfficeSiteName")
        private String officeSiteName;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceName")
        private String resourceName;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("UnusualUser")
        private String unusualUser;

        private UnusualDesktopUsers(Builder builder) {
            this.officeSiteId = builder.officeSiteId;
            this.officeSiteName = builder.officeSiteName;
            this.resourceId = builder.resourceId;
            this.resourceName = builder.resourceName;
            this.resourceType = builder.resourceType;
            this.unusualUser = builder.unusualUser;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UnusualDesktopUsers create() {
            return builder().build();
        }

        /**
         * @return officeSiteId
         */
        public String getOfficeSiteId() {
            return this.officeSiteId;
        }

        /**
         * @return officeSiteName
         */
        public String getOfficeSiteName() {
            return this.officeSiteName;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceName
         */
        public String getResourceName() {
            return this.resourceName;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return unusualUser
         */
        public String getUnusualUser() {
            return this.unusualUser;
        }

        public static final class Builder {
            private String officeSiteId; 
            private String officeSiteName; 
            private String resourceId; 
            private String resourceName; 
            private String resourceType; 
            private String unusualUser; 

            private Builder() {
            } 

            private Builder(UnusualDesktopUsers model) {
                this.officeSiteId = model.officeSiteId;
                this.officeSiteName = model.officeSiteName;
                this.resourceId = model.resourceId;
                this.resourceName = model.resourceName;
                this.resourceType = model.resourceType;
                this.unusualUser = model.unusualUser;
            } 

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai+dir-48*</p>
             */
            public Builder officeSiteId(String officeSiteId) {
                this.officeSiteId = officeSiteId;
                return this;
            }

            /**
             * <p>The workspace name.</p>
             * 
             * <strong>example:</strong>
             * <p>WUYING Workspace 01</p>
             */
            public Builder officeSiteName(String officeSiteName) {
                this.officeSiteName = officeSiteName;
                return this;
            }

            /**
             * <p>The resource ID, which is the cloud desktop ID or cloud desktop pool ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ecd-65zx70kkumz38p3v*</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource name, which is the cloud desktop name or cloud desktop pool name.</p>
             * 
             * <strong>example:</strong>
             * <p>user01&quot;s desktop</p>
             */
            public Builder resourceName(String resourceName) {
                this.resourceName = resourceName;
                return this;
            }

            /**
             * <p>The resource type. A value of desktop indicates a cloud desktop, and a value of desktopGroup indicates a cloud desktop pool.</p>
             * 
             * <strong>example:</strong>
             * <p>desktop</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The name of the unavailable AD domain account.</p>
             * 
             * <strong>example:</strong>
             * <p>user01</p>
             */
            public Builder unusualUser(String unusualUser) {
                this.unusualUser = unusualUser;
                return this;
            }

            public UnusualDesktopUsers build() {
                return new UnusualDesktopUsers(this);
            } 

        } 

    }
}
