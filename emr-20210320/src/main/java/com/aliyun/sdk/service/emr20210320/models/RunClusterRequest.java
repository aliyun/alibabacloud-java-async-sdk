// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link RunClusterRequest} extends {@link RequestModel}
 *
 * <p>RunClusterRequest</p>
 */
public class RunClusterRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ApplicationConfigs")
    private java.util.List<ApplicationConfig> applicationConfigs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Applications")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Application> applications;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BootstrapScripts")
    private java.util.List<Script> bootstrapScripts;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClusterName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClusterType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DeletionProtection")
    private Boolean deletionProtection;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DeployMode")
    private String deployMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NodeAttributes")
    private NodeAttributes nodeAttributes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NodeGroups")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<NodeGroupConfig> nodeGroups;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PaymentType")
    private String paymentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Promotions")
    private java.util.List<Promotion> promotions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReleaseVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String releaseVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecurityMode")
    private String securityMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SubscriptionConfig")
    private SubscriptionConfig subscriptionConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<Tag> tags;

    private RunClusterRequest(Builder builder) {
        super(builder);
        this.applicationConfigs = builder.applicationConfigs;
        this.applications = builder.applications;
        this.bootstrapScripts = builder.bootstrapScripts;
        this.clientToken = builder.clientToken;
        this.clusterName = builder.clusterName;
        this.clusterType = builder.clusterType;
        this.deletionProtection = builder.deletionProtection;
        this.deployMode = builder.deployMode;
        this.description = builder.description;
        this.nodeAttributes = builder.nodeAttributes;
        this.nodeGroups = builder.nodeGroups;
        this.paymentType = builder.paymentType;
        this.promotions = builder.promotions;
        this.regionId = builder.regionId;
        this.releaseVersion = builder.releaseVersion;
        this.resourceGroupId = builder.resourceGroupId;
        this.securityMode = builder.securityMode;
        this.subscriptionConfig = builder.subscriptionConfig;
        this.tags = builder.tags;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunClusterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationConfigs
     */
    public java.util.List<ApplicationConfig> getApplicationConfigs() {
        return this.applicationConfigs;
    }

    /**
     * @return applications
     */
    public java.util.List<Application> getApplications() {
        return this.applications;
    }

    /**
     * @return bootstrapScripts
     */
    public java.util.List<Script> getBootstrapScripts() {
        return this.bootstrapScripts;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return clusterName
     */
    public String getClusterName() {
        return this.clusterName;
    }

    /**
     * @return clusterType
     */
    public String getClusterType() {
        return this.clusterType;
    }

    /**
     * @return deletionProtection
     */
    public Boolean getDeletionProtection() {
        return this.deletionProtection;
    }

    /**
     * @return deployMode
     */
    public String getDeployMode() {
        return this.deployMode;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return nodeAttributes
     */
    public NodeAttributes getNodeAttributes() {
        return this.nodeAttributes;
    }

    /**
     * @return nodeGroups
     */
    public java.util.List<NodeGroupConfig> getNodeGroups() {
        return this.nodeGroups;
    }

    /**
     * @return paymentType
     */
    public String getPaymentType() {
        return this.paymentType;
    }

    /**
     * @return promotions
     */
    public java.util.List<Promotion> getPromotions() {
        return this.promotions;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return releaseVersion
     */
    public String getReleaseVersion() {
        return this.releaseVersion;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return securityMode
     */
    public String getSecurityMode() {
        return this.securityMode;
    }

    /**
     * @return subscriptionConfig
     */
    public SubscriptionConfig getSubscriptionConfig() {
        return this.subscriptionConfig;
    }

    /**
     * @return tags
     */
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public static final class Builder extends Request.Builder<RunClusterRequest, Builder> {
        private java.util.List<ApplicationConfig> applicationConfigs; 
        private java.util.List<Application> applications; 
        private java.util.List<Script> bootstrapScripts; 
        private String clientToken; 
        private String clusterName; 
        private String clusterType; 
        private Boolean deletionProtection; 
        private String deployMode; 
        private String description; 
        private NodeAttributes nodeAttributes; 
        private java.util.List<NodeGroupConfig> nodeGroups; 
        private String paymentType; 
        private java.util.List<Promotion> promotions; 
        private String regionId; 
        private String releaseVersion; 
        private String resourceGroupId; 
        private String securityMode; 
        private SubscriptionConfig subscriptionConfig; 
        private java.util.List<Tag> tags; 

        private Builder() {
            super();
        } 

        private Builder(RunClusterRequest request) {
            super(request);
            this.applicationConfigs = request.applicationConfigs;
            this.applications = request.applications;
            this.bootstrapScripts = request.bootstrapScripts;
            this.clientToken = request.clientToken;
            this.clusterName = request.clusterName;
            this.clusterType = request.clusterType;
            this.deletionProtection = request.deletionProtection;
            this.deployMode = request.deployMode;
            this.description = request.description;
            this.nodeAttributes = request.nodeAttributes;
            this.nodeGroups = request.nodeGroups;
            this.paymentType = request.paymentType;
            this.promotions = request.promotions;
            this.regionId = request.regionId;
            this.releaseVersion = request.releaseVersion;
            this.resourceGroupId = request.resourceGroupId;
            this.securityMode = request.securityMode;
            this.subscriptionConfig = request.subscriptionConfig;
            this.tags = request.tags;
        } 

        /**
         * <p>The application configurations. The array element count N ranges from 1 to 1000.</p>
         */
        public Builder applicationConfigs(java.util.List<ApplicationConfig> applicationConfigs) {
            String applicationConfigsShrink = shrink(applicationConfigs, "ApplicationConfigs", "json");
            this.putBodyParameter("ApplicationConfigs", applicationConfigsShrink);
            this.applicationConfigs = applicationConfigs;
            return this;
        }

        /**
         * <p>The list of applications. The array element count N ranges from 1 to 100.</p>
         * <p>This parameter is required.</p>
         */
        public Builder applications(java.util.List<Application> applications) {
            String applicationsShrink = shrink(applications, "Applications", "json");
            this.putBodyParameter("Applications", applicationsShrink);
            this.applications = applications;
            return this;
        }

        /**
         * <p>The bootstrap script array. The array element count N ranges from 1 to 10.</p>
         */
        public Builder bootstrapScripts(java.util.List<Script> bootstrapScripts) {
            String bootstrapScriptsShrink = shrink(bootstrapScripts, "BootstrapScripts", "json");
            this.putBodyParameter("BootstrapScripts", bootstrapScriptsShrink);
            this.bootstrapScripts = bootstrapScripts;
            return this;
        }

        /**
         * <p>The client token for idempotence. Calls with the same client token return the same result, and a maximum of one cluster is created for the same client token.</p>
         * 
         * <strong>example:</strong>
         * <p>A7D960FA-6DBA-5E07-8746-A63E3E4D****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The cluster name. The name must be 1 to 128 characters in length. It must start with a letter or a Chinese character and cannot start with http:// or https://. It can contain Chinese characters, English letters, digits, colons (:), underscores (_), periods (.), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>emrtest</p>
         */
        public Builder clusterName(String clusterName) {
            this.putBodyParameter("ClusterName", clusterName);
            this.clusterName = clusterName;
            return this;
        }

        /**
         * <p>The cluster type. Valid values:</p>
         * <ul>
         * <li>DATALAKE: new data lake</li>
         * <li>OLAP: data analytics</li>
         * <li>DATAFLOW: real-time data streaming</li>
         * <li>DATASERVING: data serving</li>
         * <li>CUSTOM: custom colocation cluster</li>
         * <li>HADOOP: legacy data lake (deprecated, use the new data lake)</li>
         * </ul>
         * <p>If you create an EMR cluster for the first time after 17:00 on December 19, 2022 (UTC+8), you cannot select the HADOOP, DATA_SCIENCE, PRESTO, or ZOOKEEPER cluster type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DATALAKE</p>
         */
        public Builder clusterType(String clusterType) {
            this.putBodyParameter("ClusterType", clusterType);
            this.clusterType = clusterType;
            return this;
        }

        /**
         * <p>Specifies whether to enable deletion protection for the cluster. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder deletionProtection(Boolean deletionProtection) {
            this.putBodyParameter("DeletionProtection", deletionProtection);
            this.deletionProtection = deletionProtection;
            return this;
        }

        /**
         * <p>The application deployment mode in the cluster. Valid values:</p>
         * <ul>
         * <li>NORMAL (default): Non-high-availability deployment. The cluster has one master node.</li>
         * <li>HA: High-availability deployment. High-availability deployment requires at least three master nodes.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HA</p>
         */
        public Builder deployMode(String deployMode) {
            this.putBodyParameter("DeployMode", deployMode);
            this.deployMode = deployMode;
            return this;
        }

        /**
         * <p>The cluster description.</p>
         * 
         * <strong>example:</strong>
         * <p>Emr cluster for ETL</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The node attributes. This parameter specifies the basic attributes of all ECS nodes in the cluster.</p>
         */
        public Builder nodeAttributes(NodeAttributes nodeAttributes) {
            String nodeAttributesShrink = shrink(nodeAttributes, "NodeAttributes", "json");
            this.putBodyParameter("NodeAttributes", nodeAttributesShrink);
            this.nodeAttributes = nodeAttributes;
            return this;
        }

        /**
         * <p>The node group configuration array. The array element count N ranges from 1 to 100.</p>
         * <p>This parameter is required.</p>
         */
        public Builder nodeGroups(java.util.List<NodeGroupConfig> nodeGroups) {
            String nodeGroupsShrink = shrink(nodeGroups, "NodeGroups", "json");
            this.putBodyParameter("NodeGroups", nodeGroupsShrink);
            this.nodeGroups = nodeGroups;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>PayAsYouGo: pay-as-you-go</li>
         * <li>Subscription: subscription</li>
         * </ul>
         * <p>Default value: PayAsYouGo.</p>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        public Builder paymentType(String paymentType) {
            this.putBodyParameter("PaymentType", paymentType);
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>The list of coupons. The array element count N ranges from 1 to 100.</p>
         */
        public Builder promotions(java.util.List<Promotion> promotions) {
            String promotionsShrink = shrink(promotions, "Promotions", "json");
            this.putQueryParameter("Promotions", promotionsShrink);
            this.promotions = promotions;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The EMR release version. You can view the EMR release versions on the EMR cluster buy page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>EMR-5.16.0</p>
         */
        public Builder releaseVersion(String releaseVersion) {
            this.putBodyParameter("ReleaseVersion", releaseVersion);
            this.releaseVersion = releaseVersion;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzabjyop****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putBodyParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The Kerberos security mode of the cluster. Valid values:</p>
         * <ul>
         * <li>NORMAL (default): Normal mode. Safe mode is not enabled.</li>
         * <li>KERBEROS: Safe mode. Safe mode is enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        public Builder securityMode(String securityMode) {
            this.putBodyParameter("SecurityMode", securityMode);
            this.securityMode = securityMode;
            return this;
        }

        /**
         * <p>The subscription configuration. This parameter is required when PaymentType is set to Subscription.</p>
         */
        public Builder subscriptionConfig(SubscriptionConfig subscriptionConfig) {
            String subscriptionConfigShrink = shrink(subscriptionConfig, "SubscriptionConfig", "json");
            this.putBodyParameter("SubscriptionConfig", subscriptionConfigShrink);
            this.subscriptionConfig = subscriptionConfig;
            return this;
        }

        /**
         * <p>The tags. Valid values of N: 0 to 20.</p>
         */
        public Builder tags(java.util.List<Tag> tags) {
            String tagsShrink = shrink(tags, "Tags", "json");
            this.putBodyParameter("Tags", tagsShrink);
            this.tags = tags;
            return this;
        }

        @Override
        public RunClusterRequest build() {
            return new RunClusterRequest(this);
        } 

    } 

}
