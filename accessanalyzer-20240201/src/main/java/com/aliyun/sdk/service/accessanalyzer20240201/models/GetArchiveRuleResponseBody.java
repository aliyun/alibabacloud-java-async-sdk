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
 * {@link GetArchiveRuleResponseBody} extends {@link TeaModel}
 *
 * <p>GetArchiveRuleResponseBody</p>
 */
public class GetArchiveRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ArchiveRule")
    private ArchiveRule archiveRule;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetArchiveRuleResponseBody(Builder builder) {
        this.archiveRule = builder.archiveRule;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetArchiveRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return archiveRule
     */
    public ArchiveRule getArchiveRule() {
        return this.archiveRule;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private ArchiveRule archiveRule; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetArchiveRuleResponseBody model) {
            this.archiveRule = model.archiveRule;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The archive rule.</p>
         */
        public Builder archiveRule(ArchiveRule archiveRule) {
            this.archiveRule = archiveRule;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>B04F3228-49E3-5777-8DC6-91B83A9485D3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetArchiveRuleResponseBody build() {
            return new GetArchiveRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetArchiveRuleResponseBody} extends {@link TeaModel}
     *
     * <p>GetArchiveRuleResponseBody</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("MatchType")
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
             * <p>The key used by the filter for matching.</p>
             * 
             * <strong>example:</strong>
             * <p>Finding Type</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The match type.</p>
             * 
             * <strong>example:</strong>
             * <p>Contains</p>
             */
            public Builder matchType(String matchType) {
                this.matchType = matchType;
                return this;
            }

            /**
             * <p>The list of match values. Each filter supports up to 20 values. This parameter is not required when MatchType is set to Exists.</p>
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
    /**
     * 
     * {@link GetArchiveRuleResponseBody} extends {@link TeaModel}
     *
     * <p>GetArchiveRuleResponseBody</p>
     */
    public static class ArchiveRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Filter")
        private java.util.List<Filter> filter;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("UpdatedTime")
        private String updatedTime;

        private ArchiveRule(Builder builder) {
            this.createdTime = builder.createdTime;
            this.filter = builder.filter;
            this.ruleName = builder.ruleName;
            this.updatedTime = builder.updatedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ArchiveRule create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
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

        /**
         * @return updatedTime
         */
        public String getUpdatedTime() {
            return this.updatedTime;
        }

        public static final class Builder {
            private String createdTime; 
            private java.util.List<Filter> filter; 
            private String ruleName; 
            private String updatedTime; 

            private Builder() {
            } 

            private Builder(ArchiveRule model) {
                this.createdTime = model.createdTime;
                this.filter = model.filter;
                this.ruleName = model.ruleName;
                this.updatedTime = model.updatedTime;
            } 

            /**
             * <p>The time when the archive rule was created. The time is in ISO 8601 format and in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T07:56:59Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The list of filter conditions.</p>
             */
            public Builder filter(java.util.List<Filter> filter) {
                this.filter = filter;
                return this;
            }

            /**
             * <p>The name of the archive rule.</p>
             * 
             * <strong>example:</strong>
             * <p>rule-example</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>The time when the archive rule was last updated. The time is in ISO 8601 format and in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T07:56:59Z</p>
             */
            public Builder updatedTime(String updatedTime) {
                this.updatedTime = updatedTime;
                return this;
            }

            public ArchiveRule build() {
                return new ArchiveRule(this);
            } 

        } 

    }
}
