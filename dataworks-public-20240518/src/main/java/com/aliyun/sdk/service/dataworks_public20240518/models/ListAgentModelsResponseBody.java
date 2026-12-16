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
         * <p>The recommended value for regular chat models available to the current caller and region. This is not the saved default model for the workspace, nor the current model for the session. This field is not returned when no regular models are available.</p>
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
         * <p>The authorized and enabled chat and Fast candidates on the current page.</p>
         */
        public Builder models(java.util.List<Models> models) {
            this.models = models;
            return this;
        }

        /**
         * <p>This field is omitted on the last page.</p>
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
             * <p>Specifies whether thinking can be disabled. Returned only when this capability is confirmed. A value of true allows using none to disable thinking, and a value of false indicates that thinking cannot be disabled. Absence of this field indicates that it is undeclared and cannot be inferred as false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder canDisable(Boolean canDisable) {
                this.canDisable = canDisable;
                return this;
            }

            /**
             * <p>Returned only when an authoritative default tier is declared, and the value must be one of the values in Efforts. Absence of this field does not mean that thinking is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder defaultEffort(String defaultEffort) {
                this.defaultEffort = defaultEffort;
                return this;
            }

            /**
             * <p>Returns only the tiers actually supported by the current model. For models that are known to support thinking but can only toggle it on or off, this field can be omitted or return an empty array. none and default are control values, not depth tiers.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;low&quot;,&quot;medium&quot;,&quot;xhigh&quot;]</p>
             */
            public Builder efforts(java.util.List<String> efforts) {
                this.efforts = efforts;
                return this;
            }

            /**
             * <p>A value of known indicates that the capability is confirmed. A value of unknown indicates that an authoritative declaration is currently missing. In this case, only Status is returned, and no inference is made about support or tiers.</p>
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
             * <p>Specifies whether thinking is supported. Returned when the status is known. A value of false indicates that thinking is confirmed to be unsupported. This field is not returned when the status is unknown.</p>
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
             * <p>The model display name.</p>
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
             * <p>Returns the isDefaultFastModel Boolean value of the model in the current governance directory as is, without additionally inferring independent Fast models. This flag does not indicate that the model is exclusively for Fast use, nor does it indicate that it cannot be used for regular sessions.</p>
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
             * <p>The model identifier. You can directly specify a known valid model to create a session without calling this list first. The actual availability is subject to validation by the session API.</p>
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
             * <p>Returned based on the current model, invocation protocol, and capability declaration. Unknown does not mean unsupported.</p>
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
