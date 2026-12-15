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
 * {@link DeleteArchiveRuleRequest} extends {@link RequestModel}
 *
 * <p>DeleteArchiveRuleRequest</p>
 */
public class DeleteArchiveRuleRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleName;

    private DeleteArchiveRuleRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.ruleName = builder.ruleName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteArchiveRuleRequest create() {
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
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
    }

    public static final class Builder extends Request.Builder<DeleteArchiveRuleRequest, Builder> {
        private String analyzerName; 
        private String ruleName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteArchiveRuleRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.ruleName = request.ruleName;
        } 

        /**
         * <p>The name of the analyzer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analyser1</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putBodyParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        /**
         * <p>The name of the archive rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rule1</p>
         */
        public Builder ruleName(String ruleName) {
            this.putBodyParameter("RuleName", ruleName);
            this.ruleName = ruleName;
            return this;
        }

        @Override
        public DeleteArchiveRuleRequest build() {
            return new DeleteArchiveRuleRequest(this);
        } 

    } 

}
