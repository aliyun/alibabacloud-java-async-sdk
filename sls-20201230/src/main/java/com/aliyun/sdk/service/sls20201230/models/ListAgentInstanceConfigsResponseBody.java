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
 * {@link ListAgentInstanceConfigsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAgentInstanceConfigsResponseBody</p>
 */
public class ListAgentInstanceConfigsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("configs")
    private java.util.List<Configs> configs;

    @com.aliyun.core.annotation.NameInMap("size")
    private Long size;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListAgentInstanceConfigsResponseBody(Builder builder) {
        this.configs = builder.configs;
        this.size = builder.size;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentInstanceConfigsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configs
     */
    public java.util.List<Configs> getConfigs() {
        return this.configs;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private java.util.List<Configs> configs; 
        private Long size; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListAgentInstanceConfigsResponseBody model) {
            this.configs = model.configs;
            this.size = model.size;
            this.total = model.total;
        } 

        /**
         * <p>The process-level configurations.</p>
         */
        public Builder configs(java.util.List<Configs> configs) {
            this.configs = configs;
            return this;
        }

        /**
         * <p>The number of entries returned.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder size(Long size) {
            this.size = size;
            return this;
        }

        /**
         * <p>The total number of entries that match the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListAgentInstanceConfigsResponseBody build() {
            return new ListAgentInstanceConfigsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAgentInstanceConfigsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentInstanceConfigsResponseBody</p>
     */
    public static class Configs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributes")
        private java.util.Map<String, String> attributes;

        @com.aliyun.core.annotation.NameInMap("configType")
        private String configType;

        private Configs(Builder builder) {
            this.attributes = builder.attributes;
            this.configType = builder.configType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Configs create() {
            return builder().build();
        }

        /**
         * @return attributes
         */
        public java.util.Map<String, String> getAttributes() {
            return this.attributes;
        }

        /**
         * @return configType
         */
        public String getConfigType() {
            return this.configType;
        }

        public static final class Builder {
            private java.util.Map<String, String> attributes; 
            private String configType; 

            private Builder() {
            } 

            private Builder(Configs model) {
                this.attributes = model.attributes;
                this.configType = model.configType;
            } 

            /**
             * <p>Ownership of the process-level configuration</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workspace&quot;: &quot;test-workspace&quot;,&quot;service&quot;: &quot;test-service&quot;}</p>
             */
            public Builder attributes(java.util.Map<String, String> attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>Type of the process-level configuration</p>
             * 
             * <strong>example:</strong>
             * <p>apm_biz_trace</p>
             */
            public Builder configType(String configType) {
                this.configType = configType;
                return this;
            }

            public Configs build() {
                return new Configs(this);
            } 

        } 

    }
}
