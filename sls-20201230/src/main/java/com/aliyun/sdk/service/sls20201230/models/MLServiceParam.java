// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link MLServiceParam} extends {@link TeaModel}
 *
 * <p>MLServiceParam</p>
 */
public class MLServiceParam extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("model")
    private Model model;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("resource")
    private Resource resource;

    @com.aliyun.core.annotation.NameInMap("serviceType")
    private String serviceType;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("updateTimestamp")
    private Long updateTimestamp;

    private MLServiceParam(Builder builder) {
        this.description = builder.description;
        this.model = builder.model;
        this.name = builder.name;
        this.resource = builder.resource;
        this.serviceType = builder.serviceType;
        this.status = builder.status;
        this.updateTimestamp = builder.updateTimestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MLServiceParam create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return model
     */
    public Model getModel() {
        return this.model;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return resource
     */
    public Resource getResource() {
        return this.resource;
    }

    /**
     * @return serviceType
     */
    public String getServiceType() {
        return this.serviceType;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return updateTimestamp
     */
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public static final class Builder {
        private String description; 
        private Model model; 
        private String name; 
        private Resource resource; 
        private String serviceType; 
        private String status; 
        private Long updateTimestamp; 

        private Builder() {
        } 

        private Builder(MLServiceParam model) {
            this.description = model.description;
            this.model = model.model;
            this.name = model.name;
            this.resource = model.resource;
            this.serviceType = model.serviceType;
            this.status = model.status;
            this.updateTimestamp = model.updateTimestamp;
        } 

        /**
         * <p>The microservice description.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample service</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The model configuration required by the microservice.</p>
         */
        public Builder model(Model model) {
            this.model = model;
            return this;
        }

        /**
         * <p>The microservice name.</p>
         * 
         * <strong>example:</strong>
         * <p>service_name</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The EPS resource configuration for the microservice.</p>
         */
        public Builder resource(Resource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * <p>The microservice type.</p>
         * 
         * <strong>example:</strong>
         * <p>sls_builtin</p>
         */
        public Builder serviceType(String serviceType) {
            this.serviceType = serviceType;
            return this;
        }

        /**
         * <p>The microservice status.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The update time of the microservice.</p>
         * 
         * <strong>example:</strong>
         * <p>1695090077</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        public MLServiceParam build() {
            return new MLServiceParam(this);
        } 

    } 

    /**
     * 
     * {@link MLServiceParam} extends {@link TeaModel}
     *
     * <p>MLServiceParam</p>
     */
    public static class Model extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelResourceId")
        private String modelResourceId;

        @com.aliyun.core.annotation.NameInMap("modelResourceType")
        private String modelResourceType;

        private Model(Builder builder) {
            this.modelResourceId = builder.modelResourceId;
            this.modelResourceType = builder.modelResourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Model create() {
            return builder().build();
        }

        /**
         * @return modelResourceId
         */
        public String getModelResourceId() {
            return this.modelResourceId;
        }

        /**
         * @return modelResourceType
         */
        public String getModelResourceType() {
            return this.modelResourceType;
        }

        public static final class Builder {
            private String modelResourceId; 
            private String modelResourceType; 

            private Builder() {
            } 

            private Builder(Model model) {
                this.modelResourceId = model.modelResourceId;
                this.modelResourceType = model.modelResourceType;
            } 

            /**
             * <p>The model resource ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dwef32423dfa</p>
             */
            public Builder modelResourceId(String modelResourceId) {
                this.modelResourceId = modelResourceId;
                return this;
            }

            /**
             * <p>The model resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>xxx_type</p>
             */
            public Builder modelResourceType(String modelResourceType) {
                this.modelResourceType = modelResourceType;
                return this;
            }

            public Model build() {
                return new Model(this);
            } 

        } 

    }
    /**
     * 
     * {@link MLServiceParam} extends {@link TeaModel}
     *
     * <p>MLServiceParam</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cpuLimit")
        private Integer cpuLimit;

        @com.aliyun.core.annotation.NameInMap("gpu")
        private Integer gpu;

        @com.aliyun.core.annotation.NameInMap("memoryLimit")
        private Integer memoryLimit;

        @com.aliyun.core.annotation.NameInMap("replica")
        private Integer replica;

        private Resource(Builder builder) {
            this.cpuLimit = builder.cpuLimit;
            this.gpu = builder.gpu;
            this.memoryLimit = builder.memoryLimit;
            this.replica = builder.replica;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return cpuLimit
         */
        public Integer getCpuLimit() {
            return this.cpuLimit;
        }

        /**
         * @return gpu
         */
        public Integer getGpu() {
            return this.gpu;
        }

        /**
         * @return memoryLimit
         */
        public Integer getMemoryLimit() {
            return this.memoryLimit;
        }

        /**
         * @return replica
         */
        public Integer getReplica() {
            return this.replica;
        }

        public static final class Builder {
            private Integer cpuLimit; 
            private Integer gpu; 
            private Integer memoryLimit; 
            private Integer replica; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.cpuLimit = model.cpuLimit;
                this.gpu = model.gpu;
                this.memoryLimit = model.memoryLimit;
                this.replica = model.replica;
            } 

            /**
             * <p>The CPU resource limit.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder cpuLimit(Integer cpuLimit) {
                this.cpuLimit = cpuLimit;
                return this;
            }

            /**
             * <p>The required GPU memory size.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder gpu(Integer gpu) {
                this.gpu = gpu;
                return this;
            }

            /**
             * <p>The memory resources limit.</p>
             * 
             * <strong>example:</strong>
             * <p>64</p>
             */
            public Builder memoryLimit(Integer memoryLimit) {
                this.memoryLimit = memoryLimit;
                return this;
            }

            /**
             * <p>The number of replicas for the microservice.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder replica(Integer replica) {
                this.replica = replica;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
}
