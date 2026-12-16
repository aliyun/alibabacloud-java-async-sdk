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
 * {@link SetAgentSessionConfigRequest} extends {@link RequestModel}
 *
 * <p>SetAgentSessionConfigRequest</p>
 */
public class SetAgentSessionConfigRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Jsonrpc")
    private String jsonrpc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Params")
    @com.aliyun.core.annotation.Validation(required = true)
    private Params params;

    private SetAgentSessionConfigRequest(Builder builder) {
        super(builder);
        this.id = builder.id;
        this.jsonrpc = builder.jsonrpc;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetAgentSessionConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return params
     */
    public Params getParams() {
        return this.params;
    }

    public static final class Builder extends Request.Builder<SetAgentSessionConfigRequest, Builder> {
        private String id; 
        private String jsonrpc; 
        private Params params; 

        private Builder() {
            super();
        } 

        private Builder(SetAgentSessionConfigRequest request) {
            super(request);
            this.id = request.id;
            this.jsonrpc = request.jsonrpc;
            this.params = request.params;
        } 

        /**
         * <p>The ID of the caller request.</p>
         * 
         * <strong>example:</strong>
         * <p>session-config-set-001</p>
         */
        public Builder id(String id) {
            this.putBodyParameter("Id", id);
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
            this.putBodyParameter("Jsonrpc", jsonrpc);
            this.jsonrpc = jsonrpc;
            return this;
        }

        /**
         * <p>The session configuration update request.</p>
         * <p>This parameter is required.</p>
         */
        public Builder params(Params params) {
            String paramsShrink = shrink(params, "Params", "json");
            this.putBodyParameter("Params", paramsShrink);
            this.params = params;
            return this;
        }

        @Override
        public SetAgentSessionConfigRequest build() {
            return new SetAgentSessionConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link SetAgentSessionConfigRequest} extends {@link TeaModel}
     *
     * <p>SetAgentSessionConfigRequest</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("ReasoningEffort")
        private String reasoningEffort;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        private Params(Builder builder) {
            this.mode = builder.mode;
            this.modelId = builder.modelId;
            this.reasoningEffort = builder.reasoningEffort;
            this.sessionId = builder.sessionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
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

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        public static final class Builder {
            private String mode; 
            private String modelId; 
            private String reasoningEffort; 
            private String sessionId; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.mode = model.mode;
                this.modelId = model.modelId;
                this.reasoningEffort = model.reasoningEffort;
                this.sessionId = model.sessionId;
            } 

            /**
             * <p>Optional. The target execution mode. Valid values: plan, default, auto-edit, auto, and yolo. The actual valid values depend on the modes allowed for the current session.</p>
             * 
             * <strong>example:</strong>
             * <p>plan</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The ID of the target model. Specify a model ID supported by the current session.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.8-max</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>Optional. The target reasoning effort. You can call ListAgentModels to query the reasoning effort levels supported by the target model. If you set this parameter to default, the default value of the model is used.</p>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder reasoningEffort(String reasoningEffort) {
                this.reasoningEffort = reasoningEffort;
                return this;
            }

            /**
             * <p>The session ID returned by CreateAgentSession.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>4a2b5e2f-1385-4b0b-84bc-79c8f20c9ba3</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
