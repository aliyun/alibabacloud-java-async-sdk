// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link CreateApplicationResponseBody} extends {@link TeaModel}
 *
 * <p>CreateApplicationResponseBody</p>
 */
public class CreateApplicationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    private String applicationId;

    @com.aliyun.core.annotation.NameInMap("Components")
    private java.util.List<Components> components;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("ModelSpaceName")
    private String modelSpaceName;

    @com.aliyun.core.annotation.NameInMap("OrderId")
    private String orderId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceAvailable")
    private Boolean resourceAvailable;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("UseModelSpace")
    private Boolean useModelSpace;

    private CreateApplicationResponseBody(Builder builder) {
        this.applicationId = builder.applicationId;
        this.components = builder.components;
        this.description = builder.description;
        this.modelSpaceName = builder.modelSpaceName;
        this.orderId = builder.orderId;
        this.requestId = builder.requestId;
        this.resourceAvailable = builder.resourceAvailable;
        this.resourceGroupId = builder.resourceGroupId;
        this.useModelSpace = builder.useModelSpace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateApplicationResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationId
     */
    public String getApplicationId() {
        return this.applicationId;
    }

    /**
     * @return components
     */
    public java.util.List<Components> getComponents() {
        return this.components;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return modelSpaceName
     */
    public String getModelSpaceName() {
        return this.modelSpaceName;
    }

    /**
     * @return orderId
     */
    public String getOrderId() {
        return this.orderId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resourceAvailable
     */
    public Boolean getResourceAvailable() {
        return this.resourceAvailable;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return useModelSpace
     */
    public Boolean getUseModelSpace() {
        return this.useModelSpace;
    }

    public static final class Builder {
        private String applicationId; 
        private java.util.List<Components> components; 
        private String description; 
        private String modelSpaceName; 
        private String orderId; 
        private String requestId; 
        private Boolean resourceAvailable; 
        private String resourceGroupId; 
        private Boolean useModelSpace; 

        private Builder() {
        } 

        private Builder(CreateApplicationResponseBody model) {
            this.applicationId = model.applicationId;
            this.components = model.components;
            this.description = model.description;
            this.modelSpaceName = model.modelSpaceName;
            this.orderId = model.orderId;
            this.requestId = model.requestId;
            this.resourceAvailable = model.resourceAvailable;
            this.resourceGroupId = model.resourceGroupId;
            this.useModelSpace = model.useModelSpace;
        } 

        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-********************</p>
         */
        public Builder applicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>The list of subcomponents.</p>
         */
        public Builder components(java.util.List<Components> components) {
            this.components = components;
            return this;
        }

        /**
         * <p>The application description.</p>
         * 
         * <strong>example:</strong>
         * <p>myapp</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the model space. This parameter is returned when the model space is formally created and used.</p>
         * 
         * <strong>example:</strong>
         * <p>pms-app01a2b3c4d5e6f7</p>
         */
        public Builder modelSpaceName(String modelSpaceName) {
            this.modelSpaceName = modelSpaceName;
            return this;
        }

        /**
         * <p>The generated order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2148126708*****</p>
         */
        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3E5CD764-FCCA-5C9C-838E-20E0DE84B2AF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the resources are sufficient. This parameter is returned only when DryRun is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder resourceAvailable(Boolean resourceAvailable) {
            this.resourceAvailable = resourceAvailable;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-********************</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>Indicates whether the model space is used. This parameter is returned during a dry run.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder useModelSpace(Boolean useModelSpace) {
            this.useModelSpace = useModelSpace;
            return this;
        }

        public CreateApplicationResponseBody build() {
            return new CreateApplicationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateApplicationResponseBody} extends {@link TeaModel}
     *
     * <p>CreateApplicationResponseBody</p>
     */
    public static class Components extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComponentId")
        private String componentId;

        private Components(Builder builder) {
            this.componentId = builder.componentId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Components create() {
            return builder().build();
        }

        /**
         * @return componentId
         */
        public String getComponentId() {
            return this.componentId;
        }

        public static final class Builder {
            private String componentId; 

            private Builder() {
            } 

            private Builder(Components model) {
                this.componentId = model.componentId;
            } 

            /**
             * <p>The subcomponent ID.</p>
             * 
             * <strong>example:</strong>
             * <p>pac-********************</p>
             */
            public Builder componentId(String componentId) {
                this.componentId = componentId;
                return this;
            }

            public Components build() {
                return new Components(this);
            } 

        } 

    }
}
