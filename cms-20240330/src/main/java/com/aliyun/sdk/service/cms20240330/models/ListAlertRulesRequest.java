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
 * {@link ListAlertRulesRequest} extends {@link RequestModel}
 *
 * <p>ListAlertRulesRequest</p>
 */
public class ListAlertRulesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertRuleId")
    private String alertRuleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("bizSource")
    private String bizSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("datasourceType")
    private String datasourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("displayNameKeyWord")
    private String displayNameKeyWord;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labelFilter")
    private AlertRuleLabelFilter labelFilter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("notificationFilter")
    private AlertRuleNotificationFilter notificationFilter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("notifyStrategyId")
    private String notifyStrategyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("observeResourceGlobalScope")
    private Boolean observeResourceGlobalScope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("observeResourceInstanceId")
    private String observeResourceInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("observeResourceType")
    private String observeResourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partitionKey")
    private String partitionKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("severityLevels")
    private String severityLevels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ListAlertRulesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleId = builder.alertRuleId;
        this.bizSource = builder.bizSource;
        this.datasourceType = builder.datasourceType;
        this.displayNameKeyWord = builder.displayNameKeyWord;
        this.enabled = builder.enabled;
        this.labelFilter = builder.labelFilter;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.notificationFilter = builder.notificationFilter;
        this.notifyStrategyId = builder.notifyStrategyId;
        this.observeResourceGlobalScope = builder.observeResourceGlobalScope;
        this.observeResourceInstanceId = builder.observeResourceInstanceId;
        this.observeResourceType = builder.observeResourceType;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.partitionKey = builder.partitionKey;
        this.severityLevels = builder.severityLevels;
        this.status = builder.status;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return alertRuleId
     */
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    /**
     * @return bizSource
     */
    public String getBizSource() {
        return this.bizSource;
    }

    /**
     * @return datasourceType
     */
    public String getDatasourceType() {
        return this.datasourceType;
    }

    /**
     * @return displayNameKeyWord
     */
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return labelFilter
     */
    public AlertRuleLabelFilter getLabelFilter() {
        return this.labelFilter;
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
     * @return notificationFilter
     */
    public AlertRuleNotificationFilter getNotificationFilter() {
        return this.notificationFilter;
    }

    /**
     * @return notifyStrategyId
     */
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    /**
     * @return observeResourceGlobalScope
     */
    public Boolean getObserveResourceGlobalScope() {
        return this.observeResourceGlobalScope;
    }

    /**
     * @return observeResourceInstanceId
     */
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    /**
     * @return observeResourceType
     */
    public String getObserveResourceType() {
        return this.observeResourceType;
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
     * @return partitionKey
     */
    public String getPartitionKey() {
        return this.partitionKey;
    }

    /**
     * @return severityLevels
     */
    public String getSeverityLevels() {
        return this.severityLevels;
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

    public static final class Builder extends Request.Builder<ListAlertRulesRequest, Builder> {
        private String regionId; 
        private String alertRuleId; 
        private String bizSource; 
        private String datasourceType; 
        private String displayNameKeyWord; 
        private Boolean enabled; 
        private AlertRuleLabelFilter labelFilter; 
        private Integer maxResults; 
        private String nextToken; 
        private AlertRuleNotificationFilter notificationFilter; 
        private String notifyStrategyId; 
        private Boolean observeResourceGlobalScope; 
        private String observeResourceInstanceId; 
        private String observeResourceType; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String partitionKey; 
        private String severityLevels; 
        private String status; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListAlertRulesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleId = request.alertRuleId;
            this.bizSource = request.bizSource;
            this.datasourceType = request.datasourceType;
            this.displayNameKeyWord = request.displayNameKeyWord;
            this.enabled = request.enabled;
            this.labelFilter = request.labelFilter;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.notificationFilter = request.notificationFilter;
            this.notifyStrategyId = request.notifyStrategyId;
            this.observeResourceGlobalScope = request.observeResourceGlobalScope;
            this.observeResourceInstanceId = request.observeResourceInstanceId;
            this.observeResourceType = request.observeResourceType;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.partitionKey = request.partitionKey;
            this.severityLevels = request.severityLevels;
            this.status = request.status;
            this.workspace = request.workspace;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The UUID of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>ac36a3f3-25b7-470a-82ba-01278bb6ede0</p>
         */
        public Builder alertRuleId(String alertRuleId) {
            this.putQueryParameter("alertRuleId", alertRuleId);
            this.alertRuleId = alertRuleId;
            return this;
        }

        /**
         * <p>The business source, which indicates the monitoring type.</p>
         * 
         * <strong>example:</strong>
         * <p>application_insights</p>
         */
        public Builder bizSource(String bizSource) {
            this.putQueryParameter("bizSource", bizSource);
            this.bizSource = bizSource;
            return this;
        }

        /**
         * <p>The data source type used to filter alert rules, such as CMS_BASIC_DS for the CloudMonitor basic monitoring data source or PROMETHEUS_DS for the Prometheus data source.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS_BASIC_DS</p>
         */
        public Builder datasourceType(String datasourceType) {
            this.putQueryParameter("datasourceType", datasourceType);
            this.datasourceType = datasourceType;
            return this;
        }

        /**
         * <p>The keyword contained in the display name of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>demo</p>
         */
        public Builder displayNameKeyWord(String displayNameKeyWord) {
            this.putQueryParameter("displayNameKeyWord", displayNameKeyWord);
            this.displayNameKeyWord = displayNameKeyWord;
            return this;
        }

        /**
         * <p>Specifies whether the alert rule is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putQueryParameter("enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The labels used to filter alert rules.</p>
         */
        public Builder labelFilter(AlertRuleLabelFilter labelFilter) {
            String labelFilterShrink = shrink(labelFilter, "labelFilter", "json");
            this.putQueryParameter("labelFilter", labelFilterShrink);
            this.labelFilter = labelFilter;
            return this;
        }

        /**
         * <p>The maximum number of entries to return.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>2-2f28-415d-ac79-73b40694bc71</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The notification recipients used to filter alert rules.</p>
         */
        public Builder notificationFilter(AlertRuleNotificationFilter notificationFilter) {
            String notificationFilterShrink = shrink(notificationFilter, "notificationFilter", "json");
            this.putQueryParameter("notificationFilter", notificationFilterShrink);
            this.notificationFilter = notificationFilter;
            return this;
        }

        /**
         * <p>The ID of the associated notification policy used to filter alert rules. This matches the ID of the first notification policy in the send.notifyStrategies configuration of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>old-strategy</p>
         */
        public Builder notifyStrategyId(String notifyStrategyId) {
            this.putQueryParameter("notifyStrategyId", notifyStrategyId);
            this.notifyStrategyId = notifyStrategyId;
            return this;
        }

        /**
         * <p>Specifies whether to filter by the global scope of the monitored resources. A value of true indicates that the alert rule applies to all resources of the specified type in the account and region. A value of false indicates that the alert rule does not apply to all resources. If observeResourceInstanceId is specified, the API queries non-global scopes, and this parameter is overridden to false even if true is passed.</p>
         */
        public Builder observeResourceGlobalScope(Boolean observeResourceGlobalScope) {
            this.putQueryParameter("observeResourceGlobalScope", observeResourceGlobalScope);
            this.observeResourceGlobalScope = observeResourceGlobalScope;
            return this;
        }

        /**
         * <p>The monitored resource instance or observation group ID used to filter alert rules. Only non-global rules are returned, and the resource ID list of the rule must contain this ID. For observation groups synchronized from CloudMonitor 1.0, the original group ID is also matched.</p>
         * 
         * <strong>example:</strong>
         * <p>og-61fd2e3d2ef140db</p>
         */
        public Builder observeResourceInstanceId(String observeResourceInstanceId) {
            this.putQueryParameter("observeResourceInstanceId", observeResourceInstanceId);
            this.observeResourceInstanceId = observeResourceInstanceId;
            return this;
        }

        /**
         * <p>The monitored resource or entity type associated with the alert rule, used for filtering. Examples include acs.ecs.instance for ECS instances and apm.service for APM services.</p>
         * 
         * <strong>example:</strong>
         * <p>apm.service</p>
         */
        public Builder observeResourceType(String observeResourceType) {
            this.putQueryParameter("observeResourceType", observeResourceType);
            this.observeResourceType = observeResourceType;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The tenant partition key used to filter alert rules. The partition key is the QwenCloud UID, which is different from the workspace identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>partition-1</p>
         */
        public Builder partitionKey(String partitionKey) {
            this.putQueryParameter("partitionKey", partitionKey);
            this.partitionKey = partitionKey;
            return this;
        }

        /**
         * <p>The alert severity levels configured for the rule, used for filtering. Separate multiple levels with commas (,). The values are case-insensitive, and rules matching any specified level are returned. Valid values: CRITICAL, ERROR, WARNING, and INFO. If this parameter is not specified or is left empty, rules are not filtered by severity level. Unrecognized levels return a parameter error.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL,ERROR</p>
         */
        public Builder severityLevels(String severityLevels) {
            this.putQueryParameter("severityLevels", severityLevels);
            this.severityLevels = severityLevels;
            return this;
        }

        /**
         * <p>The status used to filter alert rules.</p>
         * 
         * <strong>example:</strong>
         * <p>Alarm</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The workspace used to filter alert rules.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-<userId>-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListAlertRulesRequest build() {
            return new ListAlertRulesRequest(this);
        } 

    } 

}
