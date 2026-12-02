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
 * {@link ListSqlFilesRequest} extends {@link RequestModel}
 *
 * <p>ListSqlFilesRequest</p>
 */
public class ListSqlFilesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("fuzzySqlFileName")
    private String fuzzySqlFileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("parentId")
    private String parentId;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ListSqlFilesRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.fuzzySqlFileName = builder.fuzzySqlFileName;
        this.parentId = builder.parentId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSqlFilesRequest create() {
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
     * @return fuzzySqlFileName
     */
    public String getFuzzySqlFileName() {
        return this.fuzzySqlFileName;
    }

    /**
     * @return parentId
     */
    public String getParentId() {
        return this.parentId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListSqlFilesRequest, Builder> {
        private String namespace; 
        private String fuzzySqlFileName; 
        private String parentId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListSqlFilesRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.fuzzySqlFileName = request.fuzzySqlFileName;
            this.parentId = request.parentId;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The project name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The name of the query script for fuzzy matching.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis</p>
         */
        public Builder fuzzySqlFileName(String fuzzySqlFileName) {
            this.putQueryParameter("fuzzySqlFileName", fuzzySqlFileName);
            this.fuzzySqlFileName = fuzzySqlFileName;
            return this;
        }

        /**
         * <p>The ID of the parent folder.</p>
         * 
         * <strong>example:</strong>
         * <p>f47ac10b-58cc-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder parentId(String parentId) {
            this.putQueryParameter("parentId", parentId);
            this.parentId = parentId;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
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
        public ListSqlFilesRequest build() {
            return new ListSqlFilesRequest(this);
        } 

    } 

}
