// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.das20200116.models;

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
 * {@link GetYaoChiAgentRequest} extends {@link RequestModel}
 *
 * <p>GetYaoChiAgentRequest</p>
 */
public class GetYaoChiAgentRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExtraInfo")
    private String extraInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageKeys")
    private String imageKeys;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LastEventId")
    private Long lastEventId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Messages")
    private String messages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Protocol")
    private String protocol;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Query")
    private String query;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resume")
    private String resume;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    private GetYaoChiAgentRequest(Builder builder) {
        super(builder);
        this.extraInfo = builder.extraInfo;
        this.imageKeys = builder.imageKeys;
        this.lastEventId = builder.lastEventId;
        this.messages = builder.messages;
        this.protocol = builder.protocol;
        this.query = builder.query;
        this.resume = builder.resume;
        this.sessionId = builder.sessionId;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetYaoChiAgentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return extraInfo
     */
    public String getExtraInfo() {
        return this.extraInfo;
    }

    /**
     * @return imageKeys
     */
    public String getImageKeys() {
        return this.imageKeys;
    }

    /**
     * @return lastEventId
     */
    public Long getLastEventId() {
        return this.lastEventId;
    }

    /**
     * @return messages
     */
    public String getMessages() {
        return this.messages;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return resume
     */
    public String getResume() {
        return this.resume;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder extends Request.Builder<GetYaoChiAgentRequest, Builder> {
        private String extraInfo; 
        private String imageKeys; 
        private Long lastEventId; 
        private String messages; 
        private String protocol; 
        private String query; 
        private String resume; 
        private String sessionId; 
        private String source; 

        private Builder() {
            super();
        } 

        private Builder(GetYaoChiAgentRequest request) {
            super(request);
            this.extraInfo = request.extraInfo;
            this.imageKeys = request.imageKeys;
            this.lastEventId = request.lastEventId;
            this.messages = request.messages;
            this.protocol = request.protocol;
            this.query = request.query;
            this.resume = request.resume;
            this.sessionId = request.sessionId;
            this.source = request.source;
        } 

        /**
         * <p>Optional. The additional information in JSON string format.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder extraInfo(String extraInfo) {
            this.putQueryParameter("ExtraInfo", extraInfo);
            this.extraInfo = extraInfo;
            return this;
        }

        /**
         * <p>Optional. Required for multimodal interaction. The resource paths for multimodal resources, such as OSS paths. Separate multiple paths with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;yaochi-agent/112xxxxx/2026-06-06/9273yyyyy/iwzzzzz.png&quot;]</p>
         */
        public Builder imageKeys(String imageKeys) {
            this.putQueryParameter("ImageKeys", imageKeys);
            this.imageKeys = imageKeys;
            return this;
        }

        /**
         * <p>The sequence number of the last event received by the client during a reconnection. The value must be a non-negative integer. You must include the original SessionId and QueryId, and keep the original request content unchanged.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder lastEventId(Long lastEventId) {
            this.putQueryParameter("LastEventId", lastEventId);
            this.lastEventId = lastEventId;
            return this;
        }

        /**
         * <p>The JSON string of the AG-UI message array. Each message contains an id and a role, and the array must contain at least one valid user message. This parameter is used only when Protocol is set to agui and is mutually exclusive with Query and Resume.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;u1&quot;,&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;Hello&quot;}]</p>
         */
        public Builder messages(String messages) {
            this.putQueryParameter("Messages", messages);
            this.messages = messages;
            return this;
        }

        /**
         * <p>The conversation protocol. If omitted, the original protocol is used. To use AG-UI, set this parameter to agui for every request.</p>
         * 
         * <strong>example:</strong>
         * <p>agui</p>
         */
        public Builder protocol(String protocol) {
            this.putQueryParameter("Protocol", protocol);
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The natural language description of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>Are there any issues or abnormalities with my instance rm-xxx?</p>
         */
        public Builder query(String query) {
            this.putQueryParameter("Query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The JSON string of the AG-UI array for resuming an interaction. Pass the original SessionId, use the interruptId returned by the interrupt event, and specify the payload based on the interaction type. This parameter is mutually exclusive with Query and Messages.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;interruptId&quot;:&quot;confirmation&quot;,&quot;status&quot;:&quot;resolved&quot;,&quot;payload&quot;:{&quot;approved&quot;:true}}]</p>
         */
        public Builder resume(String resume) {
            this.putQueryParameter("Resume", resume);
            this.resume = resume;
            return this;
        }

        /**
         * <p>Optional. The session ID in UUID format. If this parameter is not specified, a new session is created. To maintain context in a conversation, use the same session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-xxxxxxxxxxxx</p>
         */
        public Builder sessionId(String sessionId) {
            this.putQueryParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>Optional. The source cloud service. Specifies the cloud service to which the query belongs. Default value: yaochi.</p>
         * 
         * <strong>example:</strong>
         * <p>yaochi</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        @Override
        public GetYaoChiAgentRequest build() {
            return new GetYaoChiAgentRequest(this);
        } 

    } 

}
