// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bmed20261218.models;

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
 * {@link MedicalModelInferenceRequest} extends {@link RequestModel}
 *
 * <p>MedicalModelInferenceRequest</p>
 */
public class MedicalModelInferenceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("communication")
    @com.aliyun.core.annotation.Validation(required = true)
    private Communication communication;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("params")
    @com.aliyun.core.annotation.Validation(required = true)
    private Params params;

    private MedicalModelInferenceRequest(Builder builder) {
        super(builder);
        this.communication = builder.communication;
        this.data = builder.data;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MedicalModelInferenceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return communication
     */
    public Communication getCommunication() {
        return this.communication;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return params
     */
    public Params getParams() {
        return this.params;
    }

    public static final class Builder extends Request.Builder<MedicalModelInferenceRequest, Builder> {
        private Communication communication; 
        private Data data; 
        private Params params; 

        private Builder() {
            super();
        } 

        private Builder(MedicalModelInferenceRequest request) {
            super(request);
            this.communication = request.communication;
            this.data = request.data;
            this.params = request.params;
        } 

        /**
         * <p>The correlation ID, session, and application identity information for this request.</p>
         * <p>This parameter is required.</p>
         */
        public Builder communication(Communication communication) {
            this.putBodyParameter("communication", communication);
            this.communication = communication;
            return this;
        }

        /**
         * <p>The business data that carries the messages for this request.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.putBodyParameter("data", data);
            this.data = data;
            return this;
        }

        /**
         * <p>The model inference parameters. Optional generation parameters are at the same level as <code>modelName</code>, use lower camel case, and take effect only for the current request. Example: <code>{&quot;modelName&quot;:&quot;med_qwen4-vl-125&quot;,&quot;temperature&quot;:0.1,&quot;topP&quot;:0.9}</code>.</p>
         * <p>This parameter is required.</p>
         */
        public Builder params(Params params) {
            this.putBodyParameter("params", params);
            this.params = params;
            return this;
        }

        @Override
        public MedicalModelInferenceRequest build() {
            return new MedicalModelInferenceRequest(this);
        } 

    } 

    /**
     * 
     * {@link MedicalModelInferenceRequest} extends {@link TeaModel}
     *
     * <p>MedicalModelInferenceRequest</p>
     */
    public static class UserInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deviceId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String deviceId;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("userIp")
        private String userIp;

        @com.aliyun.core.annotation.NameInMap("userName")
        private String userName;

        private UserInfo(Builder builder) {
            this.deviceId = builder.deviceId;
            this.userId = builder.userId;
            this.userIp = builder.userIp;
            this.userName = builder.userName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserInfo create() {
            return builder().build();
        }

        /**
         * @return deviceId
         */
        public String getDeviceId() {
            return this.deviceId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userIp
         */
        public String getUserIp() {
            return this.userIp;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        public static final class Builder {
            private String deviceId; 
            private String userId; 
            private String userIp; 
            private String userName; 

            private Builder() {
            } 

            private Builder(UserInfo model) {
                this.deviceId = model.deviceId;
                this.userId = model.userId;
                this.userIp = model.userIp;
                this.userName = model.userName;
            } 

            /**
             * <p>The customer-side device ID.</p>
             * 
             * <strong>example:</strong>
             * <p>device-001</p>
             */
            public Builder deviceId(String deviceId) {
                this.deviceId = deviceId;
                return this;
            }

            /**
             * <p>The business user ID in the customer application.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The user IP address declared by the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10</p>
             */
            public Builder userIp(String userIp) {
                this.userIp = userIp;
                return this;
            }

            /**
             * <p>The customer-side username.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            public UserInfo build() {
                return new UserInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link MedicalModelInferenceRequest} extends {@link TeaModel}
     *
     * <p>MedicalModelInferenceRequest</p>
     */
    public static class Communication extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("appId")
        private String appId;

        @com.aliyun.core.annotation.NameInMap("appScene")
        private String appScene;

        @com.aliyun.core.annotation.NameInMap("historyOwner")
        @com.aliyun.core.annotation.Validation(required = true)
        private String historyOwner;

        @com.aliyun.core.annotation.NameInMap("requestId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("userInfo")
        private UserInfo userInfo;

        private Communication(Builder builder) {
            this.appId = builder.appId;
            this.appScene = builder.appScene;
            this.historyOwner = builder.historyOwner;
            this.requestId = builder.requestId;
            this.sessionId = builder.sessionId;
            this.userInfo = builder.userInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Communication create() {
            return builder().build();
        }

        /**
         * @return appId
         */
        public String getAppId() {
            return this.appId;
        }

        /**
         * @return appScene
         */
        public String getAppScene() {
            return this.appScene;
        }

        /**
         * @return historyOwner
         */
        public String getHistoryOwner() {
            return this.historyOwner;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return userInfo
         */
        public UserInfo getUserInfo() {
            return this.userInfo;
        }

        public static final class Builder {
            private String appId; 
            private String appScene; 
            private String historyOwner; 
            private String requestId; 
            private String sessionId; 
            private UserInfo userInfo; 

            private Builder() {
            } 

            private Builder(Communication model) {
                this.appId = model.appId;
                this.appScene = model.appScene;
                this.historyOwner = model.historyOwner;
                this.requestId = model.requestId;
                this.sessionId = model.sessionId;
                this.userInfo = model.userInfo;
            } 

            /**
             * <p>The business application ID, such as my-app, which is required for standard OpenAPI calls. You can omit this parameter only when the service provider has configured a fixed application binding and allows omission. The passed value must comply with the binding and authorization. This value is not issued by the activation API.</p>
             * 
             * <strong>example:</strong>
             * <p>my-app</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>The optional business scenario tag.</p>
             * 
             * <strong>example:</strong>
             * <p>medical-qa</p>
             */
            public Builder appScene(String appScene) {
                this.appScene = appScene;
                return this;
            }

            /**
             * <p>The conversation history owner. It must remain unchanged when continuing a conversation; switching it returns 409. If set to GATEWAY, except for the optional system message, only the current user message is passed, and the server manages and selects the most recent history based on the configuration. If set to CLIENT, the client submits the most recent complete Q&amp;A pairs up to the current application configuration limit.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>GATEWAY</p>
             */
            public Builder historyOwner(String historyOwner) {
                this.historyOwner = historyOwner;
                return this;
            }

            /**
             * <p>The business request ID. Specify a new ID for each request. The value must match the regular expression [A-Za-z0-9._-]{1,128} and must not start with gw-ingress-. If the X-Request-Id header is also provided, it must match the value in the request body. For troubleshooting purposes, the x-acs-request-id response header is also returned.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>med-model-text-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The session ID. It must match [A-Za-z0-9._-]{1,128}. To continue a conversation, keep the account, application, user ID (communication.userInfo.userId), and session ID consistent. For anonymous calls, assign different session IDs to different end users.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>med-model-text-001-session</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The business user and device information provided by the customer.</p>
             */
            public Builder userInfo(UserInfo userInfo) {
                this.userInfo = userInfo;
                return this;
            }

            public Communication build() {
                return new Communication(this);
            } 

        } 

    }
    /**
     * 
     * {@link MedicalModelInferenceRequest} extends {@link TeaModel}
     *
     * <p>MedicalModelInferenceRequest</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        @com.aliyun.core.annotation.Validation(required = true)
        private Object content;

        @com.aliyun.core.annotation.NameInMap("role")
        @com.aliyun.core.annotation.Validation(required = true)
        private String role;

        private Messages(Builder builder) {
            this.content = builder.content;
            this.role = builder.role;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public Object getContent() {
            return this.content;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        public static final class Builder {
            private Object content; 
            private String role; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.content = model.content;
                this.role = model.role;
            } 

            /**
             * <p>The text or image-text content block.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>What does the hemoglobin item in the physical examination report mean?</p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The message sender. system indicates the system prompt, which is optional. You can pass at most one system message, which must be placed at the beginning and only supports non-empty plain text.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link MedicalModelInferenceRequest} extends {@link TeaModel}
     *
     * <p>MedicalModelInferenceRequest</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("messages")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Messages> messages;

        private Data(Builder builder) {
            this.messages = builder.messages;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return messages
         */
        public java.util.List<Messages> getMessages() {
            return this.messages;
        }

        public static final class Builder {
            private java.util.List<Messages> messages; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.messages = model.messages;
            } 

            /**
             * <p>The list of messages arranged in conversation order.</p>
             * <p>This parameter is required.</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link MedicalModelInferenceRequest} extends {@link TeaModel}
     *
     * <p>MedicalModelInferenceRequest</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("outputAudio")
        private Boolean outputAudio;

        @com.aliyun.core.annotation.NameInMap("presencePenalty")
        private Double presencePenalty;

        @com.aliyun.core.annotation.NameInMap("reasoningEffort")
        private String reasoningEffort;

        @com.aliyun.core.annotation.NameInMap("repetitionPenalty")
        private Double repetitionPenalty;

        @com.aliyun.core.annotation.NameInMap("responseStreaming")
        private Boolean responseStreaming;

        @com.aliyun.core.annotation.NameInMap("temperature")
        private Double temperature;

        @com.aliyun.core.annotation.NameInMap("topP")
        private Double topP;

        private Params(Builder builder) {
            this.modelName = builder.modelName;
            this.outputAudio = builder.outputAudio;
            this.presencePenalty = builder.presencePenalty;
            this.reasoningEffort = builder.reasoningEffort;
            this.repetitionPenalty = builder.repetitionPenalty;
            this.responseStreaming = builder.responseStreaming;
            this.temperature = builder.temperature;
            this.topP = builder.topP;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return outputAudio
         */
        public Boolean getOutputAudio() {
            return this.outputAudio;
        }

        /**
         * @return presencePenalty
         */
        public Double getPresencePenalty() {
            return this.presencePenalty;
        }

        /**
         * @return reasoningEffort
         */
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

        /**
         * @return repetitionPenalty
         */
        public Double getRepetitionPenalty() {
            return this.repetitionPenalty;
        }

        /**
         * @return responseStreaming
         */
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

        /**
         * @return temperature
         */
        public Double getTemperature() {
            return this.temperature;
        }

        /**
         * @return topP
         */
        public Double getTopP() {
            return this.topP;
        }

        public static final class Builder {
            private String modelName; 
            private Boolean outputAudio; 
            private Double presencePenalty; 
            private String reasoningEffort; 
            private Double repetitionPenalty; 
            private Boolean responseStreaming; 
            private Double temperature; 
            private Double topP; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.modelName = model.modelName;
                this.outputAudio = model.outputAudio;
                this.presencePenalty = model.presencePenalty;
                this.reasoningEffort = model.reasoningEffort;
                this.repetitionPenalty = model.repetitionPenalty;
                this.responseStreaming = model.responseStreaming;
                this.temperature = model.temperature;
                this.topP = model.topP;
            } 

            /**
             * <p>Required. Select one activated model for each request. For Plus, specify <code>med_qwen4-vl-125</code>. For Flash, specify <code>qwen3-vl-32-fec7xzpvec</code>. The model name is case-sensitive and cannot contain leading or trailing whitespace. Do not specify <code>params.directAgent</code> at the same time.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>med_qwen4-vl-125</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>Specifies whether to enable HTTP audio output.</p>
             */
            public Builder outputAudio(Boolean outputAudio) {
                this.outputAudio = outputAudio;
                return this;
            }

            /**
             * <p>可选，仅对本轮请求生效。对已出现的词元施加固定分值调整，不随出现次数累加；正值鼓励新内容，负值鼓励复用，0 为中性。服务端有效范围为 [-2, 2]，推荐值 0.0，越界值将被服务端忽略。</p>
             * 
             * <strong>example:</strong>
             * <p>0.0</p>
             */
            public Builder presencePenalty(Double presencePenalty) {
                this.presencePenalty = presencePenalty;
                return this;
            }

            /**
             * <p>可选，仅对本轮请求生效。控制思考强度，可能影响耗时和生成长度；仅在 Flash 开启思考时生效，单独传入不会开启思考。有效值为 low、medium、xhigh，推荐值 medium；high 等无效值将被服务端忽略。</p>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder reasoningEffort(String reasoningEffort) {
                this.reasoningEffort = reasoningEffort;
                return this;
            }

            /**
             * <p>可选，仅对本轮请求生效。按比例调整已出现词元的分数，1 无惩罚，大于 1 抑制重复，过高可能影响医学术语的必要复用。服务端有效范围为 (0, 2]，推荐值 1.02，越界值将被服务端忽略。</p>
             * 
             * <strong>example:</strong>
             * <p>1.02</p>
             */
            public Builder repetitionPenalty(Double repetitionPenalty) {
                this.repetitionPenalty = repetitionPenalty;
                return this;
            }

            /**
             * <p>Specifies whether to return an SSE stream. A value of true selects SSE, and false selects a complete JSON object. Explicit values take precedence. If omitted, you can select SSE by using Accept: text/event-stream. We recommend that you explicitly specify this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder responseStreaming(Boolean responseStreaming) {
                this.responseStreaming = responseStreaming;
                return this;
            }

            /**
             * <p>可选，仅对本轮请求生效。控制采样随机性，越低越偏向高概率候选，仍可能产生不同回答。服务端有效范围为有限数且 &gt;= 0，推荐值 0.1，越界值将被服务端忽略。</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder temperature(Double temperature) {
                this.temperature = temperature;
                return this;
            }

            /**
             * <p>可选，仅对本轮请求生效。按概率从高到低保留累计概率达到阈值的候选词元，降低阈值会缩小候选范围。服务端有效范围为 (0, 1]，推荐值 0.9，越界值将被服务端忽略。</p>
             * 
             * <strong>example:</strong>
             * <p>0.9</p>
             */
            public Builder topP(Double topP) {
                this.topP = topP;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
