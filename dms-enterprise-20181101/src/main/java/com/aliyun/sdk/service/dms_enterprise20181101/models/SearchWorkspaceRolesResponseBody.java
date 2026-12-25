// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link SearchWorkspaceRolesResponseBody} extends {@link TeaModel}
 *
 * <p>SearchWorkspaceRolesResponseBody</p>
 */
public class SearchWorkspaceRolesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private String totalCount;

    private SearchWorkspaceRolesResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SearchWorkspaceRolesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public String getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Boolean success; 
        private String totalCount; 

        private Builder() {
        } 

        private Builder(SearchWorkspaceRolesResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>Indicates whether the workspace was deleted successfully.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The total number of workspaces that meet the specified conditions. This parameter is the same as TotalCount.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The next token.</p>
         * 
         * <strong>example:</strong>
         * <p>NesLoKLEdIZrKhDT7I2gS****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of entries returned for the request. This parameter is optional and is not returned by default.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(String totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public SearchWorkspaceRolesResponseBody build() {
            return new SearchWorkspaceRolesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SearchWorkspaceRolesResponseBody} extends {@link TeaModel}
     *
     * <p>SearchWorkspaceRolesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RoleId")
        private Long roleId;

        @com.aliyun.core.annotation.NameInMap("RoleName")
        private String roleName;

        @com.aliyun.core.annotation.NameInMap("RoleSource")
        private String roleSource;

        @com.aliyun.core.annotation.NameInMap("RoleSourceName")
        private String roleSourceName;

        private Data(Builder builder) {
            this.roleId = builder.roleId;
            this.roleName = builder.roleName;
            this.roleSource = builder.roleSource;
            this.roleSourceName = builder.roleSourceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return roleId
         */
        public Long getRoleId() {
            return this.roleId;
        }

        /**
         * @return roleName
         */
        public String getRoleName() {
            return this.roleName;
        }

        /**
         * @return roleSource
         */
        public String getRoleSource() {
            return this.roleSource;
        }

        /**
         * @return roleSourceName
         */
        public String getRoleSourceName() {
            return this.roleSourceName;
        }

        public static final class Builder {
            private Long roleId; 
            private String roleName; 
            private String roleSource; 
            private String roleSourceName; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.roleId = model.roleId;
                this.roleName = model.roleName;
                this.roleSource = model.roleSource;
                this.roleSourceName = model.roleSourceName;
            } 

            /**
             * <p>The role ID.</p>
             * <blockquote>
             * <p>Required when the IdentityType parameter is set to ROLE.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>MANAGER</p>
             */
            public Builder roleId(Long roleId) {
                this.roleId = roleId;
                return this;
            }

            /**
             * <p>The role name.</p>
             * 
             * <strong>example:</strong>
             * <p>SLBLogDefaultRole</p>
             */
            public Builder roleName(String roleName) {
                this.roleName = roleName;
                return this;
            }

            /**
             * <p>The source of the role.</p>
             * 
             * <strong>example:</strong>
             * <p>INNER</p>
             */
            public Builder roleSource(String roleSource) {
                this.roleSource = roleSource;
                return this;
            }

            /**
             * <p>The name of the source.</p>
             * 
             * <strong>example:</strong>
             * <p>inner</p>
             */
            public Builder roleSourceName(String roleSourceName) {
                this.roleSourceName = roleSourceName;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
