// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListWorkspaceAddonReleasesRequest} extends {@link RequestModel}
 *
 * <p>ListWorkspaceAddonReleasesRequest</p>
 */
public class ListWorkspaceAddonReleasesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("addonName")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> addonName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("envType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String envType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListWorkspaceAddonReleasesRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.addonName = builder.addonName;
        this.envType = builder.envType;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListWorkspaceAddonReleasesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return addonName
     */
    public java.util.List<String> getAddonName() {
        return this.addonName;
    }

    /**
     * @return envType
     */
    public String getEnvType() {
        return this.envType;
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

    public static final class Builder extends Request.Builder<ListWorkspaceAddonReleasesRequest, Builder> {
        private String workspace; 
        private java.util.List<String> addonName; 
        private String envType; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListWorkspaceAddonReleasesRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.addonName = request.addonName;
            this.envType = request.envType;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>The name of the workspace to query. The workspace must exist under the current account.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The list of add-on names to query. You can specify 1 to 50 unique names.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;cloud-acs-ecs-monitor&quot;]</p>
         */
        public Builder addonName(java.util.List<String> addonName) {
            String addonNameShrink = shrink(addonName, "addonName", "simple");
            this.putQueryParameter("addonName", addonNameShrink);
            this.addonName = addonName;
            return this;
        }

        /**
         * <p>The environment type. You can specify only one environment type per query. All returned releases belong to this environment type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud</p>
         */
        public Builder envType(String envType) {
            this.putQueryParameter("envType", envType);
            this.envType = envType;
            return this;
        }

        /**
         * <p>The maximum number of releases to return on each page. If this parameter is omitted or set to 0, the default value 100 is used. The maximum value is 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Do not specify this parameter for the first request. For subsequent requests, use the nextToken value returned from the previous page. An empty response indicates that no more pages are available. The example only shows the format. Do not construct the token manually.</p>
         * 
         * <strong>example:</strong>
         * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListWorkspaceAddonReleasesRequest build() {
            return new ListWorkspaceAddonReleasesRequest(this);
        } 

    } 

}
