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
         * <p>采集模块。省略时使用 cpu-stack 和 gpu-kernel。模块名称区分大小写，同一请求中不能重复。未指定 gpu-kernel 时，CMS 补齐默认的 gpu-kernel 配置。</p>
         */
        public Builder modules(java.util.List<Modules> modules) {
            this.modules = modules;
            return this;
        }

        /**
         * <p>Continuous 的采集窗口，单位为秒，范围为 5–300。省略时使用 30 秒。</p>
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
             * <p>模块参数名称。同一模块内名称不能重复。</p>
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
             * <p>按参数名传字符串。backend 支持 NonCupti 和 CuptiCoolBPF，默认 NonCupti。cudaGraphEnabled 支持 true 和 false，默认 false，为 true 时须指定 CuptiCoolBPF。samplingFrequency 支持 1–1000 Hz 的整数，可带 Hz 后缀，默认 100。samplingProbability 支持 0–100 的整数，默认 10，仅 NonCupti 后端使用。</p>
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
             * <p>支持 gpucuda-metric、cpu-stack 和 gpu-kernel。GpuKernel 是 gpu-kernel 的别名。</p>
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
             * <p>gpu-kernel 支持配置模块参数。</p>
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
