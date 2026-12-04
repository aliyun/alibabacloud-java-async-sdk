// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DeleteEntityPortraitResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteEntityPortraitResponseBody</p>
 */
public class DeleteEntityPortraitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deleted")
    private Boolean deleted;

    @com.aliyun.core.annotation.NameInMap("dimension")
    private String dimension;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private DeleteEntityPortraitResponseBody(Builder builder) {
        this.deleted = builder.deleted;
        this.dimension = builder.dimension;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteEntityPortraitResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deleted
     */
    public Boolean getDeleted() {
        return this.deleted;
    }

    /**
     * @return dimension
     */
    public String getDimension() {
        return this.dimension;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private Boolean deleted; 
        private String dimension; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(DeleteEntityPortraitResponseBody model) {
            this.deleted = model.deleted;
            this.dimension = model.dimension;
            this.workspace = model.workspace;
        } 

        /**
         * <p>Indicates whether the document is deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder deleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * <p>The cognitive dimension identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        public Builder dimension(String dimension) {
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public DeleteEntityPortraitResponseBody build() {
            return new DeleteEntityPortraitResponseBody(this);
        } 

    } 

}
