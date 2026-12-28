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
 * {@link ListSiteMonitorsResponseBody} extends {@link TeaModel}
 *
 * <p>ListSiteMonitorsResponseBody</p>
 */
public class ListSiteMonitorsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private String pageNumber;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("siteMonitors")
    private java.util.List<SiteMonitors> siteMonitors;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListSiteMonitorsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.requestId = builder.requestId;
        this.siteMonitors = builder.siteMonitors;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSiteMonitorsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
    public String getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return siteMonitors
     */
    public java.util.List<SiteMonitors> getSiteMonitors() {
        return this.siteMonitors;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String pageNumber; 
        private String requestId; 
        private java.util.List<SiteMonitors> siteMonitors; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListSiteMonitorsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageNumber = model.pageNumber;
            this.requestId = model.requestId;
            this.siteMonitors = model.siteMonitors;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of entries returned on a single page for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to query the next page. Pass this value as is to the nextToken parameter in the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>AQIDBAUGBwgJCgsMDQ4PEA</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number in the paginated results, returned as a string. When filtering by resource group or resource tag, 1 is returned. To continue querying, use nextToken.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(String pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to query call records and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>F2691B24-5D17-4F88-9D37-7BA39E621F54</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of site monitoring tasks returned by this query.</p>
         */
        public Builder siteMonitors(java.util.List<SiteMonitors> siteMonitors) {
            this.siteMonitors = siteMonitors;
            return this;
        }

        /**
         * <p>The total number of tasks that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListSiteMonitorsResponseBody build() {
            return new ListSiteMonitorsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSiteMonitorsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSiteMonitorsResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The key of the resource tag.</p>
             * 
             * <strong>example:</strong>
             * <p>team</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the resource tag, paired with the key of the same tag.</p>
             * 
             * <strong>example:</strong>
             * <p>a</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSiteMonitorsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSiteMonitorsResponseBody</p>
     */
    public static class SiteMonitors extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("agentGroup")
        private String agentGroup;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Integer interval;

        @com.aliyun.core.annotation.NameInMap("option")
        private String option;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("resourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("taskName")
        private String taskName;

        @com.aliyun.core.annotation.NameInMap("taskState")
        private Integer taskState;

        @com.aliyun.core.annotation.NameInMap("taskType")
        private String taskType;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private SiteMonitors(Builder builder) {
            this.address = builder.address;
            this.agentGroup = builder.agentGroup;
            this.createTime = builder.createTime;
            this.interval = builder.interval;
            this.option = builder.option;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.tags = builder.tags;
            this.taskId = builder.taskId;
            this.taskName = builder.taskName;
            this.taskState = builder.taskState;
            this.taskType = builder.taskType;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SiteMonitors create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return agentGroup
         */
        public String getAgentGroup() {
            return this.agentGroup;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return interval
         */
        public Integer getInterval() {
            return this.interval;
        }

        /**
         * @return option
         */
        public String getOption() {
            return this.option;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskName
         */
        public String getTaskName() {
            return this.taskName;
        }

        /**
         * @return taskState
         */
        public Integer getTaskState() {
            return this.taskState;
        }

        /**
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String address; 
            private String agentGroup; 
            private String createTime; 
            private Integer interval; 
            private String option; 
            private String regionId; 
            private String resourceGroupId; 
            private java.util.List<Tags> tags; 
            private String taskId; 
            private String taskName; 
            private Integer taskState; 
            private String taskType; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(SiteMonitors model) {
                this.address = model.address;
                this.agentGroup = model.agentGroup;
                this.createTime = model.createTime;
                this.interval = model.interval;
                this.option = model.option;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.tags = model.tags;
                this.taskId = model.taskId;
                this.taskName = model.taskName;
                this.taskState = model.taskState;
                this.taskType = model.taskType;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The address of the monitored object for the node. The address format varies depending on the probe task type.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/health">https://example.com/health</a></p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The type of the detection point group that executes the probe. A value of PC indicates a PC detection point group.</p>
             * 
             * <strong>example:</strong>
             * <p>PC</p>
             */
            public Builder agentGroup(String agentGroup) {
                this.agentGroup = agentGroup;
                return this;
            }

            /**
             * <p>The time when the site monitoring task was created, returned as a datetime string.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-15 09:30:00</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The interval for scheduled probing. The interval is measured in minutes for minute-level tasks and in milliseconds for millisecond-level tasks. A value of 0 indicates a one-time probe.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder interval(Integer interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The probe task configuration, returned as a JSON string. The configuration content varies depending on the task type. For example, HTTP probes can include the request method and timeout period.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;diagnosis_ping&quot;:false,&quot;http_method&quot;:&quot;get&quot;,&quot;ip_network&quot;:&quot;v4&quot;,&quot;diagnosis_mtr&quot;:false,&quot;assertions&quot;:[{&quot;type&quot;:&quot;response_time&quot;,&quot;operator&quot;:&quot;lessThan&quot;,&quot;target&quot;:5000}],&quot;time_out&quot;:60000}</p>
             */
            public Builder option(String option) {
                this.option = option;
                return this;
            }

            /**
             * <p>The region of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The ID of the resource group.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-aek2example1234</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The resource tags.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The ID of the site monitoring task, which can be used as a filter value for the taskId request parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>b6e69c04-8034-4cec-8c57-74dbf437f045</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The name of the site monitoring task.</p>
             * 
             * <strong>example:</strong>
             * <p>health-check</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            /**
             * <p>The running status of the site monitoring task. A value of 1 indicates that the task is running.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder taskState(Integer taskState) {
                this.taskState = taskState;
                return this;
            }

            /**
             * <p>The probe type of the site monitoring task, such as HTTP, PING, or DNS.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The time when the site monitoring task record was updated, returned as a datetime string.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-16 10:45:00</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public SiteMonitors build() {
                return new SiteMonitors(this);
            } 

        } 

    }
}
