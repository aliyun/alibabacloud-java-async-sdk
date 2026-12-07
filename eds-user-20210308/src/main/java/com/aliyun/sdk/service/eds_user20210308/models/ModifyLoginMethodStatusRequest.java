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
 * {@link ModifyLoginMethodStatusRequest} extends {@link RequestModel}
 *
 * <p>ModifyLoginMethodStatusRequest</p>
 */
public class ModifyLoginMethodStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Enable")
    private Boolean enable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IdpId")
    private String idpId;

    private ModifyLoginMethodStatusRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.enable = builder.enable;
        this.idpId = builder.idpId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyLoginMethodStatusRequest create() {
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
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return idpId
     */
    public String getIdpId() {
        return this.idpId;
    }

    public static final class Builder extends Request.Builder<ModifyLoginMethodStatusRequest, Builder> {
        private String businessChannel; 
        private Boolean enable; 
        private String idpId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyLoginMethodStatusRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.enable = request.enable;
            this.idpId = request.idpId;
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
         * <p>Specifies whether to enable the specified logon method.</p>
         */
        public Builder enable(Boolean enable) {
            this.putQueryParameter("Enable", enable);
            this.enable = enable;
            return this;
        }

        /**
         * <p>The ID of the identity source corresponding to the logon method.</p>
         * 
         * <strong>example:</strong>
         * <p>idp-hlyexfvwert9m8****</p>
         */
        public Builder idpId(String idpId) {
            this.putQueryParameter("IdpId", idpId);
            this.idpId = idpId;
            return this;
        }

        @Override
        public ModifyLoginMethodStatusRequest build() {
            return new ModifyLoginMethodStatusRequest(this);
        } 

    } 

}
