// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link TaskScenarioRouting} extends {@link TeaModel}
 *
 * <p>TaskScenarioRouting</p>
 */
public class TaskScenarioRouting extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("fallbackModel")
    private FallbackModel fallbackModel;

    @com.aliyun.core.annotation.NameInMap("scenarios")
    private java.util.List<Scenarios> scenarios;

    private TaskScenarioRouting(Builder builder) {
        this.fallbackModel = builder.fallbackModel;
        this.scenarios = builder.scenarios;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TaskScenarioRouting create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fallbackModel
     */
    public FallbackModel getFallbackModel() {
        return this.fallbackModel;
    }

    /**
     * @return scenarios
     */
    public java.util.List<Scenarios> getScenarios() {
        return this.scenarios;
    }

    public static final class Builder {
        private FallbackModel fallbackModel; 
        private java.util.List<Scenarios> scenarios; 

        private Builder() {
        } 

        private Builder(TaskScenarioRouting model) {
            this.fallbackModel = model.fallbackModel;
            this.scenarios = model.scenarios;
        } 

        /**
         * <p>The fallback model. This field is required when routing by task scenario. The system automatically binds it to the internal other option.</p>
         */
        public Builder fallbackModel(FallbackModel fallbackModel) {
            this.fallbackModel = fallbackModel;
            return this;
        }

        /**
         * <p>The custom categories for task scenario-based routing. Specify 1 to 10 categories.</p>
         */
        public Builder scenarios(java.util.List<Scenarios> scenarios) {
            this.scenarios = scenarios;
            return this;
        }

        public TaskScenarioRouting build() {
            return new TaskScenarioRouting(this);
        } 

    } 

    /**
     * 
     * {@link TaskScenarioRouting} extends {@link TeaModel}
     *
     * <p>TaskScenarioRouting</p>
     */
    public static class FallbackModel extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("provider")
        private String provider;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        private FallbackModel(Builder builder) {
            this.modelName = builder.modelName;
            this.provider = builder.provider;
            this.serviceId = builder.serviceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FallbackModel create() {
            return builder().build();
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return provider
         */
        public String getProvider() {
            return this.provider;
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        public static final class Builder {
            private String modelName; 
            private String provider; 
            private String serviceId; 

            private Builder() {
            } 

            private Builder(FallbackModel model) {
                this.modelName = model.modelName;
                this.provider = model.provider;
                this.serviceId = model.serviceId;
            } 

            /**
             * <p>The model name. This field is required when a target is specified. For Bring Your Own Key (BYOK), enter the model name in the service. For system targets, enter the systemModelName from the catalog.</p>
             * 
             * <strong>example:</strong>
             * <p>system/qwen-economy</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The provider. For system targets, set this parameter to aigw-system-default and specify the system alias in modelName. The alias is resolved to the actual execution model during publishing. Specify either this parameter or serviceId.</p>
             * 
             * <strong>example:</strong>
             * <p>aigw-system-default</p>
             */
            public Builder provider(String provider) {
                this.provider = provider;
                return this;
            }

            /**
             * <p>The ID of the AI service to which the BYOK model belongs. Specify either this parameter or provider.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-0123456789abcdef0123</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            public FallbackModel build() {
                return new FallbackModel(this);
            } 

        } 

    }
    /**
     * 
     * {@link TaskScenarioRouting} extends {@link TeaModel}
     *
     * <p>TaskScenarioRouting</p>
     */
    public static class Target extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("provider")
        private String provider;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        private Target(Builder builder) {
            this.modelName = builder.modelName;
            this.provider = builder.provider;
            this.serviceId = builder.serviceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Target create() {
            return builder().build();
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return provider
         */
        public String getProvider() {
            return this.provider;
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        public static final class Builder {
            private String modelName; 
            private String provider; 
            private String serviceId; 

            private Builder() {
            } 

            private Builder(Target model) {
                this.modelName = model.modelName;
                this.provider = model.provider;
                this.serviceId = model.serviceId;
            } 

            /**
             * <p>The model name. This field is required when a target is specified. For Bring Your Own Key (BYOK), enter the model name in the service. For system targets, enter the systemModelName from the catalog.</p>
             * 
             * <strong>example:</strong>
             * <p>system/qwen-economy</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The provider. For system targets, set this parameter to aigw-system-default and specify the system alias in modelName. The alias is resolved to the actual execution model during publishing. Specify either this parameter or serviceId.</p>
             * 
             * <strong>example:</strong>
             * <p>aigw-system-default</p>
             */
            public Builder provider(String provider) {
                this.provider = provider;
                return this;
            }

            /**
             * <p>The ID of the AI service to which the BYOK model belongs. Specify either this parameter or provider.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-0123456789abcdef0123</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            public Target build() {
                return new Target(this);
            } 

        } 

    }
    /**
     * 
     * {@link TaskScenarioRouting} extends {@link TeaModel}
     *
     * <p>TaskScenarioRouting</p>
     */
    public static class Scenarios extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("target")
        private Target target;

        private Scenarios(Builder builder) {
            this.code = builder.code;
            this.description = builder.description;
            this.target = builder.target;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scenarios create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return target
         */
        public Target getTarget() {
            return this.target;
        }

        public static final class Builder {
            private String code; 
            private String description; 
            private Target target; 

            private Builder() {
            } 

            private Builder(Scenarios model) {
                this.code = model.code;
                this.description = model.description;
                this.target = model.target;
            } 

            /**
             * <p>The category code. This field is required. The code must be 1 to 20 characters in length and cannot be the reserved value other.</p>
             * 
             * <strong>example:</strong>
             * <p>refund</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The category description. This field is required. The description must be 1 to 100 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Apply for a refund, return items, or check refund progress</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The target execution model bound to the custom category. This field is required.</p>
             */
            public Builder target(Target target) {
                this.target = target;
                return this;
            }

            public Scenarios build() {
                return new Scenarios(this);
            } 

        } 

    }
}
