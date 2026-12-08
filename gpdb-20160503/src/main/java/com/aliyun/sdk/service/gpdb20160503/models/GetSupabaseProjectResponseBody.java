// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.gpdb20160503.models;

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
 * {@link GetSupabaseProjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetSupabaseProjectResponseBody</p>
 */
public class GetSupabaseProjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppliedIdleTimeHours")
    private String appliedIdleTimeHours;

    @com.aliyun.core.annotation.NameInMap("AutoScale")
    private String autoScale;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("DBSecurityIpList")
    private String DBSecurityIpList;

    @com.aliyun.core.annotation.NameInMap("DashboardPassword")
    private String dashboardPassword;

    @com.aliyun.core.annotation.NameInMap("DashboardUserName")
    private String dashboardUserName;

    @com.aliyun.core.annotation.NameInMap("DiskPerformanceLevel")
    private String diskPerformanceLevel;

    @com.aliyun.core.annotation.NameInMap("ElasticMaxCu")
    private Double elasticMaxCu;

    @com.aliyun.core.annotation.NameInMap("ElasticMinCu")
    private Double elasticMinCu;

    @com.aliyun.core.annotation.NameInMap("EnableDynamicElastic")
    private Boolean enableDynamicElastic;

    @com.aliyun.core.annotation.NameInMap("EnableHA")
    private Boolean enableHA;

    @com.aliyun.core.annotation.NameInMap("EnableMultiTenant")
    private Boolean enableMultiTenant;

    @com.aliyun.core.annotation.NameInMap("Engine")
    private String engine;

    @com.aliyun.core.annotation.NameInMap("EngineVersion")
    private String engineVersion;

    @com.aliyun.core.annotation.NameInMap("Eni")
    private String eni;

    @com.aliyun.core.annotation.NameInMap("InstanceVersion")
    private String instanceVersion;

    @com.aliyun.core.annotation.NameInMap("Lightweight")
    private String lightweight;

    @com.aliyun.core.annotation.NameInMap("PayType")
    private String payType;

    @com.aliyun.core.annotation.NameInMap("PrivateConnectUrl")
    private String privateConnectUrl;

    @com.aliyun.core.annotation.NameInMap("ProjectDescription")
    private String projectDescription;

    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.NameInMap("ProjectName")
    private String projectName;

    @com.aliyun.core.annotation.NameInMap("ProjectSpec")
    private String projectSpec;

    @com.aliyun.core.annotation.NameInMap("PublicConnectUrl")
    private String publicConnectUrl;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityIpList")
    private String securityIpList;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("StorageSize")
    private Long storageSize;

    @com.aliyun.core.annotation.NameInMap("StorageType")
    private String storageType;

    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private GetSupabaseProjectResponseBody(Builder builder) {
        this.appliedIdleTimeHours = builder.appliedIdleTimeHours;
        this.autoScale = builder.autoScale;
        this.createTime = builder.createTime;
        this.DBSecurityIpList = builder.DBSecurityIpList;
        this.dashboardPassword = builder.dashboardPassword;
        this.dashboardUserName = builder.dashboardUserName;
        this.diskPerformanceLevel = builder.diskPerformanceLevel;
        this.elasticMaxCu = builder.elasticMaxCu;
        this.elasticMinCu = builder.elasticMinCu;
        this.enableDynamicElastic = builder.enableDynamicElastic;
        this.enableHA = builder.enableHA;
        this.enableMultiTenant = builder.enableMultiTenant;
        this.engine = builder.engine;
        this.engineVersion = builder.engineVersion;
        this.eni = builder.eni;
        this.instanceVersion = builder.instanceVersion;
        this.lightweight = builder.lightweight;
        this.payType = builder.payType;
        this.privateConnectUrl = builder.privateConnectUrl;
        this.projectDescription = builder.projectDescription;
        this.projectId = builder.projectId;
        this.projectName = builder.projectName;
        this.projectSpec = builder.projectSpec;
        this.publicConnectUrl = builder.publicConnectUrl;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.securityIpList = builder.securityIpList;
        this.status = builder.status;
        this.storageSize = builder.storageSize;
        this.storageType = builder.storageType;
        this.vSwitchId = builder.vSwitchId;
        this.vpcId = builder.vpcId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSupabaseProjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appliedIdleTimeHours
     */
    public String getAppliedIdleTimeHours() {
        return this.appliedIdleTimeHours;
    }

    /**
     * @return autoScale
     */
    public String getAutoScale() {
        return this.autoScale;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return DBSecurityIpList
     */
    public String getDBSecurityIpList() {
        return this.DBSecurityIpList;
    }

    /**
     * @return dashboardPassword
     */
    public String getDashboardPassword() {
        return this.dashboardPassword;
    }

    /**
     * @return dashboardUserName
     */
    public String getDashboardUserName() {
        return this.dashboardUserName;
    }

    /**
     * @return diskPerformanceLevel
     */
    public String getDiskPerformanceLevel() {
        return this.diskPerformanceLevel;
    }

    /**
     * @return elasticMaxCu
     */
    public Double getElasticMaxCu() {
        return this.elasticMaxCu;
    }

    /**
     * @return elasticMinCu
     */
    public Double getElasticMinCu() {
        return this.elasticMinCu;
    }

    /**
     * @return enableDynamicElastic
     */
    public Boolean getEnableDynamicElastic() {
        return this.enableDynamicElastic;
    }

    /**
     * @return enableHA
     */
    public Boolean getEnableHA() {
        return this.enableHA;
    }

    /**
     * @return enableMultiTenant
     */
    public Boolean getEnableMultiTenant() {
        return this.enableMultiTenant;
    }

    /**
     * @return engine
     */
    public String getEngine() {
        return this.engine;
    }

    /**
     * @return engineVersion
     */
    public String getEngineVersion() {
        return this.engineVersion;
    }

    /**
     * @return eni
     */
    public String getEni() {
        return this.eni;
    }

    /**
     * @return instanceVersion
     */
    public String getInstanceVersion() {
        return this.instanceVersion;
    }

    /**
     * @return lightweight
     */
    public String getLightweight() {
        return this.lightweight;
    }

    /**
     * @return payType
     */
    public String getPayType() {
        return this.payType;
    }

    /**
     * @return privateConnectUrl
     */
    public String getPrivateConnectUrl() {
        return this.privateConnectUrl;
    }

    /**
     * @return projectDescription
     */
    public String getProjectDescription() {
        return this.projectDescription;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return projectSpec
     */
    public String getProjectSpec() {
        return this.projectSpec;
    }

    /**
     * @return publicConnectUrl
     */
    public String getPublicConnectUrl() {
        return this.publicConnectUrl;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return securityIpList
     */
    public String getSecurityIpList() {
        return this.securityIpList;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return storageSize
     */
    public Long getStorageSize() {
        return this.storageSize;
    }

    /**
     * @return storageType
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder {
        private String appliedIdleTimeHours; 
        private String autoScale; 
        private String createTime; 
        private String DBSecurityIpList; 
        private String dashboardPassword; 
        private String dashboardUserName; 
        private String diskPerformanceLevel; 
        private Double elasticMaxCu; 
        private Double elasticMinCu; 
        private Boolean enableDynamicElastic; 
        private Boolean enableHA; 
        private Boolean enableMultiTenant; 
        private String engine; 
        private String engineVersion; 
        private String eni; 
        private String instanceVersion; 
        private String lightweight; 
        private String payType; 
        private String privateConnectUrl; 
        private String projectDescription; 
        private String projectId; 
        private String projectName; 
        private String projectSpec; 
        private String publicConnectUrl; 
        private String regionId; 
        private String requestId; 
        private String securityIpList; 
        private String status; 
        private Long storageSize; 
        private String storageType; 
        private String vSwitchId; 
        private String vpcId; 
        private String zoneId; 

        private Builder() {
        } 

        private Builder(GetSupabaseProjectResponseBody model) {
            this.appliedIdleTimeHours = model.appliedIdleTimeHours;
            this.autoScale = model.autoScale;
            this.createTime = model.createTime;
            this.DBSecurityIpList = model.DBSecurityIpList;
            this.dashboardPassword = model.dashboardPassword;
            this.dashboardUserName = model.dashboardUserName;
            this.diskPerformanceLevel = model.diskPerformanceLevel;
            this.elasticMaxCu = model.elasticMaxCu;
            this.elasticMinCu = model.elasticMinCu;
            this.enableDynamicElastic = model.enableDynamicElastic;
            this.enableHA = model.enableHA;
            this.enableMultiTenant = model.enableMultiTenant;
            this.engine = model.engine;
            this.engineVersion = model.engineVersion;
            this.eni = model.eni;
            this.instanceVersion = model.instanceVersion;
            this.lightweight = model.lightweight;
            this.payType = model.payType;
            this.privateConnectUrl = model.privateConnectUrl;
            this.projectDescription = model.projectDescription;
            this.projectId = model.projectId;
            this.projectName = model.projectName;
            this.projectSpec = model.projectSpec;
            this.publicConnectUrl = model.publicConnectUrl;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.securityIpList = model.securityIpList;
            this.status = model.status;
            this.storageSize = model.storageSize;
            this.storageType = model.storageType;
            this.vSwitchId = model.vSwitchId;
            this.vpcId = model.vpcId;
            this.zoneId = model.zoneId;
        } 

        /**
         * <p>The automatic pause time.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        public Builder appliedIdleTimeHours(String appliedIdleTimeHours) {
            this.appliedIdleTimeHours = appliedIdleTimeHours;
            return this;
        }

        /**
         * <p>Indicates whether the <strong>auto-pause and resume</strong> feature is enabled. Valid values:</p>
         * <ul>
         * <li>true: enabled. After this feature is enabled, Supabase automatically pauses and resumes the instance based on traffic.</li>
         * <li>false: disabled. After this feature is disabled, the auto-pause and resume feature of Supabase is turned off.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoScale(String autoScale) {
            this.autoScale = autoScale;
            return this;
        }

        /**
         * <p>The time when the instance was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-09-08T16:00:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The database whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1,100.64.XX.XX/10</p>
         */
        public Builder DBSecurityIpList(String DBSecurityIpList) {
            this.DBSecurityIpList = DBSecurityIpList;
            return this;
        }

        /**
         * <p>The password for the Supabase Dashboard. This parameter is not used.</p>
         * 
         * <strong>example:</strong>
         * <p>xxpassword</p>
         */
        public Builder dashboardPassword(String dashboardPassword) {
            this.dashboardPassword = dashboardPassword;
            return this;
        }

        /**
         * <p>The username for the Supabase Dashboard. This parameter is not used.</p>
         * 
         * <strong>example:</strong>
         * <p>username</p>
         */
        public Builder dashboardUserName(String dashboardUserName) {
            this.dashboardUserName = dashboardUserName;
            return this;
        }

        /**
         * <p>The performance level (PL) of the cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0</li>
         * <li>PL1</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        public Builder diskPerformanceLevel(String diskPerformanceLevel) {
            this.diskPerformanceLevel = diskPerformanceLevel;
            return this;
        }

        /**
         * <p>The upper limit of the dynamic elastic capacity. Unit: CU.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder elasticMaxCu(Double elasticMaxCu) {
            this.elasticMaxCu = elasticMaxCu;
            return this;
        }

        /**
         * <p>The lower limit of the dynamic elastic capacity. Unit: CU.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        public Builder elasticMinCu(Double elasticMinCu) {
            this.elasticMinCu = elasticMinCu;
            return this;
        }

        /**
         * <p>Indicates whether dynamic elastic scaling is enabled for the instance. A value of true indicates that dynamic elastic scaling is enabled, and a value of false indicates that dynamic elastic scaling is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableDynamicElastic(Boolean enableDynamicElastic) {
            this.enableDynamicElastic = enableDynamicElastic;
            return this;
        }

        /**
         * <p>Indicates whether high availability is enabled for the instance. A value of true indicates that high availability is enabled, and a value of false indicates that high availability is disabled. This field is omitted when the status cannot be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableHA(Boolean enableHA) {
            this.enableHA = enableHA;
            return this;
        }

        /**
         * <p>Indicates whether the multi-tenant mode is enabled for the instance. A value of true indicates that the mode is enabled, and a value of false indicates that the mode is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableMultiTenant(Boolean enableMultiTenant) {
            this.enableMultiTenant = enableMultiTenant;
            return this;
        }

        /**
         * <p>The type of the database engine.</p>
         * 
         * <strong>example:</strong>
         * <p>postgres</p>
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * <p>The DPI engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder engineVersion(String engineVersion) {
            this.engineVersion = engineVersion;
            return this;
        }

        /**
         * <p>The ID of the elastic network interface controller (NIC).</p>
         * 
         * <strong>example:</strong>
         * <p>eni-xxxxxx</p>
         */
        public Builder eni(String eni) {
            this.eni = eni;
            return this;
        }

        /**
         * <p>The current version of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.3</p>
         */
        public Builder instanceVersion(String instanceVersion) {
            this.instanceVersion = instanceVersion;
            return this;
        }

        /**
         * <p>Indicates whether the project is a lightweight project.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder lightweight(String lightweight) {
            this.lightweight = lightweight;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>POSTPAY: pay-as-you-go.</li>
         * <li>PREPAY: subscription.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>POSTPAY</p>
         */
        public Builder payType(String payType) {
            this.payType = payType;
            return this;
        }

        /**
         * <p>The internal network connection string for the Supabase Dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.0.11</p>
         */
        public Builder privateConnectUrl(String privateConnectUrl) {
            this.privateConnectUrl = privateConnectUrl;
            return this;
        }

        /**
         * <p>The detailed description of the Supabase project.</p>
         * 
         * <strong>example:</strong>
         * <p>for-test-project</p>
         */
        public Builder projectDescription(String projectDescription) {
            this.projectDescription = projectDescription;
            return this;
        }

        /**
         * <p>The instance ID of the Supabase instance.</p>
         * 
         * <strong>example:</strong>
         * <p>sbp-545434</p>
         */
        public Builder projectId(String projectId) {
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The name of the Supabase project.</p>
         * 
         * <strong>example:</strong>
         * <p>supabase_project</p>
         */
        public Builder projectName(String projectName) {
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The specifications of the Supabase instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1C1G</p>
         */
        public Builder projectSpec(String projectSpec) {
            this.projectSpec = projectSpec;
            return this;
        }

        /**
         * <p>The public network connection string for the Supabase Dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>10.154.11.10</p>
         */
        public Builder publicConnectUrl(String publicConnectUrl) {
            this.publicConnectUrl = publicConnectUrl;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/86912.html">DescribeRegions</a> operation to query available region IDs.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ABB39CC3-4488-4857-905D-2E4A051D****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The IP addresses in the IP whitelist, separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder securityIpList(String securityIpList) {
            this.securityIpList = securityIpList;
            return this;
        }

        /**
         * <p>The status of the Supabase instance.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The size of the storage space. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder storageSize(Long storageSize) {
            this.storageSize = storageSize;
            return this;
        }

        /**
         * <p>The storage type. Valid values:</p>
         * <ul>
         * <li><strong>cloud_essd_pl0</strong></li>
         * <li><strong>cloud_essd_pl1</strong></li>
         * <li><strong>cloud_essd_pl2</strong></li>
         * <li><strong>cloud_essd_pl3</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd_pl0</p>
         */
        public Builder storageType(String storageType) {
            this.storageType = storageType;
            return this;
        }

        /**
         * <p>The vSwitch ID. This parameter is required if the VPC ID is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1cpq8mr64paltkb****</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The VPC ID.</p>
         * <blockquote>
         * <ul>
         * <li>You can call the <a href="https://help.aliyun.com/document_detail/208327.html">DescribeRdsVpcs</a> operation to query available VPC IDs.</li>
         * <li>This parameter is required.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp*******************</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/86912.html">DescribeRegions</a> operation to query available zone IDs.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        public GetSupabaseProjectResponseBody build() {
            return new GetSupabaseProjectResponseBody(this);
        } 

    } 

}
