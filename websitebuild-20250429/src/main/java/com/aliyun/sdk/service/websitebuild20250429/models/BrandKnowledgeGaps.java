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
 * {@link BrandKnowledgeGaps} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeGaps</p>
 */
public class BrandKnowledgeGaps extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Conflicts")
    private java.util.List<BrandKnowledgeConflict> conflicts;

    @com.aliyun.core.annotation.NameInMap("Missing")
    private java.util.List<BrandKnowledgeMissing> missing;

    private BrandKnowledgeGaps(Builder builder) {
        this.conflicts = builder.conflicts;
        this.missing = builder.missing;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeGaps create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conflicts
     */
    public java.util.List<BrandKnowledgeConflict> getConflicts() {
        return this.conflicts;
    }

    /**
     * @return missing
     */
    public java.util.List<BrandKnowledgeMissing> getMissing() {
        return this.missing;
    }

    public static final class Builder {
        private java.util.List<BrandKnowledgeConflict> conflicts; 
        private java.util.List<BrandKnowledgeMissing> missing; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeGaps model) {
            this.conflicts = model.conflicts;
            this.missing = model.missing;
        } 

        /**
         * <p>The material conflicts.</p>
         */
        public Builder conflicts(java.util.List<BrandKnowledgeConflict> conflicts) {
            this.conflicts = conflicts;
            return this;
        }

        /**
         * <p>The missing materials.</p>
         */
        public Builder missing(java.util.List<BrandKnowledgeMissing> missing) {
            this.missing = missing;
            return this;
        }

        public BrandKnowledgeGaps build() {
            return new BrandKnowledgeGaps(this);
        } 

    } 

}
