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
 * {@link SwitchOfficeSiteLoginRequest} extends {@link RequestModel}
 *
 * <p>SwitchOfficeSiteLoginRequest</p>
 */
public class SwitchOfficeSiteLoginRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Enabled")
    private Boolean enabled;

    private SwitchOfficeSiteLoginRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.enabled = builder.enabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SwitchOfficeSiteLoginRequest create() {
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
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    public static final class Builder extends Request.Builder<SwitchOfficeSiteLoginRequest, Builder> {
        private String businessChannel; 
        private Boolean enabled; 

        private Builder() {
            super();
        } 

        private Builder(SwitchOfficeSiteLoginRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.enabled = request.enabled;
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
         * <p>Specifies whether to enable the workspace logon feature.</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putQueryParameter("Enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        @Override
        public SwitchOfficeSiteLoginRequest build() {
            return new SwitchOfficeSiteLoginRequest(this);
        } 

    } 

}
