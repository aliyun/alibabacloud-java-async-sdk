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
    @com.aliyun.core.annotation.NameInMap("CreationTime")
    private String creationTime;

    @com.aliyun.core.annotation.NameInMap("CreatorId")
    private String creatorId;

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

    @com.aliyun.core.annotation.NameInMap("ModifiedTime")
    private String modifiedTime;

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
        this.creationTime = builder.creationTime;
        this.creatorId = builder.creatorId;
        this.dashboardId = builder.dashboardId;
        this.displayName = builder.displayName;
        this.enablePublicIngest = builder.enablePublicIngest;
        this.failureReason = builder.failureReason;
        this.importAllowlist = builder.importAllowlist;
        this.importFailureReason = builder.importFailureReason;
        this.importMountSummary = builder.importMountSummary;
        this.importMounts = builder.importMounts;
        this.importStatus = builder.importStatus;
        this.modifiedTime = builder.modifiedTime;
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
     * @return creationTime
     */
    public String getCreationTime() {
        return this.creationTime;
    }

    /**
     * @return creatorId
     */
    public String getCreatorId() {
        return this.creatorId;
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
     * @return modifiedTime
     */
    public String getModifiedTime() {
        return this.modifiedTime;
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
        private String creationTime; 
        private String creatorId; 
        private String dashboardId; 
        private String displayName; 
        private Boolean enablePublicIngest; 
        private String failureReason; 
        private java.util.List<String> importAllowlist; 
        private String importFailureReason; 
        private PaiDashboardImportMountSummary importMountSummary; 
        private java.util.List<PaiDashboardImportMount> importMounts; 
        private String importStatus; 
        private String modifiedTime; 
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
            this.creationTime = model.creationTime;
            this.creatorId = model.creatorId;
            this.dashboardId = model.dashboardId;
            this.displayName = model.displayName;
            this.enablePublicIngest = model.enablePublicIngest;
            this.failureReason = model.failureReason;
            this.importAllowlist = model.importAllowlist;
            this.importFailureReason = model.importFailureReason;
            this.importMountSummary = model.importMountSummary;
            this.importMounts = model.importMounts;
            this.importStatus = model.importStatus;
            this.modifiedTime = model.modifiedTime;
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
         * <p>实例创建时间，采用 RFC 3339 格式</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder creationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }

        /**
         * <p>实例创建人的用户 ID</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        public Builder creatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }

        /**
         * <p>托管 Dashboard 实例 ID</p>
         * 
         * <strong>example:</strong>
         * <p>pdb0123456789abc</p>
         */
        public Builder dashboardId(String dashboardId) {
            this.dashboardId = dashboardId;
            return this;
        }

        /**
         * <p>用户指定的实例名称</p>
         * 
         * <strong>example:</strong>
         * <p>training-dashboard</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>是否申请开启公网写入；不等同于公网入口已就绪</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enablePublicIngest(Boolean enablePublicIngest) {
            this.enablePublicIngest = enablePublicIngest;
            return this;
        }

        /**
         * <p>实例操作或资源准备失败的原因，有失败时返回</p>
         * 
         * <strong>example:</strong>
         * <p>Insufficient quota</p>
         */
        public Builder failureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        /**
         * <p>仅 GetPaiDashboard 返回白名单明细。空数组关闭路径导入。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/mnt/imports/a1b2c3d4e5f6/experiments/2026&quot;]</p>
         */
        public Builder importAllowlist(java.util.List<String> importAllowlist) {
            this.importAllowlist = importAllowlist;
            return this;
        }

        /**
         * ImportFailureReason.
         */
        public Builder importFailureReason(String importFailureReason) {
            this.importFailureReason = importFailureReason;
            return this;
        }

        /**
         * <p>包含数量、存储类型和发布状态。</p>
         */
        public Builder importMountSummary(PaiDashboardImportMountSummary importMountSummary) {
            this.importMountSummary = importMountSummary;
            return this;
        }

        /**
         * <p>仅 GetPaiDashboard 返回挂载明细。</p>
         */
        public Builder importMounts(java.util.List<PaiDashboardImportMount> importMounts) {
            this.importMounts = importMounts;
            return this;
        }

        /**
         * <p>Published 表示配置已向工作负载发布。</p>
         * 
         * <strong>example:</strong>
         * <p>Published</p>
         */
        public Builder importStatus(String importStatus) {
            this.importStatus = importStatus;
            return this;
        }

        /**
         * <p>列表中的实例记录更新时间，采用 RFC 3339 格式</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21T00:00:00Z</p>
         */
        public Builder modifiedTime(String modifiedTime) {
            this.modifiedTime = modifiedTime;
            return this;
        }

        /**
         * <p>工作空间内用于持久化的 NAS 数据源 ID</p>
         * 
         * <strong>example:</strong>
         * <p>d-nasexample</p>
         */
        public Builder nasDataSourceId(String nasDataSourceId) {
            this.nasDataSourceId = nasDataSourceId;
            return this;
        }

        /**
         * <p>NAS 内专供该实例使用的绝对子目录</p>
         * 
         * <strong>example:</strong>
         * <p>/dashboards/training-dashboard</p>
         */
        public Builder nasPath(String nasPath) {
            this.nasPath = nasPath;
            return this;
        }

        /**
         * <p>主目录使用 URI 直挂时，由 GetPaiDashboard 返回。</p>
         * 
         * <strong>example:</strong>
         * <p>nas://0b7974854d.cn-hangzhou/training/</p>
         */
        public Builder nasUri(String nasUri) {
            this.nasUri = nasUri;
            return this;
        }

        /**
         * <p>单个 Pod 的资源配置</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Cpu&quot;:2,&quot;MemoryGiB&quot;:4,&quot;Gpu&quot;:0}</p>
         */
        public Builder podResources(PaiDashboardPodResources podResources) {
            this.podResources = podResources;
            return this;
        }

        /**
         * <p>Dashboard 的 Quota 队列优先级，取值 1–9。未设置的实例使用 9。</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
            return this;
        }

        /**
         * <p>当前实例用户 VPC 网卡 IP，可随 Pod 重建变化</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        public Builder privateIp(String privateIp) {
            this.privateIp = privateIp;
            return this;
        }

        /**
         * <p>NAT 模式下的弹性公网 IP ID</p>
         * 
         * <strong>example:</strong>
         * <p>eip-bp1example</p>
         */
        public Builder publicEipId(String publicEipId) {
            this.publicEipId = publicEipId;
            return this;
        }

        /**
         * <p>配置的 NAT 网关或公网 NLB ID</p>
         * 
         * <strong>example:</strong>
         * <p>ngw-bp1example</p>
         */
        public Builder publicGatewayId(String publicGatewayId) {
            this.publicGatewayId = publicGatewayId;
            return this;
        }

        /**
         * <p>公网接入方式 NAT 或 NLB，未配置时默认为 NLB</p>
         * 
         * <strong>example:</strong>
         * <p>NAT</p>
         */
        public Builder publicGatewayType(String publicGatewayType) {
            this.publicGatewayType = publicGatewayType;
            return this;
        }

        /**
         * <p>已验证的公网转发地址：NAT 公网 IP 或 NLB 域名，供排查使用</p>
         * 
         * <strong>example:</strong>
         * <p>sdk.example.com</p>
         */
        public Builder publicIngestEndpoint(String publicIngestEndpoint) {
            this.publicIngestEndpoint = publicIngestEndpoint;
            return this;
        }

        /**
         * <p>已生效的实际公网访问端口，包含自动分配结果</p>
         * 
         * <strong>example:</strong>
         * <p>32097</p>
         */
        public Builder publicIngestPort(Integer publicIngestPort) {
            this.publicIngestPort = publicIngestPort;
            return this;
        }

        /**
         * <p>公网写入状态的补充说明，可用于定位未就绪原因</p>
         * 
         * <strong>example:</strong>
         * <p>Listener is being prepared</p>
         */
        public Builder publicIngestReason(String publicIngestReason) {
            this.publicIngestReason = publicIngestReason;
            return this;
        }

        /**
         * <p>公网写入状态：Disabled、Pending、Invalid 或 Ready</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        public Builder publicIngestStatus(String publicIngestStatus) {
            this.publicIngestStatus = publicIngestStatus;
            return this;
        }

        /**
         * <p>仅当公网监听、证书、来源限制和路由均就绪时返回完整 HTTPS 地址</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sdk.example.com:32097/">https://sdk.example.com:32097/</a></p>
         */
        public Builder publicIngestUrl(String publicIngestUrl) {
            this.publicIngestUrl = publicIngestUrl;
            return this;
        }

        /**
         * <p>配置中要求的公网端口，0 表示自动分配</p>
         * 
         * <strong>example:</strong>
         * <p>32097</p>
         */
        public Builder publicPort(Integer publicPort) {
            this.publicPort = publicPort;
            return this;
        }

        /**
         * <p>实例使用的 quota ID</p>
         * 
         * <strong>example:</strong>
         * <p>quota-example01</p>
         */
        public Builder quotaId(String quotaId) {
            this.quotaId = quotaId;
            return this;
        }

        /**
         * <p>实例配置版本，写入前从详情获取最新值</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>Dashboard SDK 容器监听端口，默认 8197</p>
         * 
         * <strong>example:</strong>
         * <p>8197</p>
         */
        public Builder sdkPort(Integer sdkPort) {
            this.sdkPort = sdkPort;
            return this;
        }

        /**
         * <p>SDK 服务名称，默认 Dashboard SDK</p>
         * 
         * <strong>example:</strong>
         * <p>Dashboard SDK</p>
         */
        public Builder sdkServiceName(String sdkServiceName) {
            this.sdkServiceName = sdkServiceName;
            return this;
        }

        /**
         * <p>实例使用的安全组 ID</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1example</p>
         */
        public Builder securityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>实例当前的生命周期状态</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>实例使用的交换机 ID</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1example</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>实例运行且私网 DNS 就绪时返回，供用户 VPC 内的 SDK 写入数据。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://pdb0123456789abc-sdk.pai.internal:8197">http://pdb0123456789abc-sdk.pai.internal:8197</a></p>
         */
        public Builder vpcDomainIngestUrl(String vpcDomainIngestUrl) {
            this.vpcDomainIngestUrl = vpcDomainIngestUrl;
            return this;
        }

        /**
         * <p>实例所属专有网络 ID</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1example</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>VPC SDK 写入的完整 HTTPS 地址</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sdk-internal.example.com/">https://sdk-internal.example.com/</a></p>
         */
        public Builder vpcIngestUrl(String vpcIngestUrl) {
            this.vpcIngestUrl = vpcIngestUrl;
            return this;
        }

        /**
         * <p>PAI 网页代理的后端端口，不对训练客户端暴露</p>
         * 
         * <strong>example:</strong>
         * <p>8196</p>
         */
        public Builder webPort(Integer webPort) {
            this.webPort = webPort;
            return this;
        }

        /**
         * <p>需要 PAI 登录和工作空间授权的网页地址</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dashboard.example.com/">https://dashboard.example.com/</a></p>
         */
        public Builder webUrl(String webUrl) {
            this.webUrl = webUrl;
            return this;
        }

        /**
         * <p>实例所属工作空间 ID</p>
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
