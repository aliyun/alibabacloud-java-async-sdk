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
 * {@link DescribeNotifyConfigResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNotifyConfigResponseBody</p>
 */
public class DescribeNotifyConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AudioOssPath")
    private String audioOssPath;

    @com.aliyun.core.annotation.NameInMap("CallbackUrl")
    private String callbackUrl;

    @com.aliyun.core.annotation.NameInMap("EnableAudioRecording")
    private Boolean enableAudioRecording;

    @com.aliyun.core.annotation.NameInMap("EnableNotify")
    private Boolean enableNotify;

    @com.aliyun.core.annotation.NameInMap("EventTypes")
    private String eventTypes;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    private DescribeNotifyConfigResponseBody(Builder builder) {
        this.audioOssPath = builder.audioOssPath;
        this.callbackUrl = builder.callbackUrl;
        this.enableAudioRecording = builder.enableAudioRecording;
        this.enableNotify = builder.enableNotify;
        this.eventTypes = builder.eventTypes;
        this.requestId = builder.requestId;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNotifyConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder {
        private String audioOssPath; 
        private String callbackUrl; 
        private Boolean enableAudioRecording; 
        private Boolean enableNotify; 
        private String eventTypes; 
        private String requestId; 
        private String token; 

        private Builder() {
        } 

        private Builder(DescribeNotifyConfigResponseBody model) {
            this.audioOssPath = model.audioOssPath;
            this.callbackUrl = model.callbackUrl;
            this.enableAudioRecording = model.enableAudioRecording;
            this.enableNotify = model.enableNotify;
            this.eventTypes = model.eventTypes;
            this.requestId = model.requestId;
            this.token = model.token;
        } 

        /**
         * <p>The OSS output directory prefix for sentence-level audio recording, in the format of <code>oss://&lt;bucket&gt;/&lt;prefix&gt;/</code>. This field is required when custom OSS recording is enabled. The service automatically generates the recording directory and WAV file names under this prefix. This is not the path to a specific final WAV file, nor is it an HTTPS download URL.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/ai-agent-recordings/</p>
         */
        public Builder audioOssPath(String audioOssPath) {
            this.audioOssPath = audioOssPath;
            return this;
        }

        /**
         * <p>The URL used to receive callback notifications.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://customer.com/callback">http://customer.com/callback</a></p>
         */
        public Builder callbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
            return this;
        }

        /**
         * <p>Indicates whether to enable the user OSS output for sentence-level audio recording. Valid values:</p>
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
            this.enableAudioRecording = enableAudioRecording;
            return this;
        }

        /**
         * <p>Indicates whether notifications are enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableNotify(Boolean enableNotify) {
            this.enableNotify = enableNotify;
            return this;
        }

        /**
         * <p>The event types. If not specified, all event types are selected. Valid values:</p>
         * <ul>
         * <li>agent_start: The agent is ready.</li>
         * <li>agent_stop: The agent is stopped.</li>
         * <li>error: A task error occurred.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>agent_start,agent_stop,error</p>
         */
        public Builder eventTypes(String eventTypes) {
            this.eventTypes = eventTypes;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>7B117AF5-2A16-412C-B127-FA6175ED1AD0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The authentication token for callbacks. This token is included in the Authorization header of the callback request.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhcHBpZCI6ICIxMjM0MTIzNxxxxx</p>
         */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public DescribeNotifyConfigResponseBody build() {
            return new DescribeNotifyConfigResponseBody(this);
        } 

    } 

}
