// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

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
 * {@link ListAuditRiskRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAuditRiskRulesResponseBody</p>
 */
public class ListAuditRiskRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListAuditRiskRulesResponseBody(Builder builder) {
        this.currentPage = builder.currentPage;
        this.items = builder.items;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAuditRiskRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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
        private Integer currentPage; 
        private java.util.List<Items> items; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAuditRiskRulesResponseBody model) {
            this.currentPage = model.currentPage;
            this.items = model.items;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The page number of the returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The list of audit risk rule records on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the API request.</p>
         * 
         * <strong>example:</strong>
         * <p>B0A9109F-3413-4C7C-8E56-16C3EF8159A2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of rule records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAuditRiskRulesResponseBody build() {
            return new ListAuditRiskRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAuditRiskRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuditRiskRulesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlarmCount")
        private Long alarmCount;

        @com.aliyun.core.annotation.NameInMap("AlarmSource")
        private String alarmSource;

        @com.aliyun.core.annotation.NameInMap("AlertFrequency")
        private String alertFrequency;

        @com.aliyun.core.annotation.NameInMap("ClientIpCount")
        private Long clientIpCount;

        @com.aliyun.core.annotation.NameInMap("FirstAlarmTime")
        private Long firstAlarmTime;

        @com.aliyun.core.annotation.NameInMap("HandleMarkTime")
        private Long handleMarkTime;

        @com.aliyun.core.annotation.NameInMap("HandleStatus")
        private String handleStatus;

        @com.aliyun.core.annotation.NameInMap("InstanceCount")
        private Long instanceCount;

        @com.aliyun.core.annotation.NameInMap("LastAlarmTime")
        private Long lastAlarmTime;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("ModelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("RiskHandleId")
        private Long riskHandleId;

        @com.aliyun.core.annotation.NameInMap("RiskId")
        private Long riskId;

        @com.aliyun.core.annotation.NameInMap("RuleCategoryId")
        private Long ruleCategoryId;

        @com.aliyun.core.annotation.NameInMap("RuleCategoryName")
        private String ruleCategoryName;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private Long ruleId;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("SupportAi")
        private Boolean supportAi;

        @com.aliyun.core.annotation.NameInMap("TotalAlarmCount")
        private Long totalAlarmCount;

        @com.aliyun.core.annotation.NameInMap("TotalClientIpCount")
        private Long totalClientIpCount;

        @com.aliyun.core.annotation.NameInMap("TotalInstanceCount")
        private Long totalInstanceCount;

        @com.aliyun.core.annotation.NameInMap("TotalUserNameCount")
        private Long totalUserNameCount;

        @com.aliyun.core.annotation.NameInMap("UserNameCount")
        private Long userNameCount;

        @com.aliyun.core.annotation.NameInMap("WarnLevel")
        private Integer warnLevel;

        @com.aliyun.core.annotation.NameInMap("WarnLevelName")
        private String warnLevelName;

        private Items(Builder builder) {
            this.alarmCount = builder.alarmCount;
            this.alarmSource = builder.alarmSource;
            this.alertFrequency = builder.alertFrequency;
            this.clientIpCount = builder.clientIpCount;
            this.firstAlarmTime = builder.firstAlarmTime;
            this.handleMarkTime = builder.handleMarkTime;
            this.handleStatus = builder.handleStatus;
            this.instanceCount = builder.instanceCount;
            this.lastAlarmTime = builder.lastAlarmTime;
            this.modelId = builder.modelId;
            this.modelName = builder.modelName;
            this.productCode = builder.productCode;
            this.riskHandleId = builder.riskHandleId;
            this.riskId = builder.riskId;
            this.ruleCategoryId = builder.ruleCategoryId;
            this.ruleCategoryName = builder.ruleCategoryName;
            this.ruleId = builder.ruleId;
            this.ruleName = builder.ruleName;
            this.supportAi = builder.supportAi;
            this.totalAlarmCount = builder.totalAlarmCount;
            this.totalClientIpCount = builder.totalClientIpCount;
            this.totalInstanceCount = builder.totalInstanceCount;
            this.totalUserNameCount = builder.totalUserNameCount;
            this.userNameCount = builder.userNameCount;
            this.warnLevel = builder.warnLevel;
            this.warnLevelName = builder.warnLevelName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return alarmCount
         */
        public Long getAlarmCount() {
            return this.alarmCount;
        }

        /**
         * @return alarmSource
         */
        public String getAlarmSource() {
            return this.alarmSource;
        }

        /**
         * @return alertFrequency
         */
        public String getAlertFrequency() {
            return this.alertFrequency;
        }

        /**
         * @return clientIpCount
         */
        public Long getClientIpCount() {
            return this.clientIpCount;
        }

        /**
         * @return firstAlarmTime
         */
        public Long getFirstAlarmTime() {
            return this.firstAlarmTime;
        }

        /**
         * @return handleMarkTime
         */
        public Long getHandleMarkTime() {
            return this.handleMarkTime;
        }

        /**
         * @return handleStatus
         */
        public String getHandleStatus() {
            return this.handleStatus;
        }

        /**
         * @return instanceCount
         */
        public Long getInstanceCount() {
            return this.instanceCount;
        }

        /**
         * @return lastAlarmTime
         */
        public Long getLastAlarmTime() {
            return this.lastAlarmTime;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return riskHandleId
         */
        public Long getRiskHandleId() {
            return this.riskHandleId;
        }

        /**
         * @return riskId
         */
        public Long getRiskId() {
            return this.riskId;
        }

        /**
         * @return ruleCategoryId
         */
        public Long getRuleCategoryId() {
            return this.ruleCategoryId;
        }

        /**
         * @return ruleCategoryName
         */
        public String getRuleCategoryName() {
            return this.ruleCategoryName;
        }

        /**
         * @return ruleId
         */
        public Long getRuleId() {
            return this.ruleId;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return supportAi
         */
        public Boolean getSupportAi() {
            return this.supportAi;
        }

        /**
         * @return totalAlarmCount
         */
        public Long getTotalAlarmCount() {
            return this.totalAlarmCount;
        }

        /**
         * @return totalClientIpCount
         */
        public Long getTotalClientIpCount() {
            return this.totalClientIpCount;
        }

        /**
         * @return totalInstanceCount
         */
        public Long getTotalInstanceCount() {
            return this.totalInstanceCount;
        }

        /**
         * @return totalUserNameCount
         */
        public Long getTotalUserNameCount() {
            return this.totalUserNameCount;
        }

        /**
         * @return userNameCount
         */
        public Long getUserNameCount() {
            return this.userNameCount;
        }

        /**
         * @return warnLevel
         */
        public Integer getWarnLevel() {
            return this.warnLevel;
        }

        /**
         * @return warnLevelName
         */
        public String getWarnLevelName() {
            return this.warnLevelName;
        }

        public static final class Builder {
            private Long alarmCount; 
            private String alarmSource; 
            private String alertFrequency; 
            private Long clientIpCount; 
            private Long firstAlarmTime; 
            private Long handleMarkTime; 
            private String handleStatus; 
            private Long instanceCount; 
            private Long lastAlarmTime; 
            private String modelId; 
            private String modelName; 
            private String productCode; 
            private Long riskHandleId; 
            private Long riskId; 
            private Long ruleCategoryId; 
            private String ruleCategoryName; 
            private Long ruleId; 
            private String ruleName; 
            private Boolean supportAi; 
            private Long totalAlarmCount; 
            private Long totalClientIpCount; 
            private Long totalInstanceCount; 
            private Long totalUserNameCount; 
            private Long userNameCount; 
            private Integer warnLevel; 
            private String warnLevelName; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.alarmCount = model.alarmCount;
                this.alarmSource = model.alarmSource;
                this.alertFrequency = model.alertFrequency;
                this.clientIpCount = model.clientIpCount;
                this.firstAlarmTime = model.firstAlarmTime;
                this.handleMarkTime = model.handleMarkTime;
                this.handleStatus = model.handleStatus;
                this.instanceCount = model.instanceCount;
                this.lastAlarmTime = model.lastAlarmTime;
                this.modelId = model.modelId;
                this.modelName = model.modelName;
                this.productCode = model.productCode;
                this.riskHandleId = model.riskHandleId;
                this.riskId = model.riskId;
                this.ruleCategoryId = model.ruleCategoryId;
                this.ruleCategoryName = model.ruleCategoryName;
                this.ruleId = model.ruleId;
                this.ruleName = model.ruleName;
                this.supportAi = model.supportAi;
                this.totalAlarmCount = model.totalAlarmCount;
                this.totalClientIpCount = model.totalClientIpCount;
                this.totalInstanceCount = model.totalInstanceCount;
                this.totalUserNameCount = model.totalUserNameCount;
                this.userNameCount = model.userNameCount;
                this.warnLevel = model.warnLevel;
                this.warnLevelName = model.warnLevelName;
            } 

            /**
             * <p>The number of unhandled alerts in the risk record.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder alarmCount(Long alarmCount) {
                this.alarmCount = alarmCount;
                return this;
            }

            /**
             * <p>The source of the alert. Valid values: <code>DSC</code> (audit alerts) and <code>DSC_SLOW_SQL</code> (slow query logs).</p>
             * 
             * <strong>example:</strong>
             * <p>DSC</p>
             */
            public Builder alarmSource(String alarmSource) {
                this.alarmSource = alarmSource;
                return this;
            }

            /**
             * <p>The alert frequency calculated over a 24-hour period, expressed as the number of alerts per day, such as <code>1 alert/day</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>1 alert/day</p>
             */
            public Builder alertFrequency(String alertFrequency) {
                this.alertFrequency = alertFrequency;
                return this;
            }

            /**
             * <p>The number of client IP addresses involved in unhandled alerts. The IP addresses are deduplicated by client IP address (<code>ClientIp</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder clientIpCount(Long clientIpCount) {
                this.clientIpCount = clientIpCount;
                return this;
            }

            /**
             * <p>The time when the first alert was triggered for the risk record. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1792482468000</p>
             */
            public Builder firstAlarmTime(Long firstAlarmTime) {
                this.firstAlarmTime = firstAlarmTime;
                return this;
            }

            /**
             * <p>The time when the risk handling status was marked. The value is a UNIX timestamp in milliseconds. If the risk is unhandled, <code>0</code> is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>1794382155179</p>
             */
            public Builder handleMarkTime(Long handleMarkTime) {
                this.handleMarkTime = handleMarkTime;
                return this;
            }

            /**
             * <p>The risk handling status. Valid values: <code>UNPROCESSED</code> (unhandled), <code>PROCESSING</code> (processing), <code>PROCESSED</code> (handled), <code>PART_PROCESSED</code> (partially handled), and <code>FAIL_PROCESSED</code> (handling failed).</p>
             * 
             * <strong>example:</strong>
             * <p>PROCESSED</p>
             */
            public Builder handleStatus(String handleStatus) {
                this.handleStatus = handleStatus;
                return this;
            }

            /**
             * <p>The number of asset instances involved in unhandled alerts. The instances are deduplicated.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder instanceCount(Long instanceCount) {
                this.instanceCount = instanceCount;
                return this;
            }

            /**
             * <p>The time when the last alert was triggered for the risk record. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1794363206000</p>
             */
            public Builder lastAlarmTime(Long lastAlarmTime) {
                this.lastAlarmTime = lastAlarmTime;
                return this;
            }

            /**
             * <p>The IDs of the sensitive data detection models associated with the rule. Multiple IDs are separated by commas (<code>,</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>2535,2591</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The names of the sensitive data detection models associated with the rule. Multiple names are separated by commas (<code>,</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>Mobile phone number (Chinese mainland), ID card number (Chinese mainland)</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The code of the cloud service associated with the risk record. Valid values: <code>ODPS</code>, <code>OSS</code>, <code>ADS</code>, <code>OTS</code>, <code>RDS</code>, <code>SelfDB</code>, <code>DRDS</code>, <code>POLARDB</code>, <code>GPDB</code>, <code>OB</code>, <code>MongoDB</code>, <code>PPAS</code>, <code>DataHub</code>, <code>CDP</code>, <code>DbAudit</code>, <code>DataWorks</code>, <code>Redis</code>, <code>Dataphin</code>, <code>PolarDBX2</code>, <code>SLS</code>, <code>CPFS</code>, <code>Lindorm</code>, <code>AiAgent</code>, and <code>NAS</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>ODPS</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The ID of the risk handling record. This parameter is empty if the risk is unhandled.</p>
             * 
             * <strong>example:</strong>
             * <p>10092</p>
             */
            public Builder riskHandleId(Long riskHandleId) {
                this.riskHandleId = riskHandleId;
                return this;
            }

            /**
             * <p>The ID of the risk record.</p>
             * 
             * <strong>example:</strong>
             * <p>10000123456</p>
             */
            public Builder riskId(Long riskId) {
                this.riskId = riskId;
                return this;
            }

            /**
             * <p>The ID of the category to which the rule belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder ruleCategoryId(Long ruleCategoryId) {
                this.ruleCategoryId = ruleCategoryId;
                return this;
            }

            /**
             * <p>The name of the category to which the rule belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>SQL injection bypass attempt</p>
             */
            public Builder ruleCategoryName(String ruleCategoryName) {
                this.ruleCategoryName = ruleCategoryName;
                return this;
            }

            /**
             * <p>The ID of the audit risk rule.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder ruleId(Long ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The name of the audit risk rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Abnormal database operation audit</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>Specifies whether AI-based analysis is supported. Valid values: <code>true</code> (supported) and <code>false</code> (not supported).</p>
             */
            public Builder supportAi(Boolean supportAi) {
                this.supportAi = supportAi;
                return this;
            }

            /**
             * <p>The total number of historical alerts for the risk record.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder totalAlarmCount(Long totalAlarmCount) {
                this.totalAlarmCount = totalAlarmCount;
                return this;
            }

            /**
             * <p>The total number of client IP addresses involved in historical alerts. The IP addresses are deduplicated by client IP address (<code>ClientIp</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder totalClientIpCount(Long totalClientIpCount) {
                this.totalClientIpCount = totalClientIpCount;
                return this;
            }

            /**
             * <p>The total number of asset instances involved in historical alerts. The instances are deduplicated.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder totalInstanceCount(Long totalInstanceCount) {
                this.totalInstanceCount = totalInstanceCount;
                return this;
            }

            /**
             * <p>The total number of accounts involved in historical alerts. The accounts are deduplicated by username (<code>userName</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalUserNameCount(Long totalUserNameCount) {
                this.totalUserNameCount = totalUserNameCount;
                return this;
            }

            /**
             * <p>The number of accounts involved in unhandled alerts. The accounts are deduplicated by username (<code>userName</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder userNameCount(Long userNameCount) {
                this.userNameCount = userNameCount;
                return this;
            }

            /**
             * <p>The code of the risk level. Valid values: <code>1</code> (low risk), <code>2</code> (medium risk), and <code>3</code> (high risk).</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder warnLevel(Integer warnLevel) {
                this.warnLevel = warnLevel;
                return this;
            }

            /**
             * <p>The name of the risk level. Valid values: <code>Low risk</code>, <code>Medium risk</code>, and <code>High risk</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>High risk</p>
             */
            public Builder warnLevelName(String warnLevelName) {
                this.warnLevelName = warnLevelName;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
