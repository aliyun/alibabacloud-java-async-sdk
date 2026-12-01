// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DisableReplicationRequest} extends {@link RequestModel}
 *
 * <p>DisableReplicationRequest</p>
 */
public class DisableReplicationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    private DisableReplicationRequest(Builder builder) {
        super(builder);
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableReplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return serverId
     */
    public String getServerId() {
        return this.serverId;
    }

    public static final class Builder extends Request.Builder<DisableReplicationRequest, Builder> {
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(DisableReplicationRequest request) {
            super(request);
            this.serverId = request.serverId;
        } 

        /**
         * <p>Protected server ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-000cvyfewfi6fzi9zoql</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public DisableReplicationRequest build() {
            return new DisableReplicationRequest(this);
        } 

    } 

}
