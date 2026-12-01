// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link ModifyAppInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyAppInstanceResponseBody</p>
 */
public class ModifyAppInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BranchName")
    private String branchName;

    @com.aliyun.core.annotation.NameInMap("Components")
    private java.util.List<Components> components;

    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TargetInstanceName")
    private String targetInstanceName;

    private ModifyAppInstanceResponseBody(Builder builder) {
        this.branchName = builder.branchName;
        this.components = builder.components;
        this.instanceName = builder.instanceName;
        this.requestId = builder.requestId;
        this.targetInstanceName = builder.targetInstanceName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAppInstanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return branchName
     */
    public String getBranchName() {
        return this.branchName;
    }

    /**
     * @return components
     */
    public java.util.List<Components> getComponents() {
        return this.components;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return targetInstanceName
     */
    public String getTargetInstanceName() {
        return this.targetInstanceName;
    }

    public static final class Builder {
        private String branchName; 
        private java.util.List<Components> components; 
        private String instanceName; 
        private String requestId; 
        private String targetInstanceName; 

        private Builder() {
        } 

        private Builder(ModifyAppInstanceResponseBody model) {
            this.branchName = model.branchName;
            this.components = model.components;
            this.instanceName = model.instanceName;
            this.requestId = model.requestId;
            this.targetInstanceName = model.targetInstanceName;
        } 

        /**
         * <p>The reserved parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Reserved parameter</p>
         */
        public Builder branchName(String branchName) {
            this.branchName = branchName;
            return this;
        }

        /**
         * <p>The list of modules.</p>
         */
        public Builder components(java.util.List<Components> components) {
            this.components = components;
            return this;
        }

        /**
         * <p>The instance ID of the AI application.</p>
         * 
         * <strong>example:</strong>
         * <p>ra-8moov5lxba****</p>
         */
        public Builder instanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>FE9C65D7-930F-57A5-A207-8C396329****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The reserved parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Reserved parameter</p>
         */
        public Builder targetInstanceName(String targetInstanceName) {
            this.targetInstanceName = targetInstanceName;
            return this;
        }

        public ModifyAppInstanceResponseBody build() {
            return new ModifyAppInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ModifyAppInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>ModifyAppInstanceResponseBody</p>
     */
    public static class Components extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Components(Builder builder) {
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Components create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Components model) {
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The module status.</p>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The module type.</p>
             * 
             * <strong>example:</strong>
             * <p>supabase</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Components build() {
                return new Components(this);
            } 

        } 

    }
}
