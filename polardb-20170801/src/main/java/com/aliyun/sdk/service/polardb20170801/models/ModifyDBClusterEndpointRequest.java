// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link ModifyDBClusterEndpointRequest} extends {@link RequestModel}
 *
 * <p>ModifyDBClusterEndpointRequest</p>
 */
public class ModifyDBClusterEndpointRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoAddNewNodes")
    private String autoAddNewNodes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBEndpointDescription")
    private String DBEndpointDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBEndpointId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBEndpointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointConfig")
    private String endpointConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Nodes")
    private String nodes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolarSccTimeoutAction")
    private String polarSccTimeoutAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolarSccWaitTimeout")
    private String polarSccWaitTimeout;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadWriteMode")
    private String readWriteMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SccMode")
    private String sccMode;

    private ModifyDBClusterEndpointRequest(Builder builder) {
        super(builder);
        this.autoAddNewNodes = builder.autoAddNewNodes;
        this.clientToken = builder.clientToken;
        this.DBClusterId = builder.DBClusterId;
        this.DBEndpointDescription = builder.DBEndpointDescription;
        this.DBEndpointId = builder.DBEndpointId;
        this.dryRun = builder.dryRun;
        this.endpointConfig = builder.endpointConfig;
        this.nodes = builder.nodes;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.polarSccTimeoutAction = builder.polarSccTimeoutAction;
        this.polarSccWaitTimeout = builder.polarSccWaitTimeout;
        this.readWriteMode = builder.readWriteMode;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.sccMode = builder.sccMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDBClusterEndpointRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoAddNewNodes
     */
    public String getAutoAddNewNodes() {
        return this.autoAddNewNodes;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return DBEndpointDescription
     */
    public String getDBEndpointDescription() {
        return this.DBEndpointDescription;
    }

    /**
     * @return DBEndpointId
     */
    public String getDBEndpointId() {
        return this.DBEndpointId;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return endpointConfig
     */
    public String getEndpointConfig() {
        return this.endpointConfig;
    }

    /**
     * @return nodes
     */
    public String getNodes() {
        return this.nodes;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return polarSccTimeoutAction
     */
    public String getPolarSccTimeoutAction() {
        return this.polarSccTimeoutAction;
    }

    /**
     * @return polarSccWaitTimeout
     */
    public String getPolarSccWaitTimeout() {
        return this.polarSccWaitTimeout;
    }

    /**
     * @return readWriteMode
     */
    public String getReadWriteMode() {
        return this.readWriteMode;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return sccMode
     */
    public String getSccMode() {
        return this.sccMode;
    }

    public static final class Builder extends Request.Builder<ModifyDBClusterEndpointRequest, Builder> {
        private String autoAddNewNodes; 
        private String clientToken; 
        private String DBClusterId; 
        private String DBEndpointDescription; 
        private String DBEndpointId; 
        private Boolean dryRun; 
        private String endpointConfig; 
        private String nodes; 
        private String ownerAccount; 
        private Long ownerId; 
        private String polarSccTimeoutAction; 
        private String polarSccWaitTimeout; 
        private String readWriteMode; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String sccMode; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDBClusterEndpointRequest request) {
            super(request);
            this.autoAddNewNodes = request.autoAddNewNodes;
            this.clientToken = request.clientToken;
            this.DBClusterId = request.DBClusterId;
            this.DBEndpointDescription = request.DBEndpointDescription;
            this.DBEndpointId = request.DBEndpointId;
            this.dryRun = request.dryRun;
            this.endpointConfig = request.endpointConfig;
            this.nodes = request.nodes;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.polarSccTimeoutAction = request.polarSccTimeoutAction;
            this.polarSccWaitTimeout = request.polarSccWaitTimeout;
            this.readWriteMode = request.readWriteMode;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.sccMode = request.sccMode;
        } 

        /**
         * <p>Specifies whether to automatically add new nodes to the endpoint. Valid values: </p>
         * <ul>
         * <li><strong>Enable</strong>: yes</li>
         * <li><strong>Disable</strong>: no (default)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        public Builder autoAddNewNodes(String autoAddNewNodes) {
            this.putQueryParameter("AutoAddNewNodes", autoAddNewNodes);
            this.autoAddNewNodes = autoAddNewNodes;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. The token is generated by the client and must be unique across different requests. The token can be up to 64 ASCII characters in length and is case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426655440000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-*************</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The endpoint name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder DBEndpointDescription(String DBEndpointDescription) {
            this.putQueryParameter("DBEndpointDescription", DBEndpointDescription);
            this.DBEndpointDescription = DBEndpointDescription;
            return this;
        }

        /**
         * <p>The cluster endpoint ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pe-**************</p>
         */
        public Builder DBEndpointId(String DBEndpointId) {
            this.putQueryParameter("DBEndpointId", DBEndpointId);
            this.DBEndpointId = DBEndpointId;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run. Valid values: true and false (default). If you set this parameter to true, the system checks your identity and permissions, and validates the request parameters, destination cluster, endpoint type, and specified nodes. If the dry run succeeds, the system returns the DryRunOperation error code and does not perform the actual resource changes or tasks. If the dry run fails, the system returns a corresponding error code, such as InvalidEndpointConfig.Malformed. Example: If DryRun is set to true and the checks succeed, the system returns Code=DryRunOperation. If the checks fail, the system returns Code=InvalidEndpointConfig.Malformed. A successful dry run does not guarantee that the subsequent actual execution will succeed, because the dry run does not cover all quota, dependency, or conflict checks in the actual execution phase. If you set this parameter to false, the system performs the actual execution.</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The advanced configurations of the cluster endpoint in JSON format. You can configure the consistency level, transaction splitting, whether the primary database accepts read requests, and connection pool settings.</p>
         * <ul>
         * <li><p>Load balancing policy. Format: <code>{&quot;LoadBalancePolicy&quot;:&quot;load balancing policy&quot;}</code>. Valid values:   </p>
         * <ul>
         * <li><strong>0</strong>: Connections-based load balancing (default)</li>
         * <li><strong>1</strong>: active request-based load balancing</li>
         * </ul>
         * </li>
         * <li><p>Whether the primary database accepts read requests. Format: <code>{&quot;MasterAcceptsReads&quot;:&quot;whether the primary database accepts read requests&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: the primary database accepts read requests (default)</li>
         * <li><strong>off</strong>: offload reads from primary node</li>
         * </ul>
         * </li>
         * <li><p>Transaction splitting. This is configured by two parameters based on convention. Format: <code>{&quot;DistributedTransaction&quot;:&quot;transaction splitting&quot;,&quot;TrxSplitAggressive&quot;:&quot;transaction splitting&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>Disabled</strong>: DistributedTransaction=off, TrxSplitAggressive=off</li>
         * <li><strong>Read request splitting before first write request</strong>: DistributedTransaction=on, TrxSplitAggressive=off</li>
         * <li><strong>Full transaction splitting</strong>: DistributedTransaction=on, TrxSplitAggressive=on</li>
         * </ul>
         * </li>
         * <li><p>Consistency level. Format: <code>{&quot;ConsistLevel&quot;:&quot;consistency level&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: eventual consistency (weak)</li>
         * <li><strong>1</strong>: session consistency (medium) (default)</li>
         * <li><strong>2</strong>: global consistency (strong)</li>
         * </ul>
         * </li>
         * <li><p>Global consistency read timeout period. Format: <code>{&quot;ConsistTimeout&quot;:&quot;global consistency read timeout period&quot;}</code>. Valid values: 0 to 60000. Default value: 20. Unit: milliseconds.</p>
         * </li>
         * <li><p>Session consistency read timeout period. Format: <code>{&quot;ConsistSessionTimeout&quot;:&quot;session consistency read timeout period&quot;}</code>. Valid values: 0 to 60000. Default value: 0. Unit: milliseconds.</p>
         * </li>
         * <li><p>Global (or session) consistency read timeout policy. Format: <code>{&quot;ConsistTimeoutAction&quot;:&quot;global consistency read timeout policy&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: send read requests to the primary node (default)</li>
         * <li><strong>1</strong>: the proxy returns an error message &quot;wait replication complete timeout, please retry&quot; to the application</li>
         * </ul>
         * </li>
         * <li><p>Connection pool. Format: <code>{&quot;ConnectionPersist&quot;:&quot;connection pool&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>off</strong>: disable the connection pool (default)</li>
         * <li><strong>Session</strong>: enables session-level connection pooling</li>
         * <li><strong>Transaction</strong>: enables transaction-level connection pooling</li>
         * </ul>
         * </li>
         * <li><p>On-demand connection establishment. Format: <code>{&quot;ConnectAllBackends&quot;:&quot;on-demand connection establishment&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: enabled</li>
         * <li><strong>off</strong>: disabled (default)</li>
         * </ul>
         * </li>
         * <li><p>Parallel query. Format: <code>{&quot;MaxParallelDegree&quot;:&quot;parallel query&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: enables parallel query</li>
         * <li><strong>off</strong>: disable parallel query (default)</li>
         * </ul>
         * </li>
         * <li><p>Automatic traffic routing between row store and column store. Format: <code>{&quot;EnableHtapImci&quot;:&quot;automatic traffic routing between row store and column store&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: enables the automatic traffic routing between row store and column store feature</li>
         * <li><strong>off</strong>: disable the automatic traffic routing between row store and column store feature (default)</li>
         * </ul>
         * </li>
         * <li><p>Overload protection. Format: <code>{&quot;EnableOverloadThrottle&quot;:&quot;overload protection&quot;}</code>. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: enables the overload protection feature</li>
         * <li><strong>off</strong>: disable the overload protection feature (default)</li>
         * </ul>
         * </li>
         * <li><p>Node weight. Format: <code>{&quot;NodesWeight&quot;:{&quot;node ID&quot;:&quot;node weight&quot;}}</code>.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>Transaction splitting, whether the primary database accepts read requests, connection pool, and overload protection can be configured only when the read/write mode of the PolarDB for MySQL cluster endpoint is set to <strong>read/write (automatic read/write splitting)</strong>.</li>
         * <li>When the read/write mode of the PolarDB for MySQL cluster endpoint is set to <strong>read-only</strong>, both <strong>Connections-based load balancing</strong> and <strong>active request-based load balancing</strong> policies are supported. Cluster endpoints in the <strong>read/write (automatic read/write splitting)</strong> pattern support only the <strong>active request-based load balancing</strong> policy.</li>
         * <li>Automatic traffic routing between row store and column store can be configured when the read/write mode of the PolarDB for MySQL cluster endpoint is set to <strong>read/write (automatic read/write splitting)</strong>, or when the read/write mode is set to <strong>read-only</strong> and the load balancing policy is set to <strong>active request-based load balancing</strong>.</li>
         * <li>Only PolarDB for MySQL supports setting the consistency level to global consistency.</li>
         * <li>If the <strong>ReadWriteMode</strong> parameter is set to <strong>ReadOnly</strong>, the consistency level can only be set to <strong>0</strong>.</li>
         * <li>You can configure the consistency level, transaction splitting, whether the primary database accepts read requests, and connection pool at the same time. Example: <code>{&quot;ConsistLevel&quot;:&quot;1&quot;,&quot;DistributedTransaction&quot;:&quot;on&quot;,&quot;ConnectionPersist&quot;:&quot;Session&quot;,&quot;MasterAcceptReads&quot;:&quot;on&quot;}</code>.</li>
         * <li>The transaction splitting configuration is restricted by the consistency level configuration. For example, if the consistency level is set to <strong>0</strong>, transaction splitting cannot be enabled. If the consistency level is set to <strong>1</strong> or <strong>2</strong>, transaction splitting can be enabled.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ConsistLevel&quot;:&quot;1&quot;,&quot;DistributedTransaction&quot;:&quot;on&quot;,&quot;MasterAcceptReads&quot;:&quot;off&quot;,&quot;ConnectionPersist&quot;: &quot;on&quot;}</p>
         */
        public Builder endpointConfig(String endpointConfig) {
            this.putQueryParameter("EndpointConfig", endpointConfig);
            this.endpointConfig = endpointConfig;
            return this;
        }

        /**
         * <p>The nodes for read traffic to be added to the destination endpoint. Separate multiple nodes with commas (,). Default value: the original nodes.</p>
         * <blockquote>
         * <ul>
         * <li>For PolarDB for MySQL, you must specify node IDs.</li>
         * <li>For PolarDB for PostgreSQL and PolarDB for PostgreSQL (Compatible with Oracle), you must specify node role names, such as <code>Writer,Reader1,Reader2</code>.</li>
         * <li>If <strong>ReadWriteMode</strong> is set to <strong>ReadOnly</strong>, you can add only one node. However, if this node fails, the endpoint may be unavailable for up to one hour. Do not use this configuration in production environments. Select at least two nodes to improve availability.</li>
         * <li>If <strong>ReadWriteMode</strong> is set to <strong>ReadWrite</strong>, you must select at least two nodes.<ul>
         * <li>For PolarDB for MySQL, you can select any two nodes. If both nodes are read-only nodes, write requests are forwarded to the primary node.</li>
         * <li>For PolarDB for PostgreSQL and PolarDB for PostgreSQL (Compatible with Oracle), the primary node must be included.</li>
         * </ul>
         * </li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>pi-**************,pi-*************</p>
         */
        public Builder nodes(String nodes) {
            this.putQueryParameter("Nodes", nodes);
            this.nodes = nodes;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The global consistency timeout policy. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: send the request to the primary node</p>
         * </li>
         * <li><p><strong>2</strong>: timeout degradation. If a global consistency read times out, the current query operation is automatically degraded to regular requests, and the client does not receive an error message.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder polarSccTimeoutAction(String polarSccTimeoutAction) {
            this.putQueryParameter("PolarSccTimeoutAction", polarSccTimeoutAction);
            this.polarSccTimeoutAction = polarSccTimeoutAction;
            return this;
        }

        /**
         * <p>The global consistency timeout period.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder polarSccWaitTimeout(String polarSccWaitTimeout) {
            this.putQueryParameter("PolarSccWaitTimeout", polarSccWaitTimeout);
            this.polarSccWaitTimeout = polarSccWaitTimeout;
            return this;
        }

        /**
         * <p>The read/write mode. Valid values:</p>
         * <ul>
         * <li><strong>ReadWrite</strong>: read/write (automatic read/write splitting)</li>
         * <li><strong>ReadOnly</strong>: read-only</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ReadWrite</p>
         */
        public Builder readWriteMode(String readWriteMode) {
            this.putQueryParameter("ReadWriteMode", readWriteMode);
            this.readWriteMode = readWriteMode;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the global consistency (high-performance mode) feature for the node. Valid values:</p>
         * <ul>
         * <li><p><strong>ON</strong>: enabled</p>
         * </li>
         * <li><p><strong>OFF</strong>: disabled</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        public Builder sccMode(String sccMode) {
            this.putQueryParameter("SccMode", sccMode);
            this.sccMode = sccMode;
            return this;
        }

        @Override
        public ModifyDBClusterEndpointRequest build() {
            return new ModifyDBClusterEndpointRequest(this);
        } 

    } 

}
