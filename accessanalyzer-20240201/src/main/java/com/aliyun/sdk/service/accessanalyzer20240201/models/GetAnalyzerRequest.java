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
 * {@link GetAnalyzerRequest} extends {@link RequestModel}
 *
 * <p>GetAnalyzerRequest</p>
 */
public class GetAnalyzerRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    private GetAnalyzerRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAnalyzerRequest create() {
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

    public static final class Builder extends Request.Builder<GetAnalyzerRequest, Builder> {
        private String analyzerName; 

        private Builder() {
            super();
        } 

        private Builder(GetAnalyzerRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
        } 

        /**
         * <p>The Analyzer name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analyzer1</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putQueryParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        @Override
        public GetAnalyzerRequest build() {
            return new GetAnalyzerRequest(this);
        } 

    } 

}
