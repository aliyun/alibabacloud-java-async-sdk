// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.promotion20161220.models;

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
 * {@link GetClickDetailRequest} extends {@link RequestModel}
 *
 * <p>GetClickDetailRequest</p>
 */
public class GetClickDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("channel")
    @com.aliyun.core.annotation.Validation(required = true)
    private String channel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("needToDecrypt")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean needToDecrypt;

    private GetClickDetailRequest(Builder builder) {
        super(builder);
        this.channel = builder.channel;
        this.needToDecrypt = builder.needToDecrypt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetClickDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return channel
     */
    public String getChannel() {
        return this.channel;
    }

    /**
     * @return needToDecrypt
     */
    public Boolean getNeedToDecrypt() {
        return this.needToDecrypt;
    }

    public static final class Builder extends Request.Builder<GetClickDetailRequest, Builder> {
        private String channel; 
        private Boolean needToDecrypt; 

        private Builder() {
            super();
        } 

        private Builder(GetClickDetailRequest request) {
            super(request);
            this.channel = request.channel;
            this.needToDecrypt = request.needToDecrypt;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder channel(String channel) {
            this.putQueryParameter("channel", channel);
            this.channel = channel;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder needToDecrypt(Boolean needToDecrypt) {
            this.putQueryParameter("needToDecrypt", needToDecrypt);
            this.needToDecrypt = needToDecrypt;
            return this;
        }

        @Override
        public GetClickDetailRequest build() {
            return new GetClickDetailRequest(this);
        } 

    } 

}
