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
 * {@link DeleteAnalyzerRequest} extends {@link RequestModel}
 *
 * <p>DeleteAnalyzerRequest</p>
 */
public class DeleteAnalyzerRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    private DeleteAnalyzerRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAnalyzerRequest create() {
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

    public static final class Builder extends Request.Builder<DeleteAnalyzerRequest, Builder> {
        private String analyzerName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteAnalyzerRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
        } 

        /**
         * <p>The analyzer name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testAnalyzer</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putBodyParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        @Override
        public DeleteAnalyzerRequest build() {
            return new DeleteAnalyzerRequest(this);
        } 

    } 

}
