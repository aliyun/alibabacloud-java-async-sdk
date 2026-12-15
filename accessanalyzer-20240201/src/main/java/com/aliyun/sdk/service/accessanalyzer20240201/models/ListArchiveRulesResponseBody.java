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
 * {@link ListArchiveRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListArchiveRulesResponseBody</p>
 */
public class ListArchiveRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ArchiveRules")
    private java.util.List<ArchiveRules> archiveRules;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListArchiveRulesResponseBody(Builder builder) {
        this.archiveRules = builder.archiveRules;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListArchiveRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return archiveRules
     */
    public java.util.List<ArchiveRules> getArchiveRules() {
        return this.archiveRules;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<ArchiveRules> archiveRules; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListArchiveRulesResponseBody model) {
            this.archiveRules = model.archiveRules;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of archive rules.</p>
         */
        public Builder archiveRules(java.util.List<ArchiveRules> archiveRules) {
            this.archiveRules = archiveRules;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListArchiveRulesResponseBody build() {
            return new ListArchiveRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListArchiveRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListArchiveRulesResponseBody</p>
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
             * <p>The field name of the filter condition.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceType</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The match type.</p>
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
    /**
     * 
     * {@link ListArchiveRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListArchiveRulesResponseBody</p>
     */
    public static class ArchiveRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Filter")
        private java.util.List<Filter> filter;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("UpdatedTime")
        private String updatedTime;

        private ArchiveRules(Builder builder) {
            this.createdTime = builder.createdTime;
            this.filter = builder.filter;
            this.ruleName = builder.ruleName;
            this.updatedTime = builder.updatedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ArchiveRules create() {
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

            private Builder(ArchiveRules model) {
                this.createdTime = model.createdTime;
                this.filter = model.filter;
                this.ruleName = model.ruleName;
                this.updatedTime = model.updatedTime;
            } 

            /**
             * <p>The time when the archive rule was created. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-01T08:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The list of filter conditions for the rule.</p>
             */
            public Builder filter(java.util.List<Filter> filter) {
                this.filter = filter;
                return this;
            }

            /**
             * <p>The name of the archive rule.</p>
             * 
             * <strong>example:</strong>
             * <p>ArchivePublicAccess</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>The time when the archive rule was last updated. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-01T10:00:00Z</p>
             */
            public Builder updatedTime(String updatedTime) {
                this.updatedTime = updatedTime;
                return this;
            }

            public ArchiveRules build() {
                return new ArchiveRules(this);
            } 

        } 

    }
}
