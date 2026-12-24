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
 * {@link BrandKnowledgeClaim} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeClaim</p>
 */
public class BrandKnowledgeClaim extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Claim")
    private String claim;

    @com.aliyun.core.annotation.NameInMap("Excerpt")
    private String excerpt;

    @com.aliyun.core.annotation.NameInMap("SourceId")
    private String sourceId;

    @com.aliyun.core.annotation.NameInMap("SourceTitle")
    private String sourceTitle;

    private BrandKnowledgeClaim(Builder builder) {
        this.claim = builder.claim;
        this.excerpt = builder.excerpt;
        this.sourceId = builder.sourceId;
        this.sourceTitle = builder.sourceTitle;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeClaim create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return claim
     */
    public String getClaim() {
        return this.claim;
    }

    /**
     * @return excerpt
     */
    public String getExcerpt() {
        return this.excerpt;
    }

    /**
     * @return sourceId
     */
    public String getSourceId() {
        return this.sourceId;
    }

    /**
     * @return sourceTitle
     */
    public String getSourceTitle() {
        return this.sourceTitle;
    }

    public static final class Builder {
        private String claim; 
        private String excerpt; 
        private String sourceId; 
        private String sourceTitle; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeClaim model) {
            this.claim = model.claim;
            this.excerpt = model.excerpt;
            this.sourceId = model.sourceId;
            this.sourceTitle = model.sourceTitle;
        } 

        /**
         * Claim.
         */
        public Builder claim(String claim) {
            this.claim = claim;
            return this;
        }

        /**
         * Excerpt.
         */
        public Builder excerpt(String excerpt) {
            this.excerpt = excerpt;
            return this;
        }

        /**
         * SourceId.
         */
        public Builder sourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }

        /**
         * SourceTitle.
         */
        public Builder sourceTitle(String sourceTitle) {
            this.sourceTitle = sourceTitle;
            return this;
        }

        public BrandKnowledgeClaim build() {
            return new BrandKnowledgeClaim(this);
        } 

    } 

}
