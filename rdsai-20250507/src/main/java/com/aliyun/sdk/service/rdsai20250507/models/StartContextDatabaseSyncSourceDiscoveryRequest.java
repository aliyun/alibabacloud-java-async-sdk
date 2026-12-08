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
 * {@link StartContextDatabaseSyncSourceDiscoveryRequest} extends {@link RequestModel}
 *
 * <p>StartContextDatabaseSyncSourceDiscoveryRequest</p>
 */
public class StartContextDatabaseSyncSourceDiscoveryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DiscoveryScope")
    private String discoveryScope;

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

    private StartContextDatabaseSyncSourceDiscoveryRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.discoveryScope = builder.discoveryScope;
        this.parentKey = builder.parentKey;
        this.sourceId = builder.sourceId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartContextDatabaseSyncSourceDiscoveryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return discoveryScope
     */
    public String getDiscoveryScope() {
        return this.discoveryScope;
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

    public static final class Builder extends Request.Builder<StartContextDatabaseSyncSourceDiscoveryRequest, Builder> {
        private String clientToken; 
        private String discoveryScope; 
        private String parentKey; 
        private String sourceId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(StartContextDatabaseSyncSourceDiscoveryRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.discoveryScope = request.discoveryScope;
            this.parentKey = request.parentKey;
            this.sourceId = request.sourceId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The idempotency token.</p>
         * 
         * <strong>example:</strong>
         * <p>sync-connection-20260923-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The discovery scope. A value of full discovers the entire data source, and the expansion depth is determined by the datasource config. A value of children discovers only the direct child nodes of the node specified by ParentKey, with a fixed depth of 1. Default value: full.</p>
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
         * <p>The parent node identifier. This parameter is valid only when DiscoveryScope is set to children. The value is the NodeKey of the target node, and the format varies depending on the plug-in. For example, the format for Lark is feishu:folder:<token>. If this parameter is omitted or an empty string is passed, the root level is used. If this parameter is passed when DiscoveryScope is set to full, a 400 error (InvalidParameter) is returned.</p>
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
        public StartContextDatabaseSyncSourceDiscoveryRequest build() {
            return new StartContextDatabaseSyncSourceDiscoveryRequest(this);
        } 

    } 

}
