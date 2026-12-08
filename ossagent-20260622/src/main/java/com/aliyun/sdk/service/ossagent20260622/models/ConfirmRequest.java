// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ossagent20260622.models;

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
 * {@link ConfirmRequest} extends {@link RequestModel}
 *
 * <p>ConfirmRequest</p>
 */
public class ConfirmRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("confirmed")
    private Boolean confirmed;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("phase")
    private String phase;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sessionId")
    private String sessionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("toolCalls")
    private java.util.List<ToolCalls> toolCalls;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("env")
    private String env;

    private ConfirmRequest(Builder builder) {
        super(builder);
        this.confirmed = builder.confirmed;
        this.phase = builder.phase;
        this.reason = builder.reason;
        this.sessionId = builder.sessionId;
        this.toolCalls = builder.toolCalls;
        this.env = builder.env;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConfirmRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return confirmed
     */
    public Boolean getConfirmed() {
        return this.confirmed;
    }

    /**
     * @return phase
     */
    public String getPhase() {
        return this.phase;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return toolCalls
     */
    public java.util.List<ToolCalls> getToolCalls() {
        return this.toolCalls;
    }

    /**
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    public static final class Builder extends Request.Builder<ConfirmRequest, Builder> {
        private Boolean confirmed; 
        private String phase; 
        private String reason; 
        private String sessionId; 
        private java.util.List<ToolCalls> toolCalls; 
        private String env; 

        private Builder() {
            super();
        } 

        private Builder(ConfirmRequest request) {
            super(request);
            this.confirmed = request.confirmed;
            this.phase = request.phase;
            this.reason = request.reason;
            this.sessionId = request.sessionId;
            this.toolCalls = request.toolCalls;
            this.env = request.env;
        } 

        /**
         * <p>Specifies whether the tool execution is approved.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder confirmed(Boolean confirmed) {
            this.putBodyParameter("confirmed", confirmed);
            this.confirmed = confirmed;
            return this;
        }

        /**
         * <p>The current execution phase.</p>
         * 
         * <strong>example:</strong>
         * <p>PARAM_INPUT</p>
         */
        public Builder phase(String phase) {
            this.putBodyParameter("phase", phase);
            this.phase = phase;
            return this;
        }

        /**
         * <p>The reason for the tool call decision.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder reason(String reason) {
            this.putBodyParameter("reason", reason);
            this.reason = reason;
            return this;
        }

        /**
         * <p>The ID of the Q&amp;A session.</p>
         * 
         * <strong>example:</strong>
         * <p>UUID</p>
         */
        public Builder sessionId(String sessionId) {
            this.putBodyParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The tool invocations.</p>
         */
        public Builder toolCalls(java.util.List<ToolCalls> toolCalls) {
            this.putBodyParameter("toolCalls", toolCalls);
            this.toolCalls = toolCalls;
            return this;
        }

        /**
         * <p>The dedicated environment name of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>poc</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("env", env);
            this.env = env;
            return this;
        }

        @Override
        public ConfirmRequest build() {
            return new ConfirmRequest(this);
        } 

    } 

    /**
     * 
     * {@link ConfirmRequest} extends {@link TeaModel}
     *
     * <p>ConfirmRequest</p>
     */
    public static class ToolCalls extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("input")
        private java.util.Map<String, ?> input;

        @com.aliyun.core.annotation.NameInMap("inputType")
        private String inputType;

        @com.aliyun.core.annotation.NameInMap("modifiedInput")
        private java.util.Map<String, ?> modifiedInput;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("requiresConfirmation")
        private Boolean requiresConfirmation;

        @com.aliyun.core.annotation.NameInMap("requiresParamInput")
        private Boolean requiresParamInput;

        private ToolCalls(Builder builder) {
            this.id = builder.id;
            this.input = builder.input;
            this.inputType = builder.inputType;
            this.modifiedInput = builder.modifiedInput;
            this.name = builder.name;
            this.requiresConfirmation = builder.requiresConfirmation;
            this.requiresParamInput = builder.requiresParamInput;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ToolCalls create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return input
         */
        public java.util.Map<String, ?> getInput() {
            return this.input;
        }

        /**
         * @return inputType
         */
        public String getInputType() {
            return this.inputType;
        }

        /**
         * @return modifiedInput
         */
        public java.util.Map<String, ?> getModifiedInput() {
            return this.modifiedInput;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return requiresConfirmation
         */
        public Boolean getRequiresConfirmation() {
            return this.requiresConfirmation;
        }

        /**
         * @return requiresParamInput
         */
        public Boolean getRequiresParamInput() {
            return this.requiresParamInput;
        }

        public static final class Builder {
            private String id; 
            private java.util.Map<String, ?> input; 
            private String inputType; 
            private java.util.Map<String, ?> modifiedInput; 
            private String name; 
            private Boolean requiresConfirmation; 
            private Boolean requiresParamInput; 

            private Builder() {
            } 

            private Builder(ToolCalls model) {
                this.id = model.id;
                this.input = model.input;
                this.inputType = model.inputType;
                this.modifiedInput = model.modifiedInput;
                this.name = model.name;
                this.requiresConfirmation = model.requiresConfirmation;
                this.requiresParamInput = model.requiresParamInput;
            } 

            /**
             * <p>The tool ID returned by the Chat operation.</p>
             * 
             * <strong>example:</strong>
             * <p>call_662cc029b3444d8d923a7ea6</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The parameters for the tool invocation, returned by the Chat operation.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;region&quot;: &quot;cn-beijing&quot;,
             *      &quot;command&quot;: &quot;api put-bucket-acl --bucket xxx --acl private&quot;
             * }</p>
             */
            public Builder input(java.util.Map<String, ?> input) {
                this.input = input;
                return this;
            }

            /**
             * <p>The type of the tool invocation, returned by the Chat operation.</p>
             * 
             * <strong>example:</strong>
             * <p>create_bucket</p>
             */
            public Builder inputType(String inputType) {
                this.inputType = inputType;
                return this;
            }

            /**
             * <p>The command executed during the tool invocation, returned by the Chat operation.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;command&quot;: &quot;api put-bucket-acl --bucket xxx --acl private&quot;,
             *     &quot;region&quot;: &quot;cn-hangzhou&quot;
             * }</p>
             */
            public Builder modifiedInput(java.util.Map<String, ?> modifiedInput) {
                this.modifiedInput = modifiedInput;
                return this;
            }

            /**
             * <p>The consumer name.</p>
             * 
             * <strong>example:</strong>
             * <p>ossutil_safe</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the user needs to provide the confirmed field. This value is returned by the Chat operation.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder requiresConfirmation(Boolean requiresConfirmation) {
                this.requiresConfirmation = requiresConfirmation;
                return this;
            }

            /**
             * <p>Specifies whether the user needs to provide modified parameters. This value is returned by the Chat operation.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder requiresParamInput(Boolean requiresParamInput) {
                this.requiresParamInput = requiresParamInput;
                return this;
            }

            public ToolCalls build() {
                return new ToolCalls(this);
            } 

        } 

    }
}
