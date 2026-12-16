// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ModelSelectionDelta} extends {@link TeaModel}
 *
 * <p>ModelSelectionDelta</p>
 */
public class ModelSelectionDelta extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("addModelCardIds")
    private java.util.List<String> addModelCardIds;

    @com.aliyun.core.annotation.NameInMap("addModelGroupIds")
    private java.util.List<String> addModelGroupIds;

    @com.aliyun.core.annotation.NameInMap("closeModelCardIds")
    private java.util.List<String> closeModelCardIds;

    @com.aliyun.core.annotation.NameInMap("removeModelCardIds")
    private java.util.List<String> removeModelCardIds;

    @com.aliyun.core.annotation.NameInMap("removeModelGroupIds")
    private java.util.List<String> removeModelGroupIds;

    private ModelSelectionDelta(Builder builder) {
        this.addModelCardIds = builder.addModelCardIds;
        this.addModelGroupIds = builder.addModelGroupIds;
        this.closeModelCardIds = builder.closeModelCardIds;
        this.removeModelCardIds = builder.removeModelCardIds;
        this.removeModelGroupIds = builder.removeModelGroupIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModelSelectionDelta create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addModelCardIds
     */
    public java.util.List<String> getAddModelCardIds() {
        return this.addModelCardIds;
    }

    /**
     * @return addModelGroupIds
     */
    public java.util.List<String> getAddModelGroupIds() {
        return this.addModelGroupIds;
    }

    /**
     * @return closeModelCardIds
     */
    public java.util.List<String> getCloseModelCardIds() {
        return this.closeModelCardIds;
    }

    /**
     * @return removeModelCardIds
     */
    public java.util.List<String> getRemoveModelCardIds() {
        return this.removeModelCardIds;
    }

    /**
     * @return removeModelGroupIds
     */
    public java.util.List<String> getRemoveModelGroupIds() {
        return this.removeModelGroupIds;
    }

    public static final class Builder {
        private java.util.List<String> addModelCardIds; 
        private java.util.List<String> addModelGroupIds; 
        private java.util.List<String> closeModelCardIds; 
        private java.util.List<String> removeModelCardIds; 
        private java.util.List<String> removeModelGroupIds; 

        private Builder() {
        } 

        private Builder(ModelSelectionDelta model) {
            this.addModelCardIds = model.addModelCardIds;
            this.addModelGroupIds = model.addModelGroupIds;
            this.closeModelCardIds = model.closeModelCardIds;
            this.removeModelCardIds = model.removeModelCardIds;
            this.removeModelGroupIds = model.removeModelGroupIds;
        } 

        /**
         * <p>The actual source model IDs to add to the unique ModelAPI. Already selected IDs are not added again.</p>
         */
        public Builder addModelCardIds(java.util.List<String> addModelCardIds) {
            this.addModelCardIds = addModelCardIds;
            return this;
        }

        /**
         * <p>The model group IDs to add to the enabled scope. The models are enabled based on the current members of the group.</p>
         */
        public Builder addModelGroupIds(java.util.List<String> addModelGroupIds) {
            this.addModelGroupIds = addModelGroupIds;
            return this;
        }

        /**
         * <p>The model IDs for which to disable direct invocation entry points. Other models can still use them as fallbacks or logical model targets.</p>
         */
        public Builder closeModelCardIds(java.util.List<String> closeModelCardIds) {
            this.closeModelCardIds = closeModelCardIds;
            return this;
        }

        /**
         * <p>The actual source model IDs to remove from the unique ModelAPI. This does not delete the models from the source, and you cannot clear the API or remove fallback models that are still referenced by other entry points.</p>
         */
        public Builder removeModelCardIds(java.util.List<String> removeModelCardIds) {
            this.removeModelCardIds = removeModelCardIds;
            return this;
        }

        /**
         * <p>The model group IDs to remove from the enabled scope. Models that are still included in other selections remain enabled.</p>
         */
        public Builder removeModelGroupIds(java.util.List<String> removeModelGroupIds) {
            this.removeModelGroupIds = removeModelGroupIds;
            return this;
        }

        public ModelSelectionDelta build() {
            return new ModelSelectionDelta(this);
        } 

    } 

}
