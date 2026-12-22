// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms20250414.models;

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
 * {@link DescribeDataAgentUserPermissionsRequest} extends {@link RequestModel}
 *
 * <p>DescribeDataAgentUserPermissionsRequest</p>
 */
public class DescribeDataAgentUserPermissionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabaseScopes")
    private java.util.List<DatabaseScopes> databaseScopes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserKey")
    private String userKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private DescribeDataAgentUserPermissionsRequest(Builder builder) {
        super(builder);
        this.databaseScopes = builder.databaseScopes;
        this.userKey = builder.userKey;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDataAgentUserPermissionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return databaseScopes
     */
    public java.util.List<DatabaseScopes> getDatabaseScopes() {
        return this.databaseScopes;
    }

    /**
     * @return userKey
     */
    public String getUserKey() {
        return this.userKey;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<DescribeDataAgentUserPermissionsRequest, Builder> {
        private java.util.List<DatabaseScopes> databaseScopes; 
        private String userKey; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeDataAgentUserPermissionsRequest request) {
            super(request);
            this.databaseScopes = request.databaseScopes;
            this.userKey = request.userKey;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The query scopes specified by database and table pairs. If this parameter is not specified, the entire workspace is queried. You can specify up to 1,000 database and table scopes, and the total number of table names across all scopes cannot exceed 1,000.</p>
         */
        public Builder databaseScopes(java.util.List<DatabaseScopes> databaseScopes) {
            String databaseScopesShrink = shrink(databaseScopes, "DatabaseScopes", "json");
            this.putQueryParameter("DatabaseScopes", databaseScopesShrink);
            this.databaseScopes = databaseScopes;
            return this;
        }

        /**
         * <p>The UID of the account to be queried or the principal identifier of the role. The maximum length is 128 characters. Account identifier example: <code>209074723538726xxx</code>. Role identifier example: <code>209074723538726xxx:rolexxx</code>. Full name rules override role wildcard rules.</p>
         * 
         * <strong>example:</strong>
         * <p>209074723538726xxx:rolexxx</p>
         */
        public Builder userKey(String userKey) {
            this.putQueryParameter("UserKey", userKey);
            this.userKey = userKey;
            return this;
        }

        /**
         * <p>The ID of the public workspace. The maximum length is 64 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>b5pvepooxfvcowb9gnpwfxxx</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public DescribeDataAgentUserPermissionsRequest build() {
            return new DescribeDataAgentUserPermissionsRequest(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDataAgentUserPermissionsRequest} extends {@link TeaModel}
     *
     * <p>DescribeDataAgentUserPermissionsRequest</p>
     */
    public static class DatabaseScopes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DatabaseKey")
        private String databaseKey;

        @com.aliyun.core.annotation.NameInMap("TableNames")
        private java.util.List<String> tableNames;

        private DatabaseScopes(Builder builder) {
            this.databaseKey = builder.databaseKey;
            this.tableNames = builder.tableNames;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DatabaseScopes create() {
            return builder().build();
        }

        /**
         * @return databaseKey
         */
        public String getDatabaseKey() {
            return this.databaseKey;
        }

        /**
         * @return tableNames
         */
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

        public static final class Builder {
            private String databaseKey; 
            private java.util.List<String> tableNames; 

            private Builder() {
            } 

            private Builder(DatabaseScopes model) {
                this.databaseKey = model.databaseKey;
                this.tableNames = model.tableNames;
            } 

            /**
             * <p>The database identifier for this query scope. Wildcard <code>*</code> is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder databaseKey(String databaseKey) {
                this.databaseKey = databaseKey;
                return this;
            }

            /**
             * <p>The list of table names to query permissions for in this database. Wildcard <code>*</code> is supported. If this parameter is empty, tables are not filtered by name.</p>
             */
            public Builder tableNames(java.util.List<String> tableNames) {
                this.tableNames = tableNames;
                return this;
            }

            public DatabaseScopes build() {
                return new DatabaseScopes(this);
            } 

        } 

    }
}
