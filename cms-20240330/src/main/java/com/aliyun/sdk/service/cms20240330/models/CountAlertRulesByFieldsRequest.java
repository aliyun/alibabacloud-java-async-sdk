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
 * {@link CountAlertRulesByFieldsRequest} extends {@link RequestModel}
 *
 * <p>CountAlertRulesByFieldsRequest</p>
 */
public class CountAlertRulesByFieldsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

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
    @com.aliyun.core.annotation.NameInMap("fieldList")
    private java.util.List<String> fieldList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labelFilter")
    private AlertRuleLabelFilter labelFilter;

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
    @com.aliyun.core.annotation.NameInMap("severityLevels")
    private String severityLevels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private CountAlertRulesByFieldsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizSource = builder.bizSource;
        this.datasourceType = builder.datasourceType;
        this.displayNameKeyWord = builder.displayNameKeyWord;
        this.enabled = builder.enabled;
        this.fieldList = builder.fieldList;
        this.labelFilter = builder.labelFilter;
        this.notificationFilter = builder.notificationFilter;
        this.observeResourceGlobalScope = builder.observeResourceGlobalScope;
        this.observeResourceInstanceId = builder.observeResourceInstanceId;
        this.observeResourceType = builder.observeResourceType;
        this.severityLevels = builder.severityLevels;
        this.status = builder.status;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CountAlertRulesByFieldsRequest create() {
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
     * @return fieldList
     */
    public java.util.List<String> getFieldList() {
        return this.fieldList;
    }

    /**
     * @return labelFilter
     */
    public AlertRuleLabelFilter getLabelFilter() {
        return this.labelFilter;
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

    public static final class Builder extends Request.Builder<CountAlertRulesByFieldsRequest, Builder> {
        private String regionId; 
        private String bizSource; 
        private String datasourceType; 
        private String displayNameKeyWord; 
        private Boolean enabled; 
        private java.util.List<String> fieldList; 
        private AlertRuleLabelFilter labelFilter; 
        private AlertRuleNotificationFilter notificationFilter; 
        private Boolean observeResourceGlobalScope; 
        private String observeResourceInstanceId; 
        private String observeResourceType; 
        private String severityLevels; 
        private String status; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(CountAlertRulesByFieldsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizSource = request.bizSource;
            this.datasourceType = request.datasourceType;
            this.displayNameKeyWord = request.displayNameKeyWord;
            this.enabled = request.enabled;
            this.fieldList = request.fieldList;
            this.labelFilter = request.labelFilter;
            this.notificationFilter = request.notificationFilter;
            this.observeResourceGlobalScope = request.observeResourceGlobalScope;
            this.observeResourceInstanceId = request.observeResourceInstanceId;
            this.observeResourceType = request.observeResourceType;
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
         * <p>The business source (monitoring type). The valid values are the same as the app codes of CloudMonitor 2.0.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS_ENT</p>
         */
        public Builder bizSource(String bizSource) {
            this.putQueryParameter("bizSource", bizSource);
            this.bizSource = bizSource;
            return this;
        }

        /**
         * <p>Filters alert rules by data source type. For example, <code>ENTITY_DS</code> indicates an entity data source.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTITY_DS</p>
         */
        public Builder datasourceType(String datasourceType) {
            this.putQueryParameter("datasourceType", datasourceType);
            this.datasourceType = datasourceType;
            return this;
        }

        /**
         * <p>The keyword contained in the display name of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Container</p>
         */
        public Builder displayNameKeyWord(String displayNameKeyWord) {
            this.putQueryParameter("displayNameKeyWord", displayNameKeyWord);
            this.displayNameKeyWord = displayNameKeyWord;
            return this;
        }

        /**
         * <p>The enabled status of the rule.</p>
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
         * <p>The names of the fields used for aggregation. Valid values: status, level, workspace, enabled, and bizSource.</p>
         */
        public Builder fieldList(java.util.List<String> fieldList) {
            String fieldListShrink = shrink(fieldList, "fieldList", "json");
            this.putQueryParameter("fieldList", fieldListShrink);
            this.fieldList = fieldList;
            return this;
        }

        /**
         * <p>The tag filter conditions for rules.</p>
         */
        public Builder labelFilter(AlertRuleLabelFilter labelFilter) {
            String labelFilterShrink = shrink(labelFilter, "labelFilter", "json");
            this.putQueryParameter("labelFilter", labelFilterShrink);
            this.labelFilter = labelFilter;
            return this;
        }

        /**
         * <p>The filter list for notification recipients.</p>
         */
        public Builder notificationFilter(AlertRuleNotificationFilter notificationFilter) {
            String notificationFilterShrink = shrink(notificationFilter, "notificationFilter", "json");
            this.putQueryParameter("notificationFilter", notificationFilterShrink);
            this.notificationFilter = notificationFilter;
            return this;
        }

        /**
         * <p>Filters alert rules by the scope of monitored resources. A value of <code>true</code> includes only rules that monitor all resources. A value of <code>false</code> includes only rules that monitor specified resources, and you must also specify <code>observeResourceInstanceId</code>. If <code>observeResourceInstanceId</code> is specified, this parameter is processed as <code>false</code>.</p>
         */
        public Builder observeResourceGlobalScope(Boolean observeResourceGlobalScope) {
            this.putQueryParameter("observeResourceGlobalScope", observeResourceGlobalScope);
            this.observeResourceGlobalScope = observeResourceGlobalScope;
            return this;
        }

        /**
         * <p>Filters alert rules by resource instance ID. If specified, only rules that do not monitor all resources and include this ID in the monitored resource list are included in the statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-j6ca1b2c3d4e5f6g7</p>
         */
        public Builder observeResourceInstanceId(String observeResourceInstanceId) {
            this.putQueryParameter("observeResourceInstanceId", observeResourceInstanceId);
            this.observeResourceInstanceId = observeResourceInstanceId;
            return this;
        }

        /**
         * <p>Filters alert rules by the type of monitored resources. For example, <code>acs.polardb.cluster</code> indicates a PolarDB cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.polardb.cluster</p>
         */
        public Builder observeResourceType(String observeResourceType) {
            this.putQueryParameter("observeResourceType", observeResourceType);
            this.observeResourceType = observeResourceType;
            return this;
        }

        /**
         * <p>Filters alert rules by the configured severity levels. Valid values: <code>CRITICAL</code>, <code>ERROR</code>, <code>WARNING</code>, and <code>INFO</code>. Separate multiple levels with commas (<code>,</code>). Rules that match any of the specified levels are included in the statistics.</p>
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
         * <p>The status used to filter alert rules. Valid values: OK, ALARM, and NODATA.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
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
         * <p>workspace-test</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public CountAlertRulesByFieldsRequest build() {
            return new CountAlertRulesByFieldsRequest(this);
        } 

    } 

}
