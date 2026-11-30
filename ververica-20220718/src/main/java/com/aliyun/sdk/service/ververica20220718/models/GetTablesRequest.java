// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link GetTablesRequest} extends {@link RequestModel}
 *
 * <p>GetTablesRequest</p>
 */
public class GetTablesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("catalogName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String catalogName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("databaseName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String databaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tableName")
    private String tableName;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private GetTablesRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.catalogName = builder.catalogName;
        this.databaseName = builder.databaseName;
        this.tableName = builder.tableName;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTablesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return catalogName
     */
    public String getCatalogName() {
        return this.catalogName;
    }

    /**
     * @return databaseName
     */
    public String getDatabaseName() {
        return this.databaseName;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<GetTablesRequest, Builder> {
        private String namespace; 
        private String catalogName; 
        private String databaseName; 
        private String tableName; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(GetTablesRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.catalogName = request.catalogName;
            this.databaseName = request.databaseName;
            this.tableName = request.tableName;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The project name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>u-gs3rgla9-default</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The catalog name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>paimon</p>
         */
        public Builder catalogName(String catalogName) {
            this.putPathParameter("catalogName", catalogName);
            this.catalogName = catalogName;
            return this;
        }

        /**
         * <p>The database name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>paimon-ods</p>
         */
        public Builder databaseName(String databaseName) {
            this.putPathParameter("databaseName", databaseName);
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>The table name. If this parameter is left empty, the information of all tables is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>item</p>
         */
        public Builder tableName(String tableName) {
            this.putQueryParameter("tableName", tableName);
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The workspace ID. You can view the ID by clicking <strong>More</strong> &gt; <strong>Workspace Details</strong> for the target workspace in the Realtime Compute for Apache Flink console, or call the ListEditableNamespace operation to query the workspaces on which you have edit permissions. The returned WorkspaceId is the workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public GetTablesRequest build() {
            return new GetTablesRequest(this);
        } 

    } 

}
