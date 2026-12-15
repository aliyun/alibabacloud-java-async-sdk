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
 * {@link GetFindingsStatisticsRequest} extends {@link RequestModel}
 *
 * <p>GetFindingsStatisticsRequest</p>
 */
public class GetFindingsStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    private GetFindingsStatisticsRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFindingsStatisticsRequest create() {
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

    public static final class Builder extends Request.Builder<GetFindingsStatisticsRequest, Builder> {
        private String analyzerName; 

        private Builder() {
            super();
        } 

        private Builder(GetFindingsStatisticsRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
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

        @Override
        public GetFindingsStatisticsRequest build() {
            return new GetFindingsStatisticsRequest(this);
        } 

    } 

}
