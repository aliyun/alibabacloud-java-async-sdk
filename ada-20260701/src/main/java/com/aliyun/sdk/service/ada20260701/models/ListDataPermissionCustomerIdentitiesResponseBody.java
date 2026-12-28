// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link ListDataPermissionCustomerIdentitiesResponseBody} extends {@link TeaModel}
 *
 * <p>ListDataPermissionCustomerIdentitiesResponseBody</p>
 */
public class ListDataPermissionCustomerIdentitiesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Summary")
    private Summary summary;

    private ListDataPermissionCustomerIdentitiesResponseBody(Builder builder) {
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.summary = builder.summary;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDataPermissionCustomerIdentitiesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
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
     * @return summary
     */
    public Summary getSummary() {
        return this.summary;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Summary summary; 

        private Builder() {
        } 

        private Builder(ListDataPermissionCustomerIdentitiesResponseBody model) {
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.summary = model.summary;
        } 

        /**
         * <p>The array of member identity mappings and the number of authorized tables.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;PrincipalType&quot;:&quot;User&quot;,&quot;PrincipalId&quot;:&quot;ada-1000000000000001&quot;,&quot;DisplayName&quot;:&quot;张三&quot;,&quot;EmployeeId&quot;:&quot;084102&quot;,&quot;Email&quot;:&quot;<a href="mailto:zhangsan@example.com">zhangsan@example.com</a>&quot;,&quot;DepartmentNames&quot;:[&quot;华东销售部&quot;],&quot;EngineUser&quot;:&quot;ada_u_01j8example001&quot;,&quot;UserSourceId&quot;:&quot;dpus_01j8example001&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;UserSourceBindings&quot;:[{&quot;UserSourceId&quot;:&quot;dpus_01j8example001&quot;,&quot;UserSourceName&quot;:&quot;零售 ERP 账号体系&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Revision&quot;:3}],&quot;AuthorizedTableCount&quot;:5,&quot;Revision&quot;:3}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The actual number of entries per paging used for this paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The opaque token used to query the next page. An empty string indicates the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request, used to correlate client requests with server logs.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Includes TotalCount, MappedCount, and UnmappedCount.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;TotalCount&quot;:120,&quot;MappedCount&quot;:98,&quot;UnmappedCount&quot;:22}</p>
         */
        public Builder summary(Summary summary) {
            this.summary = summary;
            return this;
        }

        public ListDataPermissionCustomerIdentitiesResponseBody build() {
            return new ListDataPermissionCustomerIdentitiesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDataPermissionCustomerIdentitiesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataPermissionCustomerIdentitiesResponseBody</p>
     */
    public static class UserSourceBindings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomerUserId")
        private String customerUserId;

        @com.aliyun.core.annotation.NameInMap("Revision")
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("UserSourceId")
        private String userSourceId;

        @com.aliyun.core.annotation.NameInMap("UserSourceName")
        private String userSourceName;

        private UserSourceBindings(Builder builder) {
            this.customerUserId = builder.customerUserId;
            this.revision = builder.revision;
            this.userSourceId = builder.userSourceId;
            this.userSourceName = builder.userSourceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserSourceBindings create() {
            return builder().build();
        }

        /**
         * @return customerUserId
         */
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return userSourceId
         */
        public String getUserSourceId() {
            return this.userSourceId;
        }

        /**
         * @return userSourceName
         */
        public String getUserSourceName() {
            return this.userSourceName;
        }

        public static final class Builder {
            private String customerUserId; 
            private Long revision; 
            private String userSourceId; 
            private String userSourceName; 

            private Builder() {
            } 

            private Builder(UserSourceBindings model) {
                this.customerUserId = model.customerUserId;
                this.revision = model.revision;
                this.userSourceId = model.userSourceId;
                this.userSourceName = model.userSourceName;
            } 

            /**
             * <p>The business system user ID bound to the member under this business identity system.</p>
             * 
             * <strong>example:</strong>
             * <p>emp_001</p>
             */
            public Builder customerUserId(String customerUserId) {
                this.customerUserId = customerUserId;
                return this;
            }

            /**
             * <p>The incrementing revision number of this identity mapping record.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The unique identifier of the business identity system.</p>
             * 
             * <strong>example:</strong>
             * <p>dpus_01j8example001</p>
             */
            public Builder userSourceId(String userSourceId) {
                this.userSourceId = userSourceId;
                return this;
            }

            /**
             * <p>The display name of the business identity system.</p>
             * 
             * <strong>example:</strong>
             * <p>Retail ERP Account System</p>
             */
            public Builder userSourceName(String userSourceName) {
                this.userSourceName = userSourceName;
                return this;
            }

            public UserSourceBindings build() {
                return new UserSourceBindings(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDataPermissionCustomerIdentitiesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataPermissionCustomerIdentitiesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthorizedTableCount")
        private Integer authorizedTableCount;

        @com.aliyun.core.annotation.NameInMap("CustomerUserId")
        private String customerUserId;

        @com.aliyun.core.annotation.NameInMap("DepartmentNames")
        private java.util.List<String> departmentNames;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("EmployeeId")
        private String employeeId;

        @com.aliyun.core.annotation.NameInMap("EngineUser")
        private String engineUser;

        @com.aliyun.core.annotation.NameInMap("PrincipalId")
        private String principalId;

        @com.aliyun.core.annotation.NameInMap("PrincipalType")
        private String principalType;

        @com.aliyun.core.annotation.NameInMap("Revision")
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("UserSourceBindings")
        private java.util.List<UserSourceBindings> userSourceBindings;

        @com.aliyun.core.annotation.NameInMap("UserSourceId")
        private String userSourceId;

        private Items(Builder builder) {
            this.authorizedTableCount = builder.authorizedTableCount;
            this.customerUserId = builder.customerUserId;
            this.departmentNames = builder.departmentNames;
            this.displayName = builder.displayName;
            this.email = builder.email;
            this.employeeId = builder.employeeId;
            this.engineUser = builder.engineUser;
            this.principalId = builder.principalId;
            this.principalType = builder.principalType;
            this.revision = builder.revision;
            this.userSourceBindings = builder.userSourceBindings;
            this.userSourceId = builder.userSourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return authorizedTableCount
         */
        public Integer getAuthorizedTableCount() {
            return this.authorizedTableCount;
        }

        /**
         * @return customerUserId
         */
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        /**
         * @return departmentNames
         */
        public java.util.List<String> getDepartmentNames() {
            return this.departmentNames;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return employeeId
         */
        public String getEmployeeId() {
            return this.employeeId;
        }

        /**
         * @return engineUser
         */
        public String getEngineUser() {
            return this.engineUser;
        }

        /**
         * @return principalId
         */
        public String getPrincipalId() {
            return this.principalId;
        }

        /**
         * @return principalType
         */
        public String getPrincipalType() {
            return this.principalType;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return userSourceBindings
         */
        public java.util.List<UserSourceBindings> getUserSourceBindings() {
            return this.userSourceBindings;
        }

        /**
         * @return userSourceId
         */
        public String getUserSourceId() {
            return this.userSourceId;
        }

        public static final class Builder {
            private Integer authorizedTableCount; 
            private String customerUserId; 
            private java.util.List<String> departmentNames; 
            private String displayName; 
            private String email; 
            private String employeeId; 
            private String engineUser; 
            private String principalId; 
            private String principalType; 
            private Long revision; 
            private java.util.List<UserSourceBindings> userSourceBindings; 
            private String userSourceId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.authorizedTableCount = model.authorizedTableCount;
                this.customerUserId = model.customerUserId;
                this.departmentNames = model.departmentNames;
                this.displayName = model.displayName;
                this.email = model.email;
                this.employeeId = model.employeeId;
                this.engineUser = model.engineUser;
                this.principalId = model.principalId;
                this.principalType = model.principalType;
                this.revision = model.revision;
                this.userSourceBindings = model.userSourceBindings;
                this.userSourceId = model.userSourceId;
            } 

            /**
             * <p>The number of controlled tables that the member has been authorized to access in the current database.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder authorizedTableCount(Integer authorizedTableCount) {
                this.authorizedTableCount = authorizedTableCount;
                return this;
            }

            /**
             * <p>The business system user ID bound to the member under the currently selected business identity system. An empty string is returned if it is not bound.</p>
             * 
             * <strong>example:</strong>
             * <p>emp_001</p>
             */
            public Builder customerUserId(String customerUserId) {
                this.customerUserId = customerUserId;
                return this;
            }

            /**
             * <p>The list of names of the departments to which the member belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;华东销售部&quot;,&quot;零售运营组&quot;]</p>
             */
            public Builder departmentNames(java.util.List<String> departmentNames) {
                this.departmentNames = departmentNames;
                return this;
            }

            /**
             * <p>The display name of the member.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The corporate email associated with the member. An empty string is returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:zhangsan@example.com">zhangsan@example.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The corporate employee ID associated with the member. An empty string is returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>084102</p>
             */
            public Builder employeeId(String employeeId) {
                this.employeeId = employeeId;
                return this;
            }

            /**
             * <p>The name of the execution account corresponding to the member in the current database. An empty string is returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>ada_u_01j8example001</p>
             */
            public Builder engineUser(String engineUser) {
                this.engineUser = engineUser;
                return this;
            }

            /**
             * <p>The stable principal_id of the member in ADA.</p>
             * 
             * <strong>example:</strong>
             * <p>ada-1000000000000001</p>
             */
            public Builder principalId(String principalId) {
                this.principalId = principalId;
                return this;
            }

            /**
             * <p>The principal type of the member. Valid values: User and RamRole.</p>
             * 
             * <strong>example:</strong>
             * <p>User</p>
             */
            public Builder principalType(String principalType) {
                this.principalType = principalType;
                return this;
            }

            /**
             * <p>The revision number of the mapping record of the member under the current business identity system. The value is 0 if it is not bound.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The list of binding details of the member under all business identity systems in the current database.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;UserSourceId&quot;:&quot;dpus_01j8example001&quot;,&quot;UserSourceName&quot;:&quot;零售 ERP 账号体系&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Revision&quot;:3}]</p>
             */
            public Builder userSourceBindings(java.util.List<UserSourceBindings> userSourceBindings) {
                this.userSourceBindings = userSourceBindings;
                return this;
            }

            /**
             * <p>The ID of the business identity system corresponding to the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>dpus_01j8example001</p>
             */
            public Builder userSourceId(String userSourceId) {
                this.userSourceId = userSourceId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDataPermissionCustomerIdentitiesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataPermissionCustomerIdentitiesResponseBody</p>
     */
    public static class Summary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MappedCount")
        private Integer mappedCount;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        @com.aliyun.core.annotation.NameInMap("UnmappedCount")
        private Integer unmappedCount;

        private Summary(Builder builder) {
            this.mappedCount = builder.mappedCount;
            this.totalCount = builder.totalCount;
            this.unmappedCount = builder.unmappedCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Summary create() {
            return builder().build();
        }

        /**
         * @return mappedCount
         */
        public Integer getMappedCount() {
            return this.mappedCount;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        /**
         * @return unmappedCount
         */
        public Integer getUnmappedCount() {
            return this.unmappedCount;
        }

        public static final class Builder {
            private Integer mappedCount; 
            private Integer totalCount; 
            private Integer unmappedCount; 

            private Builder() {
            } 

            private Builder(Summary model) {
                this.mappedCount = model.mappedCount;
                this.totalCount = model.totalCount;
                this.unmappedCount = model.unmappedCount;
            } 

            /**
             * <p>The number of members bound to a business system user ID under the current filter scope.</p>
             * 
             * <strong>example:</strong>
             * <p>98</p>
             */
            public Builder mappedCount(Integer mappedCount) {
                this.mappedCount = mappedCount;
                return this;
            }

            /**
             * <p>The total number of members under the current filter scope.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            /**
             * <p>The number of members not bound to a business system user ID under the current filter scope.</p>
             * 
             * <strong>example:</strong>
             * <p>22</p>
             */
            public Builder unmappedCount(Integer unmappedCount) {
                this.unmappedCount = unmappedCount;
                return this;
            }

            public Summary build() {
                return new Summary(this);
            } 

        } 

    }
}
