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
 * {@link CreateContextDatabaseSyncConnectionRequest} extends {@link RequestModel}
 *
 * <p>CreateContextDatabaseSyncConnectionRequest</p>
 */
public class CreateContextDatabaseSyncConnectionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthKind")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authKind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisplayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EgressAllowlist")
    private java.util.List<String> egressAllowlist;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PluginId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String pluginId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceDomain")
    private String sourceDomain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateContextDatabaseSyncConnectionRequest(Builder builder) {
        super(builder);
        this.authKind = builder.authKind;
        this.clientToken = builder.clientToken;
        this.displayName = builder.displayName;
        this.egressAllowlist = builder.egressAllowlist;
        this.pluginId = builder.pluginId;
        this.sourceDomain = builder.sourceDomain;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateContextDatabaseSyncConnectionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authKind
     */
    public String getAuthKind() {
        return this.authKind;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return egressAllowlist
     */
    public java.util.List<String> getEgressAllowlist() {
        return this.egressAllowlist;
    }

    /**
     * @return pluginId
     */
    public String getPluginId() {
        return this.pluginId;
    }

    /**
     * @return sourceDomain
     */
    public String getSourceDomain() {
        return this.sourceDomain;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateContextDatabaseSyncConnectionRequest, Builder> {
        private String authKind; 
        private String clientToken; 
        private String displayName; 
        private java.util.List<String> egressAllowlist; 
        private String pluginId; 
        private String sourceDomain; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateContextDatabaseSyncConnectionRequest request) {
            super(request);
            this.authKind = request.authKind;
            this.clientToken = request.clientToken;
            this.displayName = request.displayName;
            this.egressAllowlist = request.egressAllowlist;
            this.pluginId = request.pluginId;
            this.sourceDomain = request.sourceDomain;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The authorization method. Valid values: app, pasted-url, static-secret, and none.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>app</p>
         */
        public Builder authKind(String authKind) {
            this.putQueryParameter("AuthKind", authKind);
            this.authKind = authKind;
            return this;
        }

        /**
         * <p>The idempotence token.</p>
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
         * <p>The display name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D Team DingTalk Data Source</p>
         */
        public Builder displayName(String displayName) {
            this.putQueryParameter("DisplayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The connection-level additional outbound whitelist used to allow other HTTPS origins required for the plugin to access the instance. Elements must be HTTPS origins without paths, query parameters, or fragments, with a maximum of 20 entries. The host must resolve to a public IP address. Passing an empty array indicates no additions. This parameter can only be submitted when the plugin returns UserEgressAllowlist=true.</p>
         */
        public Builder egressAllowlist(java.util.List<String> egressAllowlist) {
            String egressAllowlistShrink = shrink(egressAllowlist, "EgressAllowlist", "json");
            this.putQueryParameter("EgressAllowlist", egressAllowlistShrink);
            this.egressAllowlist = egressAllowlist;
            return this;
        }

        /**
         * <p>The plugin ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dingtalk</p>
         */
        public Builder pluginId(String pluginId) {
            this.putQueryParameter("PluginId", pluginId);
            this.pluginId = pluginId;
            return this;
        }

        /**
         * <p>The base URL of the private deployment instance, which can include a subpath such as <a href="https://kb.example.com/wiki">https://kb.example.com/wiki</a>. This parameter is required when the plugin returns UserSourceDomain=true. Only HTTPS absolute addresses are supported. The host must be a publicly accessible domain name, not an IP address or a wildcard. The URL cannot contain user information, query parameters, or fragments. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://kb.example.com/wiki">https://kb.example.com/wiki</a></p>
         */
        public Builder sourceDomain(String sourceDomain) {
            this.putQueryParameter("SourceDomain", sourceDomain);
            this.sourceDomain = sourceDomain;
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
        public CreateContextDatabaseSyncConnectionRequest build() {
            return new CreateContextDatabaseSyncConnectionRequest(this);
        } 

    } 

}
