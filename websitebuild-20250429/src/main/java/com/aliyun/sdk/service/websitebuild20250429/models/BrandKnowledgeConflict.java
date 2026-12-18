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
 * {@link BrandKnowledgeConflict} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeConflict</p>
 */
public class BrandKnowledgeConflict extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("A")
    private BrandKnowledgeClaim a;

    @com.aliyun.core.annotation.NameInMap("B")
    private BrandKnowledgeClaim b;

    @com.aliyun.core.annotation.NameInMap("Topic")
    private String topic;

    private BrandKnowledgeConflict(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.topic = builder.topic;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeConflict create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return a
     */
    public BrandKnowledgeClaim getA() {
        return this.a;
    }

    /**
     * @return b
     */
    public BrandKnowledgeClaim getB() {
        return this.b;
    }

    /**
     * @return topic
     */
    public String getTopic() {
        return this.topic;
    }

    public static final class Builder {
        private BrandKnowledgeClaim a; 
        private BrandKnowledgeClaim b; 
        private String topic; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeConflict model) {
            this.a = model.a;
            this.b = model.b;
            this.topic = model.topic;
        } 

        /**
         * <p>The statement in the first material.</p>
         */
        public Builder a(BrandKnowledgeClaim a) {
            this.a = a;
            return this;
        }

        /**
         * <p>The statement in the second material.</p>
         */
        public Builder b(BrandKnowledgeClaim b) {
            this.b = b;
            return this;
        }

        /**
         * <p>The conflicting item.</p>
         * 
         * <strong>example:</strong>
         * <p>Starting monthly price for the Standard Edition service</p>
         */
        public Builder topic(String topic) {
            this.topic = topic;
            return this;
        }

        public BrandKnowledgeConflict build() {
            return new BrandKnowledgeConflict(this);
        } 

    } 

}
