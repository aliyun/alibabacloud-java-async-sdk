// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link DeleteSessionRequest} extends {@link RequestModel}
 *
 * <p>DeleteSessionRequest</p>
 */
public class DeleteSessionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("SessionID")
    private String sessionID;

    private DeleteSessionRequest(Builder builder) {
        super(builder);
        this.sessionID = builder.sessionID;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sessionID
     */
    public String getSessionID() {
        return this.sessionID;
    }

    public static final class Builder extends Request.Builder<DeleteSessionRequest, Builder> {
        private String sessionID; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSessionRequest request) {
            super(request);
            this.sessionID = request.sessionID;
        } 

        /**
         * <p>The session ID. Call ListSessions to obtain the session_id of the target session and pass it as the path parameter SessionID. Do not pass the runId that is used to identify a single run in InvokeAgent.</p>
         * 
         * <strong>example:</strong>
         * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
         */
        public Builder sessionID(String sessionID) {
            this.putPathParameter("SessionID", sessionID);
            this.sessionID = sessionID;
            return this;
        }

        @Override
        public DeleteSessionRequest build() {
            return new DeleteSessionRequest(this);
        } 

    } 

}
