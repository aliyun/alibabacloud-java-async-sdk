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
 * {@link SetAgentSessionConfigResponseBody} extends {@link TeaModel}
 *
 * <p>SetAgentSessionConfigResponseBody</p>
 */
public class SetAgentSessionConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JsonRpcResponse")
    private JsonRpcResponse jsonRpcResponse;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SetAgentSessionConfigResponseBody(Builder builder) {
        this.jsonRpcResponse = builder.jsonRpcResponse;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetAgentSessionConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jsonRpcResponse
     */
    public JsonRpcResponse getJsonRpcResponse() {
        return this.jsonRpcResponse;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private JsonRpcResponse jsonRpcResponse; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SetAgentSessionConfigResponseBody model) {
            this.jsonRpcResponse = model.jsonRpcResponse;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The JSON-RPC response.</p>
         */
        public Builder jsonRpcResponse(JsonRpcResponse jsonRpcResponse) {
            this.jsonRpcResponse = jsonRpcResponse;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A0B6E0-E005-1465-B5DE-5CD17677426F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SetAgentSessionConfigResponseBody build() {
            return new SetAgentSessionConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SetAgentSessionConfigResponseBody} extends {@link TeaModel}
     *
     * <p>SetAgentSessionConfigResponseBody</p>
     */
    public static class Options extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Options(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Options create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(Options model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The display name. This field is used only for display purposes. If no name is provided at runtime, the candidate value is used.</p>
             * 
             * <strong>example:</strong>
             * <p>Plan</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The candidate value. Pass this value to the corresponding Mode or ReasoningEffort field during configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>plan</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Options build() {
                return new Options(this);
            } 

        } 

    }
    /**
     * 
     * {@link SetAgentSessionConfigResponseBody} extends {@link TeaModel}
     *
     * <p>SetAgentSessionConfigResponseBody</p>
     */
    public static class ConfigOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("CurrentValue")
        private String currentValue;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Options")
        private java.util.List<Options> options;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private ConfigOptions(Builder builder) {
            this.category = builder.category;
            this.currentValue = builder.currentValue;
            this.id = builder.id;
            this.options = builder.options;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigOptions create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return currentValue
         */
        public String getCurrentValue() {
            return this.currentValue;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return options
         */
        public java.util.List<Options> getOptions() {
            return this.options;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String category; 
            private String currentValue; 
            private String id; 
            private java.util.List<Options> options; 
            private String type; 

            private Builder() {
            } 

            private Builder(ConfigOptions model) {
                this.category = model.category;
                this.currentValue = model.currentValue;
                this.id = model.id;
                this.options = model.options;
                this.type = model.type;
            } 

            /**
             * <p>The UI category. mode indicates the execution mode, and thought_level indicates the reasoning effort. This field is used only for display grouping.</p>
             * 
             * <strong>example:</strong>
             * <p>mode</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The current selected value. This value is consistent with the corresponding effective field in the same response.</p>
             * 
             * <strong>example:</strong>
             * <p>plan</p>
             */
            public Builder currentValue(String currentValue) {
                this.currentValue = currentValue;
                return this;
            }

            /**
             * <p>The configuration ID. mode corresponds to Mode, and reasoningEffort corresponds to ReasoningEffort. Unrecognized IDs are ignored.</p>
             * 
             * <strong>example:</strong>
             * <p>mode</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The candidate options for the current session. The options are returned in the runtime order and are still verified by the server during actual configuration.</p>
             */
            public Builder options(java.util.List<Options> options) {
                this.options = options;
                return this;
            }

            /**
             * <p>The configuration type. A value of select indicates single selection from candidate values.</p>
             * 
             * <strong>example:</strong>
             * <p>select</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ConfigOptions build() {
                return new ConfigOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link SetAgentSessionConfigResponseBody} extends {@link TeaModel}
     *
     * <p>SetAgentSessionConfigResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConfigOptions")
        private java.util.List<ConfigOptions> configOptions;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("ReasoningEffort")
        private String reasoningEffort;

        private Result(Builder builder) {
            this.configOptions = builder.configOptions;
            this.mode = builder.mode;
            this.modelId = builder.modelId;
            this.reasoningEffort = builder.reasoningEffort;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return configOptions
         */
        public java.util.List<ConfigOptions> getConfigOptions() {
            return this.configOptions;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return reasoningEffort
         */
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

        public static final class Builder {
            private java.util.List<ConfigOptions> configOptions; 
            private String mode; 
            private String modelId; 
            private String reasoningEffort; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.configOptions = model.configOptions;
                this.mode = model.mode;
                this.modelId = model.modelId;
                this.reasoningEffort = model.reasoningEffort;
            } 

            /**
             * <p>The modes and reasoning effort levels reported by the current runtime and supported by the operation. These options vary with the model. If no complete candidates are available, the corresponding items are omitted. If all items are missing, this field is omitted. Refresh the options based on the latest response each time. To query model candidates, call ListAgentModels.</p>
             */
            public Builder configOptions(java.util.List<ConfigOptions> configOptions) {
                this.configOptions = configOptions;
                return this;
            }

            /**
             * <p>The current execution mode. This field is omitted if the value is not provided at runtime.</p>
             * 
             * <strong>example:</strong>
             * <p>plan</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The ID of the effective model. This value corresponds to the ModelId returned by ListAgentModels. When specifying a model in InitialConfigOptions, set the Model field to this value.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.8-max</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The effective reasoning effort. This field is omitted if the value is not provided at runtime. After a model switch, the actual value returned in this response prevails.</p>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder reasoningEffort(String reasoningEffort) {
                this.reasoningEffort = reasoningEffort;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link SetAgentSessionConfigResponseBody} extends {@link TeaModel}
     *
     * <p>SetAgentSessionConfigResponseBody</p>
     */
    public static class JsonRpcResponse extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Jsonrpc")
        private String jsonrpc;

        @com.aliyun.core.annotation.NameInMap("Result")
        private Result result;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private Long timestamp;

        private JsonRpcResponse(Builder builder) {
            this.id = builder.id;
            this.jsonrpc = builder.jsonrpc;
            this.result = builder.result;
            this.timestamp = builder.timestamp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JsonRpcResponse create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return jsonrpc
         */
        public String getJsonrpc() {
            return this.jsonrpc;
        }

        /**
         * @return result
         */
        public Result getResult() {
            return this.result;
        }

        /**
         * @return timestamp
         */
        public Long getTimestamp() {
            return this.timestamp;
        }

        public static final class Builder {
            private String id; 
            private String jsonrpc; 
            private Result result; 
            private Long timestamp; 

            private Builder() {
            } 

            private Builder(JsonRpcResponse model) {
                this.id = model.id;
                this.jsonrpc = model.jsonrpc;
                this.result = model.result;
                this.timestamp = model.timestamp;
            } 

            /**
             * <p>The ID of the caller request.</p>
             * 
             * <strong>example:</strong>
             * <p>session-config-set-001</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The JSON-RPC version.</p>
             * 
             * <strong>example:</strong>
             * <p>2.0</p>
             */
            public Builder jsonrpc(String jsonrpc) {
                this.jsonrpc = jsonrpc;
                return this;
            }

            /**
             * <p>The current session configuration.</p>
             */
            public Builder result(Result result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The UNIX timestamp. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1789549200000</p>
             */
            public Builder timestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            public JsonRpcResponse build() {
                return new JsonRpcResponse(this);
            } 

        } 

    }
}
