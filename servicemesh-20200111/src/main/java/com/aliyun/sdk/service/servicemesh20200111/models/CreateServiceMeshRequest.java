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
 * {@link CreateServiceMeshRequest} extends {@link RequestModel}
 *
 * <p>CreateServiceMeshRequest</p>
 */
public class CreateServiceMeshRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogEnabled")
    private Boolean accessLogEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogFile")
    private String accessLogFile;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogFormat")
    private String accessLogFormat;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogProject")
    private String accessLogProject;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogServiceEnabled")
    private Boolean accessLogServiceEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogServiceHost")
    private String accessLogServiceHost;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccessLogServicePort")
    private Integer accessLogServicePort;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ApiServerLoadBalancerSpec")
    private String apiServerLoadBalancerSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ApiServerPublicEip")
    private Boolean apiServerPublicEip;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AuditProject")
    private String auditProject;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoRenew")
    private Boolean autoRenew;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoRenewPeriod")
    private Integer autoRenewPeriod;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CRAggregationEnabled")
    private Boolean CRAggregationEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CertChain")
    private String certChain;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ChargeType")
    private String chargeType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClusterDomain")
    private String clusterDomain;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClusterSpec")
    private String clusterSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ConfigSourceEnabled")
    private Boolean configSourceEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ConfigSourceNacosID")
    private String configSourceNacosID;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ControlPlaneLogEnabled")
    private Boolean controlPlaneLogEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ControlPlaneLogProject")
    private String controlPlaneLogProject;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomizedPrometheus")
    private Boolean customizedPrometheus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomizedZipkin")
    private Boolean customizedZipkin;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DNSProxyingEnabled")
    private Boolean DNSProxyingEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DubboFilterEnabled")
    private Boolean dubboFilterEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Edition")
    private String edition;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableACMG")
    private Boolean enableACMG;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableAmbient")
    private Boolean enableAmbient;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableAudit")
    private Boolean enableAudit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableCRHistory")
    private Boolean enableCRHistory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableSDSServer")
    private Boolean enableSDSServer;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExcludeIPRanges")
    private String excludeIPRanges;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExcludeInboundPorts")
    private String excludeInboundPorts;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExcludeOutboundPorts")
    private String excludeOutboundPorts;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExistingCaCert")
    private String existingCaCert;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExistingCaKey")
    private String existingCaKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExistingCaType")
    @Deprecated
    private String existingCaType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExistingRootCaCert")
    private String existingRootCaCert;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExistingRootCaKey")
    @Deprecated
    private String existingRootCaKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FilterGatewayClusterConfig")
    private Boolean filterGatewayClusterConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GatewayAPIEnabled")
    private Boolean gatewayAPIEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GuestCluster")
    private String guestCluster;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IncludeIPRanges")
    private String includeIPRanges;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IstioVersion")
    private String istioVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("KialiEnabled")
    private Boolean kialiEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LocalityLBConf")
    private String localityLBConf;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LocalityLoadBalancing")
    private Boolean localityLoadBalancing;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MSEEnabled")
    private Boolean MSEEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MultiBufferEnabled")
    private Boolean multiBufferEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MultiBufferPollDelay")
    private String multiBufferPollDelay;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MysqlFilterEnabled")
    private Boolean mysqlFilterEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OPALimitCPU")
    private String OPALimitCPU;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OPALimitMemory")
    private String OPALimitMemory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OPALogLevel")
    private String OPALogLevel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OPARequestCPU")
    private String OPARequestCPU;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OPARequestMemory")
    private String OPARequestMemory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OpaEnabled")
    private Boolean opaEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OpenAgentPolicy")
    private Boolean openAgentPolicy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Period")
    private Integer period;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PilotLoadBalancerSpec")
    private String pilotLoadBalancerSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PlaygroundScene")
    private String playgroundScene;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrometheusUrl")
    private String prometheusUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProxyLimitCPU")
    private String proxyLimitCPU;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProxyLimitMemory")
    private String proxyLimitMemory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProxyRequestCPU")
    private String proxyRequestCPU;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProxyRequestMemory")
    private String proxyRequestMemory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RedisFilterEnabled")
    private Boolean redisFilterEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Telemetry")
    private Boolean telemetry;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ThriftFilterEnabled")
    private Boolean thriftFilterEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TraceSampling")
    private Float traceSampling;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Tracing")
    private Boolean tracing;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UseExistingCA")
    private Boolean useExistingCA;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VSwitches")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vSwitches;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VpcId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vpcId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("WebAssemblyFilterEnabled")
    private Boolean webAssemblyFilterEnabled;

    private CreateServiceMeshRequest(Builder builder) {
        super(builder);
        this.accessLogEnabled = builder.accessLogEnabled;
        this.accessLogFile = builder.accessLogFile;
        this.accessLogFormat = builder.accessLogFormat;
        this.accessLogProject = builder.accessLogProject;
        this.accessLogServiceEnabled = builder.accessLogServiceEnabled;
        this.accessLogServiceHost = builder.accessLogServiceHost;
        this.accessLogServicePort = builder.accessLogServicePort;
        this.apiServerLoadBalancerSpec = builder.apiServerLoadBalancerSpec;
        this.apiServerPublicEip = builder.apiServerPublicEip;
        this.auditProject = builder.auditProject;
        this.autoRenew = builder.autoRenew;
        this.autoRenewPeriod = builder.autoRenewPeriod;
        this.CRAggregationEnabled = builder.CRAggregationEnabled;
        this.certChain = builder.certChain;
        this.chargeType = builder.chargeType;
        this.clusterDomain = builder.clusterDomain;
        this.clusterSpec = builder.clusterSpec;
        this.configSourceEnabled = builder.configSourceEnabled;
        this.configSourceNacosID = builder.configSourceNacosID;
        this.controlPlaneLogEnabled = builder.controlPlaneLogEnabled;
        this.controlPlaneLogProject = builder.controlPlaneLogProject;
        this.customizedPrometheus = builder.customizedPrometheus;
        this.customizedZipkin = builder.customizedZipkin;
        this.DNSProxyingEnabled = builder.DNSProxyingEnabled;
        this.dubboFilterEnabled = builder.dubboFilterEnabled;
        this.edition = builder.edition;
        this.enableACMG = builder.enableACMG;
        this.enableAmbient = builder.enableAmbient;
        this.enableAudit = builder.enableAudit;
        this.enableCRHistory = builder.enableCRHistory;
        this.enableSDSServer = builder.enableSDSServer;
        this.excludeIPRanges = builder.excludeIPRanges;
        this.excludeInboundPorts = builder.excludeInboundPorts;
        this.excludeOutboundPorts = builder.excludeOutboundPorts;
        this.existingCaCert = builder.existingCaCert;
        this.existingCaKey = builder.existingCaKey;
        this.existingCaType = builder.existingCaType;
        this.existingRootCaCert = builder.existingRootCaCert;
        this.existingRootCaKey = builder.existingRootCaKey;
        this.filterGatewayClusterConfig = builder.filterGatewayClusterConfig;
        this.gatewayAPIEnabled = builder.gatewayAPIEnabled;
        this.guestCluster = builder.guestCluster;
        this.includeIPRanges = builder.includeIPRanges;
        this.istioVersion = builder.istioVersion;
        this.kialiEnabled = builder.kialiEnabled;
        this.localityLBConf = builder.localityLBConf;
        this.localityLoadBalancing = builder.localityLoadBalancing;
        this.MSEEnabled = builder.MSEEnabled;
        this.multiBufferEnabled = builder.multiBufferEnabled;
        this.multiBufferPollDelay = builder.multiBufferPollDelay;
        this.mysqlFilterEnabled = builder.mysqlFilterEnabled;
        this.name = builder.name;
        this.OPALimitCPU = builder.OPALimitCPU;
        this.OPALimitMemory = builder.OPALimitMemory;
        this.OPALogLevel = builder.OPALogLevel;
        this.OPARequestCPU = builder.OPARequestCPU;
        this.OPARequestMemory = builder.OPARequestMemory;
        this.opaEnabled = builder.opaEnabled;
        this.openAgentPolicy = builder.openAgentPolicy;
        this.period = builder.period;
        this.pilotLoadBalancerSpec = builder.pilotLoadBalancerSpec;
        this.playgroundScene = builder.playgroundScene;
        this.prometheusUrl = builder.prometheusUrl;
        this.proxyLimitCPU = builder.proxyLimitCPU;
        this.proxyLimitMemory = builder.proxyLimitMemory;
        this.proxyRequestCPU = builder.proxyRequestCPU;
        this.proxyRequestMemory = builder.proxyRequestMemory;
        this.redisFilterEnabled = builder.redisFilterEnabled;
        this.regionId = builder.regionId;
        this.tag = builder.tag;
        this.telemetry = builder.telemetry;
        this.thriftFilterEnabled = builder.thriftFilterEnabled;
        this.traceSampling = builder.traceSampling;
        this.tracing = builder.tracing;
        this.useExistingCA = builder.useExistingCA;
        this.vSwitches = builder.vSwitches;
        this.vpcId = builder.vpcId;
        this.webAssemblyFilterEnabled = builder.webAssemblyFilterEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateServiceMeshRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessLogEnabled
     */
    public Boolean getAccessLogEnabled() {
        return this.accessLogEnabled;
    }

    /**
     * @return accessLogFile
     */
    public String getAccessLogFile() {
        return this.accessLogFile;
    }

    /**
     * @return accessLogFormat
     */
    public String getAccessLogFormat() {
        return this.accessLogFormat;
    }

    /**
     * @return accessLogProject
     */
    public String getAccessLogProject() {
        return this.accessLogProject;
    }

    /**
     * @return accessLogServiceEnabled
     */
    public Boolean getAccessLogServiceEnabled() {
        return this.accessLogServiceEnabled;
    }

    /**
     * @return accessLogServiceHost
     */
    public String getAccessLogServiceHost() {
        return this.accessLogServiceHost;
    }

    /**
     * @return accessLogServicePort
     */
    public Integer getAccessLogServicePort() {
        return this.accessLogServicePort;
    }

    /**
     * @return apiServerLoadBalancerSpec
     */
    public String getApiServerLoadBalancerSpec() {
        return this.apiServerLoadBalancerSpec;
    }

    /**
     * @return apiServerPublicEip
     */
    public Boolean getApiServerPublicEip() {
        return this.apiServerPublicEip;
    }

    /**
     * @return auditProject
     */
    public String getAuditProject() {
        return this.auditProject;
    }

    /**
     * @return autoRenew
     */
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    /**
     * @return autoRenewPeriod
     */
    public Integer getAutoRenewPeriod() {
        return this.autoRenewPeriod;
    }

    /**
     * @return CRAggregationEnabled
     */
    public Boolean getCRAggregationEnabled() {
        return this.CRAggregationEnabled;
    }

    /**
     * @return certChain
     */
    public String getCertChain() {
        return this.certChain;
    }

    /**
     * @return chargeType
     */
    public String getChargeType() {
        return this.chargeType;
    }

    /**
     * @return clusterDomain
     */
    public String getClusterDomain() {
        return this.clusterDomain;
    }

    /**
     * @return clusterSpec
     */
    public String getClusterSpec() {
        return this.clusterSpec;
    }

    /**
     * @return configSourceEnabled
     */
    public Boolean getConfigSourceEnabled() {
        return this.configSourceEnabled;
    }

    /**
     * @return configSourceNacosID
     */
    public String getConfigSourceNacosID() {
        return this.configSourceNacosID;
    }

    /**
     * @return controlPlaneLogEnabled
     */
    public Boolean getControlPlaneLogEnabled() {
        return this.controlPlaneLogEnabled;
    }

    /**
     * @return controlPlaneLogProject
     */
    public String getControlPlaneLogProject() {
        return this.controlPlaneLogProject;
    }

    /**
     * @return customizedPrometheus
     */
    public Boolean getCustomizedPrometheus() {
        return this.customizedPrometheus;
    }

    /**
     * @return customizedZipkin
     */
    public Boolean getCustomizedZipkin() {
        return this.customizedZipkin;
    }

    /**
     * @return DNSProxyingEnabled
     */
    public Boolean getDNSProxyingEnabled() {
        return this.DNSProxyingEnabled;
    }

    /**
     * @return dubboFilterEnabled
     */
    public Boolean getDubboFilterEnabled() {
        return this.dubboFilterEnabled;
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return enableACMG
     */
    public Boolean getEnableACMG() {
        return this.enableACMG;
    }

    /**
     * @return enableAmbient
     */
    public Boolean getEnableAmbient() {
        return this.enableAmbient;
    }

    /**
     * @return enableAudit
     */
    public Boolean getEnableAudit() {
        return this.enableAudit;
    }

    /**
     * @return enableCRHistory
     */
    public Boolean getEnableCRHistory() {
        return this.enableCRHistory;
    }

    /**
     * @return enableSDSServer
     */
    public Boolean getEnableSDSServer() {
        return this.enableSDSServer;
    }

    /**
     * @return excludeIPRanges
     */
    public String getExcludeIPRanges() {
        return this.excludeIPRanges;
    }

    /**
     * @return excludeInboundPorts
     */
    public String getExcludeInboundPorts() {
        return this.excludeInboundPorts;
    }

    /**
     * @return excludeOutboundPorts
     */
    public String getExcludeOutboundPorts() {
        return this.excludeOutboundPorts;
    }

    /**
     * @return existingCaCert
     */
    public String getExistingCaCert() {
        return this.existingCaCert;
    }

    /**
     * @return existingCaKey
     */
    public String getExistingCaKey() {
        return this.existingCaKey;
    }

    /**
     * @return existingCaType
     */
    public String getExistingCaType() {
        return this.existingCaType;
    }

    /**
     * @return existingRootCaCert
     */
    public String getExistingRootCaCert() {
        return this.existingRootCaCert;
    }

    /**
     * @return existingRootCaKey
     */
    public String getExistingRootCaKey() {
        return this.existingRootCaKey;
    }

    /**
     * @return filterGatewayClusterConfig
     */
    public Boolean getFilterGatewayClusterConfig() {
        return this.filterGatewayClusterConfig;
    }

    /**
     * @return gatewayAPIEnabled
     */
    public Boolean getGatewayAPIEnabled() {
        return this.gatewayAPIEnabled;
    }

    /**
     * @return guestCluster
     */
    public String getGuestCluster() {
        return this.guestCluster;
    }

    /**
     * @return includeIPRanges
     */
    public String getIncludeIPRanges() {
        return this.includeIPRanges;
    }

    /**
     * @return istioVersion
     */
    public String getIstioVersion() {
        return this.istioVersion;
    }

    /**
     * @return kialiEnabled
     */
    public Boolean getKialiEnabled() {
        return this.kialiEnabled;
    }

    /**
     * @return localityLBConf
     */
    public String getLocalityLBConf() {
        return this.localityLBConf;
    }

    /**
     * @return localityLoadBalancing
     */
    public Boolean getLocalityLoadBalancing() {
        return this.localityLoadBalancing;
    }

    /**
     * @return MSEEnabled
     */
    public Boolean getMSEEnabled() {
        return this.MSEEnabled;
    }

    /**
     * @return multiBufferEnabled
     */
    public Boolean getMultiBufferEnabled() {
        return this.multiBufferEnabled;
    }

    /**
     * @return multiBufferPollDelay
     */
    public String getMultiBufferPollDelay() {
        return this.multiBufferPollDelay;
    }

    /**
     * @return mysqlFilterEnabled
     */
    public Boolean getMysqlFilterEnabled() {
        return this.mysqlFilterEnabled;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return OPALimitCPU
     */
    public String getOPALimitCPU() {
        return this.OPALimitCPU;
    }

    /**
     * @return OPALimitMemory
     */
    public String getOPALimitMemory() {
        return this.OPALimitMemory;
    }

    /**
     * @return OPALogLevel
     */
    public String getOPALogLevel() {
        return this.OPALogLevel;
    }

    /**
     * @return OPARequestCPU
     */
    public String getOPARequestCPU() {
        return this.OPARequestCPU;
    }

    /**
     * @return OPARequestMemory
     */
    public String getOPARequestMemory() {
        return this.OPARequestMemory;
    }

    /**
     * @return opaEnabled
     */
    public Boolean getOpaEnabled() {
        return this.opaEnabled;
    }

    /**
     * @return openAgentPolicy
     */
    public Boolean getOpenAgentPolicy() {
        return this.openAgentPolicy;
    }

    /**
     * @return period
     */
    public Integer getPeriod() {
        return this.period;
    }

    /**
     * @return pilotLoadBalancerSpec
     */
    public String getPilotLoadBalancerSpec() {
        return this.pilotLoadBalancerSpec;
    }

    /**
     * @return playgroundScene
     */
    public String getPlaygroundScene() {
        return this.playgroundScene;
    }

    /**
     * @return prometheusUrl
     */
    public String getPrometheusUrl() {
        return this.prometheusUrl;
    }

    /**
     * @return proxyLimitCPU
     */
    public String getProxyLimitCPU() {
        return this.proxyLimitCPU;
    }

    /**
     * @return proxyLimitMemory
     */
    public String getProxyLimitMemory() {
        return this.proxyLimitMemory;
    }

    /**
     * @return proxyRequestCPU
     */
    public String getProxyRequestCPU() {
        return this.proxyRequestCPU;
    }

    /**
     * @return proxyRequestMemory
     */
    public String getProxyRequestMemory() {
        return this.proxyRequestMemory;
    }

    /**
     * @return redisFilterEnabled
     */
    public Boolean getRedisFilterEnabled() {
        return this.redisFilterEnabled;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    /**
     * @return telemetry
     */
    public Boolean getTelemetry() {
        return this.telemetry;
    }

    /**
     * @return thriftFilterEnabled
     */
    public Boolean getThriftFilterEnabled() {
        return this.thriftFilterEnabled;
    }

    /**
     * @return traceSampling
     */
    public Float getTraceSampling() {
        return this.traceSampling;
    }

    /**
     * @return tracing
     */
    public Boolean getTracing() {
        return this.tracing;
    }

    /**
     * @return useExistingCA
     */
    public Boolean getUseExistingCA() {
        return this.useExistingCA;
    }

    /**
     * @return vSwitches
     */
    public String getVSwitches() {
        return this.vSwitches;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return webAssemblyFilterEnabled
     */
    public Boolean getWebAssemblyFilterEnabled() {
        return this.webAssemblyFilterEnabled;
    }

    public static final class Builder extends Request.Builder<CreateServiceMeshRequest, Builder> {
        private Boolean accessLogEnabled; 
        private String accessLogFile; 
        private String accessLogFormat; 
        private String accessLogProject; 
        private Boolean accessLogServiceEnabled; 
        private String accessLogServiceHost; 
        private Integer accessLogServicePort; 
        private String apiServerLoadBalancerSpec; 
        private Boolean apiServerPublicEip; 
        private String auditProject; 
        private Boolean autoRenew; 
        private Integer autoRenewPeriod; 
        private Boolean CRAggregationEnabled; 
        private String certChain; 
        private String chargeType; 
        private String clusterDomain; 
        private String clusterSpec; 
        private Boolean configSourceEnabled; 
        private String configSourceNacosID; 
        private Boolean controlPlaneLogEnabled; 
        private String controlPlaneLogProject; 
        private Boolean customizedPrometheus; 
        private Boolean customizedZipkin; 
        private Boolean DNSProxyingEnabled; 
        private Boolean dubboFilterEnabled; 
        private String edition; 
        private Boolean enableACMG; 
        private Boolean enableAmbient; 
        private Boolean enableAudit; 
        private Boolean enableCRHistory; 
        private Boolean enableSDSServer; 
        private String excludeIPRanges; 
        private String excludeInboundPorts; 
        private String excludeOutboundPorts; 
        private String existingCaCert; 
        private String existingCaKey; 
        private String existingCaType; 
        private String existingRootCaCert; 
        private String existingRootCaKey; 
        private Boolean filterGatewayClusterConfig; 
        private Boolean gatewayAPIEnabled; 
        private String guestCluster; 
        private String includeIPRanges; 
        private String istioVersion; 
        private Boolean kialiEnabled; 
        private String localityLBConf; 
        private Boolean localityLoadBalancing; 
        private Boolean MSEEnabled; 
        private Boolean multiBufferEnabled; 
        private String multiBufferPollDelay; 
        private Boolean mysqlFilterEnabled; 
        private String name; 
        private String OPALimitCPU; 
        private String OPALimitMemory; 
        private String OPALogLevel; 
        private String OPARequestCPU; 
        private String OPARequestMemory; 
        private Boolean opaEnabled; 
        private Boolean openAgentPolicy; 
        private Integer period; 
        private String pilotLoadBalancerSpec; 
        private String playgroundScene; 
        private String prometheusUrl; 
        private String proxyLimitCPU; 
        private String proxyLimitMemory; 
        private String proxyRequestCPU; 
        private String proxyRequestMemory; 
        private Boolean redisFilterEnabled; 
        private String regionId; 
        private java.util.List<Tag> tag; 
        private Boolean telemetry; 
        private Boolean thriftFilterEnabled; 
        private Float traceSampling; 
        private Boolean tracing; 
        private Boolean useExistingCA; 
        private String vSwitches; 
        private String vpcId; 
        private Boolean webAssemblyFilterEnabled; 

        private Builder() {
            super();
        } 

        private Builder(CreateServiceMeshRequest request) {
            super(request);
            this.accessLogEnabled = request.accessLogEnabled;
            this.accessLogFile = request.accessLogFile;
            this.accessLogFormat = request.accessLogFormat;
            this.accessLogProject = request.accessLogProject;
            this.accessLogServiceEnabled = request.accessLogServiceEnabled;
            this.accessLogServiceHost = request.accessLogServiceHost;
            this.accessLogServicePort = request.accessLogServicePort;
            this.apiServerLoadBalancerSpec = request.apiServerLoadBalancerSpec;
            this.apiServerPublicEip = request.apiServerPublicEip;
            this.auditProject = request.auditProject;
            this.autoRenew = request.autoRenew;
            this.autoRenewPeriod = request.autoRenewPeriod;
            this.CRAggregationEnabled = request.CRAggregationEnabled;
            this.certChain = request.certChain;
            this.chargeType = request.chargeType;
            this.clusterDomain = request.clusterDomain;
            this.clusterSpec = request.clusterSpec;
            this.configSourceEnabled = request.configSourceEnabled;
            this.configSourceNacosID = request.configSourceNacosID;
            this.controlPlaneLogEnabled = request.controlPlaneLogEnabled;
            this.controlPlaneLogProject = request.controlPlaneLogProject;
            this.customizedPrometheus = request.customizedPrometheus;
            this.customizedZipkin = request.customizedZipkin;
            this.DNSProxyingEnabled = request.DNSProxyingEnabled;
            this.dubboFilterEnabled = request.dubboFilterEnabled;
            this.edition = request.edition;
            this.enableACMG = request.enableACMG;
            this.enableAmbient = request.enableAmbient;
            this.enableAudit = request.enableAudit;
            this.enableCRHistory = request.enableCRHistory;
            this.enableSDSServer = request.enableSDSServer;
            this.excludeIPRanges = request.excludeIPRanges;
            this.excludeInboundPorts = request.excludeInboundPorts;
            this.excludeOutboundPorts = request.excludeOutboundPorts;
            this.existingCaCert = request.existingCaCert;
            this.existingCaKey = request.existingCaKey;
            this.existingCaType = request.existingCaType;
            this.existingRootCaCert = request.existingRootCaCert;
            this.existingRootCaKey = request.existingRootCaKey;
            this.filterGatewayClusterConfig = request.filterGatewayClusterConfig;
            this.gatewayAPIEnabled = request.gatewayAPIEnabled;
            this.guestCluster = request.guestCluster;
            this.includeIPRanges = request.includeIPRanges;
            this.istioVersion = request.istioVersion;
            this.kialiEnabled = request.kialiEnabled;
            this.localityLBConf = request.localityLBConf;
            this.localityLoadBalancing = request.localityLoadBalancing;
            this.MSEEnabled = request.MSEEnabled;
            this.multiBufferEnabled = request.multiBufferEnabled;
            this.multiBufferPollDelay = request.multiBufferPollDelay;
            this.mysqlFilterEnabled = request.mysqlFilterEnabled;
            this.name = request.name;
            this.OPALimitCPU = request.OPALimitCPU;
            this.OPALimitMemory = request.OPALimitMemory;
            this.OPALogLevel = request.OPALogLevel;
            this.OPARequestCPU = request.OPARequestCPU;
            this.OPARequestMemory = request.OPARequestMemory;
            this.opaEnabled = request.opaEnabled;
            this.openAgentPolicy = request.openAgentPolicy;
            this.period = request.period;
            this.pilotLoadBalancerSpec = request.pilotLoadBalancerSpec;
            this.playgroundScene = request.playgroundScene;
            this.prometheusUrl = request.prometheusUrl;
            this.proxyLimitCPU = request.proxyLimitCPU;
            this.proxyLimitMemory = request.proxyLimitMemory;
            this.proxyRequestCPU = request.proxyRequestCPU;
            this.proxyRequestMemory = request.proxyRequestMemory;
            this.redisFilterEnabled = request.redisFilterEnabled;
            this.regionId = request.regionId;
            this.tag = request.tag;
            this.telemetry = request.telemetry;
            this.thriftFilterEnabled = request.thriftFilterEnabled;
            this.traceSampling = request.traceSampling;
            this.tracing = request.tracing;
            this.useExistingCA = request.useExistingCA;
            this.vSwitches = request.vSwitches;
            this.vpcId = request.vpcId;
            this.webAssemblyFilterEnabled = request.webAssemblyFilterEnabled;
        } 

        /**
         * <p>Specifies whether to enable access log. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables access log.</p>
         * </li>
         * <li><p><code>false</code>: Disables access log.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder accessLogEnabled(Boolean accessLogEnabled) {
            this.putBodyParameter("AccessLogEnabled", accessLogEnabled);
            this.accessLogEnabled = accessLogEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to enable or disable access log. Valid values:</p>
         * <ul>
         * <li><p>&quot;&quot;: Disables access log.</p>
         * </li>
         * <li><p><code>/dev/stdout</code>: Enables access log.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>/dev/stdout</p>
         */
        public Builder accessLogFile(String accessLogFile) {
            this.putBodyParameter("AccessLogFile", accessLogFile);
            this.accessLogFile = accessLogFile;
            return this;
        }

        /**
         * <p>The custom format of access logs. This parameter is available only if you enable access log. The value must be a JSON string that contains the following keys: authority_for, bytes_received, bytes_sent, downstream_local_address, downstream_remote_address, duration, istio_policy_status, method, path, protocol, requested_server_name, response_code, response_flags, route_name, start_time, trace_id, upstream_cluster, upstream_host, upstream_local_address, upstream_service_time, upstream_transport_failure_reason, user_agent, and x_forwarded_for.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;authority_for&quot;:&quot;%REQ(:AUTHORITY)%&quot;,&quot;bytes_received&quot;:&quot;%BYTES_RECEIVED%&quot;,&quot;bytes_sent&quot;:&quot;%BYTES_SENT%&quot;,&quot;downstream_local_address&quot;:&quot;%DOWNSTREAM_LOCAL_ADDRESS%&quot;,&quot;downstream_remote_address&quot;:&quot;%DOWNSTREAM_REMOTE_ADDRESS%&quot;,&quot;duration&quot;:&quot;%DURATION%&quot;,&quot;istio_policy_status&quot;:&quot;%DYNAMIC_METADATA(istio.mixer:status)%&quot;,&quot;method&quot;:&quot;%REQ(:METHOD)%&quot;,&quot;path&quot;:&quot;%REQ(X-ENVOY-ORIGINAL-PATH?:PATH)%&quot;,&quot;protocol&quot;:&quot;%PROTOCOL%&quot;,&quot;request_id&quot;:&quot;%REQ(X-REQUEST-ID)%&quot;,&quot;requested_server_name&quot;:&quot;%REQUESTED_SERVER_NAME%&quot;,&quot;response_code&quot;:&quot;%RESPONSE_CODE%&quot;,&quot;response_flags&quot;:&quot;%RESPONSE_FLAGS%&quot;,&quot;route_name&quot;:&quot;%ROUTE_NAME%&quot;,&quot;start_time&quot;:&quot;%START_TIME%&quot;,&quot;trace_id&quot;:&quot;%REQ(X-B3-TRACEID)%&quot;,&quot;upstream_cluster&quot;:&quot;%UPSTREAM_CLUSTER%&quot;,&quot;upstream_host&quot;:&quot;%UPSTREAM_HOST%&quot;,&quot;upstream_local_address&quot;:&quot;%UPSTREAM_LOCAL_ADDRESS%&quot;,&quot;upstream_service_time&quot;:&quot;%RESP(X-ENVOY-UPSTREAM-SERVICE-TIME)%&quot;,&quot;upstream_transport_failure_reason&quot;:&quot;%UPSTREAM_TRANSPORT_FAILURE_REASON%&quot;,&quot;user_agent&quot;:&quot;%REQ(USER-AGENT)%&quot;,&quot;x_forwarded_for&quot;:&quot;%REQ(X-FORWARDED-FOR)%&quot;}</p>
         */
        public Builder accessLogFormat(String accessLogFormat) {
            this.putBodyParameter("AccessLogFormat", accessLogFormat);
            this.accessLogFormat = accessLogFormat;
            return this;
        }

        /**
         * <p>The Simple Log Service project for access log collection.</p>
         * 
         * <strong>example:</strong>
         * <p>mesh-log-cf245a429b6ff4b6e97f20797758*****</p>
         */
        public Builder accessLogProject(String accessLogProject) {
            this.putBodyParameter("AccessLogProject", accessLogProject);
            this.accessLogProject = accessLogProject;
            return this;
        }

        /**
         * <p>Specifies whether to enable the gRPC Access Log Service (ALS) for Envoy. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the gRPC ALS for Envoy.</p>
         * </li>
         * <li><p><code>false</code>: Disables the gRPC ALS for Envoy.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder accessLogServiceEnabled(Boolean accessLogServiceEnabled) {
            this.putBodyParameter("AccessLogServiceEnabled", accessLogServiceEnabled);
            this.accessLogServiceEnabled = accessLogServiceEnabled;
            return this;
        }

        /**
         * <p>The endpoint of the gRPC ALS for Envoy.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.0.0</p>
         */
        public Builder accessLogServiceHost(String accessLogServiceHost) {
            this.putBodyParameter("AccessLogServiceHost", accessLogServiceHost);
            this.accessLogServiceHost = accessLogServiceHost;
            return this;
        }

        /**
         * <p>The port of the gRPC ALS for Envoy.</p>
         * 
         * <strong>example:</strong>
         * <p>9999</p>
         */
        public Builder accessLogServicePort(Integer accessLogServicePort) {
            this.putBodyParameter("AccessLogServicePort", accessLogServicePort);
            this.accessLogServicePort = accessLogServicePort;
            return this;
        }

        /**
         * <p>The specification of the Server Load Balancer (SLB) instance that is bound to the API server. Valid values: <code>slb.s1.small</code>, <code>slb.s2.small</code>, <code>slb.s2.medium</code>, <code>slb.s3.small</code>, <code>slb.s3.medium</code>, and <code>slb.s3.large</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>slb.s1.small</p>
         */
        public Builder apiServerLoadBalancerSpec(String apiServerLoadBalancerSpec) {
            this.putBodyParameter("ApiServerLoadBalancerSpec", apiServerLoadBalancerSpec);
            this.apiServerLoadBalancerSpec = apiServerLoadBalancerSpec;
            return this;
        }

        /**
         * <p>Specifies whether to expose the API server to the Internet. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Exposes the API server to the Internet.</p>
         * </li>
         * <li><p><code>false</code>: Does not expose the API server to the Internet.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * <blockquote>
         * <p>If this parameter is set to false, you cannot access the API server of the cluster from the Internet.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder apiServerPublicEip(Boolean apiServerPublicEip) {
            this.putBodyParameter("ApiServerPublicEip", apiServerPublicEip);
            this.apiServerPublicEip = apiServerPublicEip;
            return this;
        }

        /**
         * <p>The name of the Simple Log Service project that is used for mesh audit.</p>
         * <p>Default value: mesh-log-{meshId}.</p>
         * 
         * <strong>example:</strong>
         * <p>mesh-log-xxxx</p>
         */
        public Builder auditProject(String auditProject) {
            this.putBodyParameter("AuditProject", auditProject);
            this.auditProject = auditProject;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-renewal for the subscription SLB instance. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables auto-renewal.</p>
         * </li>
         * <li><p><code>false</code>: Disables auto-renewal.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.putBodyParameter("AutoRenew", autoRenew);
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>This parameter is valid only if you set <code>ChargeType</code> to <code>PrePay</code>. The auto-renewal period. If the subscription duration is less than one year, the value of this parameter indicates the number of months for which you want to renew the instance. If the subscription duration is more than one year, the value of this parameter indicates the number of years for which you want to renew the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder autoRenewPeriod(Integer autoRenewPeriod) {
            this.putBodyParameter("AutoRenewPeriod", autoRenewPeriod);
            this.autoRenewPeriod = autoRenewPeriod;
            return this;
        }

        /**
         * <p>Specifies whether to enable data plane clusters to access Istio resources using the Kubernetes API. This feature is available only for ASM instances of v1.9.7.93 or later. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables data plane clusters to access Istio resources.</p>
         * </li>
         * <li><p><code>false</code>: Disables data plane clusters to access Istio resources.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder CRAggregationEnabled(Boolean CRAggregationEnabled) {
            this.putBodyParameter("CRAggregationEnabled", CRAggregationEnabled);
            this.CRAggregationEnabled = CRAggregationEnabled;
            return this;
        }

        /**
         * <p>The certificate chain from the CA certificate to the root certificate. The chain must contain at least two certificates.</p>
         * 
         * <strong>example:</strong>
         * <p>Base64-encoded PEM certificate chain.</p>
         */
        public Builder certChain(String certChain) {
            this.putBodyParameter("CertChain", certChain);
            this.certChain = certChain;
            return this;
        }

        /**
         * <p>The billing method of the SLB instance. Valid values:</p>
         * <ul>
         * <li><p><code>PayOnDemand</code>: Pay-as-you-go.</p>
         * </li>
         * <li><p><code>PrePay</code>: Subscription.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PrePay</p>
         */
        public Builder chargeType(String chargeType) {
            this.putBodyParameter("ChargeType", chargeType);
            this.chargeType = chargeType;
            return this;
        }

        /**
         * <p>The cluster domain.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster.local</p>
         */
        public Builder clusterDomain(String clusterDomain) {
            this.putBodyParameter("ClusterDomain", clusterDomain);
            this.clusterDomain = clusterDomain;
            return this;
        }

        /**
         * <p>The specification of the Service Mesh instance. Valid values:</p>
         * <ul>
         * <li><p><code>standard</code>: Standard Edition.</p>
         * </li>
         * <li><p><code>enterprise</code>: Enterprise Edition.</p>
         * </li>
         * <li><p><code>ultimate</code>: Ultimate Edition.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder clusterSpec(String clusterSpec) {
            this.putBodyParameter("ClusterSpec", clusterSpec);
            this.clusterSpec = clusterSpec;
            return this;
        }

        /**
         * <p>Specifies whether to enable an external service registry. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables an external service registry.</p>
         * </li>
         * <li><p><code>false</code>: Disables an external service registry.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder configSourceEnabled(Boolean configSourceEnabled) {
            this.putBodyParameter("ConfigSourceEnabled", configSourceEnabled);
            this.configSourceEnabled = configSourceEnabled;
            return this;
        }

        /**
         * <p>The ID of the Nacos instance.</p>
         * 
         * <strong>example:</strong>
         * <p>mse-cn-tl326******</p>
         */
        public Builder configSourceNacosID(String configSourceNacosID) {
            this.putBodyParameter("ConfigSourceNacosID", configSourceNacosID);
            this.configSourceNacosID = configSourceNacosID;
            return this;
        }

        /**
         * <p>Specifies whether to enable control plane log collection. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables control plane log collection.</p>
         * </li>
         * <li><p><code>false</code>: Disables control plane log collection.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder controlPlaneLogEnabled(Boolean controlPlaneLogEnabled) {
            this.putBodyParameter("ControlPlaneLogEnabled", controlPlaneLogEnabled);
            this.controlPlaneLogEnabled = controlPlaneLogEnabled;
            return this;
        }

        /**
         * <p>The Simple Log Service project for control plane log collection.</p>
         * 
         * <strong>example:</strong>
         * <p>mesh-log-cf245a429b6ff4b6e97f20797758*****</p>
         */
        public Builder controlPlaneLogProject(String controlPlaneLogProject) {
            this.putBodyParameter("ControlPlaneLogProject", controlPlaneLogProject);
            this.controlPlaneLogProject = controlPlaneLogProject;
            return this;
        }

        /**
         * <p>Specifies whether to use a self-managed Prometheus system. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Uses a self-managed Prometheus system.</p>
         * </li>
         * <li><p><code>false</code>: Does not use a self-managed Prometheus system.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder customizedPrometheus(Boolean customizedPrometheus) {
            this.putBodyParameter("CustomizedPrometheus", customizedPrometheus);
            this.customizedPrometheus = customizedPrometheus;
            return this;
        }

        /**
         * <p>Specifies whether to use a self-managed Zipkin system. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Uses a self-managed Zipkin system.</p>
         * </li>
         * <li><p><code>false</code>: Uses Alibaba Cloud Tracing Analysis.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder customizedZipkin(Boolean customizedZipkin) {
            this.putBodyParameter("CustomizedZipkin", customizedZipkin);
            this.customizedZipkin = customizedZipkin;
            return this;
        }

        /**
         * <p>Specifies whether to enable DNS proxy. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables DNS proxy.</p>
         * </li>
         * <li><p><code>false</code>: Disables DNS proxy.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder DNSProxyingEnabled(Boolean DNSProxyingEnabled) {
            this.putBodyParameter("DNSProxyingEnabled", DNSProxyingEnabled);
            this.DNSProxyingEnabled = DNSProxyingEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Dubbo filter. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the Dubbo filter.</p>
         * </li>
         * <li><p><code>false</code>: Disables the Dubbo filter.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dubboFilterEnabled(Boolean dubboFilterEnabled) {
            this.putBodyParameter("DubboFilterEnabled", dubboFilterEnabled);
            this.dubboFilterEnabled = dubboFilterEnabled;
            return this;
        }

        /**
         * <p>The edition of the ASM instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Pro</p>
         */
        public Builder edition(String edition) {
            this.putBodyParameter("Edition", edition);
            this.edition = edition;
            return this;
        }

        /**
         * <p>Specifies whether to enable the ACMG mode.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableACMG(Boolean enableACMG) {
            this.putBodyParameter("EnableACMG", enableACMG);
            this.enableACMG = enableACMG;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Ambient Mesh mode for the Service Mesh instance.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableAmbient(Boolean enableAmbient) {
            this.putBodyParameter("EnableAmbient", enableAmbient);
            this.enableAmbient = enableAmbient;
            return this;
        }

        /**
         * <p>Specifies whether to enable mesh audit. To enable this feature, you must first activate <a href="https://sls.console.aliyun.com/">Simple Log Service</a>. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables mesh audit.</p>
         * </li>
         * <li><p><code>false</code>: Disables mesh audit.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableAudit(Boolean enableAudit) {
            this.putBodyParameter("EnableAudit", enableAudit);
            this.enableAudit = enableAudit;
            return this;
        }

        /**
         * <p>Specifies whether to enable the history version management feature for Istio resources in ASM. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the history version management feature.</p>
         * </li>
         * <li><p><code>false</code>: Disables the history version management feature.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableCRHistory(Boolean enableCRHistory) {
            this.putBodyParameter("EnableCRHistory", enableCRHistory);
            this.enableCRHistory = enableCRHistory;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Secret Discovery Service (SDS). Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables SDS.</p>
         * </li>
         * <li><p><code>false</code>: Disables SDS.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableSDSServer(Boolean enableSDSServer) {
            this.putBodyParameter("EnableSDSServer", enableSDSServer);
            this.enableSDSServer = enableSDSServer;
            return this;
        }

        /**
         * <p>The IP address ranges that are not allowed to access the proxy.</p>
         * 
         * <strong>example:</strong>
         * <p>100.100.10*.***</p>
         */
        public Builder excludeIPRanges(String excludeIPRanges) {
            this.putBodyParameter("ExcludeIPRanges", excludeIPRanges);
            this.excludeIPRanges = excludeIPRanges;
            return this;
        }

        /**
         * <p>A comma-separated list of inbound ports to be excluded.</p>
         * 
         * <strong>example:</strong>
         * <p>80,81</p>
         */
        public Builder excludeInboundPorts(String excludeInboundPorts) {
            this.putBodyParameter("ExcludeInboundPorts", excludeInboundPorts);
            this.excludeInboundPorts = excludeInboundPorts;
            return this;
        }

        /**
         * <p>A comma-separated list of outbound ports to be excluded.</p>
         * 
         * <strong>example:</strong>
         * <p>80,81</p>
         */
        public Builder excludeOutboundPorts(String excludeOutboundPorts) {
            this.putBodyParameter("ExcludeOutboundPorts", excludeOutboundPorts);
            this.excludeOutboundPorts = excludeOutboundPorts;
            return this;
        }

        /**
         * <p>The CA certificate in Base64-encoded format. This parameter is typically used to migrate a self-managed Istio cluster to ASM. The value corresponds to the content of the ca-cert.pem file in the istio-ca-secret secret, which is in the istio-system namespace of the self-managed Istio cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>Ca cert content, base64 encoding format</p>
         */
        public Builder existingCaCert(String existingCaCert) {
            this.putBodyParameter("ExistingCaCert", existingCaCert);
            this.existingCaCert = existingCaCert;
            return this;
        }

        /**
         * <p>The CA private key in Base64-encoded format. This parameter is typically used to migrate a self-managed Istio cluster to ASM. The value corresponds to the content of the ca-key.pem file in the istio-ca-secret secret, which is in the istio-system namespace of the self-managed Istio cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>Ca key content, base64 encoding format</p>
         */
        public Builder existingCaKey(String existingCaKey) {
            this.putBodyParameter("ExistingCaKey", existingCaKey);
            this.existingCaKey = existingCaKey;
            return this;
        }

        /**
         * <p>The type of the existing certificate:</p>
         * <ul>
         * <li><p>1: A self-signed certificate of Istiod. This corresponds to the istio-ca-secret secret in the istio-system namespace. If you use this type, you must also provide the <code>ExistingCaCert</code> and <code>ExsitingCaKey</code> parameters.</p>
         * </li>
         * <li><p>2: An external certificate of Istiod. For more information, see <a href="https://istio.io/latest/docs/tasks/security/cert-management/plugin-ca-cert/">plugin ca cert</a>. This generally corresponds to the cacerts secret in the istio-system namespace. If you use this type, you must also provide the <code>ExisingRootCaCert</code> and <code>ExisingRootCaKey</code> parameters.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder existingCaType(String existingCaType) {
            this.putBodyParameter("ExistingCaType", existingCaType);
            this.existingCaType = existingCaType;
            return this;
        }

        /**
         * <p>The existing root certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>Root certificate content in base64 encoding</p>
         */
        public Builder existingRootCaCert(String existingRootCaCert) {
            this.putBodyParameter("ExistingRootCaCert", existingRootCaCert);
            this.existingRootCaCert = existingRootCaCert;
            return this;
        }

        /**
         * <p>The private key that corresponds to the existing root certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>Root key content, base64 encoding format</p>
         */
        public Builder existingRootCaKey(String existingRootCaKey) {
            this.putBodyParameter("ExistingRootCaKey", existingRootCaKey);
            this.existingRootCaKey = existingRootCaKey;
            return this;
        }

        /**
         * <p>Specifies whether to enable gateway configuration filtering. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables gateway configuration filtering.</p>
         * </li>
         * <li><p><code>false</code>: Disables gateway configuration filtering.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder filterGatewayClusterConfig(Boolean filterGatewayClusterConfig) {
            this.putBodyParameter("FilterGatewayClusterConfig", filterGatewayClusterConfig);
            this.filterGatewayClusterConfig = filterGatewayClusterConfig;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Gateway API. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the Gateway API.</p>
         * </li>
         * <li><p><code>false</code>: Disables the Gateway API.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder gatewayAPIEnabled(Boolean gatewayAPIEnabled) {
            this.putBodyParameter("GatewayAPIEnabled", gatewayAPIEnabled);
            this.gatewayAPIEnabled = gatewayAPIEnabled;
            return this;
        }

        /**
         * <p>When you create a Service Mesh instance, you can add a cluster to the instance. If you do not specify this parameter, no cluster is added. The cluster must be in the same VPC and vSwitch as the Service Mesh instance, and must have the same domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>ACK clusterid</p>
         */
        public Builder guestCluster(String guestCluster) {
            this.putBodyParameter("GuestCluster", guestCluster);
            this.guestCluster = guestCluster;
            return this;
        }

        /**
         * <p>The IP address ranges that are allowed to access the proxy.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder includeIPRanges(String includeIPRanges) {
            this.putBodyParameter("IncludeIPRanges", includeIPRanges);
            this.includeIPRanges = includeIPRanges;
            return this;
        }

        /**
         * <p>The Istio version.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.5.4.1-g5960ec40-aliyun</p>
         */
        public Builder istioVersion(String istioVersion) {
            this.putBodyParameter("IstioVersion", istioVersion);
            this.istioVersion = istioVersion;
            return this;
        }

        /**
         * <p>Specifies whether to enable the mesh topology feature. To enable this feature, you must first enable Prometheus monitoring. If Prometheus monitoring is disabled, this feature is forcibly disabled. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the mesh topology feature.</p>
         * </li>
         * <li><p><code>false</code>: Disables the mesh topology feature.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder kialiEnabled(Boolean kialiEnabled) {
            this.putBodyParameter("KialiEnabled", kialiEnabled);
            this.kialiEnabled = kialiEnabled;
            return this;
        }

        /**
         * <p>The configurations of locality load balancing.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;failover&quot;:[{&quot;from&quot;:&quot;cn-hangzhou&quot;,&quot;to&quot;:&quot;cn-shanghai&quot;}]}</p>
         */
        public Builder localityLBConf(String localityLBConf) {
            this.putBodyParameter("LocalityLBConf", localityLBConf);
            this.localityLBConf = localityLBConf;
            return this;
        }

        /**
         * <p>Specifies whether to enable locality load balancing. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables locality load balancing.</p>
         * </li>
         * <li><p><code>false</code>: Disables locality load balancing.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder localityLoadBalancing(Boolean localityLoadBalancing) {
            this.putBodyParameter("LocalityLoadBalancing", localityLoadBalancing);
            this.localityLoadBalancing = localityLoadBalancing;
            return this;
        }

        /**
         * <p>Specifies whether to enable Microservices Engine (MSE). Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables MSE.</p>
         * </li>
         * <li><p><code>false</code>: Disables MSE.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder MSEEnabled(Boolean MSEEnabled) {
            this.putBodyParameter("MSEEnabled", MSEEnabled);
            this.MSEEnabled = MSEEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to enable TLS performance optimization that is based on MultiBuffer. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the feature.</p>
         * </li>
         * <li><p><code>false</code>: Disables the feature.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>true</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder multiBufferEnabled(Boolean multiBufferEnabled) {
            this.putBodyParameter("MultiBufferEnabled", multiBufferEnabled);
            this.multiBufferEnabled = multiBufferEnabled;
            return this;
        }

        /**
         * <p>The synchronization period of the MultiBuffer enabling status. Default value: <code>30s</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>30s</p>
         */
        public Builder multiBufferPollDelay(String multiBufferPollDelay) {
            this.putBodyParameter("MultiBufferPollDelay", multiBufferPollDelay);
            this.multiBufferPollDelay = multiBufferPollDelay;
            return this;
        }

        /**
         * <p>Specifies whether to enable the MySQL filter. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the MySQL filter.</p>
         * </li>
         * <li><p><code>false</code>: Disables the MySQL filter.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder mysqlFilterEnabled(Boolean mysqlFilterEnabled) {
            this.putBodyParameter("MysqlFilterEnabled", mysqlFilterEnabled);
            this.mysqlFilterEnabled = mysqlFilterEnabled;
            return this;
        }

        /**
         * <p>The name of the Service Mesh instance.</p>
         * 
         * <strong>example:</strong>
         * <p>mesh1</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The CPU resource limit of the OPA proxy container.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder OPALimitCPU(String OPALimitCPU) {
            this.putBodyParameter("OPALimitCPU", OPALimitCPU);
            this.OPALimitCPU = OPALimitCPU;
            return this;
        }

        /**
         * <p>The memory resource limit of the OPA proxy container. You can use the standard Kubernetes memory format. For example, 1 Mi indicates 1024 KB.</p>
         * 
         * <strong>example:</strong>
         * <p>1024Mi</p>
         */
        public Builder OPALimitMemory(String OPALimitMemory) {
            this.putBodyParameter("OPALimitMemory", OPALimitMemory);
            this.OPALimitMemory = OPALimitMemory;
            return this;
        }

        /**
         * <p>The log level of the OPA proxy container.</p>
         * 
         * <strong>example:</strong>
         * <p>info</p>
         */
        public Builder OPALogLevel(String OPALogLevel) {
            this.putBodyParameter("OPALogLevel", OPALogLevel);
            this.OPALogLevel = OPALogLevel;
            return this;
        }

        /**
         * <p>The CPU resource request of the OPA proxy container. You can use the standard Kubernetes CPU format. For example, 1 indicates one vCPU.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder OPARequestCPU(String OPARequestCPU) {
            this.putBodyParameter("OPARequestCPU", OPARequestCPU);
            this.OPARequestCPU = OPARequestCPU;
            return this;
        }

        /**
         * <p>The memory resource request of the OPA proxy container. You can use the standard Kubernetes memory format. For example, 1 Mi indicates 1024 KB.</p>
         * 
         * <strong>example:</strong>
         * <p>512Mi</p>
         */
        public Builder OPARequestMemory(String OPARequestMemory) {
            this.putBodyParameter("OPARequestMemory", OPARequestMemory);
            this.OPARequestMemory = OPARequestMemory;
            return this;
        }

        /**
         * <p>Specifies whether to enable OPA. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables OPA.</p>
         * </li>
         * <li><p><code>false</code>: Disables OPA.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder opaEnabled(Boolean opaEnabled) {
            this.putBodyParameter("OpaEnabled", opaEnabled);
            this.opaEnabled = opaEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to integrate with the Open Policy Agent (OPA) plug-in. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Integrates with the OPA plug-in.</p>
         * </li>
         * <li><p><code>false</code>: Does not integrate with the OPA plug-in.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder openAgentPolicy(Boolean openAgentPolicy) {
            this.putBodyParameter("OpenAgentPolicy", openAgentPolicy);
            this.openAgentPolicy = openAgentPolicy;
            return this;
        }

        /**
         * <p>This parameter is valid only if you set <code>ChargeType</code> to <code>PrePay</code>. The subscription duration of the SLB instance. Unit: months. If you want to purchase the instance for one year, enter 12.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder period(Integer period) {
            this.putBodyParameter("Period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The specification of the SLB instance that is bound to Istio Pilot of the control plane. Valid values: <code>slb.s1.small</code>, <code>slb.s2.small</code>, <code>slb.s2.medium</code>, <code>slb.s3.small</code>, <code>slb.s3.medium</code>, and <code>slb.s3.large</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>slb.s1.small</p>
         */
        public Builder pilotLoadBalancerSpec(String pilotLoadBalancerSpec) {
            this.putBodyParameter("PilotLoadBalancerSpec", pilotLoadBalancerSpec);
            this.pilotLoadBalancerSpec = pilotLoadBalancerSpec;
            return this;
        }

        /**
         * <p>The playground scenario. If you specify this parameter, an ASM playground instance is created. Valid value:</p>
         * <ul>
         * <li>ewmaLb: the exponentially weighted moving average (EWMA) load balancing scenario</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ewmaLb</p>
         */
        public Builder playgroundScene(String playgroundScene) {
            this.putBodyParameter("PlaygroundScene", playgroundScene);
            this.playgroundScene = playgroundScene;
            return this;
        }

        /**
         * <p>The endpoint of the self-managed Prometheus system.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://prometheus:9090">http://prometheus:9090</a></p>
         */
        public Builder prometheusUrl(String prometheusUrl) {
            this.putBodyParameter("PrometheusUrl", prometheusUrl);
            this.prometheusUrl = prometheusUrl;
            return this;
        }

        /**
         * <p>The CPU resource limit of the proxy container.</p>
         * 
         * <strong>example:</strong>
         * <p>2000m</p>
         */
        public Builder proxyLimitCPU(String proxyLimitCPU) {
            this.putBodyParameter("ProxyLimitCPU", proxyLimitCPU);
            this.proxyLimitCPU = proxyLimitCPU;
            return this;
        }

        /**
         * <p>The memory resource limit of the proxy container.</p>
         * 
         * <strong>example:</strong>
         * <p>1024Mi</p>
         */
        public Builder proxyLimitMemory(String proxyLimitMemory) {
            this.putBodyParameter("ProxyLimitMemory", proxyLimitMemory);
            this.proxyLimitMemory = proxyLimitMemory;
            return this;
        }

        /**
         * <p>The CPU resource request of the proxy container.</p>
         * 
         * <strong>example:</strong>
         * <p>100m</p>
         */
        public Builder proxyRequestCPU(String proxyRequestCPU) {
            this.putBodyParameter("ProxyRequestCPU", proxyRequestCPU);
            this.proxyRequestCPU = proxyRequestCPU;
            return this;
        }

        /**
         * <p>The memory resource request of the proxy container.</p>
         * 
         * <strong>example:</strong>
         * <p>128Mi</p>
         */
        public Builder proxyRequestMemory(String proxyRequestMemory) {
            this.putBodyParameter("ProxyRequestMemory", proxyRequestMemory);
            this.proxyRequestMemory = proxyRequestMemory;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Redis filter. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the Redis filter.</p>
         * </li>
         * <li><p><code>false</code>: Disables the Redis filter.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder redisFilterEnabled(Boolean redisFilterEnabled) {
            this.putBodyParameter("RedisFilterEnabled", redisFilterEnabled);
            this.redisFilterEnabled = redisFilterEnabled;
            return this;
        }

        /**
         * <p>The ID of the region where the Service Mesh instance resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The tags to add to the Service Mesh instance. The following information is included:</p>
         * <ul>
         * <li><p>key: The tag key.</p>
         * </li>
         * <li><p>value: The tag value.</p>
         * </li>
         * </ul>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>Specifies whether to enable Prometheus monitoring. We recommend that you use <a href="https://arms.console.aliyun.com/">Managed Service for Prometheus</a>. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables Prometheus monitoring.</p>
         * </li>
         * <li><p><code>false</code>: Disables Prometheus monitoring.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder telemetry(Boolean telemetry) {
            this.putBodyParameter("Telemetry", telemetry);
            this.telemetry = telemetry;
            return this;
        }

        /**
         * <p>Specifies whether to enable the Thrift filter. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the Thrift filter.</p>
         * </li>
         * <li><p><code>false</code>: Disables the Thrift filter.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder thriftFilterEnabled(Boolean thriftFilterEnabled) {
            this.putBodyParameter("ThriftFilterEnabled", thriftFilterEnabled);
            this.thriftFilterEnabled = thriftFilterEnabled;
            return this;
        }

        /**
         * <p>The tracing sampling percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder traceSampling(Float traceSampling) {
            this.putBodyParameter("TraceSampling", traceSampling);
            this.traceSampling = traceSampling;
            return this;
        }

        /**
         * <p>Specifies whether to enable Tracing Analysis. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables Tracing Analysis.</p>
         * </li>
         * <li><p><code>false</code>: Disables Tracing Analysis.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder tracing(Boolean tracing) {
            this.putBodyParameter("Tracing", tracing);
            this.tracing = tracing;
            return this;
        }

        /**
         * <p>Specifies whether to use an existing certificate authority (CA) certificate and private key.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder useExistingCA(Boolean useExistingCA) {
            this.putBodyParameter("UseExistingCA", useExistingCA);
            this.useExistingCA = useExistingCA;
            return this;
        }

        /**
         * <p>The virtual switch ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vsw-xzegf5dndkbf4m6eg****&quot;]</p>
         */
        public Builder vSwitches(String vSwitches) {
            this.putBodyParameter("VSwitches", vSwitches);
            this.vSwitches = vSwitches;
            return this;
        }

        /**
         * <p>The virtual private cloud (VPC) ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-xzelac2tw4ic7wz31****</p>
         */
        public Builder vpcId(String vpcId) {
            this.putBodyParameter("VpcId", vpcId);
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the WebAssembly filter. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enables the WebAssembly filter.</p>
         * </li>
         * <li><p><code>false</code>: Disables the WebAssembly filter.</p>
         * </li>
         * </ul>
         * <p>Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder webAssemblyFilterEnabled(Boolean webAssemblyFilterEnabled) {
            this.putBodyParameter("WebAssemblyFilterEnabled", webAssemblyFilterEnabled);
            this.webAssemblyFilterEnabled = webAssemblyFilterEnabled;
            return this;
        }

        @Override
        public CreateServiceMeshRequest build() {
            return new CreateServiceMeshRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateServiceMeshRequest} extends {@link TeaModel}
     *
     * <p>CreateServiceMeshRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>env</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>prod</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
}
