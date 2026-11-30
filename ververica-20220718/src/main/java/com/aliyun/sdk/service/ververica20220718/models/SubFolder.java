// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link SubFolder} extends {@link TeaModel}
 *
 * <p>SubFolder</p>
 */
public class SubFolder extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("folderId")
    private String folderId;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("parentId")
    private String parentId;

    private SubFolder(Builder builder) {
        this.folderId = builder.folderId;
        this.name = builder.name;
        this.parentId = builder.parentId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubFolder create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return folderId
     */
    public String getFolderId() {
        return this.folderId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return parentId
     */
    public String getParentId() {
        return this.parentId;
    }

    public static final class Builder {
        private String folderId; 
        private String name; 
        private String parentId; 

        private Builder() {
        } 

        private Builder(SubFolder model) {
            this.folderId = model.folderId;
            this.name = model.name;
            this.parentId = model.parentId;
        } 

        /**
         * <p>The folder ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a579aec9-1d5e-3382-9d65-9887ff6cfaff</p>
         */
        public Builder folderId(String folderId) {
            this.folderId = folderId;
            return this;
        }

        /**
         * <p>The folder name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The parent folder ID.</p>
         * 
         * <strong>example:</strong>
         * <p>95c0787c-408f-4e1f-88ba-ef0a84a2c2ee</p>
         */
        public Builder parentId(String parentId) {
            this.parentId = parentId;
            return this;
        }

        public SubFolder build() {
            return new SubFolder(this);
        } 

    } 

}
