// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ListAgentModelsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAgentModelsResponseBody</p>
 */
public class ListAgentModelsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DefaultModelId")
    private String defaultModelId;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("Models")
    private java.util.List<Models> models;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAgentModelsResponseBody(Builder builder) {
        this.defaultModelId = builder.defaultModelId;
        this.maxResults = builder.maxResults;
        this.models = builder.models;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentModelsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defaultModelId
     */
    public String getDefaultModelId() {
        return this.defaultModelId;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return models
     */
    public java.util.List<Models> getModels() {
        return this.models;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String defaultModelId; 
        private Integer maxResults; 
        private java.util.List<Models> models; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAgentModelsResponseBody model) {
            this.defaultModelId = model.defaultModelId;
            this.maxResults = model.maxResults;
            this.models = model.models;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The recommended regular chat model available to the current caller in the current region. This recommendation is independent of the workspace&quot;s saved default model and the session&quot;s current model. The field is omitted if no regular chat model is available.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        public Builder defaultModelId(String defaultModelId) {
            this.defaultModelId = defaultModelId;
            return this;
        }

        /**
         * <p>The actual maximum page size.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The chat and Fast candidate models on this page that are enabled and authorized for use.</p>
         */
        public Builder models(java.util.List<Models> models) {
            this.models = models;
            return this;
        }

        /**
         * <p>The token for the next page. This field is omitted on the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>cXdlbjMuOC1tYXg</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A0B455-286E-5169-8EEF-D81513AB28ED</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAgentModelsResponseBody build() {
            return new ListAgentModelsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAgentModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentModelsResponseBody</p>
     */
    public static class Reasoning extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CanDisable")
        private Boolean canDisable;

        @com.aliyun.core.annotation.NameInMap("DefaultEffort")
        private String defaultEffort;

        @com.aliyun.core.annotation.NameInMap("Efforts")
        private java.util.List<String> efforts;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("Supported")
        private Boolean supported;

        private Reasoning(Builder builder) {
            this.canDisable = builder.canDisable;
            this.defaultEffort = builder.defaultEffort;
            this.efforts = builder.efforts;
            this.status = builder.status;
            this.supported = builder.supported;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Reasoning create() {
            return builder().build();
        }

        /**
         * @return canDisable
         */
        public Boolean getCanDisable() {
            return this.canDisable;
        }

        /**
         * @return defaultEffort
         */
        public String getDefaultEffort() {
            return this.defaultEffort;
        }

        /**
         * @return efforts
         */
        public java.util.List<String> getEfforts() {
            return this.efforts;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return supported
         */
        public Boolean getSupported() {
            return this.supported;
        }

        public static final class Builder {
            private Boolean canDisable; 
            private String defaultEffort; 
            private java.util.List<String> efforts; 
            private String status; 
            private Boolean supported; 

            private Builder() {
            } 

            private Builder(Reasoning model) {
                this.canDisable = model.canDisable;
                this.defaultEffort = model.defaultEffort;
                this.efforts = model.efforts;
                this.status = model.status;
                this.supported = model.supported;
            } 

            /**
             * <p>This field is returned only when the capability is confirmed. A value of <code>true</code> means you can use <code>none</code> to disable reasoning. A value of <code>false</code> means reasoning cannot be disabled. If the field is omitted, the capability is undeclared.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder canDisable(Boolean canDisable) {
                this.canDisable = canDisable;
                return this;
            }

            /**
             * <p>The default reasoning effort level. This field is returned only when an authoritative declaration specifies a default level, and its value is one of the entries in <code>Efforts</code>. If the field is omitted, you cannot infer whether reasoning is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder defaultEffort(String defaultEffort) {
                this.defaultEffort = defaultEffort;
                return this;
            }

            /**
             * <p>The reasoning effort levels supported by the current model. For models that support reasoning only as an on or off setting, the field may be omitted or returned as an empty array. The control values <code>none</code> and <code>default</code> are excluded from the effort levels.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;low&quot;,&quot;medium&quot;,&quot;xhigh&quot;]</p>
             */
            public Builder efforts(java.util.List<String> efforts) {
                this.efforts = efforts;
                return this;
            }

            /**
             * <p>The capability confirmation status. A value of <code>known</code> means the capability is confirmed. A value of <code>unknown</code> means no authoritative declaration is available. In that case, the response returns only <code>Status</code> for the reasoning capability, leaving support and effort levels undetermined.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>known</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Indicates whether the model supports reasoning. This field is returned when <code>Status</code> is <code>known</code>. A value of <code>false</code> means the model is confirmed to lack reasoning support. The field is omitted when <code>Status</code> is <code>unknown</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supported(Boolean supported) {
                this.supported = supported;
                return this;
            }

            public Reasoning build() {
                return new Reasoning(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAgentModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentModelsResponseBody</p>
     */
    public static class Models extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DisplayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("IsDefaultFastModel")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean isDefaultFastModel;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("Reasoning")
        @com.aliyun.core.annotation.Validation(required = true)
        private Reasoning reasoning;

        private Models(Builder builder) {
            this.displayName = builder.displayName;
            this.isDefaultFastModel = builder.isDefaultFastModel;
            this.modelId = builder.modelId;
            this.reasoning = builder.reasoning;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Models create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return isDefaultFastModel
         */
        public Boolean getIsDefaultFastModel() {
            return this.isDefaultFastModel;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return reasoning
         */
        public Reasoning getReasoning() {
            return this.reasoning;
        }

        public static final class Builder {
            private String displayName; 
            private Boolean isDefaultFastModel; 
            private String modelId; 
            private Reasoning reasoning; 

            private Builder() {
            } 

            private Builder(Models model) {
                this.displayName = model.displayName;
                this.isDefaultFastModel = model.isDefaultFastModel;
                this.modelId = model.modelId;
                this.reasoning = model.reasoning;
            } 

            /**
             * <p>The display name of the model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3.8 Max</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The model&quot;s <code>isDefaultFastModel</code> Boolean value, taken directly from the current governance directory. The API does not infer a separate Fast model. This flag alone does not determine whether the model can be used in regular sessions.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isDefaultFastModel(Boolean isDefaultFastModel) {
                this.isDefaultFastModel = isDefaultFastModel;
                return this;
            }

            /**
             * <p>The model identifier. You can specify a known valid model when creating a session without calling this operation first. The session API validates whether the model is available for use.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.8-max</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>Reasoning capabilities for the current model, invocation protocol, and declared capabilities. When support is unknown, whether the model supports reasoning is unconfirmed.</p>
             * <p>This parameter is required.</p>
             */
            public Builder reasoning(Reasoning reasoning) {
                this.reasoning = reasoning;
                return this;
            }

            public Models build() {
                return new Models(this);
            } 

        } 

    }
}
