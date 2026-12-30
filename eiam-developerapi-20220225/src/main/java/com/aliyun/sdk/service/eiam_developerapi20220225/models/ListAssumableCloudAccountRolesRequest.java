// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam_developerapi20220225.models;

import com.aliyun.sdk.gateway.eiam.dev.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eiam.dev.models.*;

/**
 * 
 * {@link ListAssumableCloudAccountRolesRequest} extends {@link RequestModel}
 *
 * <p>ListAssumableCloudAccountRolesRequest</p>
 */
public class ListAssumableCloudAccountRolesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instanceId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String instanceId;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Authorization")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authorization;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includePermissionTemplateRoles")
    private Boolean includePermissionTemplateRoles;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListAssumableCloudAccountRolesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.instanceId = builder.instanceId;
        this.authorization = builder.authorization;
        this.includePermissionTemplateRoles = builder.includePermissionTemplateRoles;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAssumableCloudAccountRolesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return authorization
     */
    public String getAuthorization() {
        return this.authorization;
    }

    /**
     * @return includePermissionTemplateRoles
     */
    public Boolean getIncludePermissionTemplateRoles() {
        return this.includePermissionTemplateRoles;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    public static final class Builder extends Request.Builder<ListAssumableCloudAccountRolesRequest, Builder> {
        private String regionId; 
        private String instanceId; 
        private String authorization; 
        private Boolean includePermissionTemplateRoles; 
        private Long maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListAssumableCloudAccountRolesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.instanceId = request.instanceId;
            this.authorization = request.authorization;
            this.includePermissionTemplateRoles = request.includePermissionTemplateRoles;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the target IDaaS instance. Maximum length: 64 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The OAuth 2.0 access token issued by IDaaS. Use Bearer authentication and keep a space between Bearer and the token.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Bearer xxxxxx</p>
         */
        public Builder authorization(String authorization) {
            this.putHeaderParameter("Authorization", authorization);
            this.authorization = authorization;
            return this;
        }

        /**
         * <p>Specifies whether to also query roles authorized through permission templates. Default value: false, which means only directly authorized roles are queried. If set to true, the results of both authorization methods are merged, deduplicated by role ID, and paginated. The same setting must be used for each page turn.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includePermissionTemplateRoles(Boolean includePermissionTemplateRoles) {
            this.putQueryParameter("includePermissionTemplateRoles", includePermissionTemplateRoles);
            this.includePermissionTemplateRoles = includePermissionTemplateRoles;
            return this;
        }

        /**
         * <p>The maximum number of roles to return per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Do not pass this parameter in the first query. For subsequent requests, pass the nextToken returned from the previous page as is. Do not pass this parameter when switching the query mode.</p>
         * 
         * <strong>example:</strong>
         * <p>NTxxxxxexample</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListAssumableCloudAccountRolesRequest build() {
            return new ListAssumableCloudAccountRolesRequest(this);
        } 

    } 

}
