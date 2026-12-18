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
 * {@link MedicalAgentChatRequest} extends {@link RequestModel}
 *
 * <p>MedicalAgentChatRequest</p>
 */
public class MedicalAgentChatRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("appId")
    private String appId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("appScene")
    private String appScene;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("historyOwner")
    @com.aliyun.core.annotation.Validation(required = true)
    private String historyOwner;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("requestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("userInfo")
    private UserInfo userInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("messages")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("deepthink")
    private String deepthink;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("directAgent")
    @com.aliyun.core.annotation.Validation(required = true)
    private String directAgent;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("outputAudio")
    private Boolean outputAudio;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("responseStreaming")
    private Boolean responseStreaming;

    private MedicalAgentChatRequest(Builder builder) {
        super(builder);
        this.appId = builder.appId;
        this.appScene = builder.appScene;
        this.historyOwner = builder.historyOwner;
        this.requestId = builder.requestId;
        this.sessionId = builder.sessionId;
        this.userInfo = builder.userInfo;
        this.messages = builder.messages;
        this.deepthink = builder.deepthink;
        this.directAgent = builder.directAgent;
        this.outputAudio = builder.outputAudio;
        this.responseStreaming = builder.responseStreaming;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MedicalAgentChatRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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

    /**
     * @return messages
     */
    public java.util.List<Messages> getMessages() {
        return this.messages;
    }

    /**
     * @return deepthink
     */
    public String getDeepthink() {
        return this.deepthink;
    }

    /**
     * @return directAgent
     */
    public String getDirectAgent() {
        return this.directAgent;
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

    public static final class Builder extends Request.Builder<MedicalAgentChatRequest, Builder> {
        private String appId; 
        private String appScene; 
        private String historyOwner; 
        private String requestId; 
        private String sessionId; 
        private UserInfo userInfo; 
        private java.util.List<Messages> messages; 
        private String deepthink; 
        private String directAgent; 
        private Boolean outputAudio; 
        private Boolean responseStreaming; 

        private Builder() {
            super();
        } 

        private Builder(MedicalAgentChatRequest request) {
            super(request);
            this.appId = request.appId;
            this.appScene = request.appScene;
            this.historyOwner = request.historyOwner;
            this.requestId = request.requestId;
            this.sessionId = request.sessionId;
            this.userInfo = request.userInfo;
            this.messages = request.messages;
            this.deepthink = request.deepthink;
            this.directAgent = request.directAgent;
            this.outputAudio = request.outputAudio;
            this.responseStreaming = request.responseStreaming;
        } 

        /**
         * <p>条件必填。凭据已绑定固定应用时可省略，填写时须与绑定值一致。未绑定时必填。若凭据限制了可用应用，请填写已获授权的应用标识，否则可自行命名。使用非空字符串，最长 256 个 UTF-16 代码单元，首尾不能有空白字符，不能含控制字符。</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        public Builder appId(String appId) {
            this.putBodyParameter("appId", appId);
            this.appId = appId;
            return this;
        }

        /**
         * <p>可选字符串，省略不补值，原样传递；不作为鉴权身份。</p>
         * 
         * <strong>example:</strong>
         * <p>medical-qa</p>
         */
        public Builder appScene(String appScene) {
            this.putBodyParameter("appScene", appScene);
            this.appScene = appScene;
            return this;
        }

        /**
         * <p>必填。GATEWAY 表示服务管理历史，CLIENT 表示您自行提供历史。同一会话保持一致。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        public Builder historyOwner(String historyOwner) {
            this.putBodyParameter("historyOwner", historyOwner);
            this.historyOwner = historyOwner;
            return this;
        }

        /**
         * <p>必填。与请求头 X-Request-Id 使用同一个值。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。不能以 gw-ingress- 开头。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-agent-text-001</p>
         */
        public Builder requestId(String requestId) {
            this.putBodyParameter("requestId", requestId);
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>必填。首次调用自行生成，同一会话续聊时复用。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-agent-text-001-session</p>
         */
        public Builder sessionId(String sessionId) {
            this.putBodyParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>可选对象，省略用户身份保持匿名；显式提供时按凭据规则校验。</p>
         */
        public Builder userInfo(UserInfo userInfo) {
            this.putBodyParameter("userInfo", userInfo);
            this.userInfo = userInfo;
            return this;
        }

        /**
         * <p>必填。按对话顺序提供非空消息数组，每项包含 role 和 content，最后一条为本轮 user 消息。</p>
         * <p>This parameter is required.</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.putBodyParameter("messages", messages);
            this.messages = messages;
            return this;
        }

        /**
         * <p>可选。支持深度思考的医疗问答使用字符串 &quot;true&quot; 开启，&quot;false&quot; 关闭。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder deepthink(String deepthink) {
            this.putBodyParameter("deepthink", deepthink);
            this.deepthink = deepthink;
            return this;
        }

        /**
         * <p>必填。医疗问答用 med_qa。体检报告解读用 medical_report，须已开通该能力，并在本轮提交文字问题和 PDF。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qa</p>
         */
        public Builder directAgent(String directAgent) {
            this.putBodyParameter("directAgent", directAgent);
            this.directAgent = directAgent;
            return this;
        }

        /**
         * <p>可选。开通语音输出后，传布尔值 true 朗读回答。传 false 或省略时不请求音频。</p>
         */
        public Builder outputAudio(Boolean outputAudio) {
            this.putBodyParameter("outputAudio", outputAudio);
            this.outputAudio = outputAudio;
            return this;
        }

        /**
         * <p>建议显式填写 JSON 布尔值。false 返回完整 JSON，true 返回 SSE。省略时，若服务收到的 Accept 包含 text/event-stream 或 X-DashScope-SSE 为 enable，则返回 SSE，否则返回完整 JSON。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder responseStreaming(Boolean responseStreaming) {
            this.putBodyParameter("responseStreaming", responseStreaming);
            this.responseStreaming = responseStreaming;
            return this;
        }

        @Override
        public MedicalAgentChatRequest build() {
            return new MedicalAgentChatRequest(this);
        } 

    } 

    /**
     * 
     * {@link MedicalAgentChatRequest} extends {@link TeaModel}
     *
     * <p>MedicalAgentChatRequest</p>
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
             * <p>可选字符串，最多 256 个 UTF-16 代码单元；媒体请求实际填写时须非空白且不含控制字符。</p>
             * 
             * <strong>example:</strong>
             * <p>device-001</p>
             */
            public Builder deviceId(String deviceId) {
                this.deviceId = deviceId;
                return this;
            }

            /**
             * <p>可选，非空且最多 256 个 UTF-16 代码单元，首尾无空白且不含控制字符。</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>可选字符串，省略不补值。</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10</p>
             */
            public Builder userIp(String userIp) {
                this.userIp = userIp;
                return this;
            }

            /**
             * <p>可选字符串，省略不补值。</p>
             * 
             * <strong>example:</strong>
             * <p>示例用户</p>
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
     * {@link MedicalAgentChatRequest} extends {@link TeaModel}
     *
     * <p>MedicalAgentChatRequest</p>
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
             * <p>必填。医疗问答可填文本或图文内容块。报告解读使用数组，同时提供非空文本块和 type 为 file_url 的文件块，PDF 地址填写在 fileUrl.url。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>体检报告中的血红蛋白这一项是什么意思？</p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>必填。本轮消息填 user，历史消息按对话顺序填写 user 或 assistant。</p>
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
}
