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
 * {@link BrandKnowledgeProfile} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeProfile</p>
 */
public class BrandKnowledgeProfile extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Advantages")
    private String advantages;

    @com.aliyun.core.annotation.NameInMap("Competitors")
    private java.util.List<BrandKnowledgeCompetitor> competitors;

    @com.aliyun.core.annotation.NameInMap("Faqs")
    private java.util.List<BrandKnowledgeFaq> faqs;

    @com.aliyun.core.annotation.NameInMap("IdentifierList")
    private java.util.List<String> identifierList;

    @com.aliyun.core.annotation.NameInMap("Keywords")
    private java.util.List<String> keywords;

    @com.aliyun.core.annotation.NameInMap("Positioning")
    private String positioning;

    @com.aliyun.core.annotation.NameInMap("Products")
    private String products;

    @com.aliyun.core.annotation.NameInMap("TargetAudience")
    private String targetAudience;

    @com.aliyun.core.annotation.NameInMap("WritingTone")
    private String writingTone;

    private BrandKnowledgeProfile(Builder builder) {
        this.advantages = builder.advantages;
        this.competitors = builder.competitors;
        this.faqs = builder.faqs;
        this.identifierList = builder.identifierList;
        this.keywords = builder.keywords;
        this.positioning = builder.positioning;
        this.products = builder.products;
        this.targetAudience = builder.targetAudience;
        this.writingTone = builder.writingTone;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeProfile create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return advantages
     */
    public String getAdvantages() {
        return this.advantages;
    }

    /**
     * @return competitors
     */
    public java.util.List<BrandKnowledgeCompetitor> getCompetitors() {
        return this.competitors;
    }

    /**
     * @return faqs
     */
    public java.util.List<BrandKnowledgeFaq> getFaqs() {
        return this.faqs;
    }

    /**
     * @return identifierList
     */
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    /**
     * @return keywords
     */
    public java.util.List<String> getKeywords() {
        return this.keywords;
    }

    /**
     * @return positioning
     */
    public String getPositioning() {
        return this.positioning;
    }

    /**
     * @return products
     */
    public String getProducts() {
        return this.products;
    }

    /**
     * @return targetAudience
     */
    public String getTargetAudience() {
        return this.targetAudience;
    }

    /**
     * @return writingTone
     */
    public String getWritingTone() {
        return this.writingTone;
    }

    public static final class Builder {
        private String advantages; 
        private java.util.List<BrandKnowledgeCompetitor> competitors; 
        private java.util.List<BrandKnowledgeFaq> faqs; 
        private java.util.List<String> identifierList; 
        private java.util.List<String> keywords; 
        private String positioning; 
        private String products; 
        private String targetAudience; 
        private String writingTone; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeProfile model) {
            this.advantages = model.advantages;
            this.competitors = model.competitors;
            this.faqs = model.faqs;
            this.identifierList = model.identifierList;
            this.keywords = model.keywords;
            this.positioning = model.positioning;
            this.products = model.products;
            this.targetAudience = model.targetAudience;
            this.writingTone = model.writingTone;
        } 

        /**
         * <p>The differentiating advantages of the brand.</p>
         * 
         * <strong>example:</strong>
         * <p>Implementation support based on business processes</p>
         */
        public Builder advantages(String advantages) {
            this.advantages = advantages;
            return this;
        }

        /**
         * <p>The confirmed competitors.</p>
         */
        public Builder competitors(java.util.List<BrandKnowledgeCompetitor> competitors) {
            this.competitors = competitors;
            return this;
        }

        /**
         * <p>The list of brand FAQs with answers.</p>
         */
        public Builder faqs(java.util.List<BrandKnowledgeFaq> faqs) {
            this.faqs = faqs;
            return this;
        }

        /**
         * <p>The confirmed brand aliases.</p>
         */
        public Builder identifierList(java.util.List<String> identifierList) {
            this.identifierList = identifierList;
            return this;
        }

        /**
         * <p>The list of core brand keywords.</p>
         */
        public Builder keywords(java.util.List<String> keywords) {
            this.keywords = keywords;
            return this;
        }

        /**
         * <p>The one-sentence brand positioning statement.</p>
         * 
         * <strong>example:</strong>
         * <p>Software service provider for small and medium-sized enterprises</p>
         */
        public Builder positioning(String positioning) {
            this.positioning = positioning;
            return this;
        }

        /**
         * <p>The core products and services of the brand.</p>
         * 
         * <strong>example:</strong>
         * <p>Enterprise collaboration software and implementation services</p>
         */
        public Builder products(String products) {
            this.products = products;
            return this;
        }

        /**
         * <p>The target audience of the brand.</p>
         * 
         * <strong>example:</strong>
         * <p>Operations teams of small and medium-sized enterprises</p>
         */
        public Builder targetAudience(String targetAudience) {
            this.targetAudience = targetAudience;
            return this;
        }

        /**
         * <p>The writing tone used for content creation.</p>
         * 
         * <strong>example:</strong>
         * <p>Pragmatic and clear</p>
         */
        public Builder writingTone(String writingTone) {
            this.writingTone = writingTone;
            return this;
        }

        public BrandKnowledgeProfile build() {
            return new BrandKnowledgeProfile(this);
        } 

    } 

}
