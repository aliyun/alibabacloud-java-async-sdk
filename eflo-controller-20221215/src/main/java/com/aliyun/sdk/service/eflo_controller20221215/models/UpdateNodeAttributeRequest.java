// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eflo_controller20221215.models;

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
 * {@link UpdateNodeAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateNodeAttributeRequest</p>
 */
public class UpdateNodeAttributeRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IgnoreFailedNodeTasks")
    private Boolean ignoreFailedNodeTasks;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("KeyPairName")
    private String keyPairName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LoginPassword")
    private String loginPassword;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NetworkOptions")
    private NetworkOptions networkOptions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NodeIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> nodeIds;

    private UpdateNodeAttributeRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.ignoreFailedNodeTasks = builder.ignoreFailedNodeTasks;
        this.keyPairName = builder.keyPairName;
        this.loginPassword = builder.loginPassword;
        this.networkOptions = builder.networkOptions;
        this.nodeIds = builder.nodeIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateNodeAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return ignoreFailedNodeTasks
     */
    public Boolean getIgnoreFailedNodeTasks() {
        return this.ignoreFailedNodeTasks;
    }

    /**
     * @return keyPairName
     */
    public String getKeyPairName() {
        return this.keyPairName;
    }

    /**
     * @return loginPassword
     */
    public String getLoginPassword() {
        return this.loginPassword;
    }

    /**
     * @return networkOptions
     */
    public NetworkOptions getNetworkOptions() {
        return this.networkOptions;
    }

    /**
     * @return nodeIds
     */
    public java.util.List<String> getNodeIds() {
        return this.nodeIds;
    }

    public static final class Builder extends Request.Builder<UpdateNodeAttributeRequest, Builder> {
        private String regionId; 
        private Boolean ignoreFailedNodeTasks; 
        private String keyPairName; 
        private String loginPassword; 
        private NetworkOptions networkOptions; 
        private java.util.List<String> nodeIds; 

        private Builder() {
            super();
        } 

        private Builder(UpdateNodeAttributeRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.ignoreFailedNodeTasks = request.ignoreFailedNodeTasks;
            this.keyPairName = request.keyPairName;
            this.loginPassword = request.loginPassword;
            this.networkOptions = request.networkOptions;
            this.nodeIds = request.nodeIds;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies whether to ignore the nodes that fail to be modified. Valid values:</p>
         * <ul>
         * <li>true: ignores the failed nodes. The task is considered successful as long as at least one node is modified.</li>
         * <li>false: does not ignore the failed nodes. The task fails if any node fails to be modified.
         * Default value: false. Failed nodes remain in the operating state and require manual intervention.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder ignoreFailedNodeTasks(Boolean ignoreFailedNodeTasks) {
            this.putQueryParameter("IgnoreFailedNodeTasks", ignoreFailedNodeTasks);
            this.ignoreFailedNodeTasks = ignoreFailedNodeTasks;
            return this;
        }

        /**
         * <p>The name of the key pair. A non-empty string replaces the key pair bound to the nodes. An empty string (&quot;&quot;) unbinds the key pair from the nodes. If you do not specify this parameter, the current key pair bound to the nodes is not modified.</p>
         * 
         * <strong>example:</strong>
         * <p>test-keypair</p>
         */
        public Builder keyPairName(String keyPairName) {
            this.putBodyParameter("KeyPairName", keyPairName);
            this.keyPairName = keyPairName;
            return this;
        }

        /**
         * <p>The logon password of the nodes. A non-empty string specifies a new password for the nodes. An empty string (&quot;&quot;) clears the password of the nodes. If you do not specify this parameter, the current password of the nodes is not modified.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo****123!</p>
         */
        public Builder loginPassword(String loginPassword) {
            this.putBodyParameter("LoginPassword", loginPassword);
            this.loginPassword = loginPassword;
            return this;
        }

        /**
         * <p>The network configurations of the nodes. If you do not specify this parameter, the current network configurations of the nodes are not modified.</p>
         */
        public Builder networkOptions(NetworkOptions networkOptions) {
            String networkOptionsShrink = shrink(networkOptions, "NetworkOptions", "json");
            this.putBodyParameter("NetworkOptions", networkOptionsShrink);
            this.networkOptions = networkOptions;
            return this;
        }

        /**
         * <p>The list of node IDs. The nodes must be Lingjun nodes in the running state. You can call the ListClusterNodes operation to query the nodes. You can specify a maximum of 500 nodes at a time.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;e01-cn-067da4ca9c2&quot;]</p>
         */
        public Builder nodeIds(java.util.List<String> nodeIds) {
            String nodeIdsShrink = shrink(nodeIds, "NodeIds", "json");
            this.putBodyParameter("NodeIds", nodeIdsShrink);
            this.nodeIds = nodeIds;
            return this;
        }

        @Override
        public UpdateNodeAttributeRequest build() {
            return new UpdateNodeAttributeRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateNodeAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateNodeAttributeRequest</p>
     */
    public static class NetworkOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableJumboFrame")
        private Boolean enableJumboFrame;

        private NetworkOptions(Builder builder) {
            this.enableJumboFrame = builder.enableJumboFrame;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkOptions create() {
            return builder().build();
        }

        /**
         * @return enableJumboFrame
         */
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

        public static final class Builder {
            private Boolean enableJumboFrame; 

            private Builder() {
            } 

            private Builder(NetworkOptions model) {
                this.enableJumboFrame = model.enableJumboFrame;
            } 

            /**
             * <p>Specifies whether to enable jumbo frames for the nodes. Valid values:</p>
             * <ul>
             * <li>false: disables jumbo frames.</li>
             * <li>true: enables jumbo frames.
             * If the instance type supports jumbo frames, you can choose whether to enable them. If jumbo frames are enabled, the maximum transmission unit (MTU) of all elastic network interfaces (ENIs) on the node, including the primary ENI and secondary ENIs, is set to 8500. If jumbo frames are disabled, the MTU of all ENIs on the node is set to 1500.
             * If the instance type does not support jumbo frames, the request is rejected and a 400 InvalidParameter error is returned regardless of whether you set this parameter to true or false.
             * You can call the ListMachineNetworkInfo operation to check whether the instance type supports jumbo frames.</li>
             * </ul>
             * <p>Note: After you modify the jumbo frame configurations, the MTU of newly attached ENIs on the node takes effect based on the latest configurations. For nodes on which eRDMA is disabled, the modifications take effect immediately. For nodes on which eRDMA is enabled, you must run the following dhclient command to update the MTU of the primary ENI, or restart the system for the modifications to take effect:
             * sudo dhclient -r eth0 &amp;&amp; sudo dhclient eth0.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableJumboFrame(Boolean enableJumboFrame) {
                this.enableJumboFrame = enableJumboFrame;
                return this;
            }

            public NetworkOptions build() {
                return new NetworkOptions(this);
            } 

        } 

    }
}
