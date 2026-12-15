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
 * {@link GetFindingRecommendationRequest} extends {@link RequestModel}
 *
 * <p>GetFindingRecommendationRequest</p>
 */
public class GetFindingRecommendationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FindingId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String findingId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    private GetFindingRecommendationRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.findingId = builder.findingId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFindingRecommendationRequest create() {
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
     * @return findingId
     */
    public String getFindingId() {
        return this.findingId;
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

    public static final class Builder extends Request.Builder<GetFindingRecommendationRequest, Builder> {
        private String analyzerName; 
        private String findingId; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(GetFindingRecommendationRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.findingId = request.findingId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>The analyzer name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analyzer-example</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putQueryParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        /**
         * <p>The ID of the finding.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>fffdab46-bf80-4d2e-a9c5-cbcfa091f44a</p>
         */
        public Builder findingId(String findingId) {
            this.putQueryParameter("FindingId", findingId);
            this.findingId = findingId;
            return this;
        }

        /**
         * <p>The maximum number of governance recommendations to return in a single request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page of data. If this parameter is empty, the first page is returned.</p>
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
        public GetFindingRecommendationRequest build() {
            return new GetFindingRecommendationRequest(this);
        } 

    } 

}
