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
 * {@link SddpGetTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>SddpGetTemplateResponseBody</p>
 */
public class SddpGetTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CategoryList")
    private java.util.List<CategoryList> categoryList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpGetTemplateResponseBody(Builder builder) {
        this.categoryList = builder.categoryList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpGetTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return categoryList
     */
    public java.util.List<CategoryList> getCategoryList() {
        return this.categoryList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<CategoryList> categoryList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpGetTemplateResponseBody model) {
            this.categoryList = model.categoryList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of categories and recognition models of the built-in template. Each record is categorized by CategoryType.</p>
         */
        public Builder categoryList(java.util.List<CategoryList> categoryList) {
            this.categoryList = categoryList;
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

        public SddpGetTemplateResponseBody build() {
            return new SddpGetTemplateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpGetTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetTemplateResponseBody</p>
     */
    public static class CategoryList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryType")
        private Integer categoryType;

        @com.aliyun.core.annotation.NameInMap("Confidence")
        private String confidence;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IdentificationRuleNames")
        private String identificationRuleNames;

        @com.aliyun.core.annotation.NameInMap("LlmStatus")
        private Integer llmStatus;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ParentCategoryId")
        private Long parentCategoryId;

        @com.aliyun.core.annotation.NameInMap("RiskLevelId")
        private Long riskLevelId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private CategoryList(Builder builder) {
            this.categoryType = builder.categoryType;
            this.confidence = builder.confidence;
            this.description = builder.description;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.identificationRuleNames = builder.identificationRuleNames;
            this.llmStatus = builder.llmStatus;
            this.name = builder.name;
            this.parentCategoryId = builder.parentCategoryId;
            this.riskLevelId = builder.riskLevelId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CategoryList create() {
            return builder().build();
        }

        /**
         * @return categoryType
         */
        public Integer getCategoryType() {
            return this.categoryType;
        }

        /**
         * @return confidence
         */
        public String getConfidence() {
            return this.confidence;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return identificationRuleNames
         */
        public String getIdentificationRuleNames() {
            return this.identificationRuleNames;
        }

        /**
         * @return llmStatus
         */
        public Integer getLlmStatus() {
            return this.llmStatus;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return parentCategoryId
         */
        public Long getParentCategoryId() {
            return this.parentCategoryId;
        }

        /**
         * @return riskLevelId
         */
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Integer categoryType; 
            private String confidence; 
            private String description; 
            private Long gmtModified; 
            private Long id; 
            private String identificationRuleNames; 
            private Integer llmStatus; 
            private String name; 
            private Long parentCategoryId; 
            private Long riskLevelId; 
            private Integer status; 

            private Builder() {
            } 

            private Builder(CategoryList model) {
                this.categoryType = model.categoryType;
                this.confidence = model.confidence;
                this.description = model.description;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.identificationRuleNames = model.identificationRuleNames;
                this.llmStatus = model.llmStatus;
                this.name = model.name;
                this.parentCategoryId = model.parentCategoryId;
                this.riskLevelId = model.riskLevelId;
                this.status = model.status;
            } 

            /**
             * <p>The record type in the template tree. <code>0</code> indicates a category node used to organize models. <code>1</code> indicates a model that performs recognition. Only model IDs can be passed to SddpUpdateTemplateRuleStatus.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder categoryType(Integer categoryType) {
                this.categoryType = categoryType;
                return this;
            }

            /**
             * <p>The hit threshold configuration of the model, returned as a JSON object string. OSS object recognition primarily reads the unstructuredAsset field.</p>
             * <table>
             * <thead>
             * <tr>
             * <th>Key</th>
             * <th>JSON type</th>
             * <th>Description</th>
             * </tr>
             * </thead>
             * <tbody><tr>
             * <td><code>unstructuredAsset</code></td>
             * <td>integer</td>
             * <td>The minimum number of hits for unstructured assets. For example, if the value is 3, the threshold is 3 hits.</td>
             * </tr>
             * <tr>
             * <td><code>structuredAsset</code></td>
             * <td>number</td>
             * <td>The hit ratio for structured assets that may be provided in a shared model, ranging from 0 to 1. For example, 0.01 indicates 1%.</td>
             * </tr>
             * </tbody></table>
             * <pre><code class="language-json">{
             *   &quot;unstructuredAsset&quot;: 3,
             *   &quot;structuredAsset&quot;: 0.01
             * }
             * </code></pre>
             * 
             * <strong>example:</strong>
             * <p>{&quot;unstructuredAsset&quot;:1}</p>
             */
            public Builder confidence(String confidence) {
                this.confidence = confidence;
                return this;
            }

            /**
             * <p>The description of the category or recognition model.</p>
             * 
             * <strong>example:</strong>
             * <p>Identifies email addresses in files</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The last modification time of the category or model record, as a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797552000000</p>
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the category or recognition model.</p>
             * 
             * <strong>example:</strong>
             * <p>2601</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The names of the built-in rules associated with the recognition model.</p>
             * 
             * <strong>example:</strong>
             * <p>Email address</p>
             */
            public Builder identificationRuleNames(String identificationRuleNames) {
                this.identificationRuleNames = identificationRuleNames;
                return this;
            }

            /**
             * <p>The AI recognition switch. A value of <code>1</code> indicates that AI recognition is enabled for the model. A value of <code>0</code> indicates that AI recognition is disabled. The model switch is managed separately by the Status parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder llmStatus(Integer llmStatus) {
                this.llmStatus = llmStatus;
                return this;
            }

            /**
             * <p>The name of the category or recognition model.</p>
             * 
             * <strong>example:</strong>
             * <p>Email address</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the parent category.</p>
             * 
             * <strong>example:</strong>
             * <p>2600</p>
             */
            public Builder parentCategoryId(Long parentCategoryId) {
                this.parentCategoryId = parentCategoryId;
                return this;
            }

            /**
             * <p>The risk level ID. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> through <code>S10</code> in sequence. A larger number indicates a higher risk level. This level represents the risk associated with a model hit.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskLevelId(Long riskLevelId) {
                this.riskLevelId = riskLevelId;
                return this;
            }

            /**
             * <p>The model switch. A value of <code>1</code> indicates that the model is enabled for recognition. A value of <code>0</code> indicates that the model is disabled. You can use this parameter to adjust the data categories covered by the fixed OSS recognition template.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public CategoryList build() {
                return new CategoryList(this);
            } 

        } 

    }
}
