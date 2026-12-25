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
         * data.
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * maxResults.
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * nextToken.
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * pageNumber.
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * pageSize.
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>A7488E71-8287-5C58-8CB6-7C6758750D9A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * totalCount.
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
             * alertRuleId.
             */
            public Builder alertRuleId(String alertRuleId) {
                this.alertRuleId = alertRuleId;
                return this;
            }

            /**
             * annotations.
             */
            public Builder annotations(java.util.Map<String, String> annotations) {
                this.annotations = annotations;
                return this;
            }

            /**
             * bizSource.
             */
            public Builder bizSource(String bizSource) {
                this.bizSource = bizSource;
                return this;
            }

            /**
             * condition.
             */
            public Builder condition(AlertRuleCondition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * createdBy.
             */
            public Builder createdBy(String createdBy) {
                this.createdBy = createdBy;
                return this;
            }

            /**
             * datasource.
             */
            public Builder datasource(AlertRuleDataSource datasource) {
                this.datasource = datasource;
                return this;
            }

            /**
             * datasourceType.
             */
            public Builder datasourceType(String datasourceType) {
                this.datasourceType = datasourceType;
                return this;
            }

            /**
             * displayName.
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * enabled.
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * gmtCreate.
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * gmtModified.
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * interval.
             */
            public Builder interval(Long interval) {
                this.interval = interval;
                return this;
            }

            /**
             * labels.
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * level.
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * message.
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * observeResourceGlobalScope.
             */
            public Builder observeResourceGlobalScope(Boolean observeResourceGlobalScope) {
                this.observeResourceGlobalScope = observeResourceGlobalScope;
                return this;
            }

            /**
             * observeResourceList.
             */
            public Builder observeResourceList(String observeResourceList) {
                this.observeResourceList = observeResourceList;
                return this;
            }

            /**
             * observeResourceType.
             */
            public Builder observeResourceType(String observeResourceType) {
                this.observeResourceType = observeResourceType;
                return this;
            }

            /**
             * query.
             */
            public Builder query(AlertRuleQuery query) {
                this.query = query;
                return this;
            }

            /**
             * regionId.
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * send.
             */
            public Builder send(AlertRuleSend send) {
                this.send = send;
                return this;
            }

            /**
             * severityFlags.
             */
            public Builder severityFlags(Integer severityFlags) {
                this.severityFlags = severityFlags;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * workspace.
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
