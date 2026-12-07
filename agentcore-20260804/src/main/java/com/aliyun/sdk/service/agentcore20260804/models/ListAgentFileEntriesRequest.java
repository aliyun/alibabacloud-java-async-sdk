// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link ListAgentFileEntriesRequest} extends {@link RequestModel}
 *
 * <p>ListAgentFileEntriesRequest</p>
 */
public class ListAgentFileEntriesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("directory")
    private String directory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("kind")
    private String kind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("serviceEndpointId")
    private String serviceEndpointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("skip")
    private Integer skip;

    private ListAgentFileEntriesRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.agentId = builder.agentId;
        this.directory = builder.directory;
        this.keyword = builder.keyword;
        this.kind = builder.kind;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.serviceEndpointId = builder.serviceEndpointId;
        this.skip = builder.skip;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentFileEntriesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return directory
     */
    public String getDirectory() {
        return this.directory;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return kind
     */
    public String getKind() {
        return this.kind;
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
     * @return serviceEndpointId
     */
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    /**
     * @return skip
     */
    public Integer getSkip() {
        return this.skip;
    }

    public static final class Builder extends Request.Builder<ListAgentFileEntriesRequest, Builder> {
        private String workspaceId; 
        private String agentId; 
        private String directory; 
        private String keyword; 
        private String kind; 
        private Integer maxResults; 
        private String nextToken; 
        private String serviceEndpointId; 
        private Integer skip; 

        private Builder() {
            super();
        } 

        private Builder(ListAgentFileEntriesRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.agentId = request.agentId;
            this.directory = request.directory;
            this.keyword = request.keyword;
            this.kind = request.kind;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.serviceEndpointId = request.serviceEndpointId;
            this.skip = request.skip;
        } 

        /**
         * <p>The ID of the workspace to which the agent belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-01</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The ID of the agent whose files are to be managed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-01</p>
         */
        public Builder agentId(String agentId) {
            this.putPathParameter("agentId", agentId);
            this.agentId = agentId;
            return this;
        }

        /**
         * <p>The path of the parent directory in the selected file space. The root directory is /, and subdirectories end with /. If omitted, items are listed from the root directory.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/</p>
         */
        public Builder directory(String directory) {
            this.putQueryParameter("directory", directory);
            this.directory = directory;
            return this;
        }

        /**
         * <p>Filters the current directory by item name. If omitted, all direct children are listed.</p>
         * 
         * <strong>example:</strong>
         * <p>notes</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The item type. Valid values:</p>
         * <ul>
         * <li>FILE: File.</li>
         * <li>DIRECTORY: Directory.
         * If omitted, both files and directories are listed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FILE</p>
         */
        public Builder kind(String kind) {
            this.putQueryParameter("kind", kind);
            this.kind = kind;
            return this;
        }

        /**
         * <p>The maximum number of items to return in a single request. If omitted or set to 0, the value defaults to 20. If the value exceeds 100, it is capped at 100. Negative values are invalid.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Omit this parameter for the first request. For subsequent requests, pass the token exactly as returned. The directory, keyword, and type must remain consistent.</p>
         * 
         * <strong>example:</strong>
         * <p>page-token-02</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected. The pagination token applies only to the original space.</p>
         * 
         * <strong>example:</strong>
         * <p>se-example</p>
         */
        public Builder serviceEndpointId(String serviceEndpointId) {
            this.putQueryParameter("serviceEndpointId", serviceEndpointId);
            this.serviceEndpointId = serviceEndpointId;
            return this;
        }

        /**
         * <p>The number of matched items to skip. Default value: 0. If a token is specified, items are skipped starting from the position of the token.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder skip(Integer skip) {
            this.putQueryParameter("skip", skip);
            this.skip = skip;
            return this;
        }

        @Override
        public ListAgentFileEntriesRequest build() {
            return new ListAgentFileEntriesRequest(this);
        } 

    } 

}
