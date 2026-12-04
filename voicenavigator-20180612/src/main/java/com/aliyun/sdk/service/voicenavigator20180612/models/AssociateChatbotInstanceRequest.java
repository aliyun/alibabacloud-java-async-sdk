// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.voicenavigator20180612.models;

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
 * {@link AssociateChatbotInstanceRequest} extends {@link RequestModel}
 *
 * <p>AssociateChatbotInstanceRequest</p>
 */
public class AssociateChatbotInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChatbotInstanceId")
    private String chatbotInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChatbotName")
    private String chatbotName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NluServiceParamsJson")
    private String nluServiceParamsJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NluServiceType")
    private String nluServiceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnionSource")
    private String unionSource;

    private AssociateChatbotInstanceRequest(Builder builder) {
        super(builder);
        this.chatbotInstanceId = builder.chatbotInstanceId;
        this.chatbotName = builder.chatbotName;
        this.instanceId = builder.instanceId;
        this.nluServiceParamsJson = builder.nluServiceParamsJson;
        this.nluServiceType = builder.nluServiceType;
        this.unionSource = builder.unionSource;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AssociateChatbotInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return chatbotInstanceId
     */
    public String getChatbotInstanceId() {
        return this.chatbotInstanceId;
    }

    /**
     * @return chatbotName
     */
    public String getChatbotName() {
        return this.chatbotName;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return nluServiceParamsJson
     */
    public String getNluServiceParamsJson() {
        return this.nluServiceParamsJson;
    }

    /**
     * @return nluServiceType
     */
    public String getNluServiceType() {
        return this.nluServiceType;
    }

    /**
     * @return unionSource
     */
    public String getUnionSource() {
        return this.unionSource;
    }

    public static final class Builder extends Request.Builder<AssociateChatbotInstanceRequest, Builder> {
        private String chatbotInstanceId; 
        private String chatbotName; 
        private String instanceId; 
        private String nluServiceParamsJson; 
        private String nluServiceType; 
        private String unionSource; 

        private Builder() {
            super();
        } 

        private Builder(AssociateChatbotInstanceRequest request) {
            super(request);
            this.chatbotInstanceId = request.chatbotInstanceId;
            this.chatbotName = request.chatbotName;
            this.instanceId = request.instanceId;
            this.nluServiceParamsJson = request.nluServiceParamsJson;
            this.nluServiceType = request.nluServiceType;
            this.unionSource = request.unionSource;
        } 

        /**
         * <p>The ID of the chatbot.</p>
         * 
         * <strong>example:</strong>
         * <p>chatbot-720edd02b66a</p>
         */
        public Builder chatbotInstanceId(String chatbotInstanceId) {
            this.putQueryParameter("ChatbotInstanceId", chatbotInstanceId);
            this.chatbotInstanceId = chatbotInstanceId;
            return this;
        }

        /**
         * <p>The name of the chatbot.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer service chatbot</p>
         */
        public Builder chatbotName(String chatbotName) {
            this.putQueryParameter("ChatbotName", chatbotName);
            this.chatbotName = chatbotName;
            return this;
        }

        /**
         * <p>The navigation instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>af81a389-91f0-4157-8d82-720edd02b66a</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The natural language understanding (NLU) service parameters, represented as a JSON object string. The specific content varies based on the service type used.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;isCCCAgent&quot;:false,&quot;agentId&quot;:&quot;2983269&quot;,&quot;agentKey&quot;:&quot;02c067813310259ba3e143c5c41a3d58&quot;,&quot;agentLlm&quot;:&quot;true&quot;}</p>
         */
        public Builder nluServiceParamsJson(String nluServiceParamsJson) {
            this.putQueryParameter("NluServiceParamsJson", nluServiceParamsJson);
            this.nluServiceParamsJson = nluServiceParamsJson;
            return this;
        }

        /**
         * <p>The natural language understanding (NLU) service type.</p>
         * 
         * <strong>example:</strong>
         * <p>CCC_AUTHORIZED</p>
         */
        public Builder nluServiceType(String nluServiceType) {
            this.putQueryParameter("NluServiceType", nluServiceType);
            this.nluServiceType = nluServiceType;
            return this;
        }

        /**
         * <p>The integration source of the associated instance. Set the value to CCC when integrating with Cloud Call Center.</p>
         * 
         * <strong>example:</strong>
         * <p>CCC</p>
         */
        public Builder unionSource(String unionSource) {
            this.putQueryParameter("UnionSource", unionSource);
            this.unionSource = unionSource;
            return this;
        }

        @Override
        public AssociateChatbotInstanceRequest build() {
            return new AssociateChatbotInstanceRequest(this);
        } 

    } 

}
