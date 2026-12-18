// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link PaiDashboard} extends {@link TeaModel}
 *
 * <p>PaiDashboard</p>
 */
public class PaiDashboard extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    private String dashboardId;

    @com.aliyun.core.annotation.NameInMap("DisplayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("EnablePublicIngest")
    private Boolean enablePublicIngest;

    @com.aliyun.core.annotation.NameInMap("FailureReason")
    private String failureReason;

    @com.aliyun.core.annotation.NameInMap("ImportAllowlist")
    private java.util.List<String> importAllowlist;

    @com.aliyun.core.annotation.NameInMap("ImportFailureReason")
    private String importFailureReason;

    @com.aliyun.core.annotation.NameInMap("ImportMountSummary")
    private PaiDashboardImportMountSummary importMountSummary;

    @com.aliyun.core.annotation.NameInMap("ImportMounts")
    private java.util.List<PaiDashboardImportMount> importMounts;

    @com.aliyun.core.annotation.NameInMap("ImportStatus")
    private String importStatus;

    @com.aliyun.core.annotation.NameInMap("NasDataSourceId")
    private String nasDataSourceId;

    @com.aliyun.core.annotation.NameInMap("NasPath")
    private String nasPath;

    @com.aliyun.core.annotation.NameInMap("NasUri")
    private String nasUri;

    @com.aliyun.core.annotation.NameInMap("PodResources")
    private PaiDashboardPodResources podResources;

    @com.aliyun.core.annotation.NameInMap("Priority")
    @com.aliyun.core.annotation.Validation(maximum = 9, minimum = 1)
    private Integer priority;

    @com.aliyun.core.annotation.NameInMap("PrivateIp")
    private String privateIp;

    @com.aliyun.core.annotation.NameInMap("PublicEipId")
    private String publicEipId;

    @com.aliyun.core.annotation.NameInMap("PublicGatewayId")
    private String publicGatewayId;

    @com.aliyun.core.annotation.NameInMap("PublicGatewayType")
    private String publicGatewayType;

    @com.aliyun.core.annotation.NameInMap("PublicIngestEndpoint")
    private String publicIngestEndpoint;

    @com.aliyun.core.annotation.NameInMap("PublicIngestPort")
    private Integer publicIngestPort;

    @com.aliyun.core.annotation.NameInMap("PublicIngestReason")
    private String publicIngestReason;

    @com.aliyun.core.annotation.NameInMap("PublicIngestStatus")
    private String publicIngestStatus;

    @com.aliyun.core.annotation.NameInMap("PublicIngestUrl")
    private String publicIngestUrl;

    @com.aliyun.core.annotation.NameInMap("PublicPort")
    private Integer publicPort;

    @com.aliyun.core.annotation.NameInMap("QuotaId")
    private String quotaId;

    @com.aliyun.core.annotation.NameInMap("Revision")
    private Long revision;

    @com.aliyun.core.annotation.NameInMap("SdkPort")
    private Integer sdkPort;

    @com.aliyun.core.annotation.NameInMap("SdkServiceName")
    private String sdkServiceName;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    private String securityGroupId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.NameInMap("VpcDomainIngestUrl")
    private String vpcDomainIngestUrl;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("VpcIngestUrl")
    private String vpcIngestUrl;

    @com.aliyun.core.annotation.NameInMap("WebPort")
    private Integer webPort;

    @com.aliyun.core.annotation.NameInMap("WebUrl")
    private String webUrl;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private PaiDashboard(Builder builder) {
        this.dashboardId = builder.dashboardId;
        this.displayName = builder.displayName;
        this.enablePublicIngest = builder.enablePublicIngest;
        this.failureReason = builder.failureReason;
        this.importAllowlist = builder.importAllowlist;
        this.importFailureReason = builder.importFailureReason;
        this.importMountSummary = builder.importMountSummary;
        this.importMounts = builder.importMounts;
        this.importStatus = builder.importStatus;
        this.nasDataSourceId = builder.nasDataSourceId;
        this.nasPath = builder.nasPath;
        this.nasUri = builder.nasUri;
        this.podResources = builder.podResources;
        this.priority = builder.priority;
        this.privateIp = builder.privateIp;
        this.publicEipId = builder.publicEipId;
        this.publicGatewayId = builder.publicGatewayId;
        this.publicGatewayType = builder.publicGatewayType;
        this.publicIngestEndpoint = builder.publicIngestEndpoint;
        this.publicIngestPort = builder.publicIngestPort;
        this.publicIngestReason = builder.publicIngestReason;
        this.publicIngestStatus = builder.publicIngestStatus;
        this.publicIngestUrl = builder.publicIngestUrl;
        this.publicPort = builder.publicPort;
        this.quotaId = builder.quotaId;
        this.revision = builder.revision;
        this.sdkPort = builder.sdkPort;
        this.sdkServiceName = builder.sdkServiceName;
        this.securityGroupId = builder.securityGroupId;
        this.status = builder.status;
        this.vSwitchId = builder.vSwitchId;
        this.vpcDomainIngestUrl = builder.vpcDomainIngestUrl;
        this.vpcId = builder.vpcId;
        this.vpcIngestUrl = builder.vpcIngestUrl;
        this.webPort = builder.webPort;
        this.webUrl = builder.webUrl;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PaiDashboard create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dashboardId
     */
    public String getDashboardId() {
        return this.dashboardId;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return enablePublicIngest
     */
    public Boolean getEnablePublicIngest() {
        return this.enablePublicIngest;
    }

    /**
     * @return failureReason
     */
    public String getFailureReason() {
        return this.failureReason;
    }

    /**
     * @return importAllowlist
     */
    public java.util.List<String> getImportAllowlist() {
        return this.importAllowlist;
    }

    /**
     * @return importFailureReason
     */
    public String getImportFailureReason() {
        return this.importFailureReason;
    }

    /**
     * @return importMountSummary
     */
    public PaiDashboardImportMountSummary getImportMountSummary() {
        return this.importMountSummary;
    }

    /**
     * @return importMounts
     */
    public java.util.List<PaiDashboardImportMount> getImportMounts() {
        return this.importMounts;
    }

    /**
     * @return importStatus
     */
    public String getImportStatus() {
        return this.importStatus;
    }

    /**
     * @return nasDataSourceId
     */
    public String getNasDataSourceId() {
        return this.nasDataSourceId;
    }

    /**
     * @return nasPath
     */
    public String getNasPath() {
        return this.nasPath;
    }

    /**
     * @return nasUri
     */
    public String getNasUri() {
        return this.nasUri;
    }

    /**
     * @return podResources
     */
    public PaiDashboardPodResources getPodResources() {
        return this.podResources;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return privateIp
     */
    public String getPrivateIp() {
        return this.privateIp;
    }

    /**
     * @return publicEipId
     */
    public String getPublicEipId() {
        return this.publicEipId;
    }

    /**
     * @return publicGatewayId
     */
    public String getPublicGatewayId() {
        return this.publicGatewayId;
    }

    /**
     * @return publicGatewayType
     */
    public String getPublicGatewayType() {
        return this.publicGatewayType;
    }

    /**
     * @return publicIngestEndpoint
     */
    public String getPublicIngestEndpoint() {
        return this.publicIngestEndpoint;
    }

    /**
     * @return publicIngestPort
     */
    public Integer getPublicIngestPort() {
        return this.publicIngestPort;
    }

    /**
     * @return publicIngestReason
     */
    public String getPublicIngestReason() {
        return this.publicIngestReason;
    }

    /**
     * @return publicIngestStatus
     */
    public String getPublicIngestStatus() {
        return this.publicIngestStatus;
    }

    /**
     * @return publicIngestUrl
     */
    public String getPublicIngestUrl() {
        return this.publicIngestUrl;
    }

    /**
     * @return publicPort
     */
    public Integer getPublicPort() {
        return this.publicPort;
    }

    /**
     * @return quotaId
     */
    public String getQuotaId() {
        return this.quotaId;
    }

    /**
     * @return revision
     */
    public Long getRevision() {
        return this.revision;
    }

    /**
     * @return sdkPort
     */
    public Integer getSdkPort() {
        return this.sdkPort;
    }

    /**
     * @return sdkServiceName
     */
    public String getSdkServiceName() {
        return this.sdkServiceName;
    }

    /**
     * @return securityGroupId
     */
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return vpcDomainIngestUrl
     */
    public String getVpcDomainIngestUrl() {
        return this.vpcDomainIngestUrl;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return vpcIngestUrl
     */
    public String getVpcIngestUrl() {
        return this.vpcIngestUrl;
    }

    /**
     * @return webPort
     */
    public Integer getWebPort() {
        return this.webPort;
    }

    /**
     * @return webUrl
     */
    public String getWebUrl() {
        return this.webUrl;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private String dashboardId; 
        private String displayName; 
        private Boolean enablePublicIngest; 
        private String failureReason; 
        private java.util.List<String> importAllowlist; 
        private String importFailureReason; 
        private PaiDashboardImportMountSummary importMountSummary; 
        private java.util.List<PaiDashboardImportMount> importMounts; 
        private String importStatus; 
        private String nasDataSourceId; 
        private String nasPath; 
        private String nasUri; 
        private PaiDashboardPodResources podResources; 
        private Integer priority; 
        private String privateIp; 
        private String publicEipId; 
        private String publicGatewayId; 
        private String publicGatewayType; 
        private String publicIngestEndpoint; 
        private Integer publicIngestPort; 
        private String publicIngestReason; 
        private String publicIngestStatus; 
        private String publicIngestUrl; 
        private Integer publicPort; 
        private String quotaId; 
        private Long revision; 
        private Integer sdkPort; 
        private String sdkServiceName; 
        private String securityGroupId; 
        private String status; 
        private String vSwitchId; 
        private String vpcDomainIngestUrl; 
        private String vpcId; 
        private String vpcIngestUrl; 
        private Integer webPort; 
        private String webUrl; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(PaiDashboard model) {
            this.dashboardId = model.dashboardId;
            this.displayName = model.displayName;
            this.enablePublicIngest = model.enablePublicIngest;
            this.failureReason = model.failureReason;
            this.importAllowlist = model.importAllowlist;
            this.importFailureReason = model.importFailureReason;
            this.importMountSummary = model.importMountSummary;
            this.importMounts = model.importMounts;
            this.importStatus = model.importStatus;
            this.nasDataSourceId = model.nasDataSourceId;
            this.nasPath = model.nasPath;
            this.nasUri = model.nasUri;
            this.podResources = model.podResources;
            this.priority = model.priority;
            this.privateIp = model.privateIp;
            this.publicEipId = model.publicEipId;
            this.publicGatewayId = model.publicGatewayId;
            this.publicGatewayType = model.publicGatewayType;
            this.publicIngestEndpoint = model.publicIngestEndpoint;
            this.publicIngestPort = model.publicIngestPort;
            this.publicIngestReason = model.publicIngestReason;
            this.publicIngestStatus = model.publicIngestStatus;
            this.publicIngestUrl = model.publicIngestUrl;
            this.publicPort = model.publicPort;
            this.quotaId = model.quotaId;
            this.revision = model.revision;
            this.sdkPort = model.sdkPort;
            this.sdkServiceName = model.sdkServiceName;
            this.securityGroupId = model.securityGroupId;
            this.status = model.status;
            this.vSwitchId = model.vSwitchId;
            this.vpcDomainIngestUrl = model.vpcDomainIngestUrl;
            this.vpcId = model.vpcId;
            this.vpcIngestUrl = model.vpcIngestUrl;
            this.webPort = model.webPort;
            this.webUrl = model.webUrl;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>The ID of the managed Dashboard instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pdb0123456789abc</p>
         */
        public Builder dashboardId(String dashboardId) {
            this.dashboardId = dashboardId;
            return this;
        }

        /**
         * <p>The user-specified name of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>training-dashboard</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>Specifies whether to request enabling public network write access. This does not mean that the public network endpoint is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enablePublicIngest(Boolean enablePublicIngest) {
            this.enablePublicIngest = enablePublicIngest;
            return this;
        }

        /**
         * <p>The reason for the instance operation or resource preparation failure. This is returned only when a failure occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>Insufficient quota</p>
         */
        public Builder failureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        /**
         * <p>The server-side import path whitelist. Whitelist details are returned only by GetPaiDashboard. An empty array disables path import.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/mnt/imports/a1b2c3d4e5f6/experiments/2026&quot;]</p>
         */
        public Builder importAllowlist(java.util.List<String> importAllowlist) {
            this.importAllowlist = importAllowlist;
            return this;
        }

        /**
         * <p>The reason why the import configuration is incomplete or rolled back.</p>
         * 
         * <strong>example:</strong>
         * <p>The imported dataset version is not published yet.</p>
         */
        public Builder importFailureReason(String importFailureReason) {
            this.importFailureReason = importFailureReason;
            return this;
        }

        /**
         * <p>The import mount summary, including the count, storage type, and publish status.</p>
         */
        public Builder importMountSummary(PaiDashboardImportMountSummary importMountSummary) {
            this.importMountSummary = importMountSummary;
            return this;
        }

        /**
         * <p>The read-only mounts and container paths. Mount details are returned only by GetPaiDashboard.</p>
         */
        public Builder importMounts(java.util.List<PaiDashboardImportMount> importMounts) {
            this.importMounts = importMounts;
            return this;
        }

        /**
         * <p>The import configuration status. A value of Published indicates that the configuration has been published to the workload.</p>
         * 
         * <strong>example:</strong>
         * <p>Published</p>
         */
        public Builder importStatus(String importStatus) {
            this.importStatus = importStatus;
            return this;
        }

        /**
         * <p>The ID of the NAS data source used for persistence in the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>d-nasexample</p>
         */
        public Builder nasDataSourceId(String nasDataSourceId) {
            this.nasDataSourceId = nasDataSourceId;
            return this;
        }

        /**
         * <p>The absolute subdirectory in NAS dedicated to the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>/dashboards/training-dashboard</p>
         */
        public Builder nasPath(String nasPath) {
            this.nasPath = nasPath;
            return this;
        }

        /**
         * <p>The direct mount URI for the home directory. This is returned by GetPaiDashboard when URI direct mounting is used.</p>
         * 
         * <strong>example:</strong>
         * <p>nas://0b7974854d.cn-hangzhou/training/</p>
         */
        public Builder nasUri(String nasUri) {
            this.nasUri = nasUri;
            return this;
        }

        /**
         * <p>The resource configuration for a single pod.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Cpu&quot;:2,&quot;MemoryGiB&quot;:4,&quot;Gpu&quot;:0}</p>
         */
        public Builder podResources(PaiDashboardPodResources podResources) {
            this.podResources = podResources;
            return this;
        }

        /**
         * <p>The quota queue priority of the Dashboard. Valid values: 1 to 9. Default value: 9.</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
            return this;
        }

        /**
         * <p>The private IP address of the current instance in the user VPC. This may change when the pod is rebuilt.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        public Builder privateIp(String privateIp) {
            this.privateIp = privateIp;
            return this;
        }

        /**
         * <p>The ID of the elastic IP address (EIP) in NAT mode.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-bp1example</p>
         */
        public Builder publicEipId(String publicEipId) {
            this.publicEipId = publicEipId;
            return this;
        }

        /**
         * <p>The ID of the configured NAT gateway or public NLB.</p>
         * 
         * <strong>example:</strong>
         * <p>ngw-bp1example</p>
         */
        public Builder publicGatewayId(String publicGatewayId) {
            this.publicGatewayId = publicGatewayId;
            return this;
        }

        /**
         * <p>The public network access method, which can be NAT or NLB. Default value: NLB.</p>
         * 
         * <strong>example:</strong>
         * <p>NAT</p>
         */
        public Builder publicGatewayType(String publicGatewayType) {
            this.publicGatewayType = publicGatewayType;
            return this;
        }

        /**
         * <p>The verified public network forwarding endpoint, which can be the public IP address of the NAT gateway or the NLB domain name. This is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>sdk.example.com</p>
         */
        public Builder publicIngestEndpoint(String publicIngestEndpoint) {
            this.publicIngestEndpoint = publicIngestEndpoint;
            return this;
        }

        /**
         * <p>The effective public network access port, including the automatically allocated port.</p>
         * 
         * <strong>example:</strong>
         * <p>32097</p>
         */
        public Builder publicIngestPort(Integer publicIngestPort) {
            this.publicIngestPort = publicIngestPort;
            return this;
        }

        /**
         * <p>The supplementary description of the public network write status, which can be used to troubleshoot the cause of the not-ready state.</p>
         * 
         * <strong>example:</strong>
         * <p>Listener is being prepared</p>
         */
        public Builder publicIngestReason(String publicIngestReason) {
            this.publicIngestReason = publicIngestReason;
            return this;
        }

        /**
         * <p>The public network write status. Valid values: Disabled, Pending, Invalid, and Ready.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        public Builder publicIngestStatus(String publicIngestStatus) {
            this.publicIngestStatus = publicIngestStatus;
            return this;
        }

        /**
         * <p>The full HTTPS URL for public network access. This is returned only when the public network listener, certificate, source restrictions, and routing are all ready.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sdk.example.com:32097/">https://sdk.example.com:32097/</a></p>
         */
        public Builder publicIngestUrl(String publicIngestUrl) {
            this.publicIngestUrl = publicIngestUrl;
            return this;
        }

        /**
         * <p>The requested public port in the configuration. A value of 0 indicates automatic allocation.</p>
         * 
         * <strong>example:</strong>
         * <p>32097</p>
         */
        public Builder publicPort(Integer publicPort) {
            this.publicPort = publicPort;
            return this;
        }

        /**
         * <p>The ID of the quota used by the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>quota-example01</p>
         */
        public Builder quotaId(String quotaId) {
            this.quotaId = quotaId;
            return this;
        }

        /**
         * <p>The configuration version of the instance. Obtain the latest value from the details before writing.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>The listening port of the Dashboard SDK container. Default value: 8197.</p>
         * 
         * <strong>example:</strong>
         * <p>8197</p>
         */
        public Builder sdkPort(Integer sdkPort) {
            this.sdkPort = sdkPort;
            return this;
        }

        /**
         * <p>The SDK service name. Default value: Dashboard SDK.</p>
         * 
         * <strong>example:</strong>
         * <p>Dashboard SDK</p>
         */
        public Builder sdkServiceName(String sdkServiceName) {
            this.sdkServiceName = sdkServiceName;
            return this;
        }

        /**
         * <p>The ID of the security group used by the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1example</p>
         */
        public Builder securityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>The current lifecycle status of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The ID of the vSwitch used by the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1example</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The private DNS write URL for the Dashboard SDK. This is returned when the instance is running and the private DNS is ready, allowing SDKs in the user VPC to write data.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://pdb0123456789abc-sdk.pai.internal:8197">http://pdb0123456789abc-sdk.pai.internal:8197</a></p>
         */
        public Builder vpcDomainIngestUrl(String vpcDomainIngestUrl) {
            this.vpcDomainIngestUrl = vpcDomainIngestUrl;
            return this;
        }

        /**
         * <p>The ID of the virtual private cloud (VPC) to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1example</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The full HTTPS URL for VPC SDK write access.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sdk-internal.example.com/">https://sdk-internal.example.com/</a></p>
         */
        public Builder vpcIngestUrl(String vpcIngestUrl) {
            this.vpcIngestUrl = vpcIngestUrl;
            return this;
        }

        /**
         * <p>The backend port of the PAI web proxy, which is not exposed to training clients.</p>
         * 
         * <strong>example:</strong>
         * <p>8196</p>
         */
        public Builder webPort(Integer webPort) {
            this.webPort = webPort;
            return this;
        }

        /**
         * <p>The web URL that requires PAI logon and workspace authorization.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dashboard.example.com/">https://dashboard.example.com/</a></p>
         */
        public Builder webUrl(String webUrl) {
            this.webUrl = webUrl;
            return this;
        }

        /**
         * <p>The ID of the workspace to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public PaiDashboard build() {
            return new PaiDashboard(this);
        } 

    } 

}
