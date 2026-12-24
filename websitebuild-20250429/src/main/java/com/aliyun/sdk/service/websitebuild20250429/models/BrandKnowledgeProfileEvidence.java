// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link BrandKnowledgeProfileEvidence} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeProfileEvidence</p>
 */
public class BrandKnowledgeProfileEvidence extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Excerpt")
    private String excerpt;

    @com.aliyun.core.annotation.NameInMap("Field")
    private String field;

    @com.aliyun.core.annotation.NameInMap("PageId")
    private String pageId;

    @com.aliyun.core.annotation.NameInMap("Url")
    private String url;

    private BrandKnowledgeProfileEvidence(Builder builder) {
        this.excerpt = builder.excerpt;
        this.field = builder.field;
        this.pageId = builder.pageId;
        this.url = builder.url;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeProfileEvidence create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return excerpt
     */
    public String getExcerpt() {
        return this.excerpt;
    }

    /**
     * @return field
     */
    public String getField() {
        return this.field;
    }

    /**
     * @return pageId
     */
    public String getPageId() {
        return this.pageId;
    }

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    public static final class Builder {
        private String excerpt; 
        private String field; 
        private String pageId; 
        private String url; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeProfileEvidence model) {
            this.excerpt = model.excerpt;
            this.field = model.field;
            this.pageId = model.pageId;
            this.url = model.url;
        } 

        /**
         * Excerpt.
         */
        public Builder excerpt(String excerpt) {
            this.excerpt = excerpt;
            return this;
        }

        /**
         * Field.
         */
        public Builder field(String field) {
            this.field = field;
            return this;
        }

        /**
         * PageId.
         */
        public Builder pageId(String pageId) {
            this.pageId = pageId;
            return this;
        }

        /**
         * Url.
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        public BrandKnowledgeProfileEvidence build() {
            return new BrandKnowledgeProfileEvidence(this);
        } 

    } 

}
