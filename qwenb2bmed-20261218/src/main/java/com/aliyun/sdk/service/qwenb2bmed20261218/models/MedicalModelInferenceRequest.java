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
         * <p>Required. Specify requestId, sessionId, and historyOwner. If the credential is not bound to a fixed application, you must also specify appId.</p>
         * <p>This parameter is required.</p>
         */
        public Builder communication(Communication communication) {
            this.putBodyParameter("communication", communication);
            this.communication = communication;
            return this;
        }

        /**
         * <p>Required. Specify an object that contains messages.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.putBodyParameter("data", data);
            this.data = data;
            return this;
        }

        /**
         * <p>Required. Specify modelName. We recommend that you explicitly specify the Boolean value for responseStreaming.</p>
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
             * <p>Optional string. The value can be up to 256 UTF-16 code units in length. For media requests, the value must be non-empty and cannot contain control characters.</p>
             * 
             * <strong>example:</strong>
             * <p>device-001</p>
             */
            public Builder deviceId(String deviceId) {
                this.deviceId = deviceId;
                return this;
            }

            /**
             * <p>Optional. The value must be a non-empty string up to 256 UTF-16 code units in length. It cannot contain leading or trailing whitespace characters or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>Optional string. If omitted, no default value is added.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10</p>
             */
            public Builder userIp(String userIp) {
                this.userIp = userIp;
                return this;
            }

            /**
             * <p>Optional string. If omitted, no default value is added.</p>
             * 
             * <strong>example:</strong>
             * <p>SampleUser</p>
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
             * <p>Conditionally required. If the credential is bound to a fixed application, you can omit this parameter. If you specify this parameter, the value must be the same as the bound value. This parameter is required if the credential is not bound to an application. If the credential restricts available applications, specify an authorized application ID. Otherwise, you can specify a custom name. The value must be a non-empty string up to 256 UTF-16 code units in length. It cannot contain leading or trailing whitespace characters or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p>my-app</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>Optional string. If omitted, no default value is added and the parameter is passed as is. This parameter is not used for authentication.</p>
             * 
             * <strong>example:</strong>
             * <p>medical-qa</p>
             */
            public Builder appScene(String appScene) {
                this.appScene = appScene;
                return this;
            }

            /**
             * <p>Required. GATEWAY indicates that the service manages the history. CLIENT indicates that you provide the history. To ensure session persistence, keep the value consistent within the same session.</p>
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
             * <p>Required. Use the same value as the X-Request-Id request header. The value must be 1 to 128 characters in length and can contain only letters, digits, periods, underscores, and hyphens. Colons are not allowed. The value cannot start with gw-ingress-.</p>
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
             * <p>Required. Generate the value for the first call and reuse it for subsequent calls in the same session. The value must be 1 to 128 characters in length and can contain only letters, digits, periods, underscores, and hyphens. Colons are not allowed.</p>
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
             * <p>Optional object. If omitted, the user identity remains anonymous. If explicitly provided, the value is verified based on the credential rules.</p>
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
             * <p>Required. For initial debugging, you can pass non-empty text. Other content types must meet the authorization and format requirements of the selected service.</p>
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
             * <p>Required. Set this parameter to user for the current message. For historical messages, set this parameter to user or assistant in conversation order.</p>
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
             * <p>Required. Provide a non-empty array of messages in conversation order. Each item must contain role and content. The last message must be the user message for the current turn.</p>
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

        @com.aliyun.core.annotation.NameInMap("responseStreaming")
        private Boolean responseStreaming;

        private Params(Builder builder) {
            this.modelName = builder.modelName;
            this.outputAudio = builder.outputAudio;
            this.responseStreaming = builder.responseStreaming;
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
         * @return responseStreaming
         */
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

        public static final class Builder {
            private String modelName; 
            private Boolean outputAudio; 
            private Boolean responseStreaming; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.modelName = model.modelName;
                this.outputAudio = model.outputAudio;
                this.responseStreaming = model.responseStreaming;
            } 

            /**
             * <p>Required. Set this parameter to med_qwen4-vl-125 for Plus or qwen3-vl-32-fec7xzpvec for Flash. Select one activated model for each request. The value is case-sensitive and cannot contain leading or trailing whitespace characters.</p>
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
             * <p>Optional. After you enable voice output, set this parameter to the Boolean value true to read the response aloud. If you set this parameter to false or omit it, audio is not requested.</p>
             */
            public Builder outputAudio(Boolean outputAudio) {
                this.outputAudio = outputAudio;
                return this;
            }

            /**
             * <p>We recommend that you explicitly specify a JSON Boolean value. A value of false returns a complete JSON object, and a value of true returns an SSE stream. If omitted, the service returns an SSE stream if the received Accept header contains text/event-stream or X-DashScope-SSE is set to enable. Otherwise, the service returns a complete JSON object.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder responseStreaming(Boolean responseStreaming) {
                this.responseStreaming = responseStreaming;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
