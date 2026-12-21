// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSasApplicationsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSasApplicationsResponseBody</p>
 */
public class DescribeSasApplicationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Applications")
    private java.util.List<Applications> applications;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeSasApplicationsResponseBody(Builder builder) {
        this.applications = builder.applications;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasApplicationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applications
     */
    public java.util.List<Applications> getApplications() {
        return this.applications;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Applications> applications; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSasApplicationsResponseBody model) {
            this.applications = model.applications;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The application information.</p>
         */
        public Builder applications(java.util.List<Applications> applications) {
            this.applications = applications;
            return this;
        }

        /**
         * <p>This parameter is not returned currently.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>This parameter is not returned currently.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>50F8D79E-DE60-533E-892A-96D6C633D114</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of application groups that meet the query conditions. If a sort field is specified, TotalCount still returns the total number of matched application groups.</p>
         * 
         * <strong>example:</strong>
         * <p>39</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSasApplicationsResponseBody build() {
            return new DescribeSasApplicationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSasApplicationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSasApplicationsResponseBody</p>
     */
    public static class ApplicationConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckTimeout")
        private Long checkTimeout;

        @com.aliyun.core.annotation.NameInMap("CheckTypes")
        private java.util.List<String> checkTypes;

        @com.aliyun.core.annotation.NameInMap("CloseMem")
        private Boolean closeMem;

        @com.aliyun.core.annotation.NameInMap("CloseMemEnable")
        private String closeMemEnable;

        @com.aliyun.core.annotation.NameInMap("CloseWeak")
        private Boolean closeWeak;

        @com.aliyun.core.annotation.NameInMap("CloseWeakEnable")
        private String closeWeakEnable;

        @com.aliyun.core.annotation.NameInMap("CustomHeader")
        private String customHeader;

        @com.aliyun.core.annotation.NameInMap("DubboEnable")
        private Boolean dubboEnable;

        @com.aliyun.core.annotation.NameInMap("MonitorCpuMax")
        private Long monitorCpuMax;

        @com.aliyun.core.annotation.NameInMap("MonitorEnable")
        private Boolean monitorEnable;

        @com.aliyun.core.annotation.NameInMap("MonitorJvmMemoryAvailableMin")
        private Long monitorJvmMemoryAvailableMin;

        @com.aliyun.core.annotation.NameInMap("MonitorJvmMemoryPercentMax")
        private Long monitorJvmMemoryPercentMax;

        @com.aliyun.core.annotation.NameInMap("MultipartHardening")
        private Boolean multipartHardening;

        @com.aliyun.core.annotation.NameInMap("ProtectionMode")
        private String protectionMode;

        @com.aliyun.core.annotation.NameInMap("ProtectionSwitch")
        private Boolean protectionSwitch;

        @com.aliyun.core.annotation.NameInMap("RuleGroupId")
        private String ruleGroupId;

        @com.aliyun.core.annotation.NameInMap("URLCheckTimeout")
        private Long URLCheckTimeout;

        @com.aliyun.core.annotation.NameInMap("WhitelistAISwitch")
        private Boolean whitelistAISwitch;

        private ApplicationConfig(Builder builder) {
            this.checkTimeout = builder.checkTimeout;
            this.checkTypes = builder.checkTypes;
            this.closeMem = builder.closeMem;
            this.closeMemEnable = builder.closeMemEnable;
            this.closeWeak = builder.closeWeak;
            this.closeWeakEnable = builder.closeWeakEnable;
            this.customHeader = builder.customHeader;
            this.dubboEnable = builder.dubboEnable;
            this.monitorCpuMax = builder.monitorCpuMax;
            this.monitorEnable = builder.monitorEnable;
            this.monitorJvmMemoryAvailableMin = builder.monitorJvmMemoryAvailableMin;
            this.monitorJvmMemoryPercentMax = builder.monitorJvmMemoryPercentMax;
            this.multipartHardening = builder.multipartHardening;
            this.protectionMode = builder.protectionMode;
            this.protectionSwitch = builder.protectionSwitch;
            this.ruleGroupId = builder.ruleGroupId;
            this.URLCheckTimeout = builder.URLCheckTimeout;
            this.whitelistAISwitch = builder.whitelistAISwitch;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApplicationConfig create() {
            return builder().build();
        }

        /**
         * @return checkTimeout
         */
        public Long getCheckTimeout() {
            return this.checkTimeout;
        }

        /**
         * @return checkTypes
         */
        public java.util.List<String> getCheckTypes() {
            return this.checkTypes;
        }

        /**
         * @return closeMem
         */
        public Boolean getCloseMem() {
            return this.closeMem;
        }

        /**
         * @return closeMemEnable
         */
        public String getCloseMemEnable() {
            return this.closeMemEnable;
        }

        /**
         * @return closeWeak
         */
        public Boolean getCloseWeak() {
            return this.closeWeak;
        }

        /**
         * @return closeWeakEnable
         */
        public String getCloseWeakEnable() {
            return this.closeWeakEnable;
        }

        /**
         * @return customHeader
         */
        public String getCustomHeader() {
            return this.customHeader;
        }

        /**
         * @return dubboEnable
         */
        public Boolean getDubboEnable() {
            return this.dubboEnable;
        }

        /**
         * @return monitorCpuMax
         */
        public Long getMonitorCpuMax() {
            return this.monitorCpuMax;
        }

        /**
         * @return monitorEnable
         */
        public Boolean getMonitorEnable() {
            return this.monitorEnable;
        }

        /**
         * @return monitorJvmMemoryAvailableMin
         */
        public Long getMonitorJvmMemoryAvailableMin() {
            return this.monitorJvmMemoryAvailableMin;
        }

        /**
         * @return monitorJvmMemoryPercentMax
         */
        public Long getMonitorJvmMemoryPercentMax() {
            return this.monitorJvmMemoryPercentMax;
        }

        /**
         * @return multipartHardening
         */
        public Boolean getMultipartHardening() {
            return this.multipartHardening;
        }

        /**
         * @return protectionMode
         */
        public String getProtectionMode() {
            return this.protectionMode;
        }

        /**
         * @return protectionSwitch
         */
        public Boolean getProtectionSwitch() {
            return this.protectionSwitch;
        }

        /**
         * @return ruleGroupId
         */
        public String getRuleGroupId() {
            return this.ruleGroupId;
        }

        /**
         * @return URLCheckTimeout
         */
        public Long getURLCheckTimeout() {
            return this.URLCheckTimeout;
        }

        /**
         * @return whitelistAISwitch
         */
        public Boolean getWhitelistAISwitch() {
            return this.whitelistAISwitch;
        }

        public static final class Builder {
            private Long checkTimeout; 
            private java.util.List<String> checkTypes; 
            private Boolean closeMem; 
            private String closeMemEnable; 
            private Boolean closeWeak; 
            private String closeWeakEnable; 
            private String customHeader; 
            private Boolean dubboEnable; 
            private Long monitorCpuMax; 
            private Boolean monitorEnable; 
            private Long monitorJvmMemoryAvailableMin; 
            private Long monitorJvmMemoryPercentMax; 
            private Boolean multipartHardening; 
            private String protectionMode; 
            private Boolean protectionSwitch; 
            private String ruleGroupId; 
            private Long URLCheckTimeout; 
            private Boolean whitelistAISwitch; 

            private Builder() {
            } 

            private Builder(ApplicationConfig model) {
                this.checkTimeout = model.checkTimeout;
                this.checkTypes = model.checkTypes;
                this.closeMem = model.closeMem;
                this.closeMemEnable = model.closeMemEnable;
                this.closeWeak = model.closeWeak;
                this.closeWeakEnable = model.closeWeakEnable;
                this.customHeader = model.customHeader;
                this.dubboEnable = model.dubboEnable;
                this.monitorCpuMax = model.monitorCpuMax;
                this.monitorEnable = model.monitorEnable;
                this.monitorJvmMemoryAvailableMin = model.monitorJvmMemoryAvailableMin;
                this.monitorJvmMemoryPercentMax = model.monitorJvmMemoryPercentMax;
                this.multipartHardening = model.multipartHardening;
                this.protectionMode = model.protectionMode;
                this.protectionSwitch = model.protectionSwitch;
                this.ruleGroupId = model.ruleGroupId;
                this.URLCheckTimeout = model.URLCheckTimeout;
                this.whitelistAISwitch = model.whitelistAISwitch;
            } 

            /**
             * <p>The detection timeout period. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder checkTimeout(Long checkTimeout) {
                this.checkTimeout = checkTimeout;
                return this;
            }

            /**
             * <p>The check types.</p>
             */
            public Builder checkTypes(java.util.List<String> checkTypes) {
                this.checkTypes = checkTypes;
                return this;
            }

            /**
             * <p>Specifies whether to disable in-memory webshell detection. This parameter applies only to Java applications. Valid values:</p>
             * <ul>
             * <li>true: Disable detection.</li>
             * <li>false: Enable detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder closeMem(Boolean closeMem) {
                this.closeMem = closeMem;
                return this;
            }

            /**
             * <p>Specifies whether to disable in-memory webshell detection. This parameter applies only to Java applications. Valid values:</p>
             * <ul>
             * <li>true: Disable detection.</li>
             * <li>false: Enable detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder closeMemEnable(String closeMemEnable) {
                this.closeMemEnable = closeMemEnable;
                return this;
            }

            /**
             * <p>Specifies whether to disable weakness detection. This parameter applies only to Java application groups. Valid values:</p>
             * <ul>
             * <li>true: Disable detection.</li>
             * <li>false: Enable detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder closeWeak(Boolean closeWeak) {
                this.closeWeak = closeWeak;
                return this;
            }

            /**
             * <p>Specifies whether to disable weakness detection. This parameter applies only to Java application groups. Valid values:</p>
             * <ul>
             * <li>true: Disable detection.</li>
             * <li>false: Enable detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder closeWeakEnable(String closeWeakEnable) {
                this.closeWeakEnable = closeWeakEnable;
                return this;
            }

            /**
             * <p>The method used to determine the source IP address. A value of default indicates that the default request header configuration is used.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder customHeader(String customHeader) {
                this.customHeader = customHeader;
                return this;
            }

            /**
             * <p>Specifies whether to enable the Java RASP probe to detect the Dubbo protocol. This parameter applies only to Java applications. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             */
            public Builder dubboEnable(Boolean dubboEnable) {
                this.dubboEnable = dubboEnable;
                return this;
            }

            /**
             * <p>The maximum CPU usage ratio in the host or container environment.</p>
             * 
             * <strong>example:</strong>
             * <p>95</p>
             */
            public Builder monitorCpuMax(Long monitorCpuMax) {
                this.monitorCpuMax = monitorCpuMax;
                return this;
            }

            /**
             * <p>The runtime circuit breaking configuration switch. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder monitorEnable(Boolean monitorEnable) {
                this.monitorEnable = monitorEnable;
                return this;
            }

            /**
             * <p>The lower limit of the remaining JVM heap memory that triggers runtime circuit breaking. Unit: MB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder monitorJvmMemoryAvailableMin(Long monitorJvmMemoryAvailableMin) {
                this.monitorJvmMemoryAvailableMin = monitorJvmMemoryAvailableMin;
                return this;
            }

            /**
             * <p>The maximum percentage of JVM memory usage to monitor. The value is an integer percentage. For example, 95 indicates 95%.</p>
             * 
             * <strong>example:</strong>
             * <p>98</p>
             */
            public Builder monitorJvmMemoryPercentMax(Long monitorJvmMemoryPercentMax) {
                this.monitorJvmMemoryPercentMax = monitorJvmMemoryPercentMax;
                return this;
            }

            /**
             * <p>The PHP multipart hardening switch. This parameter applies only to PHP application groups. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             */
            public Builder multipartHardening(Boolean multipartHardening) {
                this.multipartHardening = multipartHardening;
                return this;
            }

            /**
             * <p>The protection pattern. Valid values:</p>
             * <ul>
             * <li>monitor: Monitoring.</li>
             * <li>block: Blocking.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>block</p>
             */
            public Builder protectionMode(String protectionMode) {
                this.protectionMode = protectionMode;
                return this;
            }

            /**
             * <p>The protection status. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder protectionSwitch(Boolean protectionSwitch) {
                this.protectionSwitch = protectionSwitch;
                return this;
            }

            /**
             * <p>The ID of the mitigation policies group.</p>
             * 
             * <strong>example:</strong>
             * <p>65792b190befc52f9e3b****</p>
             */
            public Builder ruleGroupId(String ruleGroupId) {
                this.ruleGroupId = ruleGroupId;
                return this;
            }

            /**
             * <p>The URL request timeout period. Unit: milliseconds. Default value: 200.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder URLCheckTimeout(Long URLCheckTimeout) {
                this.URLCheckTimeout = URLCheckTimeout;
                return this;
            }

            /**
             * <p>The intelligent whitelisting switch. After this feature is enabled, the large language model can automatically generate intelligent whitelists for alerts generated by the application group to assist in protection. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             */
            public Builder whitelistAISwitch(Boolean whitelistAISwitch) {
                this.whitelistAISwitch = whitelistAISwitch;
                return this;
            }

            public ApplicationConfig build() {
                return new ApplicationConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSasApplicationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSasApplicationsResponseBody</p>
     */
    public static class Applications extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplicationConfig")
        private ApplicationConfig applicationConfig;

        @com.aliyun.core.annotation.NameInMap("ApplicationId")
        private String applicationId;

        @com.aliyun.core.annotation.NameInMap("ApplicationName")
        private String applicationName;

        @com.aliyun.core.annotation.NameInMap("ApplicationNote")
        private String applicationNote;

        @com.aliyun.core.annotation.NameInMap("RaspType")
        private String raspType;

        private Applications(Builder builder) {
            this.applicationConfig = builder.applicationConfig;
            this.applicationId = builder.applicationId;
            this.applicationName = builder.applicationName;
            this.applicationNote = builder.applicationNote;
            this.raspType = builder.raspType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Applications create() {
            return builder().build();
        }

        /**
         * @return applicationConfig
         */
        public ApplicationConfig getApplicationConfig() {
            return this.applicationConfig;
        }

        /**
         * @return applicationId
         */
        public String getApplicationId() {
            return this.applicationId;
        }

        /**
         * @return applicationName
         */
        public String getApplicationName() {
            return this.applicationName;
        }

        /**
         * @return applicationNote
         */
        public String getApplicationNote() {
            return this.applicationNote;
        }

        /**
         * @return raspType
         */
        public String getRaspType() {
            return this.raspType;
        }

        public static final class Builder {
            private ApplicationConfig applicationConfig; 
            private String applicationId; 
            private String applicationName; 
            private String applicationNote; 
            private String raspType; 

            private Builder() {
            } 

            private Builder(Applications model) {
                this.applicationConfig = model.applicationConfig;
                this.applicationId = model.applicationId;
                this.applicationName = model.applicationName;
                this.applicationNote = model.applicationNote;
                this.raspType = model.raspType;
            } 

            /**
             * <p>The application configuration.</p>
             */
            public Builder applicationConfig(ApplicationConfig applicationConfig) {
                this.applicationConfig = applicationConfig;
                return this;
            }

            /**
             * <p>The application ID.</p>
             * 
             * <strong>example:</strong>
             * <p>67e280fb866f097cf07d****</p>
             */
            public Builder applicationId(String applicationId) {
                this.applicationId = applicationId;
                return this;
            }

            /**
             * <p>The name of the application group.</p>
             * 
             * <strong>example:</strong>
             * <p>PAIMON</p>
             */
            public Builder applicationName(String applicationName) {
                this.applicationName = applicationName;
                return this;
            }

            /**
             * <p>The remark.</p>
             * 
             * <strong>example:</strong>
             * <p>PHP application protection</p>
             */
            public Builder applicationNote(String applicationNote) {
                this.applicationNote = applicationNote;
                return this;
            }

            /**
             * <p>The application language.</p>
             * 
             * <strong>example:</strong>
             * <p>java</p>
             */
            public Builder raspType(String raspType) {
                this.raspType = raspType;
                return this;
            }

            public Applications build() {
                return new Applications(this);
            } 

        } 

    }
}
