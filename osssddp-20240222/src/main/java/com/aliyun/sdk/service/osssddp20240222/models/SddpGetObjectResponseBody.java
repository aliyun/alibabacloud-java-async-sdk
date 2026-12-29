// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpGetObjectResponseBody} extends {@link TeaModel}
 *
 * <p>SddpGetObjectResponseBody</p>
 */
public class SddpGetObjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OssObjectDetail")
    private OssObjectDetail ossObjectDetail;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpGetObjectResponseBody(Builder builder) {
        this.ossObjectDetail = builder.ossObjectDetail;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpGetObjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ossObjectDetail
     */
    public OssObjectDetail getOssObjectDetail() {
        return this.ossObjectDetail;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private OssObjectDetail ossObjectDetail; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpGetObjectResponseBody model) {
            this.ossObjectDetail = model.ossObjectDetail;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of rule hits for the current object.</p>
         */
        public Builder ossObjectDetail(OssObjectDetail ossObjectDetail) {
            this.ossObjectDetail = ossObjectDetail;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpGetObjectResponseBody build() {
            return new SddpGetObjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpGetObjectResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetObjectResponseBody</p>
     */
    public static class ModelTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ModelTags(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelTags create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(ModelTags model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the model tag.</p>
             * 
             * <strong>example:</strong>
             * <p>101</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the model tag. This field is available only when the name is included in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>Sensitive data</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ModelTags build() {
                return new ModelTags(this);
            } 

        } 

    }
    /**
     * 
     * {@link SddpGetObjectResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetObjectResponseBody</p>
     */
    public static class RuleList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryName")
        private String categoryName;

        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("ModelTags")
        private java.util.List<ModelTags> modelTags;

        @com.aliyun.core.annotation.NameInMap("RiskLevelId")
        private Long riskLevelId;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("SampleList")
        private java.util.List<String> sampleList;

        @com.aliyun.core.annotation.NameInMap("SampleListString")
        private String sampleListString;

        private RuleList(Builder builder) {
            this.categoryName = builder.categoryName;
            this.count = builder.count;
            this.modelTags = builder.modelTags;
            this.riskLevelId = builder.riskLevelId;
            this.ruleName = builder.ruleName;
            this.sampleList = builder.sampleList;
            this.sampleListString = builder.sampleListString;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleList create() {
            return builder().build();
        }

        /**
         * @return categoryName
         */
        public String getCategoryName() {
            return this.categoryName;
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return modelTags
         */
        public java.util.List<ModelTags> getModelTags() {
            return this.modelTags;
        }

        /**
         * @return riskLevelId
         */
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return sampleList
         */
        public java.util.List<String> getSampleList() {
            return this.sampleList;
        }

        /**
         * @return sampleListString
         */
        public String getSampleListString() {
            return this.sampleListString;
        }

        public static final class Builder {
            private String categoryName; 
            private Long count; 
            private java.util.List<ModelTags> modelTags; 
            private Long riskLevelId; 
            private String ruleName; 
            private java.util.List<String> sampleList; 
            private String sampleListString; 

            private Builder() {
            } 

            private Builder(RuleList model) {
                this.categoryName = model.categoryName;
                this.count = model.count;
                this.modelTags = model.modelTags;
                this.riskLevelId = model.riskLevelId;
                this.ruleName = model.ruleName;
                this.sampleList = model.sampleList;
                this.sampleListString = model.sampleListString;
            } 

            /**
             * <p>The categorization name of the rule hits.</p>
             * 
             * <strong>example:</strong>
             * <p>Contact information</p>
             */
            public Builder categoryName(String categoryName) {
                this.categoryName = categoryName;
                return this;
            }

            /**
             * <p>The number of times the rule is hit.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The list of tags associated with the hit model.</p>
             */
            public Builder modelTags(java.util.List<ModelTags> modelTags) {
                this.modelTags = modelTags;
                return this;
            }

            /**
             * <p>The risk level of the rule hits. The risk level ID. An ID of <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskLevelId(Long riskLevelId) {
                this.riskLevelId = riskLevelId;
                return this;
            }

            /**
             * <p>The name of the hit recognition rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Email address</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>The list of hit samples returned for the rule.</p>
             */
            public Builder sampleList(java.util.List<String> sampleList) {
                this.sampleList = sampleList;
                return this;
            }

            /**
             * <p>The original JSON array string of the hit samples. After parsing, it becomes a string array where each string represents a sample. For example, the following array contains one email sample. You can directly use the parsed SampleList field.</p>
             * <pre><code class="language-json">[
             *   &quot;name@example.com&quot;
             * ]
             * </code></pre>
             * 
             * <strong>example:</strong>
             * <p>[&quot;<a href="mailto:name@example.com">name@example.com</a>&quot;]</p>
             */
            public Builder sampleListString(String sampleListString) {
                this.sampleListString = sampleListString;
                return this;
            }

            public RuleList build() {
                return new RuleList(this);
            } 

        } 

    }
    /**
     * 
     * {@link SddpGetObjectResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetObjectResponseBody</p>
     */
    public static class OssObjectDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RuleList")
        private java.util.List<RuleList> ruleList;

        private OssObjectDetail(Builder builder) {
            this.ruleList = builder.ruleList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OssObjectDetail create() {
            return builder().build();
        }

        /**
         * @return ruleList
         */
        public java.util.List<RuleList> getRuleList() {
            return this.ruleList;
        }

        public static final class Builder {
            private java.util.List<RuleList> ruleList; 

            private Builder() {
            } 

            private Builder(OssObjectDetail model) {
                this.ruleList = model.ruleList;
            } 

            /**
             * <p>The hit details sorted by rule ID. An empty list is returned if no rules are hit for the object.</p>
             */
            public Builder ruleList(java.util.List<RuleList> ruleList) {
                this.ruleList = ruleList;
                return this;
            }

            public OssObjectDetail build() {
                return new OssObjectDetail(this);
            } 

        } 

    }
}
