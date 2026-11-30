// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link SetNotifyConfigRequest} extends {@link RequestModel}
 *
 * <p>SetNotifyConfigRequest</p>
 */
public class SetNotifyConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AIAgentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String AIAgentId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AudioOssPath")
    private String audioOssPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallbackUrl")
    private String callbackUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableAudioRecording")
    private Boolean enableAudioRecording;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableNotify")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean enableNotify;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventTypes")
    private String eventTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    private SetNotifyConfigRequest(Builder builder) {
        super(builder);
        this.AIAgentId = builder.AIAgentId;
        this.audioOssPath = builder.audioOssPath;
        this.callbackUrl = builder.callbackUrl;
        this.enableAudioRecording = builder.enableAudioRecording;
        this.enableNotify = builder.enableNotify;
        this.eventTypes = builder.eventTypes;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetNotifyConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return AIAgentId
     */
    public String getAIAgentId() {
        return this.AIAgentId;
    }

    /**
     * @return audioOssPath
     */
    public String getAudioOssPath() {
        return this.audioOssPath;
    }

    /**
     * @return callbackUrl
     */
    public String getCallbackUrl() {
        return this.callbackUrl;
    }

    /**
     * @return enableAudioRecording
     */
    public Boolean getEnableAudioRecording() {
        return this.enableAudioRecording;
    }

    /**
     * @return enableNotify
     */
    public Boolean getEnableNotify() {
        return this.enableNotify;
    }

    /**
     * @return eventTypes
     */
    public String getEventTypes() {
        return this.eventTypes;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder extends Request.Builder<SetNotifyConfigRequest, Builder> {
        private String AIAgentId; 
        private String audioOssPath; 
        private String callbackUrl; 
        private Boolean enableAudioRecording; 
        private Boolean enableNotify; 
        private String eventTypes; 
        private String token; 

        private Builder() {
            super();
        } 

        private Builder(SetNotifyConfigRequest request) {
            super(request);
            this.AIAgentId = request.AIAgentId;
            this.audioOssPath = request.audioOssPath;
            this.callbackUrl = request.callbackUrl;
            this.enableAudioRecording = request.enableAudioRecording;
            this.enableNotify = request.enableNotify;
            this.eventTypes = request.eventTypes;
            this.token = request.token;
        } 

        /**
         * <p>The agent ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>39f8e0bc005e4f309379701645f4****</p>
         */
        public Builder AIAgentId(String AIAgentId) {
            this.putQueryParameter("AIAgentId", AIAgentId);
            this.AIAgentId = AIAgentId;
            return this;
        }

        /**
         * <p>Required when custom OSS recording is enabled. The Object Storage Service (OSS) output directory prefix for sentence-level audio recording, in the format of <code>oss://&lt;bucket&gt;/&lt;prefix&gt;/</code>. The service automatically generates the recording directory and WAV file names under this prefix. This is not the path to a specific final WAV file, nor is it an HTTPS download URL.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/ai-agent-recordings/</p>
         */
        public Builder audioOssPath(String audioOssPath) {
            this.putQueryParameter("AudioOssPath", audioOssPath);
            this.audioOssPath = audioOssPath;
            return this;
        }

        /**
         * <p>The URL for receiving callback notifications. By default, this parameter is not specified.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://customer.com/callback">http://customer.com/callback</a></p>
         */
        public Builder callbackUrl(String callbackUrl) {
            this.putQueryParameter("CallbackUrl", callbackUrl);
            this.callbackUrl = callbackUrl;
            return this;
        }

        /**
         * <p>Specifies whether to enable user OSS output for sentence-level audio recording. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.
         * When this feature is enabled, you must also enable notifications, configure a callback URL, specify a valid OSS directory, and subscribe to the corresponding recording events.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableAudioRecording(Boolean enableAudioRecording) {
            this.putQueryParameter("EnableAudioRecording", enableAudioRecording);
            this.enableAudioRecording = enableAudioRecording;
            return this;
        }

        /**
         * <p>Specifies whether to enable or disable event callbacks.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableNotify(Boolean enableNotify) {
            this.putQueryParameter("EnableNotify", enableNotify);
            this.enableNotify = enableNotify;
            return this;
        }

        /**
         * <p>The event types. If you do not specify this parameter, all event types are selected. Valid values:</p>
         * <ul>
         * <li>agent_start: The agent is ready.</li>
         * <li>agent_stop: The agent is stopped.</li>
         * <li>error: A task error occurs.</li>
         * <li>session_start: The session is ready.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>agent_start,agent_stop,error</p>
         */
        public Builder eventTypes(String eventTypes) {
            this.putQueryParameter("EventTypes", eventTypes);
            this.eventTypes = eventTypes;
            return this;
        }

        /**
         * <p>The authentication token for callbacks. This token is included in the Authorization header of the callback request. By default, this parameter is not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhcHBpZCI6ICIxMjM0MTIzNxxxxx</p>
         */
        public Builder token(String token) {
            this.putQueryParameter("Token", token);
            this.token = token;
            return this;
        }

        @Override
        public SetNotifyConfigRequest build() {
            return new SetNotifyConfigRequest(this);
        } 

    } 

}
