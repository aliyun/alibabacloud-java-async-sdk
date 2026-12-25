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
 * {@link CloudLensSubscription} extends {@link TeaModel}
 *
 * <p>CloudLensSubscription</p>
 */
public class CloudLensSubscription extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("autoIntegration")
    private Boolean autoIntegration;

    @com.aliyun.core.annotation.NameInMap("bindStorageInstanceId")
    private String bindStorageInstanceId;

    @com.aliyun.core.annotation.NameInMap("edition")
    private String edition;

    @com.aliyun.core.annotation.NameInMap("entityType")
    private String entityType;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("ownerInstanceId")
    private String ownerInstanceId;

    @com.aliyun.core.annotation.NameInMap("product")
    private String product;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("scope")
    private String scope;

    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("subscriptionId")
    private String subscriptionId;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private CloudLensSubscription(Builder builder) {
        this.autoIntegration = builder.autoIntegration;
        this.bindStorageInstanceId = builder.bindStorageInstanceId;
        this.edition = builder.edition;
        this.entityType = builder.entityType;
        this.instanceId = builder.instanceId;
        this.ownerInstanceId = builder.ownerInstanceId;
        this.product = builder.product;
        this.regionId = builder.regionId;
        this.scope = builder.scope;
        this.source = builder.source;
        this.status = builder.status;
        this.subscriptionId = builder.subscriptionId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CloudLensSubscription create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoIntegration
     */
    public Boolean getAutoIntegration() {
        return this.autoIntegration;
    }

    /**
     * @return bindStorageInstanceId
     */
    public String getBindStorageInstanceId() {
        return this.bindStorageInstanceId;
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return entityType
     */
    public String getEntityType() {
        return this.entityType;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return ownerInstanceId
     */
    public String getOwnerInstanceId() {
        return this.ownerInstanceId;
    }

    /**
     * @return product
     */
    public String getProduct() {
        return this.product;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return subscriptionId
     */
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private Boolean autoIntegration; 
        private String bindStorageInstanceId; 
        private String edition; 
        private String entityType; 
        private String instanceId; 
        private String ownerInstanceId; 
        private String product; 
        private String regionId; 
        private String scope; 
        private String source; 
        private String status; 
        private String subscriptionId; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(CloudLensSubscription model) {
            this.autoIntegration = model.autoIntegration;
            this.bindStorageInstanceId = model.bindStorageInstanceId;
            this.edition = model.edition;
            this.entityType = model.entityType;
            this.instanceId = model.instanceId;
            this.ownerInstanceId = model.ownerInstanceId;
            this.product = model.product;
            this.regionId = model.regionId;
            this.scope = model.scope;
            this.source = model.source;
            this.status = model.status;
            this.subscriptionId = model.subscriptionId;
            this.workspace = model.workspace;
        } 

        /**
         * autoIntegration.
         */
        public Builder autoIntegration(Boolean autoIntegration) {
            this.autoIntegration = autoIntegration;
            return this;
        }

        /**
         * bindStorageInstanceId.
         */
        public Builder bindStorageInstanceId(String bindStorageInstanceId) {
            this.bindStorageInstanceId = bindStorageInstanceId;
            return this;
        }

        /**
         * edition.
         */
        public Builder edition(String edition) {
            this.edition = edition;
            return this;
        }

        /**
         * entityType.
         */
        public Builder entityType(String entityType) {
            this.entityType = entityType;
            return this;
        }

        /**
         * instanceId.
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * ownerInstanceId.
         */
        public Builder ownerInstanceId(String ownerInstanceId) {
            this.ownerInstanceId = ownerInstanceId;
            return this;
        }

        /**
         * product.
         */
        public Builder product(String product) {
            this.product = product;
            return this;
        }

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * scope.
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        /**
         * source.
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * subscriptionId.
         */
        public Builder subscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
            return this;
        }

        /**
         * workspace.
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public CloudLensSubscription build() {
            return new CloudLensSubscription(this);
        } 

    } 

}
