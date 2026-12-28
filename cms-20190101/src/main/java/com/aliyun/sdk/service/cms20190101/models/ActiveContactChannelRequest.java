// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link ActiveContactChannelRequest} extends {@link RequestModel}
 *
 * <p>ActiveContactChannelRequest</p>
 */
public class ActiveContactChannelRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActiveCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String activeCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Channel")
    @com.aliyun.core.annotation.Validation(required = true)
    private String channel;

    private ActiveContactChannelRequest(Builder builder) {
        super(builder);
        this.activeCode = builder.activeCode;
        this.channel = builder.channel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ActiveContactChannelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return activeCode
     */
    public String getActiveCode() {
        return this.activeCode;
    }

    /**
     * @return channel
     */
    public String getChannel() {
        return this.channel;
    }

    public static final class Builder extends Request.Builder<ActiveContactChannelRequest, Builder> {
        private String activeCode; 
        private String channel; 

        private Builder() {
            super();
        } 

        private Builder(ActiveContactChannelRequest request) {
            super(request);
            this.activeCode = request.activeCode;
            this.channel = request.channel;
        } 

        /**
         * <p>The verification code used to activate the alert notification method.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ab12************************cd34</p>
         */
        public Builder activeCode(String activeCode) {
            this.putQueryParameter("ActiveCode", activeCode);
            this.activeCode = activeCode;
            return this;
        }

        /**
         * <p>The site identifier included in the activation link. <code>OFFICIAL</code> indicates the Chinese site, <code>SIN</code> indicates the Singapore site, and <code>JP</code> indicates the Japan site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>OFFICIAL</p>
         */
        public Builder channel(String channel) {
            this.putQueryParameter("Channel", channel);
            this.channel = channel;
            return this;
        }

        @Override
        public ActiveContactChannelRequest build() {
            return new ActiveContactChannelRequest(this);
        } 

    } 

}
