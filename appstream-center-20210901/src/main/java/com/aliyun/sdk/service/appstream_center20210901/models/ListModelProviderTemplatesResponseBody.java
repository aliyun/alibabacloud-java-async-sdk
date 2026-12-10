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
 * {@link ListModelProviderTemplatesResponseBody} extends {@link TeaModel}
 *
 * <p>ListModelProviderTemplatesResponseBody</p>
 */
public class ListModelProviderTemplatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListModelProviderTemplatesResponseBody(Builder builder) {
        this.data = builder.data;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListModelProviderTemplatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListModelProviderTemplatesResponseBody model) {
            this.data = model.data;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of returned data objects.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The current page number of the query results.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of query results.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListModelProviderTemplatesResponseBody build() {
            return new ListModelProviderTemplatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListModelProviderTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelProviderTemplatesResponseBody</p>
     */
    public static class ModelTemplates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModelTemplateId")
        private String modelTemplateId;

        @com.aliyun.core.annotation.NameInMap("ModelTemplateName")
        private String modelTemplateName;

        private ModelTemplates(Builder builder) {
            this.modelTemplateId = builder.modelTemplateId;
            this.modelTemplateName = builder.modelTemplateName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelTemplates create() {
            return builder().build();
        }

        /**
         * @return modelTemplateId
         */
        public String getModelTemplateId() {
            return this.modelTemplateId;
        }

        /**
         * @return modelTemplateName
         */
        public String getModelTemplateName() {
            return this.modelTemplateName;
        }

        public static final class Builder {
            private String modelTemplateId; 
            private String modelTemplateName; 

            private Builder() {
            } 

            private Builder(ModelTemplates model) {
                this.modelTemplateId = model.modelTemplateId;
                this.modelTemplateName = model.modelTemplateName;
            } 

            /**
             * <p>The model group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mt-123456</p>
             */
            public Builder modelTemplateId(String modelTemplateId) {
                this.modelTemplateId = modelTemplateId;
                return this;
            }

            /**
             * <p>The current name of the model group.</p>
             * 
             * <strong>example:</strong>
             * <p>R&amp;D group</p>
             */
            public Builder modelTemplateName(String modelTemplateName) {
                this.modelTemplateName = modelTemplateName;
                return this;
            }

            public ModelTemplates build() {
                return new ModelTemplates(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListModelProviderTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelProviderTemplatesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Config")
        private String config;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EnableWuyingProxy")
        private Boolean enableWuyingProxy;

        @com.aliyun.core.annotation.NameInMap("ModelCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer modelCount;

        @com.aliyun.core.annotation.NameInMap("ModelTemplates")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<ModelTemplates> modelTemplates;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ProviderName")
        private String providerName;

        @com.aliyun.core.annotation.NameInMap("ProviderTemplateId")
        private String providerTemplateId;

        @com.aliyun.core.annotation.NameInMap("ProviderType")
        private String providerType;

        @com.aliyun.core.annotation.NameInMap("SupportConnectionTest")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportConnectionTest;

        @com.aliyun.core.annotation.NameInMap("WuyingProviderKey")
        private String wuyingProviderKey;

        private Data(Builder builder) {
            this.config = builder.config;
            this.description = builder.description;
            this.enableWuyingProxy = builder.enableWuyingProxy;
            this.modelCount = builder.modelCount;
            this.modelTemplates = builder.modelTemplates;
            this.name = builder.name;
            this.providerName = builder.providerName;
            this.providerTemplateId = builder.providerTemplateId;
            this.providerType = builder.providerType;
            this.supportConnectionTest = builder.supportConnectionTest;
            this.wuyingProviderKey = builder.wuyingProviderKey;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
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
         * @return enableWuyingProxy
         */
        public Boolean getEnableWuyingProxy() {
            return this.enableWuyingProxy;
        }

        /**
         * @return modelCount
         */
        public Integer getModelCount() {
            return this.modelCount;
        }

        /**
         * @return modelTemplates
         */
        public java.util.List<ModelTemplates> getModelTemplates() {
            return this.modelTemplates;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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

        /**
         * @return providerType
         */
        public String getProviderType() {
            return this.providerType;
        }

        /**
         * @return supportConnectionTest
         */
        public Boolean getSupportConnectionTest() {
            return this.supportConnectionTest;
        }

        /**
         * @return wuyingProviderKey
         */
        public String getWuyingProviderKey() {
            return this.wuyingProviderKey;
        }

        public static final class Builder {
            private String config; 
            private String description; 
            private Boolean enableWuyingProxy; 
            private Integer modelCount; 
            private java.util.List<ModelTemplates> modelTemplates; 
            private String name; 
            private String providerName; 
            private String providerTemplateId; 
            private String providerType; 
            private Boolean supportConnectionTest; 
            private String wuyingProviderKey; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.config = model.config;
                this.description = model.description;
                this.enableWuyingProxy = model.enableWuyingProxy;
                this.modelCount = model.modelCount;
                this.modelTemplates = model.modelTemplates;
                this.name = model.name;
                this.providerName = model.providerName;
                this.providerTemplateId = model.providerTemplateId;
                this.providerType = model.providerType;
                this.supportConnectionTest = model.supportConnectionTest;
                this.wuyingProviderKey = model.wuyingProviderKey;
            } 

            /**
             * <p>The JSON object of the model provider configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;api&quot;: &quot;openai-completions&quot;,
             *     &quot;apiKey&quot;: &quot;sk-xxxx&quot;,
             *     &quot;baseUrl&quot;: &quot;<a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a>&quot;
             * }</p>
             */
            public Builder config(String config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The description of the model provider template.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Model Studio provider</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Indicates whether the Wuying security gateway proxy is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableWuyingProxy(Boolean enableWuyingProxy) {
                this.enableWuyingProxy = enableWuyingProxy;
                return this;
            }

            /**
             * <p>The number of added models visible to the caller under this configuration. If the configuration is empty, 0 is returned.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder modelCount(Integer modelCount) {
                this.modelCount = modelCount;
                return this;
            }

            /**
             * <p>The visible model groups that the provider configuration has joined. The groups are sorted by group ID in ascending order. If no groups are joined, an empty array is returned.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;ModelTemplateId&quot;:&quot;mt-123456&quot;,&quot;ModelTemplateName&quot;:&quot;研发组&quot;}]</p>
             */
            public Builder modelTemplates(java.util.List<ModelTemplates> modelTemplates) {
                this.modelTemplates = modelTemplates;
                return this;
            }

            /**
             * <p>The name of the model provider template.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Model Studio</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The name of the model provider.</p>
             * 
             * <strong>example:</strong>
             * <p>bailian</p>
             */
            public Builder providerName(String providerName) {
                this.providerName = providerName;
                return this;
            }

            /**
             * <p>The model provider template ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mpt-xxxx</p>
             */
            public Builder providerTemplateId(String providerTemplateId) {
                this.providerTemplateId = providerTemplateId;
                return this;
            }

            /**
             * <p>The model provider type.</p>
             * 
             * <strong>example:</strong>
             * <p>WuyingCredit</p>
             */
            public Builder providerType(String providerType) {
                this.providerType = providerType;
                return this;
            }

            /**
             * <p>Indicates whether the platform supports connection tests for the provider configuration. A value of true indicates that connection tests are supported. A value of false indicates that connection tests are not supported. This field does not indicate whether the current credentials are valid.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportConnectionTest(Boolean supportConnectionTest) {
                this.supportConnectionTest = supportConnectionTest;
                return this;
            }

            /**
             * <p>The ProviderKey of the Wuying security gateway proxy.</p>
             * 
             * <strong>example:</strong>
             * <p>wuying-key-12345</p>
             */
            public Builder wuyingProviderKey(String wuyingProviderKey) {
                this.wuyingProviderKey = wuyingProviderKey;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
