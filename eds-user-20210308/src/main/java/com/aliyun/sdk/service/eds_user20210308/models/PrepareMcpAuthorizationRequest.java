// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link PrepareMcpAuthorizationRequest} extends {@link RequestModel}
 *
 * <p>PrepareMcpAuthorizationRequest</p>
 */
public class PrepareMcpAuthorizationRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Expiration")
    @com.aliyun.core.annotation.Validation(maximum = 15552000, minimum = 1)
    private Integer expiration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Resource")
    @com.aliyun.core.annotation.Validation(required = true)
    private Resource resource;

    private PrepareMcpAuthorizationRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.endUserId = builder.endUserId;
        this.expiration = builder.expiration;
        this.resource = builder.resource;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PrepareMcpAuthorizationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return expiration
     */
    public Integer getExpiration() {
        return this.expiration;
    }

    /**
     * @return resource
     */
    public Resource getResource() {
        return this.resource;
    }

    public static final class Builder extends Request.Builder<PrepareMcpAuthorizationRequest, Builder> {
        private String businessChannel; 
        private String endUserId; 
        private Integer expiration; 
        private Resource resource; 

        private Builder() {
            super();
        } 

        private Builder(PrepareMcpAuthorizationRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.endUserId = request.endUserId;
            this.expiration = request.expiration;
            this.resource = request.resource;
        } 

        /**
         * <p>The business channel. Valid values: ENTERPRISE and BUSINESS. Default value: ENTERPRISE.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putBodyParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The ID of the end user. If the user does not exist, automatic creation of a convenience account is performed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user01</p>
         */
        public Builder endUserId(String endUserId) {
            this.putBodyParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>The validity period of the token, in seconds. Default value: 15552000 (180 days). Valid values: 1 to 15552000.</p>
         * 
         * <strong>example:</strong>
         * <p>15552000</p>
         */
        public Builder expiration(Integer expiration) {
            this.putBodyParameter("Expiration", expiration);
            this.expiration = expiration;
            return this;
        }

        /**
         * <p>The authorized resource. Currently, only a single cloud desktop pool (DESKTOP_GROUP) is supported.</p>
         * <p>This parameter is required.</p>
         */
        public Builder resource(Resource resource) {
            String resourceShrink = shrink(resource, "Resource", "json");
            this.putBodyParameter("Resource", resourceShrink);
            this.resource = resource;
            return this;
        }

        @Override
        public PrepareMcpAuthorizationRequest build() {
            return new PrepareMcpAuthorizationRequest(this);
        } 

    } 

    /**
     * 
     * {@link PrepareMcpAuthorizationRequest} extends {@link TeaModel}
     *
     * <p>PrepareMcpAuthorizationRequest</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ResourceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resourceType;

        private Resource(Builder builder) {
            this.resourceId = builder.resourceId;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String resourceId; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.resourceId = model.resourceId;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The resource ID, which is the cloud desktop pool ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>dg-2i8qxpv6t1a03****</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource type. Currently, only DESKTOP_GROUP is supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DESKTOP_GROUP</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
}
