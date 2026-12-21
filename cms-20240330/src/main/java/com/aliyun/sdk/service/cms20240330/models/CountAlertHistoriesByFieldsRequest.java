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
 * {@link CountAlertHistoriesByFieldsRequest} extends {@link RequestModel}
 *
 * <p>CountAlertHistoriesByFieldsRequest</p>
 */
public class CountAlertHistoriesByFieldsRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("displayNameKeyWord")
    private String displayNameKeyWord;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("fieldList")
    private java.util.List<String> fieldList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("instanceKey")
    private String instanceKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labelFilter")
    private AlertRuleLabelFilter labelFilter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("latestLevel")
    private String latestLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxLevel")
    private String maxLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("notificationFilter")
    private AlertRuleNotificationFilter notificationFilter;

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
    @com.aliyun.core.annotation.NameInMap("startTimeFrom")
    private Long startTimeFrom;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTimeTo")
    private Long startTimeTo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private CountAlertHistoriesByFieldsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleId = builder.alertRuleId;
        this.bizSource = builder.bizSource;
        this.displayNameKeyWord = builder.displayNameKeyWord;
        this.fieldList = builder.fieldList;
        this.instanceKey = builder.instanceKey;
        this.labelFilter = builder.labelFilter;
        this.latestLevel = builder.latestLevel;
        this.maxLevel = builder.maxLevel;
        this.notificationFilter = builder.notificationFilter;
        this.observeResourceGlobalScope = builder.observeResourceGlobalScope;
        this.observeResourceInstanceId = builder.observeResourceInstanceId;
        this.observeResourceType = builder.observeResourceType;
        this.startTimeFrom = builder.startTimeFrom;
        this.startTimeTo = builder.startTimeTo;
        this.status = builder.status;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CountAlertHistoriesByFieldsRequest create() {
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
     * @return displayNameKeyWord
     */
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    /**
     * @return fieldList
     */
    public java.util.List<String> getFieldList() {
        return this.fieldList;
    }

    /**
     * @return instanceKey
     */
    public String getInstanceKey() {
        return this.instanceKey;
    }

    /**
     * @return labelFilter
     */
    public AlertRuleLabelFilter getLabelFilter() {
        return this.labelFilter;
    }

    /**
     * @return latestLevel
     */
    public String getLatestLevel() {
        return this.latestLevel;
    }

    /**
     * @return maxLevel
     */
    public String getMaxLevel() {
        return this.maxLevel;
    }

    /**
     * @return notificationFilter
     */
    public AlertRuleNotificationFilter getNotificationFilter() {
        return this.notificationFilter;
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
     * @return startTimeFrom
     */
    public Long getStartTimeFrom() {
        return this.startTimeFrom;
    }

    /**
     * @return startTimeTo
     */
    public Long getStartTimeTo() {
        return this.startTimeTo;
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

    public static final class Builder extends Request.Builder<CountAlertHistoriesByFieldsRequest, Builder> {
        private String regionId; 
        private String alertRuleId; 
        private String bizSource; 
        private String displayNameKeyWord; 
        private java.util.List<String> fieldList; 
        private String instanceKey; 
        private AlertRuleLabelFilter labelFilter; 
        private String latestLevel; 
        private String maxLevel; 
        private AlertRuleNotificationFilter notificationFilter; 
        private Boolean observeResourceGlobalScope; 
        private String observeResourceInstanceId; 
        private String observeResourceType; 
        private Long startTimeFrom; 
        private Long startTimeTo; 
        private String status; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(CountAlertHistoriesByFieldsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleId = request.alertRuleId;
            this.bizSource = request.bizSource;
            this.displayNameKeyWord = request.displayNameKeyWord;
            this.fieldList = request.fieldList;
            this.instanceKey = request.instanceKey;
            this.labelFilter = request.labelFilter;
            this.latestLevel = request.latestLevel;
            this.maxLevel = request.maxLevel;
            this.notificationFilter = request.notificationFilter;
            this.observeResourceGlobalScope = request.observeResourceGlobalScope;
            this.observeResourceInstanceId = request.observeResourceInstanceId;
            this.observeResourceType = request.observeResourceType;
            this.startTimeFrom = request.startTimeFrom;
            this.startTimeTo = request.startTimeTo;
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
         * <p>The ID of the alert rule used to filter alert history records.</p>
         * 
         * <strong>example:</strong>
         * <p>rule-abc123</p>
         */
        public Builder alertRuleId(String alertRuleId) {
            this.putQueryParameter("alertRuleId", alertRuleId);
            this.alertRuleId = alertRuleId;
            return this;
        }

        /**
         * <p>The business source, such as CI for CloudInsight.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder bizSource(String bizSource) {
            this.putQueryParameter("bizSource", bizSource);
            this.bizSource = bizSource;
            return this;
        }

        /**
         * <p>The keyword in the display name of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>High CPU load</p>
         */
        public Builder displayNameKeyWord(String displayNameKeyWord) {
            this.putQueryParameter("displayNameKeyWord", displayNameKeyWord);
            this.displayNameKeyWord = displayNameKeyWord;
            return this;
        }

        /**
         * <p>The names of the fields used for aggregation. Supported fields:
         * maxLevel, latestLevel, bizSource, status, and workspace.</p>
         */
        public Builder fieldList(java.util.List<String> fieldList) {
            String fieldListShrink = shrink(fieldList, "fieldList", "json");
            this.putQueryParameter("fieldList", fieldListShrink);
            this.fieldList = fieldList;
            return this;
        }

        /**
         * <p>The unique identifier of the alerted object.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1234567890abcdef</p>
         */
        public Builder instanceKey(String instanceKey) {
            this.putQueryParameter("instanceKey", instanceKey);
            this.instanceKey = instanceKey;
            return this;
        }

        /**
         * <p>The label filter conditions.</p>
         */
        public Builder labelFilter(AlertRuleLabelFilter labelFilter) {
            String labelFilterShrink = shrink(labelFilter, "labelFilter", "json");
            this.putQueryParameter("labelFilter", labelFilterShrink);
            this.labelFilter = labelFilter;
            return this;
        }

        /**
         * <p>The latest alert level of the alert history records.</p>
         * 
         * <strong>example:</strong>
         * <p>WARNING</p>
         */
        public Builder latestLevel(String latestLevel) {
            this.putQueryParameter("latestLevel", latestLevel);
            this.latestLevel = latestLevel;
            return this;
        }

        /**
         * <p>The maximum alert level of the alert history records.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        public Builder maxLevel(String maxLevel) {
            this.putQueryParameter("maxLevel", maxLevel);
            this.maxLevel = maxLevel;
            return this;
        }

        /**
         * <p>The notification filter used to filter the alert rule list. Only rules that contain at least one Notification Recipient specified in notifyTargets are included in the result list.</p>
         */
        public Builder notificationFilter(AlertRuleNotificationFilter notificationFilter) {
            String notificationFilterShrink = shrink(notificationFilter, "notificationFilter", "json");
            this.putQueryParameter("notificationFilter", notificationFilterShrink);
            this.notificationFilter = notificationFilter;
            return this;
        }

        /**
         * <p>Specifies whether to filter alert history records based on the global monitoring scope. Valid values:</p>
         * <ul>
         * <li>true: Counts only alert history records within the global monitoring scope and ignores observeResourceInstanceId.</li>
         * <li>false: Filters by instance. You must also specify observeResourceInstanceId. When you specify an instance ID, you must explicitly pass this parameter.</li>
         * </ul>
         */
        public Builder observeResourceGlobalScope(Boolean observeResourceGlobalScope) {
            this.putQueryParameter("observeResourceGlobalScope", observeResourceGlobalScope);
            this.observeResourceGlobalScope = observeResourceGlobalScope;
            return this;
        }

        /**
         * <p>The IDs of the resource instances used to filter alert history records. Separate multiple IDs with commas (,). When you specify this parameter, you must explicitly specify observeResourceGlobalScope. If observeResourceGlobalScope is set to false, the records are filtered by instance. If observeResourceGlobalScope is set to true, this parameter is ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>demoapp123@demo</p>
         */
        public Builder observeResourceInstanceId(String observeResourceInstanceId) {
            this.putQueryParameter("observeResourceInstanceId", observeResourceInstanceId);
            this.observeResourceInstanceId = observeResourceInstanceId;
            return this;
        }

        /**
         * <p>The type of the observable resource used to filter alert history records. For example, apm.service indicates the application monitoring service.</p>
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
         * <p>The start timestamp of the alert start time range, in milliseconds. Example: 1739866071668. If you do not specify this parameter, the default value is 30 days ago.</p>
         * 
         * <strong>example:</strong>
         * <p>1739866071668</p>
         */
        public Builder startTimeFrom(Long startTimeFrom) {
            this.putQueryParameter("startTimeFrom", startTimeFrom);
            this.startTimeFrom = startTimeFrom;
            return this;
        }

        /**
         * <p>The end timestamp of the alert start time range, in milliseconds. Example: 1739866071668. If you do not specify this parameter, the default value is the current time.</p>
         * 
         * <strong>example:</strong>
         * <p>1739866071668</p>
         */
        public Builder startTimeTo(Long startTimeTo) {
            this.putQueryParameter("startTimeTo", startTimeTo);
            this.startTimeTo = startTimeTo;
            return this;
        }

        /**
         * <p>The status used to filter alert history records.</p>
         * 
         * <strong>example:</strong>
         * <p>ALARM</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>test2</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public CountAlertHistoriesByFieldsRequest build() {
            return new CountAlertHistoriesByFieldsRequest(this);
        } 

    } 

}
