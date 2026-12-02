// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link SetManagerUserRequest} extends {@link RequestModel}
 *
 * <p>SetManagerUserRequest</p>
 */
public class SetManagerUserRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsTenantManager")
    private Boolean isTenantManager;

    private SetManagerUserRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.endUserId = builder.endUserId;
        this.isTenantManager = builder.isTenantManager;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetManagerUserRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return isTenantManager
     */
    public Boolean getIsTenantManager() {
        return this.isTenantManager;
    }

    public static final class Builder extends Request.Builder<SetManagerUserRequest, Builder> {
        private String businessChannel; 
        private String endUserId; 
        private Boolean isTenantManager; 

        private Builder() {
            super();
        } 

        private Builder(SetManagerUserRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.endUserId = request.endUserId;
            this.isTenantManager = request.isTenantManager;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The username of the convenience account.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder endUserId(String endUserId) {
            this.putQueryParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>Specifies whether to set the user as a tenant administrator.</p>
         */
        public Builder isTenantManager(Boolean isTenantManager) {
            this.putQueryParameter("IsTenantManager", isTenantManager);
            this.isTenantManager = isTenantManager;
            return this;
        }

        @Override
        public SetManagerUserRequest build() {
            return new SetManagerUserRequest(this);
        } 

    } 

}
