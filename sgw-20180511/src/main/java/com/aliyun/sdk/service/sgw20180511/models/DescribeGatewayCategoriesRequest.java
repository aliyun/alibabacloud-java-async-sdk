// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeGatewayCategoriesRequest} extends {@link RequestModel}
 *
 * <p>DescribeGatewayCategoriesRequest</p>
 */
public class DescribeGatewayCategoriesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayLocation")
    private String gatewayLocation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private DescribeGatewayCategoriesRequest(Builder builder) {
        super(builder);
        this.gatewayLocation = builder.gatewayLocation;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayCategoriesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gatewayLocation
     */
    public String getGatewayLocation() {
        return this.gatewayLocation;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<DescribeGatewayCategoriesRequest, Builder> {
        private String gatewayLocation; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(DescribeGatewayCategoriesRequest request) {
            super(request);
            this.gatewayLocation = request.gatewayLocation;
            this.securityToken = request.securityToken;
        } 

        /**
         * <blockquote>
         * <p>Notice: </p>
         * </blockquote>
         * <ul>
         * <li>This parameter is required.</li>
         * </ul>
         * </notice>
         * 
         * <p>The location of the gateway. Valid values:</p>
         * <ul>
         * <li>Cloud: an online gateway.</li>
         * <li>On_Premise: an on-premises gateway.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>On_Premise</p>
         */
        public Builder gatewayLocation(String gatewayLocation) {
            this.putQueryParameter("GatewayLocation", gatewayLocation);
            this.gatewayLocation = gatewayLocation;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        @Override
        public DescribeGatewayCategoriesRequest build() {
            return new DescribeGatewayCategoriesRequest(this);
        } 

    } 

}
