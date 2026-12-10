// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link BatchCreateLlmTemplatesRequest} extends {@link RequestModel}
 *
 * <p>BatchCreateLlmTemplatesRequest</p>
 */
public class BatchCreateLlmTemplatesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LlmTemplateItems")
    private java.util.List<LlmTemplateItems> llmTemplateItems;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ModelTemplateId")
    private String modelTemplateId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProviderName")
    private String providerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProviderTemplateId")
    private String providerTemplateId;

    private BatchCreateLlmTemplatesRequest(Builder builder) {
        super(builder);
        this.llmTemplateItems = builder.llmTemplateItems;
        this.modelTemplateId = builder.modelTemplateId;
        this.providerName = builder.providerName;
        this.providerTemplateId = builder.providerTemplateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchCreateLlmTemplatesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return llmTemplateItems
     */
    public java.util.List<LlmTemplateItems> getLlmTemplateItems() {
        return this.llmTemplateItems;
    }

    /**
     * @return modelTemplateId
     */
    public String getModelTemplateId() {
        return this.modelTemplateId;
    }

    /**
     * @return providerName
     */
    public String getProviderName() {
        return this.providerName;
    }

    /**
     * @return providerTemplateId
     */
    public String getProviderTemplateId() {
        return this.providerTemplateId;
    }

    public static final class Builder extends Request.Builder<BatchCreateLlmTemplatesRequest, Builder> {
        private java.util.List<LlmTemplateItems> llmTemplateItems; 
        private String modelTemplateId; 
        private String providerName; 
        private String providerTemplateId; 

        private Builder() {
            super();
        } 

        private Builder(BatchCreateLlmTemplatesRequest request) {
            super(request);
            this.llmTemplateItems = request.llmTemplateItems;
            this.modelTemplateId = request.modelTemplateId;
            this.providerName = request.providerName;
            this.providerTemplateId = request.providerTemplateId;
        } 

        /**
         * <p>The list of model configurations to be created.</p>
         */
        public Builder llmTemplateItems(java.util.List<LlmTemplateItems> llmTemplateItems) {
            this.putBodyParameter("LlmTemplateItems", llmTemplateItems);
            this.llmTemplateItems = llmTemplateItems;
            return this;
        }

        /**
         * <p>The ID of the associated model group.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-xxxx</p>
         */
        public Builder modelTemplateId(String modelTemplateId) {
            this.putBodyParameter("ModelTemplateId", modelTemplateId);
            this.modelTemplateId = modelTemplateId;
            return this;
        }

        /**
         * <p>To add an intelligent tier to the target business model group, set this parameter to wuying-preset. To add a configured route, set this parameter to wuying-routing, where the LlmCode of each item is RouterModelId. In this case, ModelTemplateId is required and is mutually exclusive with ProviderTemplateId.</p>
         * 
         * <strong>example:</strong>
         * <p>wuying-routing</p>
         */
        public Builder providerName(String providerName) {
            this.putBodyParameter("ProviderName", providerName);
            this.providerName = providerName;
            return this;
        }

        /**
         * <p>The ID of the associated model provider template.</p>
         * 
         * <strong>example:</strong>
         * <p>mpt-xxxx</p>
         */
        public Builder providerTemplateId(String providerTemplateId) {
            this.putBodyParameter("ProviderTemplateId", providerTemplateId);
            this.providerTemplateId = providerTemplateId;
            return this;
        }

        @Override
        public BatchCreateLlmTemplatesRequest build() {
            return new BatchCreateLlmTemplatesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchCreateLlmTemplatesRequest} extends {@link TeaModel}
     *
     * <p>BatchCreateLlmTemplatesRequest</p>
     */
    public static class LlmTemplateItems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Config")
        private String config;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("IsDefaultModel")
        private Boolean isDefaultModel;

        @com.aliyun.core.annotation.NameInMap("LlmCode")
        private String llmCode;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private LlmTemplateItems(Builder builder) {
            this.config = builder.config;
            this.description = builder.description;
            this.isDefaultModel = builder.isDefaultModel;
            this.llmCode = builder.llmCode;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LlmTemplateItems create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public String getConfig() {
            return this.config;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return isDefaultModel
         */
        public Boolean getIsDefaultModel() {
            return this.isDefaultModel;
        }

        /**
         * @return llmCode
         */
        public String getLlmCode() {
            return this.llmCode;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String config; 
            private String description; 
            private Boolean isDefaultModel; 
            private String llmCode; 
            private String name; 

            private Builder() {
            } 

            private Builder(LlmTemplateItems model) {
                this.config = model.config;
                this.description = model.description;
                this.isDefaultModel = model.isDefaultModel;
                this.llmCode = model.llmCode;
                this.name = model.name;
            } 

            /**
             * <p>The JSON object for the model configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;id&quot;: &quot;qwen3.6-plus&quot;,
             *     &quot;cost&quot;: {
             *         &quot;input&quot;: 0,
             *         &quot;output&quot;: 0,
             *         &quot;cacheRead&quot;: 0,
             *         &quot;cacheWrite&quot;: 0
             *     },
             *     &quot;name&quot;: &quot;Qwen3.6-Plus&quot;,
             *     &quot;input&quot;: [&quot;image&quot;, &quot;text&quot;],
             *     &quot;compat&quot;: {
             *         &quot;supportsUsageInStreaming&quot;: true
             *     },
             *     &quot;maxTokens&quot;: 65536,
             *     &quot;reasoning&quot;: false,
             *     &quot;contextWindow&quot;: 1000000
             * }</p>
             */
            public Builder config(String config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The description of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen Plus series models</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Specifies whether to set the model as the default model. A model group can have at most one default model.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isDefaultModel(Boolean isDefaultModel) {
                this.isDefaultModel = isDefaultModel;
                return this;
            }

            /**
             * <p>The model code, which must be unique under the same provider.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.6-plus</p>
             */
            public Builder llmCode(String llmCode) {
                this.llmCode = llmCode;
                return this;
            }

            /**
             * <p>The name of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3.6-Plus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public LlmTemplateItems build() {
                return new LlmTemplateItems(this);
            } 

        } 

    }
}
