// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeIntelligentAuditConfigsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeIntelligentAuditConfigsResponseBody</p>
 */
public class DescribeIntelligentAuditConfigsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EnabledCount")
    private Integer enabledCount;

    @com.aliyun.core.annotation.NameInMap("FailedCount")
    private Integer failedCount;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PageCount")
    private Integer pageCount;

    @com.aliyun.core.annotation.NameInMap("PendingCount")
    private Integer pendingCount;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeIntelligentAuditConfigsResponseBody(Builder builder) {
        this.enabledCount = builder.enabledCount;
        this.failedCount = builder.failedCount;
        this.items = builder.items;
        this.nextToken = builder.nextToken;
        this.pageCount = builder.pageCount;
        this.pendingCount = builder.pendingCount;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIntelligentAuditConfigsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enabledCount
     */
    public Integer getEnabledCount() {
        return this.enabledCount;
    }

    /**
     * @return failedCount
     */
    public Integer getFailedCount() {
        return this.failedCount;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pageCount
     */
    public Integer getPageCount() {
        return this.pageCount;
    }

    /**
     * @return pendingCount
     */
    public Integer getPendingCount() {
        return this.pendingCount;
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
        private Integer enabledCount; 
        private Integer failedCount; 
        private java.util.List<Items> items; 
        private String nextToken; 
        private Integer pageCount; 
        private Integer pendingCount; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeIntelligentAuditConfigsResponseBody model) {
            this.enabledCount = model.enabledCount;
            this.failedCount = model.failedCount;
            this.items = model.items;
            this.nextToken = model.nextToken;
            this.pageCount = model.pageCount;
            this.pendingCount = model.pendingCount;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The number of instances for which SQL analysis is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enabledCount(Integer enabledCount) {
            this.enabledCount = enabledCount;
            return this;
        }

        /**
         * <p>The number of instances that failed to be queried or configured.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder failedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }

        /**
         * <p>The list of SQL analysis configurations for instances.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;AuditEnabled&quot;:false,&quot;AuditRetentionDays&quot;:7,&quot;AuditStatus&quot;:&quot;ACTIVE&quot;,&quot;ConfigUpdatedAt&quot;:1796083200000,&quot;DBInstanceName&quot;:&quot;rm-example&quot;,&quot;DeliveryMode&quot;:&quot;delivery-mode-from-response&quot;,&quot;Engine&quot;:&quot;mysql&quot;,&quot;ErrorCode&quot;:&quot;example&quot;,&quot;ErrorMessage&quot;:&quot;example&quot;,&quot;KeepOldAudit&quot;:false,&quot;LastTaskId&quot;:1,&quot;PendingReason&quot;:&quot;example&quot;,&quot;RegionId&quot;:&quot;cn-beijing&quot;,&quot;RetentionCleanupEnabled&quot;:false}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The cursor for the next page. An empty value indicates that the last page is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-from-previous-response</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The number of instances returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageCount(Integer pageCount) {
            this.pageCount = pageCount;
            return this;
        }

        /**
         * <p>The number of instances whose configurations are being changed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pendingCount(Integer pendingCount) {
            this.pendingCount = pendingCount;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>4C467B38-3910-447D-87BC-AC049166F216</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of returned instances in specified instance mode. This field is not returned in discovery mode.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeIntelligentAuditConfigsResponseBody build() {
            return new DescribeIntelligentAuditConfigsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeIntelligentAuditConfigsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIntelligentAuditConfigsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuditEnabled")
        private Boolean auditEnabled;

        @com.aliyun.core.annotation.NameInMap("AuditRetentionDays")
        private Integer auditRetentionDays;

        @com.aliyun.core.annotation.NameInMap("AuditStatus")
        private String auditStatus;

        @com.aliyun.core.annotation.NameInMap("ConfigUpdatedAt")
        private Long configUpdatedAt;

        @com.aliyun.core.annotation.NameInMap("DBInstanceName")
        private String DBInstanceName;

        @com.aliyun.core.annotation.NameInMap("DeliveryMode")
        private String deliveryMode;

        @com.aliyun.core.annotation.NameInMap("Engine")
        private String engine;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("KeepOldAudit")
        private Boolean keepOldAudit;

        @com.aliyun.core.annotation.NameInMap("LastTaskId")
        private Long lastTaskId;

        @com.aliyun.core.annotation.NameInMap("PendingReason")
        private String pendingReason;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RetentionCleanupEnabled")
        private Boolean retentionCleanupEnabled;

        private Items(Builder builder) {
            this.auditEnabled = builder.auditEnabled;
            this.auditRetentionDays = builder.auditRetentionDays;
            this.auditStatus = builder.auditStatus;
            this.configUpdatedAt = builder.configUpdatedAt;
            this.DBInstanceName = builder.DBInstanceName;
            this.deliveryMode = builder.deliveryMode;
            this.engine = builder.engine;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.keepOldAudit = builder.keepOldAudit;
            this.lastTaskId = builder.lastTaskId;
            this.pendingReason = builder.pendingReason;
            this.regionId = builder.regionId;
            this.retentionCleanupEnabled = builder.retentionCleanupEnabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return auditEnabled
         */
        public Boolean getAuditEnabled() {
            return this.auditEnabled;
        }

        /**
         * @return auditRetentionDays
         */
        public Integer getAuditRetentionDays() {
            return this.auditRetentionDays;
        }

        /**
         * @return auditStatus
         */
        public String getAuditStatus() {
            return this.auditStatus;
        }

        /**
         * @return configUpdatedAt
         */
        public Long getConfigUpdatedAt() {
            return this.configUpdatedAt;
        }

        /**
         * @return DBInstanceName
         */
        public String getDBInstanceName() {
            return this.DBInstanceName;
        }

        /**
         * @return deliveryMode
         */
        public String getDeliveryMode() {
            return this.deliveryMode;
        }

        /**
         * @return engine
         */
        public String getEngine() {
            return this.engine;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return keepOldAudit
         */
        public Boolean getKeepOldAudit() {
            return this.keepOldAudit;
        }

        /**
         * @return lastTaskId
         */
        public Long getLastTaskId() {
            return this.lastTaskId;
        }

        /**
         * @return pendingReason
         */
        public String getPendingReason() {
            return this.pendingReason;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return retentionCleanupEnabled
         */
        public Boolean getRetentionCleanupEnabled() {
            return this.retentionCleanupEnabled;
        }

        public static final class Builder {
            private Boolean auditEnabled; 
            private Integer auditRetentionDays; 
            private String auditStatus; 
            private Long configUpdatedAt; 
            private String DBInstanceName; 
            private String deliveryMode; 
            private String engine; 
            private String errorCode; 
            private String errorMessage; 
            private Boolean keepOldAudit; 
            private Long lastTaskId; 
            private String pendingReason; 
            private String regionId; 
            private Boolean retentionCleanupEnabled; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.auditEnabled = model.auditEnabled;
                this.auditRetentionDays = model.auditRetentionDays;
                this.auditStatus = model.auditStatus;
                this.configUpdatedAt = model.configUpdatedAt;
                this.DBInstanceName = model.DBInstanceName;
                this.deliveryMode = model.deliveryMode;
                this.engine = model.engine;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.keepOldAudit = model.keepOldAudit;
                this.lastTaskId = model.lastTaskId;
                this.pendingReason = model.pendingReason;
                this.regionId = model.regionId;
                this.retentionCleanupEnabled = model.retentionCleanupEnabled;
            } 

            /**
             * <p>The SQL analysis switch flag. This field is read separately from AuditStatus. Do not infer that SQL analysis is enabled based solely on a successful request.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder auditEnabled(Boolean auditEnabled) {
                this.auditEnabled = auditEnabled;
                return this;
            }

            /**
             * <p>The retention period of SQL analysis details for the instance, in days. Valid values: 7, 30, 90, 180, and 365. If this parameter is omitted, the existing configuration is retained. The default value for the first configuration is 7.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder auditRetentionDays(Integer auditRetentionDays) {
                this.auditRetentionDays = auditRetentionDays;
                return this;
            }

            /**
             * <p>The current status of SQL analysis. Valid values: DISABLED, PENDING, ACTIVE, FAILED, UNKNOWN, and UNSUPPORTED. PENDING indicates that the configuration is not complete.</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVE</p>
             */
            public Builder auditStatus(String auditStatus) {
                this.auditStatus = auditStatus;
                return this;
            }

            /**
             * <p>The time when the configuration was updated. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1796083200000</p>
             */
            public Builder configUpdatedAt(Long configUpdatedAt) {
                this.configUpdatedAt = configUpdatedAt;
                return this;
            }

            /**
             * <p>The ID of the ApsaraDB RDS instance. The instance must belong to the current caller account.</p>
             * 
             * <strong>example:</strong>
             * <p>rm-example</p>
             */
            public Builder DBInstanceName(String DBInstanceName) {
                this.DBInstanceName = DBInstanceName;
                return this;
            }

            /**
             * <p>The SQL analysis delivery mode returned by the current service. The value is displayed as actually returned. Do not infer billing or completeness based on the name.</p>
             * 
             * <strong>example:</strong>
             * <p>delivery-mode-from-response</p>
             */
            public Builder deliveryMode(String deliveryMode) {
                this.deliveryMode = deliveryMode;
                return this;
            }

            /**
             * <p>The database DPI engine identifier, such as mysql. Do not infer the availability of a specific DPI engine version based on this field.</p>
             * 
             * <strong>example:</strong>
             * <p>mysql</p>
             */
            public Builder engine(String engine) {
                this.engine = engine;
                return this;
            }

            /**
             * <p>The error code of the current failed item or task. The actual returned value prevails.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message of the current failed item or task. Retain the RequestId for troubleshooting.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>Specifies whether to retain the original audit log delivery configuration. If this parameter is omitted, the existing configuration is retained. The default value for the first configuration is true.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder keepOldAudit(Boolean keepOldAudit) {
                this.keepOldAudit = keepOldAudit;
                return this;
            }

            /**
             * <p>The ID of the most recent SQL analysis change task for the instance. You can use this ID to query the task by calling the DescribeTaskInfo operation.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder lastTaskId(Long lastTaskId) {
                this.lastTaskId = lastTaskId;
                return this;
            }

            /**
             * <p>The current pending or exception reason. An empty value does not independently prove that the task is complete.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder pendingReason(String pendingReason) {
                this.pendingReason = pendingReason;
                return this;
            }

            /**
             * <p>The region ID of the instance. The request uses the ApsaraDB RDS endpoint of this region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The retention period cleanup switch returned by the service. Do not infer that cleanup is enabled based solely on the retention period.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder retentionCleanupEnabled(Boolean retentionCleanupEnabled) {
                this.retentionCleanupEnabled = retentionCleanupEnabled;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
