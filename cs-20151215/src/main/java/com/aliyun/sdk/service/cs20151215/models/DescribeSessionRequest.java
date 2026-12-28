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
 * {@link DescribeSessionRequest} extends {@link RequestModel}
 *
 * <p>DescribeSessionRequest</p>
 */
public class DescribeSessionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("SessionID")
    private String sessionID;

    private DescribeSessionRequest(Builder builder) {
        super(builder);
        this.sessionID = builder.sessionID;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSessionRequest create() {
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

    public static final class Builder extends Request.Builder<DescribeSessionRequest, Builder> {
        private String sessionID; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSessionRequest request) {
            super(request);
            this.sessionID = request.sessionID;
        } 

        /**
         * <p>The session ID. Call ListSessions to obtain the session_id of the target session and pass it as the path parameter SessionID. Do not pass the runId used to identify a single run in InvokeAgent.</p>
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
        public DescribeSessionRequest build() {
            return new DescribeSessionRequest(this);
        } 

    } 

}
