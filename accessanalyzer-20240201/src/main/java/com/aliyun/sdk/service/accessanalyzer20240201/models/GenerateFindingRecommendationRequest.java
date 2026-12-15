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
 * {@link GenerateFindingRecommendationRequest} extends {@link RequestModel}
 *
 * <p>GenerateFindingRecommendationRequest</p>
 */
public class GenerateFindingRecommendationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FindingId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String findingId;

    private GenerateFindingRecommendationRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.findingId = builder.findingId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateFindingRecommendationRequest create() {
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

    public static final class Builder extends Request.Builder<GenerateFindingRecommendationRequest, Builder> {
        private String analyzerName; 
        private String findingId; 

        private Builder() {
            super();
        } 

        private Builder(GenerateFindingRecommendationRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.findingId = request.findingId;
        } 

        /**
         * <p>The name of the analyzer.</p>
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
         * <p>The ID of the finding.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>fd0c7370-3cae-4c80-a01d-6a05dfb707e4</p>
         */
        public Builder findingId(String findingId) {
            this.putQueryParameter("FindingId", findingId);
            this.findingId = findingId;
            return this;
        }

        @Override
        public GenerateFindingRecommendationRequest build() {
            return new GenerateFindingRecommendationRequest(this);
        } 

    } 

}
