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
 * {@link Lock} extends {@link TeaModel}
 *
 * <p>Lock</p>
 */
public class Lock extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("holderId")
    private String holderId;

    @com.aliyun.core.annotation.NameInMap("holderName")
    private String holderName;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private Lock(Builder builder) {
        this.holderId = builder.holderId;
        this.holderName = builder.holderName;
        this.id = builder.id;
        this.namespace = builder.namespace;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Lock create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return holderId
     */
    public String getHolderId() {
        return this.holderId;
    }

    /**
     * @return holderName
     */
    public String getHolderName() {
        return this.holderName;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String holderId; 
        private String holderName; 
        private String id; 
        private String namespace; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(Lock model) {
            this.holderId = model.holderId;
            this.holderName = model.holderName;
            this.id = model.id;
            this.namespace = model.namespace;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The ID of the lock holder.</p>
         * 
         * <strong>example:</strong>
         * <p>18389966****</p>
         */
        public Builder holderId(String holderId) {
            this.holderId = holderId;
            return this;
        }

        /**
         * <p>The username of the lock holder.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        public Builder holderName(String holderName) {
            this.holderName = holderName;
            return this;
        }

        /**
         * <p>The lock ID.</p>
         * 
         * <strong>example:</strong>
         * <p>stt-fu1658tbk6mnkk2****</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The name of the namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public Lock build() {
            return new Lock(this);
        } 

    } 

}
