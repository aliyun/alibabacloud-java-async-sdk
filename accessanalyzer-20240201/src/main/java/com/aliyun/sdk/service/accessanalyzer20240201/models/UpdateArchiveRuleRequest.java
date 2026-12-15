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
 * {@link UpdateArchiveRuleRequest} extends {@link RequestModel}
 *
 * <p>UpdateArchiveRuleRequest</p>
 */
public class UpdateArchiveRuleRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyzerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Filter")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Filter> filter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleName;

    private UpdateArchiveRuleRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.filter = builder.filter;
        this.ruleName = builder.ruleName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateArchiveRuleRequest create() {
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
     * @return filter
     */
    public java.util.List<Filter> getFilter() {
        return this.filter;
    }

    /**
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
    }

    public static final class Builder extends Request.Builder<UpdateArchiveRuleRequest, Builder> {
        private String analyzerName; 
        private java.util.List<Filter> filter; 
        private String ruleName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateArchiveRuleRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.filter = request.filter;
            this.ruleName = request.ruleName;
        } 

        /**
         * <p>The name of the analyzer to which the archive rule belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MyAnalyzer</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putBodyParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        /**
         * <p>The list of filter conditions.</p>
         * <p>This parameter is required.</p>
         */
        public Builder filter(java.util.List<Filter> filter) {
            this.putBodyParameter("Filter", filter);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The name of the archive rule to update.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ArchivePublicAccess</p>
         */
        public Builder ruleName(String ruleName) {
            this.putBodyParameter("RuleName", ruleName);
            this.ruleName = ruleName;
            return this;
        }

        @Override
        public UpdateArchiveRuleRequest build() {
            return new UpdateArchiveRuleRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateArchiveRuleRequest} extends {@link TeaModel}
     *
     * <p>UpdateArchiveRuleRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        @com.aliyun.core.annotation.Validation(required = true)
        private String key;

        @com.aliyun.core.annotation.NameInMap("MatchType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String matchType;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private Filter(Builder builder) {
            this.key = builder.key;
            this.matchType = builder.matchType;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return matchType
         */
        public String getMatchType() {
            return this.matchType;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String key; 
            private String matchType; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.key = model.key;
                this.matchType = model.matchType;
                this.values = model.values;
            } 

            /**
             * <p>The field name of the filter condition.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceType</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The match type of the filter condition.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Equals</p>
             */
            public Builder matchType(String matchType) {
                this.matchType = matchType;
                return this;
            }

            /**
             * <p>The list of values for the filter condition.</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
}
