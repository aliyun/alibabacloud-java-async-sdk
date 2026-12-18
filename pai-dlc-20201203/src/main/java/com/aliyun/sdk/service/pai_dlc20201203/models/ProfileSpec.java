// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link ProfileSpec} extends {@link TeaModel}
 *
 * <p>ProfileSpec</p>
 */
public class ProfileSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Modules")
    private java.util.List<Modules> modules;

    @com.aliyun.core.annotation.NameInMap("WindowSeconds")
    @com.aliyun.core.annotation.Validation(maximum = 300, minimum = 5)
    private Integer windowSeconds;

    private ProfileSpec(Builder builder) {
        this.modules = builder.modules;
        this.windowSeconds = builder.windowSeconds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ProfileSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return modules
     */
    public java.util.List<Modules> getModules() {
        return this.modules;
    }

    /**
     * @return windowSeconds
     */
    public Integer getWindowSeconds() {
        return this.windowSeconds;
    }

    public static final class Builder {
        private java.util.List<Modules> modules; 
        private Integer windowSeconds; 

        private Builder() {
        } 

        private Builder(ProfileSpec model) {
            this.modules = model.modules;
            this.windowSeconds = model.windowSeconds;
        } 

        /**
         * <p>The collection modules. Default value: cpu-stack and gpu-kernel. Module names are case-sensitive and must be unique within the same request. If gpu-kernel is not specified, CMS adds the default gpu-kernel configuration.</p>
         */
        public Builder modules(java.util.List<Modules> modules) {
            this.modules = modules;
            return this;
        }

        /**
         * <p>The continuous capture window, in seconds. Valid values: 5 to 300. Default value: 30.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder windowSeconds(Integer windowSeconds) {
            this.windowSeconds = windowSeconds;
            return this;
        }

        public ProfileSpec build() {
            return new ProfileSpec(this);
        } 

    } 

    /**
     * 
     * {@link ProfileSpec} extends {@link TeaModel}
     *
     * <p>ProfileSpec</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        @com.aliyun.core.annotation.Validation(required = true)
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        @com.aliyun.core.annotation.Validation(required = true)
        private String value;

        private Params(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The name of the module parameter. Parameter names must be unique within the same module.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>backend</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the module parameter, specified as a string based on the parameter name. For backend, valid values are NonCupti and CuptiCoolBPF. Default value: NonCupti. For cudaGraphEnabled, valid values are true and false. Default value: false. If this parameter is set to true, you must specify CuptiCoolBPF for backend. For samplingFrequency, valid values are integers from 1 to 1000, and the Hz suffix is supported. Default value: 100. For samplingProbability, valid values are integers from 0 to 100. Default value: 10. This parameter is used only for the NonCupti backend.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>NonCupti</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
    /**
     * 
     * {@link ProfileSpec} extends {@link TeaModel}
     *
     * <p>ProfileSpec</p>
     */
    public static class Modules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Params")
        private java.util.List<Params> params;

        private Modules(Builder builder) {
            this.name = builder.name;
            this.params = builder.params;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Modules create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return params
         */
        public java.util.List<Params> getParams() {
            return this.params;
        }

        public static final class Builder {
            private String name; 
            private java.util.List<Params> params; 

            private Builder() {
            } 

            private Builder(Modules model) {
                this.name = model.name;
                this.params = model.params;
            } 

            /**
             * <p>The name of the collection module. Valid values: gpucuda-metric, cpu-stack, and gpu-kernel. GpuKernel is an alias for gpu-kernel.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>gpu-kernel</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The parameters for the gpu-kernel module.</p>
             */
            public Builder params(java.util.List<Params> params) {
                this.params = params;
                return this;
            }

            public Modules build() {
                return new Modules(this);
            } 

        } 

    }
}
