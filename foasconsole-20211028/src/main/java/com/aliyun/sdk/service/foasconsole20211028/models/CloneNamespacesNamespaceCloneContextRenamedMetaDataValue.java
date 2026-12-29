// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link CloneNamespacesNamespaceCloneContextRenamedMetaDataValue} extends {@link TeaModel}
 *
 * <p>CloneNamespacesNamespaceCloneContextRenamedMetaDataValue</p>
 */
public class CloneNamespacesNamespaceCloneContextRenamedMetaDataValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OriginalName")
    private String originalName;

    @com.aliyun.core.annotation.NameInMap("NewName")
    private String newName;

    private CloneNamespacesNamespaceCloneContextRenamedMetaDataValue(Builder builder) {
        this.originalName = builder.originalName;
        this.newName = builder.newName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CloneNamespacesNamespaceCloneContextRenamedMetaDataValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return originalName
     */
    public String getOriginalName() {
        return this.originalName;
    }

    /**
     * @return newName
     */
    public String getNewName() {
        return this.newName;
    }

    public static final class Builder {
        private String originalName; 
        private String newName; 

        private Builder() {
        } 

        private Builder(CloneNamespacesNamespaceCloneContextRenamedMetaDataValue model) {
            this.originalName = model.originalName;
            this.newName = model.newName;
        } 

        /**
         * <p>The original name of the metadata object.</p>
         * 
         * <strong>example:</strong>
         * <p>example-catalog</p>
         */
        public Builder originalName(String originalName) {
            this.originalName = originalName;
            return this;
        }

        /**
         * <p>The new name of the metadata object in the target project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>example-catalog-copy</p>
         */
        public Builder newName(String newName) {
            this.newName = newName;
            return this;
        }

        public CloneNamespacesNamespaceCloneContextRenamedMetaDataValue build() {
            return new CloneNamespacesNamespaceCloneContextRenamedMetaDataValue(this);
        } 

    } 

}
