// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ListModelCardsRequest} extends {@link RequestModel}
 *
 * <p>ListModelCardsRequest</p>
 */
public class ListModelCardsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("provider")
    private String provider;

    private ListModelCardsRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.provider = builder.provider;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListModelCardsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return provider
     */
    public String getProvider() {
        return this.provider;
    }

    public static final class Builder extends Request.Builder<ListModelCardsRequest, Builder> {
        private String gatewayId; 
        private String provider; 

        private Builder() {
            super();
        } 

        private Builder(ListModelCardsRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.provider = request.provider;
        } 

        /**
         * <p>The target gateway ID. Specifies the gateway for which to query model cards.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The model provider identifier, used to filter model cards by model provider.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        public Builder provider(String provider) {
            this.putQueryParameter("provider", provider);
            this.provider = provider;
            return this;
        }

        @Override
        public ListModelCardsRequest build() {
            return new ListModelCardsRequest(this);
        } 

    } 

}
