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
         * alertRuleId.
         */
        public Builder alertRuleId(String alertRuleId) {
            this.putQueryParameter("alertRuleId", alertRuleId);
            this.alertRuleId = alertRuleId;
            return this;
        }

        /**
         * bizSource.
         */
        public Builder bizSource(String bizSource) {
            this.putQueryParameter("bizSource", bizSource);
            this.bizSource = bizSource;
            return this;
        }

        /**
         * datasourceType.
         */
        public Builder datasourceType(String datasourceType) {
            this.putQueryParameter("datasourceType", datasourceType);
            this.datasourceType = datasourceType;
            return this;
        }

        /**
         * displayNameKeyWord.
         */
        public Builder displayNameKeyWord(String displayNameKeyWord) {
            this.putQueryParameter("displayNameKeyWord", displayNameKeyWord);
            this.displayNameKeyWord = displayNameKeyWord;
            return this;
        }

        /**
         * enabled.
         */
        public Builder enabled(Boolean enabled) {
            this.putQueryParameter("enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * labelFilter.
         */
        public Builder labelFilter(AlertRuleLabelFilter labelFilter) {
            String labelFilterShrink = shrink(labelFilter, "labelFilter", "json");
            this.putQueryParameter("labelFilter", labelFilterShrink);
            this.labelFilter = labelFilter;
            return this;
        }

        /**
         * maxResults.
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * nextToken.
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * notificationFilter.
         */
        public Builder notificationFilter(AlertRuleNotificationFilter notificationFilter) {
            String notificationFilterShrink = shrink(notificationFilter, "notificationFilter", "json");
            this.putQueryParameter("notificationFilter", notificationFilterShrink);
            this.notificationFilter = notificationFilter;
            return this;
        }

        /**
         * notifyStrategyId.
         */
        public Builder notifyStrategyId(String notifyStrategyId) {
            this.putQueryParameter("notifyStrategyId", notifyStrategyId);
            this.notifyStrategyId = notifyStrategyId;
            return this;
        }

        /**
         * observeResourceGlobalScope.
         */
        public Builder observeResourceGlobalScope(Boolean observeResourceGlobalScope) {
            this.putQueryParameter("observeResourceGlobalScope", observeResourceGlobalScope);
            this.observeResourceGlobalScope = observeResourceGlobalScope;
            return this;
        }

        /**
         * observeResourceInstanceId.
         */
        public Builder observeResourceInstanceId(String observeResourceInstanceId) {
            this.putQueryParameter("observeResourceInstanceId", observeResourceInstanceId);
            this.observeResourceInstanceId = observeResourceInstanceId;
            return this;
        }

        /**
         * observeResourceType.
         */
        public Builder observeResourceType(String observeResourceType) {
            this.putQueryParameter("observeResourceType", observeResourceType);
            this.observeResourceType = observeResourceType;
            return this;
        }

        /**
         * pageNumber.
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * pageSize.
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * partitionKey.
         */
        public Builder partitionKey(String partitionKey) {
            this.putQueryParameter("partitionKey", partitionKey);
            this.partitionKey = partitionKey;
            return this;
        }

        /**
         * severityLevels.
         */
        public Builder severityLevels(String severityLevels) {
            this.putQueryParameter("severityLevels", severityLevels);
            this.severityLevels = severityLevels;
            return this;
        }

        /**
         * status.
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * workspace.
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
