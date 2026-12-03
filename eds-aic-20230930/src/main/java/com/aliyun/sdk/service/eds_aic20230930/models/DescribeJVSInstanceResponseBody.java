// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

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
 * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeJVSInstanceResponseBody</p>
 */
public class DescribeJVSInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PendingUpgradeCount")
    private Integer pendingUpgradeCount;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeJVSInstanceResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pendingUpgradeCount = builder.pendingUpgradeCount;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeJVSInstanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pendingUpgradeCount
     */
    public Integer getPendingUpgradeCount() {
        return this.pendingUpgradeCount;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private Integer pendingUpgradeCount; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeJVSInstanceResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pendingUpgradeCount = model.pendingUpgradeCount;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The response data object.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of results returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token that indicates the starting position for the current read operation. An empty value indicates that the read starts from the beginning.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6kU+SQXzm0H9mu/FiSc****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The number of pending upgrades.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder pendingUpgradeCount(Integer pendingUpgradeCount) {
            this.pendingUpgradeCount = pendingUpgradeCount;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>425F351C-3F8E-5218-A520-B6311D0D****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeJVSInstanceResponseBody build() {
            return new DescribeJVSInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeJVSInstanceResponseBody</p>
     */
    public static class AgentVersion extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UpgradeStatus")
        private String upgradeStatus;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private AgentVersion(Builder builder) {
            this.upgradeStatus = builder.upgradeStatus;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AgentVersion create() {
            return builder().build();
        }

        /**
         * @return upgradeStatus
         */
        public String getUpgradeStatus() {
            return this.upgradeStatus;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String upgradeStatus; 
            private String version; 

            private Builder() {
            } 

            private Builder(AgentVersion model) {
                this.upgradeStatus = model.upgradeStatus;
                this.version = model.version;
            } 

            /**
             * <p>The AI Engine version upgrade status.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder upgradeStatus(String upgradeStatus) {
                this.upgradeStatus = upgradeStatus;
                return this;
            }

            /**
             * <p>The AI Engine version number.</p>
             * 
             * <strong>example:</strong>
             * <p>2607W1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public AgentVersion build() {
                return new AgentVersion(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeJVSInstanceResponseBody</p>
     */
    public static class CreditConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreditLimit")
        private Long creditLimit;

        @com.aliyun.core.annotation.NameInMap("LimitPeriod")
        private String limitPeriod;

        private CreditConfig(Builder builder) {
            this.creditLimit = builder.creditLimit;
            this.limitPeriod = builder.limitPeriod;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreditConfig create() {
            return builder().build();
        }

        /**
         * @return creditLimit
         */
        public Long getCreditLimit() {
            return this.creditLimit;
        }

        /**
         * @return limitPeriod
         */
        public String getLimitPeriod() {
            return this.limitPeriod;
        }

        public static final class Builder {
            private Long creditLimit; 
            private String limitPeriod; 

            private Builder() {
            } 

            private Builder(CreditConfig model) {
                this.creditLimit = model.creditLimit;
                this.limitPeriod = model.limitPeriod;
            } 

            /**
             * <p>The credit limit.</p>
             * 
             * <strong>example:</strong>
             * <p>-1</p>
             */
            public Builder creditLimit(Long creditLimit) {
                this.creditLimit = creditLimit;
                return this;
            }

            /**
             * <p>The limit period.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder limitPeriod(String limitPeriod) {
                this.limitPeriod = limitPeriod;
                return this;
            }

            public CreditConfig build() {
                return new CreditConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeJVSInstanceResponseBody</p>
     */
    public static class DisplayConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dpi")
        private Integer dpi;

        @com.aliyun.core.annotation.NameInMap("ResolutionHeight")
        private Integer resolutionHeight;

        @com.aliyun.core.annotation.NameInMap("ResolutionWidth")
        private Integer resolutionWidth;

        private DisplayConfig(Builder builder) {
            this.dpi = builder.dpi;
            this.resolutionHeight = builder.resolutionHeight;
            this.resolutionWidth = builder.resolutionWidth;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DisplayConfig create() {
            return builder().build();
        }

        /**
         * @return dpi
         */
        public Integer getDpi() {
            return this.dpi;
        }

        /**
         * @return resolutionHeight
         */
        public Integer getResolutionHeight() {
            return this.resolutionHeight;
        }

        /**
         * @return resolutionWidth
         */
        public Integer getResolutionWidth() {
            return this.resolutionWidth;
        }

        public static final class Builder {
            private Integer dpi; 
            private Integer resolutionHeight; 
            private Integer resolutionWidth; 

            private Builder() {
            } 

            private Builder(DisplayConfig model) {
                this.dpi = model.dpi;
                this.resolutionHeight = model.resolutionHeight;
                this.resolutionWidth = model.resolutionWidth;
            } 

            /**
             * <p>The saved display density of the node, in DPI. The display density is not saved for VMs (instance groups) and is always null. For matrix (CPS) deployments, this value is null if it was never specified.</p>
             * 
             * <strong>example:</strong>
             * <p>480</p>
             */
            public Builder dpi(Integer dpi) {
                this.dpi = dpi;
                return this;
            }

            /**
             * <p>The saved resolution height of the node, in pixels. For historical nodes where no display configuration was ever specified, this value is null.</p>
             * 
             * <strong>example:</strong>
             * <p>1280</p>
             */
            public Builder resolutionHeight(Integer resolutionHeight) {
                this.resolutionHeight = resolutionHeight;
                return this;
            }

            /**
             * <p>The saved resolution width of the node, in pixels. For historical nodes where no display configuration was ever specified, this value is null, which indicates the absence of a saved value and does not represent the current running value.</p>
             * 
             * <strong>example:</strong>
             * <p>720</p>
             */
            public Builder resolutionWidth(Integer resolutionWidth) {
                this.resolutionWidth = resolutionWidth;
                return this;
            }

            public DisplayConfig build() {
                return new DisplayConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeJVSInstanceResponseBody</p>
     */
    public static class InstalledSkills extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("IconUrl")
        private String iconUrl;

        @com.aliyun.core.annotation.NameInMap("InstalledAt")
        private String installedAt;

        @com.aliyun.core.annotation.NameInMap("SkillId")
        private String skillId;

        @com.aliyun.core.annotation.NameInMap("SkillName")
        private String skillName;

        @com.aliyun.core.annotation.NameInMap("SkillType")
        private String skillType;

        private InstalledSkills(Builder builder) {
            this.description = builder.description;
            this.iconUrl = builder.iconUrl;
            this.installedAt = builder.installedAt;
            this.skillId = builder.skillId;
            this.skillName = builder.skillName;
            this.skillType = builder.skillType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstalledSkills create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return iconUrl
         */
        public String getIconUrl() {
            return this.iconUrl;
        }

        /**
         * @return installedAt
         */
        public String getInstalledAt() {
            return this.installedAt;
        }

        /**
         * @return skillId
         */
        public String getSkillId() {
            return this.skillId;
        }

        /**
         * @return skillName
         */
        public String getSkillName() {
            return this.skillName;
        }

        /**
         * @return skillType
         */
        public String getSkillType() {
            return this.skillType;
        }

        public static final class Builder {
            private String description; 
            private String iconUrl; 
            private String installedAt; 
            private String skillId; 
            private String skillName; 
            private String skillType; 

            private Builder() {
            } 

            private Builder(InstalledSkills model) {
                this.description = model.description;
                this.iconUrl = model.iconUrl;
                this.installedAt = model.installedAt;
                this.skillId = model.skillId;
                this.skillName = model.skillName;
                this.skillType = model.skillType;
            } 

            /**
             * <p>The skill description.</p>
             * 
             * <strong>example:</strong>
             * <p>Current weather and forecasts with wttr.in via curl for locations, rain, temperature, travel planning.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The skill icon URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.example.com/icon.png">https://www.example.com/icon.png</a></p>
             */
            public Builder iconUrl(String iconUrl) {
                this.iconUrl = iconUrl;
                return this;
            }

            /**
             * <p>The skill installation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-22 13:45:18</p>
             */
            public Builder installedAt(String installedAt) {
                this.installedAt = installedAt;
                return this;
            }

            /**
             * <p>The skill ID.</p>
             * 
             * <strong>example:</strong>
             * <p>s-04zzrgosj6xd1****</p>
             */
            public Builder skillId(String skillId) {
                this.skillId = skillId;
                return this;
            }

            /**
             * <p>The skill name.</p>
             * 
             * <strong>example:</strong>
             * <p>weather</p>
             */
            public Builder skillName(String skillName) {
                this.skillName = skillName;
                return this;
            }

            /**
             * <p>The skill type.</p>
             * 
             * <strong>example:</strong>
             * <p>System</p>
             */
            public Builder skillType(String skillType) {
                this.skillType = skillType;
                return this;
            }

            public InstalledSkills build() {
                return new InstalledSkills(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeJVSInstanceResponseBody</p>
     */
    public static class UsedCredit extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Credit")
        private Long credit;

        @com.aliyun.core.annotation.NameInMap("LimitPeriod")
        private String limitPeriod;

        private UsedCredit(Builder builder) {
            this.credit = builder.credit;
            this.limitPeriod = builder.limitPeriod;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UsedCredit create() {
            return builder().build();
        }

        /**
         * @return credit
         */
        public Long getCredit() {
            return this.credit;
        }

        /**
         * @return limitPeriod
         */
        public String getLimitPeriod() {
            return this.limitPeriod;
        }

        public static final class Builder {
            private Long credit; 
            private String limitPeriod; 

            private Builder() {
            } 

            private Builder(UsedCredit model) {
                this.credit = model.credit;
                this.limitPeriod = model.limitPeriod;
            } 

            /**
             * <p>The credit amount.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder credit(Long credit) {
                this.credit = credit;
                return this;
            }

            /**
             * <p>The period to which the current credit belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder limitPeriod(String limitPeriod) {
                this.limitPeriod = limitPeriod;
                return this;
            }

            public UsedCredit build() {
                return new UsedCredit(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeJVSInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeJVSInstanceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentVersion")
        private AgentVersion agentVersion;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("CreditConfig")
        private java.util.List<CreditConfig> creditConfig;

        @com.aliyun.core.annotation.NameInMap("DisplayConfig")
        private DisplayConfig displayConfig;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("InstalledSkills")
        private java.util.List<InstalledSkills> installedSkills;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("JvsPackageId")
        private String jvsPackageId;

        @com.aliyun.core.annotation.NameInMap("ModifyTime")
        private String modifyTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UsedCredit")
        private java.util.List<UsedCredit> usedCredit;

        private Data(Builder builder) {
            this.agentVersion = builder.agentVersion;
            this.createTime = builder.createTime;
            this.creditConfig = builder.creditConfig;
            this.displayConfig = builder.displayConfig;
            this.expireTime = builder.expireTime;
            this.installedSkills = builder.installedSkills;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.jvsPackageId = builder.jvsPackageId;
            this.modifyTime = builder.modifyTime;
            this.status = builder.status;
            this.usedCredit = builder.usedCredit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return agentVersion
         */
        public AgentVersion getAgentVersion() {
            return this.agentVersion;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return creditConfig
         */
        public java.util.List<CreditConfig> getCreditConfig() {
            return this.creditConfig;
        }

        /**
         * @return displayConfig
         */
        public DisplayConfig getDisplayConfig() {
            return this.displayConfig;
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return installedSkills
         */
        public java.util.List<InstalledSkills> getInstalledSkills() {
            return this.installedSkills;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return jvsPackageId
         */
        public String getJvsPackageId() {
            return this.jvsPackageId;
        }

        /**
         * @return modifyTime
         */
        public String getModifyTime() {
            return this.modifyTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return usedCredit
         */
        public java.util.List<UsedCredit> getUsedCredit() {
            return this.usedCredit;
        }

        public static final class Builder {
            private AgentVersion agentVersion; 
            private String createTime; 
            private java.util.List<CreditConfig> creditConfig; 
            private DisplayConfig displayConfig; 
            private String expireTime; 
            private java.util.List<InstalledSkills> installedSkills; 
            private String instanceId; 
            private String instanceName; 
            private String jvsPackageId; 
            private String modifyTime; 
            private String status; 
            private java.util.List<UsedCredit> usedCredit; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.agentVersion = model.agentVersion;
                this.createTime = model.createTime;
                this.creditConfig = model.creditConfig;
                this.displayConfig = model.displayConfig;
                this.expireTime = model.expireTime;
                this.installedSkills = model.installedSkills;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.jvsPackageId = model.jvsPackageId;
                this.modifyTime = model.modifyTime;
                this.status = model.status;
                this.usedCredit = model.usedCredit;
            } 

            /**
             * <p>The AI Engine version and upgrade status.</p>
             */
            public Builder agentVersion(AgentVersion agentVersion) {
                this.agentVersion = agentVersion;
                return this;
            }

            /**
             * <p>The creation time. The time is displayed in UTC and follows the ISO 8601 standard.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-10T01:31:32Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The credit limit configuration. If multiple configurations are delivered, subsequent configurations overwrite previous ones.</p>
             */
            public Builder creditConfig(java.util.List<CreditConfig> creditConfig) {
                this.creditConfig = creditConfig;
                return this;
            }

            /**
             * <p>The complete saved display configuration of the node. If the configuration is modified but the node is not restarted, the latest saved value is returned, which may differ from the current running value. Historical values are returned as is. The DPI for VMs (instance groups) is not persisted to the database and is therefore empty.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Dpi&quot;:480,&quot;ResolutionHeight&quot;:1280,&quot;ResolutionWidth&quot;:720}</p>
             */
            public Builder displayConfig(DisplayConfig displayConfig) {
                this.displayConfig = displayConfig;
                return this;
            }

            /**
             * <p>The expiration time. The time is displayed in UTC and follows the ISO 8601 standard.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-10T01:31:32Z</p>
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The list of skills installed on the instance.</p>
             */
            public Builder installedSkills(java.util.List<InstalledSkills> installedSkills) {
                this.installedSkills = installedSkills;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>acp-uto81vfd8t8z****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance name.</p>
             * 
             * <strong>example:</strong>
             * <p>InstanceName</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>This parameter is not supported.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder jvsPackageId(String jvsPackageId) {
                this.jvsPackageId = jvsPackageId;
                return this;
            }

            /**
             * <p>The modification time. The time is displayed in UTC and follows the ISO 8601 standard.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-10T01:31:32Z</p>
             */
            public Builder modifyTime(String modifyTime) {
                this.modifyTime = modifyTime;
                return this;
            }

            /**
             * <p>The instance status.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The used credits.</p>
             */
            public Builder usedCredit(java.util.List<UsedCredit> usedCredit) {
                this.usedCredit = usedCredit;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
