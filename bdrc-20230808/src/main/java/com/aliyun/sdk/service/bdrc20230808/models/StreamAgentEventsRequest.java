// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link StreamAgentEventsRequest} extends {@link RequestModel}
 *
 * <p>StreamAgentEventsRequest</p>
 */
public class StreamAgentEventsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LastEventId")
    private String lastEventId;

    private StreamAgentEventsRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.lastEventId = builder.lastEventId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StreamAgentEventsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return lastEventId
     */
    public String getLastEventId() {
        return this.lastEventId;
    }

    public static final class Builder extends Request.Builder<StreamAgentEventsRequest, Builder> {
        private String sessionId; 
        private String lastEventId; 

        private Builder() {
            super();
        } 

        private Builder(StreamAgentEventsRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.lastEventId = request.lastEventId;
        } 

        /**
         * <p>The session ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_00***i62s</p>
         */
        public Builder sessionId(String sessionId) {
            this.putPathParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>Specifies the event ID after which to start receiving events for breakpoint resumption. If this parameter is not specified, the reception starts from the beginning.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        public Builder lastEventId(String lastEventId) {
            this.putQueryParameter("LastEventId", lastEventId);
            this.lastEventId = lastEventId;
            return this;
        }

        @Override
        public StreamAgentEventsRequest build() {
            return new StreamAgentEventsRequest(this);
        } 

    } 

}
