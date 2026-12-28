// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertRulesResponseBody</p>
 */
public class ListAlertRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListAlertRulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertRulesResponseBody create() {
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
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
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
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAlertRulesResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of alert rules that meet the query conditions.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>2-ba4d-4b9f-aa24-dcb067a30f1c</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A7488E71-8287-5C58-8CB6-7C6758750D9A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of alert rules that meet the conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAlertRulesResponseBody build() {
            return new ListAlertRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alertRuleId")
        private String alertRuleId;

        @com.aliyun.core.annotation.NameInMap("annotations")
        private java.util.Map<String, String> annotations;

        @com.aliyun.core.annotation.NameInMap("bizSource")
        private String bizSource;

        @com.aliyun.core.annotation.NameInMap("condition")
        private AlertRuleCondition condition;

        @com.aliyun.core.annotation.NameInMap("createdBy")
        private String createdBy;

        @com.aliyun.core.annotation.NameInMap("datasource")
        private AlertRuleDataSource datasource;

        @com.aliyun.core.annotation.NameInMap("datasourceType")
        private String datasourceType;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("gmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("gmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Long interval;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("observeResourceGlobalScope")
        private Boolean observeResourceGlobalScope;

        @com.aliyun.core.annotation.NameInMap("observeResourceList")
        private String observeResourceList;

        @com.aliyun.core.annotation.NameInMap("observeResourceType")
        private String observeResourceType;

        @com.aliyun.core.annotation.NameInMap("query")
        private AlertRuleQuery query;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("send")
        private AlertRuleSend send;

        @com.aliyun.core.annotation.NameInMap("severityFlags")
        private Integer severityFlags;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Data(Builder builder) {
            this.alertRuleId = builder.alertRuleId;
            this.annotations = builder.annotations;
            this.bizSource = builder.bizSource;
            this.condition = builder.condition;
            this.createdBy = builder.createdBy;
            this.datasource = builder.datasource;
            this.datasourceType = builder.datasourceType;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.interval = builder.interval;
            this.labels = builder.labels;
            this.level = builder.level;
            this.message = builder.message;
            this.observeResourceGlobalScope = builder.observeResourceGlobalScope;
            this.observeResourceList = builder.observeResourceList;
            this.observeResourceType = builder.observeResourceType;
            this.query = builder.query;
            this.regionId = builder.regionId;
            this.send = builder.send;
            this.severityFlags = builder.severityFlags;
            this.status = builder.status;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alertRuleId
         */
        public String getAlertRuleId() {
            return this.alertRuleId;
        }

        /**
         * @return annotations
         */
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        /**
         * @return bizSource
         */
        public String getBizSource() {
            return this.bizSource;
        }

        /**
         * @return condition
         */
        public AlertRuleCondition getCondition() {
            return this.condition;
        }

        /**
         * @return createdBy
         */
        public String getCreatedBy() {
            return this.createdBy;
        }

        /**
         * @return datasource
         */
        public AlertRuleDataSource getDatasource() {
            return this.datasource;
        }

        /**
         * @return datasourceType
         */
        public String getDatasourceType() {
            return this.datasourceType;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return interval
         */
        public Long getInterval() {
            return this.interval;
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return observeResourceGlobalScope
         */
        public Boolean getObserveResourceGlobalScope() {
            return this.observeResourceGlobalScope;
        }

        /**
         * @return observeResourceList
         */
        public String getObserveResourceList() {
            return this.observeResourceList;
        }

        /**
         * @return observeResourceType
         */
        public String getObserveResourceType() {
            return this.observeResourceType;
        }

        /**
         * @return query
         */
        public AlertRuleQuery getQuery() {
            return this.query;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return send
         */
        public AlertRuleSend getSend() {
            return this.send;
        }

        /**
         * @return severityFlags
         */
        public Integer getSeverityFlags() {
            return this.severityFlags;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String alertRuleId; 
            private java.util.Map<String, String> annotations; 
            private String bizSource; 
            private AlertRuleCondition condition; 
            private String createdBy; 
            private AlertRuleDataSource datasource; 
            private String datasourceType; 
            private String displayName; 
            private Boolean enabled; 
            private Long gmtCreate; 
            private Long gmtModified; 
            private Long interval; 
            private java.util.Map<String, String> labels; 
            private String level; 
            private String message; 
            private Boolean observeResourceGlobalScope; 
            private String observeResourceList; 
            private String observeResourceType; 
            private AlertRuleQuery query; 
            private String regionId; 
            private AlertRuleSend send; 
            private Integer severityFlags; 
            private String status; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alertRuleId = model.alertRuleId;
                this.annotations = model.annotations;
                this.bizSource = model.bizSource;
                this.condition = model.condition;
                this.createdBy = model.createdBy;
                this.datasource = model.datasource;
                this.datasourceType = model.datasourceType;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.interval = model.interval;
                this.labels = model.labels;
                this.level = model.level;
                this.message = model.message;
                this.observeResourceGlobalScope = model.observeResourceGlobalScope;
                this.observeResourceList = model.observeResourceList;
                this.observeResourceType = model.observeResourceType;
                this.query = model.query;
                this.regionId = model.regionId;
                this.send = model.send;
                this.severityFlags = model.severityFlags;
                this.status = model.status;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The unique ID of the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>b3af7daa-7545-4975-a077-81d7f65f299f</p>
             */
            public Builder alertRuleId(String alertRuleId) {
                this.alertRuleId = alertRuleId;
                return this;
            }

            /**
             * <p>The annotations.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;message&quot;:&quot;Node instance {{ $tags.instanceId }}, current memory usage is  {{ printf &quot;%.2f&quot; $value }}%.&quot;}</p>
             */
            public Builder annotations(java.util.Map<String, String> annotations) {
                this.annotations = annotations;
                return this;
            }

            /**
             * <p>The business source, which indicates the monitoring type and serves as the business source identifier for the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>log_audit</p>
             */
            public Builder bizSource(String bizSource) {
                this.bizSource = bizSource;
                return this;
            }

            /**
             * <p>The alert condition.</p>
             */
            public Builder condition(AlertRuleCondition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * <p>A read-only property that indicates the caller who created the rule if it was not manually created by a user, such as rules from automatic creation in the integration center.</p>
             * 
             * <strong>example:</strong>
             * <p>integrationCenter</p>
             */
            public Builder createdBy(String createdBy) {
                this.createdBy = createdBy;
                return this;
            }

            /**
             * <p>The datasource config.</p>
             */
            public Builder datasource(AlertRuleDataSource datasource) {
                this.datasource = datasource;
                return this;
            }

            /**
             * <p>The data source type of the alert rule, which is the same as datasource.type. Examples include CMS_BASIC_DS for the CloudMonitor basic monitoring data source and PROMETHEUS_DS for the Prometheus data source.</p>
             * 
             * <strong>example:</strong>
             * <p>CMS_BASIC_DS</p>
             */
            public Builder datasourceType(String datasourceType) {
                this.datasourceType = datasourceType;
                return this;
            }

            /**
             * <p>The display name.</p>
             * 
             * <strong>example:</strong>
             * <p>Cluster Pod CrashLooping exception</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Specifies whether the alert rule is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>1751608363000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>1751608363000</p>
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The alert check interval, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder interval(Long interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The labels of the alert rule, which are active and can be used to filter rules or alert events generated by this rule.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;team&quot;:&quot;system&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The alert level.</p>
             * 
             * <strong>example:</strong>
             * <p>INFO</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The notification message content of the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>The number of zombie child processes for process {{$tags.comm}} [Username: {{$tags.user}}, PID: {{$tags.pid}}] running on instance {{$tags.instanceId}} is greater than 128. Current value: {{ printf &quot;%.0f&quot; $value }}</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Specifies whether the alert rule applies to all resources of the specified type in the account and region. A value of true indicates a global scope, and false indicates a non-global scope. This field does not indicate whether the rule is enabled; the enabled status is represented by the enabled field.</p>
             */
            public Builder observeResourceGlobalScope(Boolean observeResourceGlobalScope) {
                this.observeResourceGlobalScope = observeResourceGlobalScope;
                return this;
            }

            /**
             * <p>The list of monitored resource IDs associated with the alert rule, represented as a comma-separated string rather than a JSON array. Depending on the resource type, this may include APM service IDs, instance IDs, monitoring task IDs, bucket names, or group IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>app-1,app-2</p>
             */
            public Builder observeResourceList(String observeResourceList) {
                this.observeResourceList = observeResourceList;
                return this;
            }

            /**
             * <p>The monitored resource or entity type associated with the alert rule, such as acs.ecs.instance for ECS instances or apm.service for APM services.</p>
             * 
             * <strong>example:</strong>
             * <p>apm.service</p>
             */
            public Builder observeResourceType(String observeResourceType) {
                this.observeResourceType = observeResourceType;
                return this;
            }

            /**
             * <p>The alert query configuration.</p>
             */
            public Builder query(AlertRuleQuery query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The alert sending configuration.</p>
             */
            public Builder send(AlertRuleSend send) {
                this.send = send;
                return this;
            }

            /**
             * <p>The bitmap of alert severity levels configured for the rule, not a single level number or the currently triggered level. CRITICAL, ERROR, WARNING, and INFO correspond to bit values 1, 2, 4, and 8, respectively. Multiple levels are combined using bitwise OR. For example, 3 indicates that both CRITICAL and ERROR are configured. The levels are preferentially extracted from the alert condition; if unavailable, the outermost level of the rule is used.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder severityFlags(Integer severityFlags) {
                this.severityFlags = severityFlags;
                return this;
            }

            /**
             * <p>The current alert status of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Ok</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The workspace identifier to which the alert rule belongs. The business source is represented by bizSource, which is different from the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>default-cms-<userId>-cn-hangzhou</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
