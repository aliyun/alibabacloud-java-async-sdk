// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link UnbindUserDesktopRequest} extends {@link RequestModel}
 *
 * <p>UnbindUserDesktopRequest</p>
 */
public class UnbindUserDesktopRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DesktopAgentIds")
    private java.util.List<String> desktopAgentIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DesktopGroupId")
    private String desktopGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DesktopIds")
    private java.util.List<String> desktopIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    private String endUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Force")
    private Boolean force;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserDesktopIds")
    private java.util.List<String> userDesktopIds;

    private UnbindUserDesktopRequest(Builder builder) {
        super(builder);
        this.desktopAgentIds = builder.desktopAgentIds;
        this.desktopGroupId = builder.desktopGroupId;
        this.desktopIds = builder.desktopIds;
        this.endUserId = builder.endUserId;
        this.force = builder.force;
        this.reason = builder.reason;
        this.userDesktopIds = builder.userDesktopIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnbindUserDesktopRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return desktopAgentIds
     */
    public java.util.List<String> getDesktopAgentIds() {
        return this.desktopAgentIds;
    }

    /**
     * @return desktopGroupId
     */
    public String getDesktopGroupId() {
        return this.desktopGroupId;
    }

    /**
     * @return desktopIds
     */
    public java.util.List<String> getDesktopIds() {
        return this.desktopIds;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return force
     */
    public Boolean getForce() {
        return this.force;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return userDesktopIds
     */
    public java.util.List<String> getUserDesktopIds() {
        return this.userDesktopIds;
    }

    public static final class Builder extends Request.Builder<UnbindUserDesktopRequest, Builder> {
        private java.util.List<String> desktopAgentIds; 
        private String desktopGroupId; 
        private java.util.List<String> desktopIds; 
        private String endUserId; 
        private Boolean force; 
        private String reason; 
        private java.util.List<String> userDesktopIds; 

        private Builder() {
            super();
        } 

        private Builder(UnbindUserDesktopRequest request) {
            super(request);
            this.desktopAgentIds = request.desktopAgentIds;
            this.desktopGroupId = request.desktopGroupId;
            this.desktopIds = request.desktopIds;
            this.endUserId = request.endUserId;
            this.force = request.force;
            this.reason = request.reason;
            this.userDesktopIds = request.userDesktopIds;
        } 

        /**
         * DesktopAgentIds.
         */
        public Builder desktopAgentIds(java.util.List<String> desktopAgentIds) {
            this.putQueryParameter("DesktopAgentIds", desktopAgentIds);
            this.desktopAgentIds = desktopAgentIds;
            return this;
        }

        /**
         * DesktopGroupId.
         */
        public Builder desktopGroupId(String desktopGroupId) {
            this.putQueryParameter("DesktopGroupId", desktopGroupId);
            this.desktopGroupId = desktopGroupId;
            return this;
        }

        /**
         * DesktopIds.
         */
        public Builder desktopIds(java.util.List<String> desktopIds) {
            this.putQueryParameter("DesktopIds", desktopIds);
            this.desktopIds = desktopIds;
            return this;
        }

        /**
         * EndUserId.
         */
        public Builder endUserId(String endUserId) {
            this.putQueryParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * Force.
         */
        public Builder force(Boolean force) {
            this.putQueryParameter("Force", force);
            this.force = force;
            return this;
        }

        /**
         * Reason.
         */
        public Builder reason(String reason) {
            this.putQueryParameter("Reason", reason);
            this.reason = reason;
            return this;
        }

        /**
         * UserDesktopIds.
         */
        public Builder userDesktopIds(java.util.List<String> userDesktopIds) {
            this.putQueryParameter("UserDesktopIds", userDesktopIds);
            this.userDesktopIds = userDesktopIds;
            return this;
        }

        @Override
        public UnbindUserDesktopRequest build() {
            return new UnbindUserDesktopRequest(this);
        } 

    } 

}
