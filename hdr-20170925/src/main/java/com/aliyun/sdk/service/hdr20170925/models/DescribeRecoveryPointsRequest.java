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
 * {@link DescribeRecoveryPointsRequest} extends {@link RequestModel}
 *
 * <p>DescribeRecoveryPointsRequest</p>
 */
public class DescribeRecoveryPointsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    private DescribeRecoveryPointsRequest(Builder builder) {
        super(builder);
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRecoveryPointsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return serverId
     */
    public String getServerId() {
        return this.serverId;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<DescribeRecoveryPointsRequest, Builder> {
        private String securityToken; 
        private String serverId; 
        private Long startTime; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRecoveryPointsRequest request) {
            super(request);
            this.securityToken = request.securityToken;
            this.serverId = request.serverId;
            this.startTime = request.startTime;
        } 

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The ID of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-0008fj9dbe1xzlg6805i</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        /**
         * <p>The start time from which to query available recovery points.</p>
         * 
         * <strong>example:</strong>
         * <p>1633503912</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public DescribeRecoveryPointsRequest build() {
            return new DescribeRecoveryPointsRequest(this);
        } 

    } 

}
