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
 * {@link GetAnalyzedResourceRequest} extends {@link RequestModel}
 *
 * <p>GetAnalyzedResourceRequest</p>
 */
public class GetAnalyzedResourceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceArn;

    private GetAnalyzedResourceRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.resourceArn = builder.resourceArn;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAnalyzedResourceRequest create() {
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
     * @return resourceArn
     */
    public String getResourceArn() {
        return this.resourceArn;
    }

    public static final class Builder extends Request.Builder<GetAnalyzedResourceRequest, Builder> {
        private String analyzerName; 
        private String resourceArn; 

        private Builder() {
            super();
        } 

        private Builder(GetAnalyzedResourceRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.resourceArn = request.resourceArn;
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
         * <p>The resource ARN.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1944809621972557:role/testrole</p>
         */
        public Builder resourceArn(String resourceArn) {
            this.putQueryParameter("ResourceArn", resourceArn);
            this.resourceArn = resourceArn;
            return this;
        }

        @Override
        public GetAnalyzedResourceRequest build() {
            return new GetAnalyzedResourceRequest(this);
        } 

    } 

}
