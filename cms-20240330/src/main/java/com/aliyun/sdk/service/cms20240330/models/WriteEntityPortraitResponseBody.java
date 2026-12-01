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
 * {@link WriteEntityPortraitResponseBody} extends {@link TeaModel}
 *
 * <p>WriteEntityPortraitResponseBody</p>
 */
public class WriteEntityPortraitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("dimension")
    private String dimension;

    @com.aliyun.core.annotation.NameInMap("kind")
    private String kind;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private WriteEntityPortraitResponseBody(Builder builder) {
        this.dimension = builder.dimension;
        this.kind = builder.kind;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WriteEntityPortraitResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dimension
     */
    public String getDimension() {
        return this.dimension;
    }

    /**
     * @return kind
     */
    public String getKind() {
        return this.kind;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String dimension; 
        private String kind; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(WriteEntityPortraitResponseBody model) {
            this.dimension = model.dimension;
            this.kind = model.kind;
            this.workspace = model.workspace;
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
         * <p>The material type.</p>
         * 
         * <strong>example:</strong>
         * <p>inspection</p>
         */
        public Builder kind(String kind) {
            this.kind = kind;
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

        public WriteEntityPortraitResponseBody build() {
            return new WriteEntityPortraitResponseBody(this);
        } 

    } 

}
