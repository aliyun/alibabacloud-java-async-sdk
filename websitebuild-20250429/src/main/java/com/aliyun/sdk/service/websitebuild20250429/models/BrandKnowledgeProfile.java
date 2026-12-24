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

    @com.aliyun.core.annotation.NameInMap("Customers")
    private String customers;

    @com.aliyun.core.annotation.NameInMap("Faqs")
    private java.util.List<BrandKnowledgeFaq> faqs;

    @com.aliyun.core.annotation.NameInMap("Gaps")
    private BrandKnowledgeGaps gaps;

    @com.aliyun.core.annotation.NameInMap("IdentifierList")
    private java.util.List<String> identifierList;

    @com.aliyun.core.annotation.NameInMap("Identity")
    private String identity;

    @com.aliyun.core.annotation.NameInMap("Keywords")
    private java.util.List<String> keywords;

    @com.aliyun.core.annotation.NameInMap("Offerings")
    private String offerings;

    @com.aliyun.core.annotation.NameInMap("Perception")
    private String perception;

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
        this.customers = builder.customers;
        this.faqs = builder.faqs;
        this.gaps = builder.gaps;
        this.identifierList = builder.identifierList;
        this.identity = builder.identity;
        this.keywords = builder.keywords;
        this.offerings = builder.offerings;
        this.perception = builder.perception;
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
     * @return customers
     */
    public String getCustomers() {
        return this.customers;
    }

    /**
     * @return faqs
     */
    public java.util.List<BrandKnowledgeFaq> getFaqs() {
        return this.faqs;
    }

    /**
     * @return gaps
     */
    public BrandKnowledgeGaps getGaps() {
        return this.gaps;
    }

    /**
     * @return identifierList
     */
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    /**
     * @return identity
     */
    public String getIdentity() {
        return this.identity;
    }

    /**
     * @return keywords
     */
    public java.util.List<String> getKeywords() {
        return this.keywords;
    }

    /**
     * @return offerings
     */
    public String getOfferings() {
        return this.offerings;
    }

    /**
     * @return perception
     */
    public String getPerception() {
        return this.perception;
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
        private String customers; 
        private java.util.List<BrandKnowledgeFaq> faqs; 
        private BrandKnowledgeGaps gaps; 
        private java.util.List<String> identifierList; 
        private String identity; 
        private java.util.List<String> keywords; 
        private String offerings; 
        private String perception; 
        private String positioning; 
        private String products; 
        private String targetAudience; 
        private String writingTone; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeProfile model) {
            this.advantages = model.advantages;
            this.competitors = model.competitors;
            this.customers = model.customers;
            this.faqs = model.faqs;
            this.gaps = model.gaps;
            this.identifierList = model.identifierList;
            this.identity = model.identity;
            this.keywords = model.keywords;
            this.offerings = model.offerings;
            this.perception = model.perception;
            this.positioning = model.positioning;
            this.products = model.products;
            this.targetAudience = model.targetAudience;
            this.writingTone = model.writingTone;
        } 

        /**
         * Advantages.
         */
        public Builder advantages(String advantages) {
            this.advantages = advantages;
            return this;
        }

        /**
         * Competitors.
         */
        public Builder competitors(java.util.List<BrandKnowledgeCompetitor> competitors) {
            this.competitors = competitors;
            return this;
        }

        /**
         * Customers.
         */
        public Builder customers(String customers) {
            this.customers = customers;
            return this;
        }

        /**
         * Faqs.
         */
        public Builder faqs(java.util.List<BrandKnowledgeFaq> faqs) {
            this.faqs = faqs;
            return this;
        }

        /**
         * Gaps.
         */
        public Builder gaps(BrandKnowledgeGaps gaps) {
            this.gaps = gaps;
            return this;
        }

        /**
         * IdentifierList.
         */
        public Builder identifierList(java.util.List<String> identifierList) {
            this.identifierList = identifierList;
            return this;
        }

        /**
         * Identity.
         */
        public Builder identity(String identity) {
            this.identity = identity;
            return this;
        }

        /**
         * Keywords.
         */
        public Builder keywords(java.util.List<String> keywords) {
            this.keywords = keywords;
            return this;
        }

        /**
         * Offerings.
         */
        public Builder offerings(String offerings) {
            this.offerings = offerings;
            return this;
        }

        /**
         * Perception.
         */
        public Builder perception(String perception) {
            this.perception = perception;
            return this;
        }

        /**
         * Positioning.
         */
        public Builder positioning(String positioning) {
            this.positioning = positioning;
            return this;
        }

        /**
         * Products.
         */
        public Builder products(String products) {
            this.products = products;
            return this;
        }

        /**
         * TargetAudience.
         */
        public Builder targetAudience(String targetAudience) {
            this.targetAudience = targetAudience;
            return this;
        }

        /**
         * WritingTone.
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
