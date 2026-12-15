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
 * {@link GetFindingRequest} extends {@link RequestModel}
 *
 * <p>GetFindingRequest</p>
 */
public class GetFindingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FindingId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String findingId;

    private GetFindingRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.findingId = builder.findingId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFindingRequest create() {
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

    public static final class Builder extends Request.Builder<GetFindingRequest, Builder> {
        private String analyzerName; 
        private String findingId; 

        private Builder() {
            super();
        } 

        private Builder(GetFindingRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.findingId = request.findingId;
        } 

        /**
         * <p>The name of the analyzer to which the finding belongs.</p>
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
         * <p>da167948-446e-4df8-b8cb-159a3930f148</p>
         */
        public Builder findingId(String findingId) {
            this.putQueryParameter("FindingId", findingId);
            this.findingId = findingId;
            return this;
        }

        @Override
        public GetFindingRequest build() {
            return new GetFindingRequest(this);
        } 

    } 

}
