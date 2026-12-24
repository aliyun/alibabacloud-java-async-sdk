// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alb20200616.models;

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
 * {@link UpdateAddressIpVersionRequest} extends {@link RequestModel}
 *
 * <p>UpdateAddressIpVersionRequest</p>
 */
public class UpdateAddressIpVersionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String addressIpVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private String dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoadBalancerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String loadBalancerId;

    private UpdateAddressIpVersionRequest(Builder builder) {
        super(builder);
        this.addressIpVersion = builder.addressIpVersion;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.loadBalancerId = builder.loadBalancerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAddressIpVersionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressIpVersion
     */
    public String getAddressIpVersion() {
        return this.addressIpVersion;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public String getDryRun() {
        return this.dryRun;
    }

    /**
     * @return loadBalancerId
     */
    public String getLoadBalancerId() {
        return this.loadBalancerId;
    }

    public static final class Builder extends Request.Builder<UpdateAddressIpVersionRequest, Builder> {
        private String addressIpVersion; 
        private String clientToken; 
        private String dryRun; 
        private String loadBalancerId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAddressIpVersionRequest request) {
            super(request);
            this.addressIpVersion = request.addressIpVersion;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.loadBalancerId = request.loadBalancerId;
        } 

        /**
         * <p>The target IP address version. A value of <code>Ipv4</code> indicates IPv4 single-stack. A value of <code>DualStack</code> indicates IPv4 and IPv6 dual-stack.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DualStack</p>
         */
        public Builder addressIpVersion(String addressIpVersion) {
            this.putQueryParameter("AddressIpVersion", addressIpVersion);
            this.addressIpVersion = addressIpVersion;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can use the same value when you retry the same request. The token must be 1 to 64 characters in length and can contain only letters, digits, and hyphens (<code>-</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>ettsdgfsdgdfg</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run. A value of <code>true</code> indicates that only the request parameters and business conditions are verified. If the verification passes, <code>DryRunOperation</code> is returned. If the verification fails, a corresponding error is returned. In both cases, the instance is not changed. A value of <code>false</code> is the default value, which indicates that the change is submitted after the verification passes.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(String dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The ID of the ALB instance to be changed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alb-bp1b6c6b******</p>
         */
        public Builder loadBalancerId(String loadBalancerId) {
            this.putQueryParameter("LoadBalancerId", loadBalancerId);
            this.loadBalancerId = loadBalancerId;
            return this;
        }

        @Override
        public UpdateAddressIpVersionRequest build() {
            return new UpdateAddressIpVersionRequest(this);
        } 

    } 

}
