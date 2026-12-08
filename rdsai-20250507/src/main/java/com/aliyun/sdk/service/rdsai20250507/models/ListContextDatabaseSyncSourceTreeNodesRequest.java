// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link ListContextDatabaseSyncSourceTreeNodesRequest} extends {@link RequestModel}
 *
 * <p>ListContextDatabaseSyncSourceTreeNodesRequest</p>
 */
public class ListContextDatabaseSyncSourceTreeNodesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DiscoveryScope")
    private String discoveryScope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ParentKey")
    private String parentKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private ListContextDatabaseSyncSourceTreeNodesRequest(Builder builder) {
        super(builder);
        this.discoveryScope = builder.discoveryScope;
        this.pageSize = builder.pageSize;
        this.parentKey = builder.parentKey;
        this.sourceId = builder.sourceId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListContextDatabaseSyncSourceTreeNodesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return discoveryScope
     */
    public String getDiscoveryScope() {
        return this.discoveryScope;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return parentKey
     */
    public String getParentKey() {
        return this.parentKey;
    }

    /**
     * @return sourceId
     */
    public String getSourceId() {
        return this.sourceId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<ListContextDatabaseSyncSourceTreeNodesRequest, Builder> {
        private String discoveryScope; 
        private Integer pageSize; 
        private String parentKey; 
        private String sourceId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(ListContextDatabaseSyncSourceTreeNodesRequest request) {
            super(request);
            this.discoveryScope = request.discoveryScope;
            this.pageSize = request.pageSize;
            this.parentKey = request.parentKey;
            this.sourceId = request.sourceId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The read scope. If set to full, a flat array of all discovered nodes in the entire data source is returned without pagination. If set to children, only the direct child nodes of the node specified by ParentKey are returned, and the number of returned nodes is limited by PageSize. Default value: full.</p>
         * 
         * <strong>example:</strong>
         * <p>children</p>
         */
        public Builder discoveryScope(String discoveryScope) {
            this.putQueryParameter("DiscoveryScope", discoveryScope);
            this.discoveryScope = discoveryScope;
            return this;
        }

        /**
         * <p>The maximum number of nodes to return. This parameter takes effect only when DiscoveryScope is set to children. Default value: 200. Minimum value: 1. Maximum value: 1000. If a value greater than 1000 is passed, it is truncated to 1000. This operation does not support cursors, and you cannot paginate to read the excess nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The parent node identifier. This parameter takes effect only when DiscoveryScope is set to children. The value is the NodeKey of the target node, and the format varies based on the plugin. For example, the format for Lark is feishu:folder:<token>. If this parameter is omitted or an empty string is passed, the root level is queried. This parameter is ignored when DiscoveryScope is set to full.</p>
         * 
         * <strong>example:</strong>
         * <p>feishu:folder:abc</p>
         */
        public Builder parentKey(String parentKey) {
            this.putQueryParameter("ParentKey", parentKey);
            this.parentKey = parentKey;
            return this;
        }

        /**
         * <p>The data source ID, which is a system-generated UUID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder sourceId(String sourceId) {
            this.putQueryParameter("SourceId", sourceId);
            this.sourceId = sourceId;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-as1llqmkol****</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public ListContextDatabaseSyncSourceTreeNodesRequest build() {
            return new ListContextDatabaseSyncSourceTreeNodesRequest(this);
        } 

    } 

}
