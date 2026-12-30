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
 * {@link GetPromotionClickDetailRequest} extends {@link RequestModel}
 *
 * <p>GetPromotionClickDetailRequest</p>
 */
public class GetPromotionClickDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("channel")
    @com.aliyun.core.annotation.Validation(required = true)
    private String channel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("needToDecrypt")
    @com.aliyun.core.annotation.Validation(required = true)
    private String needToDecrypt;

    private GetPromotionClickDetailRequest(Builder builder) {
        super(builder);
        this.channel = builder.channel;
        this.needToDecrypt = builder.needToDecrypt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPromotionClickDetailRequest create() {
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
    public String getNeedToDecrypt() {
        return this.needToDecrypt;
    }

    public static final class Builder extends Request.Builder<GetPromotionClickDetailRequest, Builder> {
        private String channel; 
        private String needToDecrypt; 

        private Builder() {
            super();
        } 

        private Builder(GetPromotionClickDetailRequest request) {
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
        public Builder needToDecrypt(String needToDecrypt) {
            this.putQueryParameter("needToDecrypt", needToDecrypt);
            this.needToDecrypt = needToDecrypt;
            return this;
        }

        @Override
        public GetPromotionClickDetailRequest build() {
            return new GetPromotionClickDetailRequest(this);
        } 

    } 

}
