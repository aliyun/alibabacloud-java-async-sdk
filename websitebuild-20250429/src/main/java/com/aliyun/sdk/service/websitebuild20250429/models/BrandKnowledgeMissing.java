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
 * {@link BrandKnowledgeMissing} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeMissing</p>
 */
public class BrandKnowledgeMissing extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Missing")
    private String missing;

    @com.aliyun.core.annotation.NameInMap("SuggestMaterial")
    private String suggestMaterial;

    private BrandKnowledgeMissing(Builder builder) {
        this.missing = builder.missing;
        this.suggestMaterial = builder.suggestMaterial;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeMissing create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return missing
     */
    public String getMissing() {
        return this.missing;
    }

    /**
     * @return suggestMaterial
     */
    public String getSuggestMaterial() {
        return this.suggestMaterial;
    }

    public static final class Builder {
        private String missing; 
        private String suggestMaterial; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeMissing model) {
            this.missing = model.missing;
            this.suggestMaterial = model.suggestMaterial;
        } 

        /**
         * <p>The content not covered in the materials.</p>
         * 
         * <strong>example:</strong>
         * <p>Missing the main feature differences between the Standard Edition and the Professional Edition</p>
         */
        public Builder missing(String missing) {
            this.missing = missing;
            return this;
        }

        /**
         * <p>The suggested supplementary materials.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplement the existing service version comparison table</p>
         */
        public Builder suggestMaterial(String suggestMaterial) {
            this.suggestMaterial = suggestMaterial;
            return this;
        }

        public BrandKnowledgeMissing build() {
            return new BrandKnowledgeMissing(this);
        } 

    } 

}
