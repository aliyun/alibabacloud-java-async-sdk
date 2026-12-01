// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link MultiClusterNetworksValue} extends {@link TeaModel}
 *
 * <p>MultiClusterNetworksValue</p>
 */
public class MultiClusterNetworksValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Network")
    private String network;

    @com.aliyun.core.annotation.NameInMap("EnableGateway")
    private Boolean enableGateway;

    @com.aliyun.core.annotation.NameInMap("CustomGatewayAddress")
    private String customGatewayAddress;

    @com.aliyun.core.annotation.NameInMap("GatewayName")
    private String gatewayName;

    private MultiClusterNetworksValue(Builder builder) {
        this.network = builder.network;
        this.enableGateway = builder.enableGateway;
        this.customGatewayAddress = builder.customGatewayAddress;
        this.gatewayName = builder.gatewayName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MultiClusterNetworksValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return network
     */
    public String getNetwork() {
        return this.network;
    }

    /**
     * @return enableGateway
     */
    public Boolean getEnableGateway() {
        return this.enableGateway;
    }

    /**
     * @return customGatewayAddress
     */
    public String getCustomGatewayAddress() {
        return this.customGatewayAddress;
    }

    /**
     * @return gatewayName
     */
    public String getGatewayName() {
        return this.gatewayName;
    }

    public static final class Builder {
        private String network; 
        private Boolean enableGateway; 
        private String customGatewayAddress; 
        private String gatewayName; 

        private Builder() {
        } 

        private Builder(MultiClusterNetworksValue model) {
            this.network = model.network;
            this.enableGateway = model.enableGateway;
            this.customGatewayAddress = model.customGatewayAddress;
            this.gatewayName = model.gatewayName;
        } 

        /**
         * <p>The name of the network partition.</p>
         * 
         * <strong>example:</strong>
         * <p>network1</p>
         */
        public Builder network(String network) {
            this.network = network;
            return this;
        }

        /**
         * <p>Specifies whether to enable the east-west gateway for the cluster.</p>
         * <ul>
         * <li>true: The east-west gateway is enabled.</li>
         * <li>false: The east-west gateway is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableGateway(Boolean enableGateway) {
            this.enableGateway = enableGateway;
            return this;
        }

        /**
         * <p>The custom endpoint of the east-west gateway. The value must be in the `ip:port` format.</p>
         * 
         * <strong>example:</strong>
         * <p>8.16x.1x.1x:15443</p>
         */
        public Builder customGatewayAddress(String customGatewayAddress) {
            this.customGatewayAddress = customGatewayAddress;
            return this;
        }

        /**
         * <p>The name of the east-west gateway that provides cross-cluster access.</p>
         * 
         * <strong>example:</strong>
         * <p>asm-cross-network-ccb37ff104***</p>
         */
        public Builder gatewayName(String gatewayName) {
            this.gatewayName = gatewayName;
            return this;
        }

        public MultiClusterNetworksValue build() {
            return new MultiClusterNetworksValue(this);
        } 

    } 

}
