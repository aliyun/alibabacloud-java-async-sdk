// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261215.models;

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
 * {@link ChatRequest} extends {@link RequestModel}
 *
 * <p>ChatRequest</p>
 */
public class ChatRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Accept")
    private String accept;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("communication")
    private Communication communication;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("params")
    private Params params;

    private ChatRequest(Builder builder) {
        super(builder);
        this.accept = builder.accept;
        this.communication = builder.communication;
        this.data = builder.data;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChatRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accept
     */
    public String getAccept() {
        return this.accept;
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

    public static final class Builder extends Request.Builder<ChatRequest, Builder> {
        private String accept; 
        private Communication communication; 
        private Data data; 
        private Params params; 

        private Builder() {
            super();
        } 

        private Builder(ChatRequest request) {
            super(request);
            this.accept = request.accept;
            this.communication = request.communication;
            this.data = request.data;
            this.params = request.params;
        } 

        /**
         * <p>可选。完整 JSON 使用 application/json，流式响应使用 text/event-stream。建议同时显式填写 params.responseStreaming。</p>
         * 
         * <strong>example:</strong>
         * <p>application/json</p>
         */
        public Builder accept(String accept) {
            this.putHeaderParameter("Accept", accept);
            this.accept = accept;
            return this;
        }

        /**
         * <p>必填。填写 requestId、sessionId 和 historyOwner。未绑定固定应用时还要填写 appId。</p>
         */
        public Builder communication(Communication communication) {
            this.putBodyParameter("communication", communication);
            this.communication = communication;
            return this;
        }

        /**
         * <p>必填对象，仅接受 messages。没有默认值。</p>
         */
        public Builder data(Data data) {
            this.putBodyParameter("data", data);
            this.data = data;
            return this;
        }

        /**
         * <p>可选。建议显式填写布尔值 responseStreaming。enableThinking 控制深度思考。专业版普通对话可省略 medQa 和 studyQa，系统根据问题选择医疗问答或学习辅导。将对应开关设为 false 可关闭该能力。指定学习 Agent 需另获授权。</p>
         */
        public Builder params(Params params) {
            this.putBodyParameter("params", params);
            this.params = params;
            return this;
        }

        @Override
        public ChatRequest build() {
            return new ChatRequest(this);
        } 

    } 

    /**
     * 
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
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
             * <p>可选字符串，最多 256 个 UTF-16 代码单元，不接受 null。纯文本请求传空字符串可通过网关校验。如果本轮或历史消息包含媒体，提供时须为非空白且不含控制字符的字符串。不使用时省略。例 device-001。</p>
             * 
             * <strong>example:</strong>
             * <p>device-001</p>
             */
            public Builder deviceId(String deviceId) {
                this.deviceId = deviceId;
                return this;
            }

            /**
             * <p>始终可省略，省略保持匿名且不启用用户记忆；不因配置了用户映射自动变成必填。显式提供按业务凭据的用户绑定/委托规则校验。不是阿里云 UID；非空、最长256字符、无首尾空白或控制字符。例 user-001。</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>可选字符串，省略不补值；客户声明的业务用户 IP，不用于替代网关识别的可信来源 IP。允许空串，不接受 null。例 192.0.2.10。</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10</p>
             */
            public Builder userIp(String userIp) {
                this.userIp = userIp;
                return this;
            }

            /**
             * <p>可选字符串，省略不补值；允许空串，不接受 null。例 示例用户。</p>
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
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Communication extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("appId")
        private String appId;

        @com.aliyun.core.annotation.NameInMap("appScene")
        private String appScene;

        @com.aliyun.core.annotation.NameInMap("historyOwner")
        private String historyOwner;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("sessionId")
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
             * <p>条件必填。凭据已绑定固定应用时可省略，填写时须与绑定值一致。未绑定时必填。若凭据限制了可用应用，请填写已获授权的应用标识，否则可自行命名。使用非空字符串，最长 256 个 UTF-16 代码单元，首尾不能有空白字符，不能含控制字符。</p>
             * 
             * <strong>example:</strong>
             * <p>my-app</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>可选字符串，省略不补值，原样传递；允许空串，不接受 null 或非字符串。例 customer-service。不作为可信鉴权身份。</p>
             * 
             * <strong>example:</strong>
             * <p>customer-service</p>
             */
            public Builder appScene(String appScene) {
                this.appScene = appScene;
                return this;
            }

            /**
             * <p>必填。GATEWAY 表示服务管理历史，CLIENT 表示您自行提供历史。同一会话保持一致。</p>
             * 
             * <strong>example:</strong>
             * <p>GATEWAY</p>
             */
            public Builder historyOwner(String historyOwner) {
                this.historyOwner = historyOwner;
                return this;
            }

            /**
             * <p>必填。与请求头 X-Request-Id 使用同一个值。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。不能以 gw-ingress- 开头。</p>
             * 
             * <strong>example:</strong>
             * <p>chat-example-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>必填。首次调用自行生成，同一会话续聊时复用。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。</p>
             * 
             * <strong>example:</strong>
             * <p>chat-session-001</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>可选对象，省略用户身份保持匿名，不因配置用户映射而必填。显式用户值按凭据绑定/委托规则校验；其他字段是可选上下文。</p>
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
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private Object content;

        @com.aliyun.core.annotation.NameInMap("role")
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
             * <p>必填。文本可直接传字符串，也可使用 type=text 的内容块并填写 text。已开通图片输入时，使用 type=image_url 的内容块并填写 imageUrl。图片引用可用非空字符串或仅含 url 的对象，取值为服务可访问的 HTTPS 图片地址或完整 Base64 Data URL。兼容 type=image 和同名 image 字段。每块只填写 type 和对应的内容字段，assistant 历史仅接受文本。已确认所用 Agent 开通文件输入时，按该 Agent 的接入约定提供文件 URL。图片示例见附录 A。</p>
             * 
             * <strong>example:</strong>
             * <p>你好，请介绍一下今天的科技新闻。</p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>必填，仅 user 或 assistant，区分大小写。两种托管模式都以本轮 user 结尾；不接受 system、tool、未知角色或连续两条 user。assistant 只能是文本历史。</p>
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
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("messages")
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
             * <p>必填非空数组。GATEWAY 每轮只传本轮 user 消息。CLIENT 可先传成对的 user 和 assistant 历史消息，再附本轮 user 消息。</p>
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
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("debug")
        private Object debug;

        @com.aliyun.core.annotation.NameInMap("deepthink")
        private String deepthink;

        @com.aliyun.core.annotation.NameInMap("directAgent")
        private String directAgent;

        @com.aliyun.core.annotation.NameInMap("enableTextImageMixed")
        private Boolean enableTextImageMixed;

        @com.aliyun.core.annotation.NameInMap("maxTokens")
        private Integer maxTokens;

        @com.aliyun.core.annotation.NameInMap("outputAudio")
        private Boolean outputAudio;

        @com.aliyun.core.annotation.NameInMap("responseStreaming")
        private Boolean responseStreaming;

        @com.aliyun.core.annotation.NameInMap("temperature")
        private Float temperature;

        @com.aliyun.core.annotation.NameInMap("topP")
        private Float topP;

        private Params(Builder builder) {
            this.debug = builder.debug;
            this.deepthink = builder.deepthink;
            this.directAgent = builder.directAgent;
            this.enableTextImageMixed = builder.enableTextImageMixed;
            this.maxTokens = builder.maxTokens;
            this.outputAudio = builder.outputAudio;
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
         * @return debug
         */
        public Object getDebug() {
            return this.debug;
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
         * @return enableTextImageMixed
         */
        public Boolean getEnableTextImageMixed() {
            return this.enableTextImageMixed;
        }

        /**
         * @return maxTokens
         */
        public Integer getMaxTokens() {
            return this.maxTokens;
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

        /**
         * @return temperature
         */
        public Float getTemperature() {
            return this.temperature;
        }

        /**
         * @return topP
         */
        public Float getTopP() {
            return this.topP;
        }

        public static final class Builder {
            private Object debug; 
            private String deepthink; 
            private String directAgent; 
            private Boolean enableTextImageMixed; 
            private Integer maxTokens; 
            private Boolean outputAudio; 
            private Boolean responseStreaming; 
            private Float temperature; 
            private Float topP; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.debug = model.debug;
                this.deepthink = model.deepthink;
                this.directAgent = model.directAgent;
                this.enableTextImageMixed = model.enableTextImageMixed;
                this.maxTokens = model.maxTokens;
                this.outputAudio = model.outputAudio;
                this.responseStreaming = model.responseStreaming;
                this.temperature = model.temperature;
                this.topP = model.topP;
            } 

            /**
             * <p>可选。使用精确字符串 debug_level=DEBUG1 请求联调诊断。公开诊断结果产生时可在 data.debug 中读取，字段允许缺省。</p>
             * 
             * <strong>example:</strong>
             * <p>debug_level=DEBUG1</p>
             */
            public Builder debug(Object debug) {
                this.debug = debug;
                return this;
            }

            /**
             * <p>可选。使用字符串 &quot;true&quot; 或 &quot;false&quot;。普通对话推荐使用布尔参数 enableThinking，同时传入时以 enableThinking 为准。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder deepthink(String deepthink) {
                this.deepthink = deepthink;
                return this;
            }

            /**
             * <p>普通对话省略此字段。如已获授权，可填 study_qa 指定学习 Agent。未获授权时返回 HTTP 403 和 PERMISSION_ERROR。直接调用医疗服务请使用千问健康的 MedicalAgentChat。</p>
             * 
             * <strong>example:</strong>
             * <p>study_qa</p>
             */
            public Builder directAgent(String directAgent) {
                this.directAgent = directAgent;
                return this;
            }

            /**
             * <p>可选布尔值，所选 Agent 已开放时控制图文混排输出。网关保留并下传；缺省行为与支持的卡片类型按 Agent 契约，不假定统一默认。公开消息和卡片仍按 mimeType/metaData 解析。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableTextImageMixed(Boolean enableTextImageMixed) {
                this.enableTextImageMixed = enableTextImageMixed;
                return this;
            }

            /**
             * <p>可选，支持情况、范围、缺省和组合约束由所选 Agent 决定；网关不虚构统一默认。</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder maxTokens(Integer maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>可选。开通语音输出后，传布尔值 true 朗读回答。传 false 或省略时不请求音频。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder outputAudio(Boolean outputAudio) {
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
                this.responseStreaming = responseStreaming;
                return this;
            }

            /**
             * <p>可选，支持情况、范围、缺省和组合约束由所选 Agent 决定；网关不虚构统一默认。</p>
             * 
             * <strong>example:</strong>
             * <p>0.7</p>
             */
            public Builder temperature(Float temperature) {
                this.temperature = temperature;
                return this;
            }

            /**
             * <p>可选，支持情况、范围、缺省和组合约束由所选 Agent 决定；网关不虚构统一默认。</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder topP(Float topP) {
                this.topP = topP;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
