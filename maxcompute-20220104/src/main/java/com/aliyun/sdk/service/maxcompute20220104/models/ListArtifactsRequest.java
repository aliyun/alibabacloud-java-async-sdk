// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListArtifactsRequest} extends {@link RequestModel}
 *
 * <p>ListArtifactsRequest</p>
 */
public class ListArtifactsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("archived")
    private Boolean archived;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("conversationId")
    private String conversationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("managedOnly")
    private Boolean managedOnly;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("search")
    private String search;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private ListArtifactsRequest(Builder builder) {
        super(builder);
        this.archived = builder.archived;
        this.conversationId = builder.conversationId;
        this.managedOnly = builder.managedOnly;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.search = builder.search;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListArtifactsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return archived
     */
    public Boolean getArchived() {
        return this.archived;
    }

    /**
     * @return conversationId
     */
    public String getConversationId() {
        return this.conversationId;
    }

    /**
     * @return managedOnly
     */
    public Boolean getManagedOnly() {
        return this.managedOnly;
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
     * @return search
     */
    public String getSearch() {
        return this.search;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ListArtifactsRequest, Builder> {
        private Boolean archived; 
        private String conversationId; 
        private Boolean managedOnly; 
        private Integer maxResults; 
        private String nextToken; 
        private String search; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ListArtifactsRequest request) {
            super(request);
            this.archived = request.archived;
            this.conversationId = request.conversationId;
            this.managedOnly = request.managedOnly;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.search = request.search;
            this.type = request.type;
        } 

        /**
         * <p>The archive filter condition for managed dashboards. This parameter requires <code>managedOnly=true</code>. Set this parameter to <code>true</code> to query archived dashboards, or <code>false</code> to query unarchived dashboards. If you omit this parameter, dashboards in both states are returned.</p>
         */
        public Builder archived(Boolean archived) {
            this.putQueryParameter("archived", archived);
            this.archived = archived;
            return this;
        }

        /**
         * <p>Filters the results by conversation ID. Only artifacts generated in the specified conversation are returned. If you leave this parameter empty, all artifacts for the current account are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        public Builder conversationId(String conversationId) {
            this.putQueryParameter("conversationId", conversationId);
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>Specifies whether to return only managed dashboards. Default value: <code>false</code>. If you set this parameter to <code>true</code>, you can use the <code>archived</code> parameter to filter dashboards by archive status.</p>
         */
        public Builder managedOnly(Boolean managedOnly) {
            this.putQueryParameter("managedOnly", managedOnly);
            this.managedOnly = managedOnly;
            return this;
        }

        /**
         * <p>The maximum number of artifacts to return in the current request. Valid values: 1 to 200. Default value: 50.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Leave this parameter empty for the first query. For subsequent queries, pass the nextToken value returned in the previous response. If the returned nextToken is empty, no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjUwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Queries records whose artifact titles contain the specified text. The text can be up to 200 characters in length. When you paginate through the results, use the same filter conditions as the first query.</p>
         * 
         * <strong>example:</strong>
         * <p>Order dashboard</p>
         */
        public Builder search(String search) {
            this.putQueryParameter("search", search);
            this.search = search;
            return this;
        }

        /**
         * <p>Filters the results by artifact type. Valid values: dataset, table, chart, dashboard, report, sql, python, maxframe, and udf. If you leave this parameter empty, artifacts of all types are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>report</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public ListArtifactsRequest build() {
            return new ListArtifactsRequest(this);
        } 

    } 

}
