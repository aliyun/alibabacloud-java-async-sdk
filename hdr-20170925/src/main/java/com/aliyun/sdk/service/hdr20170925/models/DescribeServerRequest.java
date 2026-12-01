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
 * {@link DescribeServerRequest} extends {@link RequestModel}
 *
 * <p>DescribeServerRequest</p>
 */
public class DescribeServerRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    private DescribeServerRequest(Builder builder) {
        super(builder);
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeServerRequest create() {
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

    public static final class Builder extends Request.Builder<DescribeServerRequest, Builder> {
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeServerRequest request) {
            super(request);
            this.serverId = request.serverId;
        } 

        /**
         * <p>The ID of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-0005qxusucbiga738e9s</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public DescribeServerRequest build() {
            return new DescribeServerRequest(this);
        } 

    } 

}
