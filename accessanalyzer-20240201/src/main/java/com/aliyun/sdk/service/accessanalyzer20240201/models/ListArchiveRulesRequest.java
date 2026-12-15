// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link ListArchiveRulesRequest} extends {@link RequestModel}
 *
 * <p>ListArchiveRulesRequest</p>
 */
public class ListArchiveRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    private ListArchiveRulesRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListArchiveRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzerName
     */
    public String getAnalyzerName() {
        return this.analyzerName;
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

    public static final class Builder extends Request.Builder<ListArchiveRulesRequest, Builder> {
        private String analyzerName; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListArchiveRulesRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>The analyzer name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MyAnalyzer</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putQueryParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        /**
         * <p>The maximum number of archive rules to return in a single request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Leave this parameter empty for the first request. For subsequent requests, use the NextToken value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListArchiveRulesRequest build() {
            return new ListArchiveRulesRequest(this);
        } 

    } 

}
