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
 * {@link DebugBeginDialogueRequest} extends {@link RequestModel}
 *
 * <p>DebugBeginDialogueRequest</p>
 */
public class DebugBeginDialogueRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CalledNumber")
    private String calledNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallingNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String callingNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConversationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String conversationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InitialContext")
    private String initialContext;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShouldUseSandBox")
    private Boolean shouldUseSandBox;

    private DebugBeginDialogueRequest(Builder builder) {
        super(builder);
        this.calledNumber = builder.calledNumber;
        this.callingNumber = builder.callingNumber;
        this.conversationId = builder.conversationId;
        this.initialContext = builder.initialContext;
        this.instanceId = builder.instanceId;
        this.shouldUseSandBox = builder.shouldUseSandBox;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DebugBeginDialogueRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return calledNumber
     */
    public String getCalledNumber() {
        return this.calledNumber;
    }

    /**
     * @return callingNumber
     */
    public String getCallingNumber() {
        return this.callingNumber;
    }

    /**
     * @return conversationId
     */
    public String getConversationId() {
        return this.conversationId;
    }

    /**
     * @return initialContext
     */
    public String getInitialContext() {
        return this.initialContext;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return shouldUseSandBox
     */
    public Boolean getShouldUseSandBox() {
        return this.shouldUseSandBox;
    }

    public static final class Builder extends Request.Builder<DebugBeginDialogueRequest, Builder> {
        private String calledNumber; 
        private String callingNumber; 
        private String conversationId; 
        private String initialContext; 
        private String instanceId; 
        private Boolean shouldUseSandBox; 

        private Builder() {
            super();
        } 

        private Builder(DebugBeginDialogueRequest request) {
            super(request);
            this.calledNumber = request.calledNumber;
            this.callingNumber = request.callingNumber;
            this.conversationId = request.conversationId;
            this.initialContext = request.initialContext;
            this.instanceId = request.instanceId;
            this.shouldUseSandBox = request.shouldUseSandBox;
        } 

        /**
         * <p>The called number.</p>
         * 
         * <strong>example:</strong>
         * <p>10086</p>
         */
        public Builder calledNumber(String calledNumber) {
            this.putQueryParameter("CalledNumber", calledNumber);
            this.calledNumber = calledNumber;
            return this;
        }

        /**
         * <p>The calling number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>135815*****</p>
         */
        public Builder callingNumber(String callingNumber) {
            this.putQueryParameter("CallingNumber", callingNumber);
            this.callingNumber = callingNumber;
            return this;
        }

        /**
         * <p>The session ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8a503680-815d-473e-a9b0-e010f47a64d2</p>
         */
        public Builder conversationId(String conversationId) {
            this.putQueryParameter("ConversationId", conversationId);
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>The session information.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder initialContext(String initialContext) {
            this.putQueryParameter("InitialContext", initialContext);
            this.initialContext = initialContext;
            return this;
        }

        /**
         * <p>The scenario ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8a9bdaa895a748528a15b50c281e6474</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>Specifies whether to use sandbox mode.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder shouldUseSandBox(Boolean shouldUseSandBox) {
            this.putQueryParameter("ShouldUseSandBox", shouldUseSandBox);
            this.shouldUseSandBox = shouldUseSandBox;
            return this;
        }

        @Override
        public DebugBeginDialogueRequest build() {
            return new DebugBeginDialogueRequest(this);
        } 

    } 

}
