// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link UpdateCloudGtmAddressPoolLbStrategyRequest} extends {@link RequestModel}
 *
 * <p>UpdateCloudGtmAddressPoolLbStrategyRequest</p>
 */
public class UpdateCloudGtmAddressPoolLbStrategyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcceptLanguage")
    private String acceptLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressLbStrategy")
    private String addressLbStrategy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressPoolId")
    private String addressPoolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SequenceLbStrategyMode")
    private String sequenceLbStrategyMode;

    private UpdateCloudGtmAddressPoolLbStrategyRequest(Builder builder) {
        super(builder);
        this.acceptLanguage = builder.acceptLanguage;
        this.addressLbStrategy = builder.addressLbStrategy;
        this.addressPoolId = builder.addressPoolId;
        this.clientToken = builder.clientToken;
        this.sequenceLbStrategyMode = builder.sequenceLbStrategyMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCloudGtmAddressPoolLbStrategyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acceptLanguage
     */
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    /**
     * @return addressLbStrategy
     */
    public String getAddressLbStrategy() {
        return this.addressLbStrategy;
    }

    /**
     * @return addressPoolId
     */
    public String getAddressPoolId() {
        return this.addressPoolId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return sequenceLbStrategyMode
     */
    public String getSequenceLbStrategyMode() {
        return this.sequenceLbStrategyMode;
    }

    public static final class Builder extends Request.Builder<UpdateCloudGtmAddressPoolLbStrategyRequest, Builder> {
        private String acceptLanguage; 
        private String addressLbStrategy; 
        private String addressPoolId; 
        private String clientToken; 
        private String sequenceLbStrategyMode; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCloudGtmAddressPoolLbStrategyRequest request) {
            super(request);
            this.acceptLanguage = request.acceptLanguage;
            this.addressLbStrategy = request.addressLbStrategy;
            this.addressPoolId = request.addressPoolId;
            this.clientToken = request.clientToken;
            this.sequenceLbStrategyMode = request.sequenceLbStrategyMode;
        } 

        /**
         * <p>The language in which the response is returned. Valid values:</p>
         * <ul>
         * <li><p>zh-CN: Chinese.</p>
         * </li>
         * <li><p>en-US: English. This is the default value.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en-US</p>
         */
        public Builder acceptLanguage(String acceptLanguage) {
            this.putQueryParameter("AcceptLanguage", acceptLanguage);
            this.acceptLanguage = acceptLanguage;
            return this;
        }

        /**
         * <p>The load balancing policy for addresses in the address pool. Valid values:</p>
         * <ul>
         * <li><p>round_robin: Round-robin. Returns all addresses for DNS resolution requests from any source and rotates the order of all addresses each time.</p>
         * </li>
         * <li><p>sequence: Sequential. Returns the address with the smaller sequence number for DNS resolution requests from any source. The sequence number indicates the priority of the address. A smaller sequence number indicates a higher priority. If the address with the smaller sequence number is unavailable, the address with the next smaller sequence number is returned.</p>
         * </li>
         * <li><p>weight: Weighted. Allows you to set different weights for each address to return addresses based on the weight ratio for DNS resolution queries.</p>
         * </li>
         * <li><p>source_nearest: Nearest access. Uses the intelligent DNS resolution feature. Global Traffic Manager (GTM) returns different addresses based on the source of the DNS resolution request to achieve nearest access for users.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sequence</p>
         */
        public Builder addressLbStrategy(String addressLbStrategy) {
            this.putQueryParameter("AddressLbStrategy", addressLbStrategy);
            this.addressLbStrategy = addressLbStrategy;
            return this;
        }

        /**
         * <p>The ID of the address pool.</p>
         * 
         * <strong>example:</strong>
         * <p>pool-89528023225442****</p>
         */
        public Builder addressPoolId(String addressPoolId) {
            this.putQueryParameter("AddressPoolId", addressPoolId);
            this.addressPoolId = addressPoolId;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. The client generates the token and must ensure that it is unique across different requests. The token can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>1ae05db4-10e7-11ef-b126-00163e24****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The service mode for recovering preceding resources when the load balancing policy for addresses is set to sequence. Valid values:</p>
         * <ul>
         * <li><p>preemptive: Preemptive mode. When a preceding resource recovers, the address with the smaller sequence number is preferentially used.</p>
         * </li>
         * <li><p>non_preemptive: Non-preemptive mode. When a preceding resource recovers, the current address is still used.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>preemptive</p>
         */
        public Builder sequenceLbStrategyMode(String sequenceLbStrategyMode) {
            this.putQueryParameter("SequenceLbStrategyMode", sequenceLbStrategyMode);
            this.sequenceLbStrategyMode = sequenceLbStrategyMode;
            return this;
        }

        @Override
        public UpdateCloudGtmAddressPoolLbStrategyRequest build() {
            return new UpdateCloudGtmAddressPoolLbStrategyRequest(this);
        } 

    } 

}
