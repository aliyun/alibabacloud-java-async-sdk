// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.selectdb20230522.models;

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
 * {@link DescribeAIResourceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAIResourceResponseBody</p>
 */
public class DescribeAIResourceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeAIResourceResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAIResourceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeAIResourceResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>06758CAB-1204-5852-A471-29C87D5C1D0F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeAIResourceResponseBody build() {
            return new DescribeAIResourceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAIResourceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIResourceResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IsDefault")
        private Boolean isDefault;

        @com.aliyun.core.annotation.NameInMap("Models")
        private java.util.List<String> models;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Properties")
        private java.util.Map<String, ?> properties;

        private Items(Builder builder) {
            this.isDefault = builder.isDefault;
            this.models = builder.models;
            this.name = builder.name;
            this.properties = builder.properties;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return isDefault
         */
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        /**
         * @return models
         */
        public java.util.List<String> getModels() {
            return this.models;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return properties
         */
        public java.util.Map<String, ?> getProperties() {
            return this.properties;
        }

        public static final class Builder {
            private Boolean isDefault; 
            private java.util.List<String> models; 
            private String name; 
            private java.util.Map<String, ?> properties; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.isDefault = model.isDefault;
                this.models = model.models;
                this.name = model.name;
                this.properties = model.properties;
            } 

            /**
             * <p>Indicates whether the resource is the built-in default resource.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isDefault(Boolean isDefault) {
                this.isDefault = isDefault;
                return this;
            }

            /**
             * <p>The list of model names.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;deepseek-v4.1-flash&quot;]</p>
             */
            public Builder models(java.util.List<String> models) {
                this.models = models;
                return this;
            }

            /**
             * <p>The name of the AI resource.</p>
             * 
             * <strong>example:</strong>
             * <p>default_ai_resource</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The properties of the AI resource, which include multiple key-value pairs.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *   &quot;ai.endpoint&quot;: &quot;<a href="http://sdb-***test.selectdbaiapp.pre.apsaradb.com:8000/v1/chat">http://sdb-***test.selectdbaiapp.pre.apsaradb.com:8000/v1/chat</a>&quot;,
             *   &quot;ai.apiKey&quot;: &quot;******&quot;,
             *   &quot;ai.maxRetries&quot;: &quot;3&quot;,
             *   &quot;type&quot;: &quot;ai&quot;,
             *   &quot;version&quot;: &quot;1&quot;,
             *   &quot;ai.retryDelaySecond&quot;: &quot;0&quot;,
             *   &quot;ai.temperature&quot;: &quot;-1&quot;,
             *   &quot;ai.maxToken&quot;: &quot;-1&quot;,
             *   &quot;ai.anthropicVersion&quot;: &quot;2023-06-01&quot;,
             *   &quot;ai.providerType&quot;: &quot;OPENAI&quot;,
             *   &quot;ai.modelName&quot;: &quot;deepseek-v4.1-flash&quot;,
             *   &quot;id&quot;: &quot;1795751636523&quot;,
             *   &quot;ai.dimensions&quot;: &quot;-1&quot;
             * }</p>
             */
            public Builder properties(java.util.Map<String, ?> properties) {
                this.properties = properties;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIResourceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIResourceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableAIResource")
        private Boolean enableAIResource;

        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.enableAIResource = builder.enableAIResource;
            this.items = builder.items;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return enableAIResource
         */
        public Boolean getEnableAIResource() {
            return this.enableAIResource;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Boolean enableAIResource; 
            private java.util.List<Items> items; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.enableAIResource = model.enableAIResource;
                this.items = model.items;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>Indicates whether the built-in AI resource is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableAIResource(Boolean enableAIResource) {
                this.enableAIResource = enableAIResource;
                return this;
            }

            /**
             * <p>The list of resources.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
