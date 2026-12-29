// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20220616.models;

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
 * {@link ListDisposeStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>ListDisposeStrategyResponseBody</p>
 */
public class ListDisposeStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListDisposeStrategyResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDisposeStrategyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListDisposeStrategyResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The request status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The data returned in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;PageInfo&quot;: {
         *     &quot;CurrentPage&quot;: 1,
         *     &quot;PageSize&quot;: 10,
         *     &quot;TotalCount&quot;: 100
         *   },
         *   &quot;ResponseData&quot;: [
         *     {
         *       &quot;Id&quot;: 123,
         *       &quot;GmtCreate&quot;: &quot;2021-01-06 16:37:29&quot;,
         *       &quot;GmtModified&quot;: &quot;2021-01-06 16:37:29&quot;,
         *       &quot;Aliuid&quot;: 0,
         *       &quot;SubAliuid&quot;: 0,
         *       &quot;IncidentName&quot;: &quot;Multiple type of alerts, including Miner Network, Command line download and run malicious files, Backdoor Process, etc&quot;,
         *       &quot;Scope&quot;: [
         *         &quot;[{ aliUid: 176618589410**** }]&quot;
         *       ],
         *       &quot;IncidentUuid&quot;: &quot;85ea4241-798f-4684-a876-65d4f0c3****&quot;,
         *       &quot;AlertUuid&quot;: &quot;sas_71e24437d2797ce8fc59692905a4****&quot;,
         *       &quot;SophonTaskId&quot;: &quot;577bbf90-a770-44a7-8154-586aa2d3****&quot;,
         *       &quot;PlaybookName&quot;: &quot;WafBlockIP&quot;,
         *       &quot;PlaybookUuid&quot;: &quot;system_aliyun_clb_process_book&quot;,
         *       &quot;PlaybookType&quot;: &quot;system&quot;,
         *       &quot;TaskUrl&quot;: &quot;{&quot;playbookUuid&quot;:&quot;system_aliyun_aegis_stop_container_book&quot;,&quot;requestUuid&quot;:&quot;e8924356-448b-4301-aee9-<em><strong><strong><strong>&quot;}&quot;,
         *       &quot;EntityId&quot;: 123456789,
         *       &quot;Entity&quot;: [
         *         &quot;[{&quot;ip&quot;:&quot;1.1.XX.XX&quot;}]&quot;
         *       ],
         *       &quot;EntityType&quot;: &quot;ip&quot;,
         *       &quot;TaskParam&quot;: &quot;{\n      &quot;file&quot;: {\n            &quot;op_code&quot;: &quot;2&quot;,\n            &quot;file_path&quot;: &quot;/root/alert0913/a886.jsp&quot;,\n            &quot;entity_type&quot;: &quot;file&quot;,\n            &quot;entity_name&quot;: &quot;a886.jsp&quot;,\n            &quot;file_name&quot;: &quot;a886.jsp&quot;,\n            &quot;file_owner&quot;: &quot;USER:,GROUP:&quot;,\n            &quot;hash_value&quot;: &quot;5def10c9a4287d0920d86b42420b20b0&quot;,\n            &quot;op_level&quot;: &quot;2&quot;,\n            &quot;entity_id&quot;: &quot;/root/alert0913/a886.jsp&quot;,\n            &quot;host_uuid&quot;: {\n                  &quot;entity_type&quot;: &quot;host&quot;,\n                  &quot;entity_name&quot;: &quot;N/A&quot;,\n                  &quot;is_comprised&quot;: &quot;1&quot;,\n                  &quot;os_type&quot;: &quot;linux&quot;,\n                  &quot;entity_id&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b</strong></strong>&quot;,\n                  &quot;host_uuid&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b</strong></em><em>&quot;,\n                  &quot;host_name&quot;: &quot;N/A&quot;\n            },\n            &quot;malware_type&quot;: &quot;${aliyun.siem.sas.alert_tag.webshell}&quot;\n      },\n      &quot;_sys_siem&quot;: {\n            &quot;cloudCode&quot;: &quot;aliyun&quot;,\n            &quot;alertId&quot;: &quot;89416745494</em><em><strong>&quot;\n      },\n      &quot;scope&quot;: [\n            {\n                  &quot;aliUid&quot;: 1766185894104</strong></em>*\n            }\n      ]\n}&quot;,
         *       &quot;ErrorMessage&quot;: &quot;DisposalEntity failed which description is Aegis Quarantine File , return_info failed which description is Check Aegis Process Result , [ERROR DETAIL] *******.php:file not found&quot;,
         *       &quot;FinishTime&quot;: &quot;2021-08-10 21:34:07&quot;,
         *       &quot;EffectiveStatus&quot;: 0,
         *       &quot;Status&quot;: 10,
         *       &quot;AlertName&quot;: &quot;Try SNMP weak password&quot;,
         *       &quot;ErrorCode&quot;: &quot;python.Internal.Params&quot;
         *     }
         *   ],
         *   &quot;Groups&quot;: [
         *     {
         *       &quot;GroupBy&quot;: &quot;Strategy&quot;,
         *       &quot;GroupKey&quot;: &quot;fedcba9876543210fedcba9876543210&quot;,
         *       &quot;GroupName&quot;: &quot;Automatic response rule&quot;,
         *       &quot;TotalCount&quot;: 10,
         *       &quot;SuccessCount&quot;: 6,
         *       &quot;RunningCount&quot;: 2,
         *       &quot;FailedCount&quot;: 2,
         *       &quot;FirstOccurrenceTime&quot;: 0,
         *       &quot;LastOccurrenceTime&quot;: 0,
         *       &quot;LatestModifiedTime&quot;: 0,
         *       &quot;GroupTitle&quot;: &quot;Automatic response rule&quot;,
         *       &quot;GroupMeta&quot;: {
         *         &quot;GroupInfo&quot;: &quot;{&quot;entityType&quot;:&quot;process&quot;}&quot;
         *       }
         *     }
         *   ]
         * }</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message returned for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9AAA9ED9-78F4-5021-86DC-D51C7511****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: Successful.</li>
         * <li>false: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListDisposeStrategyResponseBody build() {
            return new ListDisposeStrategyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDisposeStrategyResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisposeStrategyResponseBody</p>
     */
    public static class GroupMeta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GroupInfo")
        private Object groupInfo;

        private GroupMeta(Builder builder) {
            this.groupInfo = builder.groupInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GroupMeta create() {
            return builder().build();
        }

        /**
         * @return groupInfo
         */
        public Object getGroupInfo() {
            return this.groupInfo;
        }

        public static final class Builder {
            private Object groupInfo; 

            private Builder() {
            } 

            private Builder(GroupMeta model) {
                this.groupInfo = model.groupInfo;
            } 

            /**
             * <p>The information about the group.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;entityType&quot;:&quot;process&quot;}</p>
             */
            public Builder groupInfo(Object groupInfo) {
                this.groupInfo = groupInfo;
                return this;
            }

            public GroupMeta build() {
                return new GroupMeta(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisposeStrategyResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisposeStrategyResponseBody</p>
     */
    public static class Groups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FailedCount")
        private Long failedCount;

        @com.aliyun.core.annotation.NameInMap("FirstOccurrenceTime")
        private Long firstOccurrenceTime;

        @com.aliyun.core.annotation.NameInMap("GroupBy")
        private String groupBy;

        @com.aliyun.core.annotation.NameInMap("GroupKey")
        private String groupKey;

        @com.aliyun.core.annotation.NameInMap("GroupMeta")
        private GroupMeta groupMeta;

        @com.aliyun.core.annotation.NameInMap("GroupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("GroupTitle")
        private String groupTitle;

        @com.aliyun.core.annotation.NameInMap("LastOccurrenceTime")
        private Long lastOccurrenceTime;

        @com.aliyun.core.annotation.NameInMap("LatestModifiedTime")
        private Long latestModifiedTime;

        @com.aliyun.core.annotation.NameInMap("RunningCount")
        private Long runningCount;

        @com.aliyun.core.annotation.NameInMap("SuccessCount")
        private Long successCount;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private Groups(Builder builder) {
            this.failedCount = builder.failedCount;
            this.firstOccurrenceTime = builder.firstOccurrenceTime;
            this.groupBy = builder.groupBy;
            this.groupKey = builder.groupKey;
            this.groupMeta = builder.groupMeta;
            this.groupName = builder.groupName;
            this.groupTitle = builder.groupTitle;
            this.lastOccurrenceTime = builder.lastOccurrenceTime;
            this.latestModifiedTime = builder.latestModifiedTime;
            this.runningCount = builder.runningCount;
            this.successCount = builder.successCount;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Groups create() {
            return builder().build();
        }

        /**
         * @return failedCount
         */
        public Long getFailedCount() {
            return this.failedCount;
        }

        /**
         * @return firstOccurrenceTime
         */
        public Long getFirstOccurrenceTime() {
            return this.firstOccurrenceTime;
        }

        /**
         * @return groupBy
         */
        public String getGroupBy() {
            return this.groupBy;
        }

        /**
         * @return groupKey
         */
        public String getGroupKey() {
            return this.groupKey;
        }

        /**
         * @return groupMeta
         */
        public GroupMeta getGroupMeta() {
            return this.groupMeta;
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return groupTitle
         */
        public String getGroupTitle() {
            return this.groupTitle;
        }

        /**
         * @return lastOccurrenceTime
         */
        public Long getLastOccurrenceTime() {
            return this.lastOccurrenceTime;
        }

        /**
         * @return latestModifiedTime
         */
        public Long getLatestModifiedTime() {
            return this.latestModifiedTime;
        }

        /**
         * @return runningCount
         */
        public Long getRunningCount() {
            return this.runningCount;
        }

        /**
         * @return successCount
         */
        public Long getSuccessCount() {
            return this.successCount;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Long failedCount; 
            private Long firstOccurrenceTime; 
            private String groupBy; 
            private String groupKey; 
            private GroupMeta groupMeta; 
            private String groupName; 
            private String groupTitle; 
            private Long lastOccurrenceTime; 
            private Long latestModifiedTime; 
            private Long runningCount; 
            private Long successCount; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Groups model) {
                this.failedCount = model.failedCount;
                this.firstOccurrenceTime = model.firstOccurrenceTime;
                this.groupBy = model.groupBy;
                this.groupKey = model.groupKey;
                this.groupMeta = model.groupMeta;
                this.groupName = model.groupName;
                this.groupTitle = model.groupTitle;
                this.lastOccurrenceTime = model.lastOccurrenceTime;
                this.latestModifiedTime = model.latestModifiedTime;
                this.runningCount = model.runningCount;
                this.successCount = model.successCount;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of failed handling records in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder failedCount(Long failedCount) {
                this.failedCount = failedCount;
                return this;
            }

            /**
             * <p>The first occurrence time of the handling records in the group. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder firstOccurrenceTime(Long firstOccurrenceTime) {
                this.firstOccurrenceTime = firstOccurrenceTime;
                return this;
            }

            /**
             * <p>The grouping dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>Strategy</p>
             */
            public Builder groupBy(String groupBy) {
                this.groupBy = groupBy;
                return this;
            }

            /**
             * <p>The grouping key.</p>
             * 
             * <strong>example:</strong>
             * <p>fedcba9876543210fedcba9876543210</p>
             */
            public Builder groupKey(String groupKey) {
                this.groupKey = groupKey;
                return this;
            }

            /**
             * <p>The metadata of the group.</p>
             */
            public Builder groupMeta(GroupMeta groupMeta) {
                this.groupMeta = groupMeta;
                return this;
            }

            /**
             * <p>The name of the response record group.</p>
             * 
             * <strong>example:</strong>
             * <p>Automatic response rule</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The title of the group.</p>
             * 
             * <strong>example:</strong>
             * <p>Automatic response rule</p>
             */
            public Builder groupTitle(String groupTitle) {
                this.groupTitle = groupTitle;
                return this;
            }

            /**
             * <p>The last occurrence time of the handling records in the group. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastOccurrenceTime(Long lastOccurrenceTime) {
                this.lastOccurrenceTime = lastOccurrenceTime;
                return this;
            }

            /**
             * <p>The latest modification time of the handling records in the group. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder latestModifiedTime(Long latestModifiedTime) {
                this.latestModifiedTime = latestModifiedTime;
                return this;
            }

            /**
             * <p>The number of running response records in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder runningCount(Long runningCount) {
                this.runningCount = runningCount;
                return this;
            }

            /**
             * <p>The number of successful response records in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder successCount(Long successCount) {
                this.successCount = successCount;
                return this;
            }

            /**
             * <p>The total number of response records in the group.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Groups build() {
                return new Groups(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisposeStrategyResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisposeStrategyResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private PageInfo(Builder builder) {
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer currentPage; 
            private Integer pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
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
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisposeStrategyResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisposeStrategyResponseBody</p>
     */
    public static class ResponseData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlertName")
        private String alertName;

        @com.aliyun.core.annotation.NameInMap("AlertUuid")
        private String alertUuid;

        @com.aliyun.core.annotation.NameInMap("Aliuid")
        private Long aliuid;

        @com.aliyun.core.annotation.NameInMap("EffectiveStatus")
        private Integer effectiveStatus;

        @com.aliyun.core.annotation.NameInMap("Entity")
        private java.util.List<?> entity;

        @com.aliyun.core.annotation.NameInMap("EntityId")
        private Long entityId;

        @com.aliyun.core.annotation.NameInMap("EntityType")
        private String entityType;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private String finishTime;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IncidentName")
        private String incidentName;

        @com.aliyun.core.annotation.NameInMap("IncidentUuid")
        private String incidentUuid;

        @com.aliyun.core.annotation.NameInMap("PlaybookName")
        private String playbookName;

        @com.aliyun.core.annotation.NameInMap("PlaybookType")
        private String playbookType;

        @com.aliyun.core.annotation.NameInMap("PlaybookUuid")
        private String playbookUuid;

        @com.aliyun.core.annotation.NameInMap("Scope")
        private java.util.List<?> scope;

        @com.aliyun.core.annotation.NameInMap("SophonTaskId")
        private String sophonTaskId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("SubAliuid")
        private Long subAliuid;

        @com.aliyun.core.annotation.NameInMap("TaskParam")
        private String taskParam;

        @com.aliyun.core.annotation.NameInMap("TaskUrl")
        private String taskUrl;

        private ResponseData(Builder builder) {
            this.alertName = builder.alertName;
            this.alertUuid = builder.alertUuid;
            this.aliuid = builder.aliuid;
            this.effectiveStatus = builder.effectiveStatus;
            this.entity = builder.entity;
            this.entityId = builder.entityId;
            this.entityType = builder.entityType;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.finishTime = builder.finishTime;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.incidentName = builder.incidentName;
            this.incidentUuid = builder.incidentUuid;
            this.playbookName = builder.playbookName;
            this.playbookType = builder.playbookType;
            this.playbookUuid = builder.playbookUuid;
            this.scope = builder.scope;
            this.sophonTaskId = builder.sophonTaskId;
            this.status = builder.status;
            this.subAliuid = builder.subAliuid;
            this.taskParam = builder.taskParam;
            this.taskUrl = builder.taskUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResponseData create() {
            return builder().build();
        }

        /**
         * @return alertName
         */
        public String getAlertName() {
            return this.alertName;
        }

        /**
         * @return alertUuid
         */
        public String getAlertUuid() {
            return this.alertUuid;
        }

        /**
         * @return aliuid
         */
        public Long getAliuid() {
            return this.aliuid;
        }

        /**
         * @return effectiveStatus
         */
        public Integer getEffectiveStatus() {
            return this.effectiveStatus;
        }

        /**
         * @return entity
         */
        public java.util.List<?> getEntity() {
            return this.entity;
        }

        /**
         * @return entityId
         */
        public Long getEntityId() {
            return this.entityId;
        }

        /**
         * @return entityType
         */
        public String getEntityType() {
            return this.entityType;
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
         * @return finishTime
         */
        public String getFinishTime() {
            return this.finishTime;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return incidentName
         */
        public String getIncidentName() {
            return this.incidentName;
        }

        /**
         * @return incidentUuid
         */
        public String getIncidentUuid() {
            return this.incidentUuid;
        }

        /**
         * @return playbookName
         */
        public String getPlaybookName() {
            return this.playbookName;
        }

        /**
         * @return playbookType
         */
        public String getPlaybookType() {
            return this.playbookType;
        }

        /**
         * @return playbookUuid
         */
        public String getPlaybookUuid() {
            return this.playbookUuid;
        }

        /**
         * @return scope
         */
        public java.util.List<?> getScope() {
            return this.scope;
        }

        /**
         * @return sophonTaskId
         */
        public String getSophonTaskId() {
            return this.sophonTaskId;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return subAliuid
         */
        public Long getSubAliuid() {
            return this.subAliuid;
        }

        /**
         * @return taskParam
         */
        public String getTaskParam() {
            return this.taskParam;
        }

        /**
         * @return taskUrl
         */
        public String getTaskUrl() {
            return this.taskUrl;
        }

        public static final class Builder {
            private String alertName; 
            private String alertUuid; 
            private Long aliuid; 
            private Integer effectiveStatus; 
            private java.util.List<?> entity; 
            private Long entityId; 
            private String entityType; 
            private String errorCode; 
            private String errorMessage; 
            private String finishTime; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String incidentName; 
            private String incidentUuid; 
            private String playbookName; 
            private String playbookType; 
            private String playbookUuid; 
            private java.util.List<?> scope; 
            private String sophonTaskId; 
            private Integer status; 
            private Long subAliuid; 
            private String taskParam; 
            private String taskUrl; 

            private Builder() {
            } 

            private Builder(ResponseData model) {
                this.alertName = model.alertName;
                this.alertUuid = model.alertUuid;
                this.aliuid = model.aliuid;
                this.effectiveStatus = model.effectiveStatus;
                this.entity = model.entity;
                this.entityId = model.entityId;
                this.entityType = model.entityType;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.finishTime = model.finishTime;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.incidentName = model.incidentName;
                this.incidentUuid = model.incidentUuid;
                this.playbookName = model.playbookName;
                this.playbookType = model.playbookType;
                this.playbookUuid = model.playbookUuid;
                this.scope = model.scope;
                this.sophonTaskId = model.sophonTaskId;
                this.status = model.status;
                this.subAliuid = model.subAliuid;
                this.taskParam = model.taskParam;
                this.taskUrl = model.taskUrl;
            } 

            /**
             * <p>The name of the associated alert.</p>
             * 
             * <strong>example:</strong>
             * <p>Try SNMP weak password</p>
             */
            public Builder alertName(String alertName) {
                this.alertName = alertName;
                return this;
            }

            /**
             * <p>The UUID of the alert.</p>
             * 
             * <strong>example:</strong>
             * <p>sas_71e24437d2797ce8fc59692905a4****</p>
             */
            public Builder alertUuid(String alertUuid) {
                this.alertUuid = alertUuid;
                return this;
            }

            /**
             * <p>The ID of the primary account associated with the policy in Security Information and Event Management (SIEM).</p>
             * 
             * <strong>example:</strong>
             * <p>127608589417****</p>
             */
            public Builder aliuid(Long aliuid) {
                this.aliuid = aliuid;
                return this;
            }

            /**
             * <p>The policy status. Valid values:</p>
             * <ul>
             * <li>0: Invalid.</li>
             * <li>1: Valid.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder effectiveStatus(Integer effectiveStatus) {
                this.effectiveStatus = effectiveStatus;
                return this;
            }

            /**
             * <p>The entity details in JSON array format.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;ip&quot;:&quot;1.1.1.1&quot;}]</p>
             */
            public Builder entity(java.util.List<?> entity) {
                this.entity = entity;
                return this;
            }

            /**
             * <p>The entity ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789</p>
             */
            public Builder entityId(Long entityId) {
                this.entityId = entityId;
                return this;
            }

            /**
             * <p>The entity type. Valid values:</p>
             * <ul>
             * <li>ip: IP address.</li>
             * <li>process: Process.</li>
             * <li>file: File.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ip</p>
             */
            public Builder entityType(String entityType) {
                this.entityType = entityType;
                return this;
            }

            /**
             * <p>The error code of the response task.</p>
             * 
             * <strong>example:</strong>
             * <p>python.Internal.Params</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The failure summary of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>DisposalEntity failed which description is Aegis Quarantine File , return_info failed which description is Check Aegis Process Result , [ERROR DETAIL] *******.php:file not found</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The end time of the task. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-08-10 21:34:07</p>
             */
            public Builder finishTime(String finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-06 16:37:29</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-06 16:37:29</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The policy ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The incident name.</p>
             * 
             * <strong>example:</strong>
             * <p>Multiple type of alerts, including Miner Network, Command line download and run malicious files, Backdoor Process, etc</p>
             */
            public Builder incidentName(String incidentName) {
                this.incidentName = incidentName;
                return this;
            }

            /**
             * <p>The globally unique identifier (UUID) of the incident.</p>
             * 
             * <strong>example:</strong>
             * <p>85ea4241-798f-4684-a876-65d4f0c3****</p>
             */
            public Builder incidentUuid(String incidentUuid) {
                this.incidentUuid = incidentUuid;
                return this;
            }

            /**
             * <p>The unique name of the playbook.</p>
             * 
             * <strong>example:</strong>
             * <p>WafBlockIP</p>
             */
            public Builder playbookName(String playbookName) {
                this.playbookName = playbookName;
                return this;
            }

            /**
             * <p>The playbook type. Valid values:</p>
             * <ul>
             * <li>system: Manual response.</li>
             * <li>custom: Event-triggered playbook.</li>
             * <li>custom_alert: Alert-triggered playbook.</li>
             * <li>soar-manual: Manually run playbook.</li>
             * <li>soar-mdr: MDR-run playbook.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>system</p>
             */
            public Builder playbookType(String playbookType) {
                this.playbookType = playbookType;
                return this;
            }

            /**
             * <p>The UUID of the playbook.</p>
             * 
             * <strong>example:</strong>
             * <p>system_aliyun_clb_process_book</p>
             */
            public Builder playbookUuid(String playbookUuid) {
                this.playbookUuid = playbookUuid;
                return this;
            }

            /**
             * <p>The response scope.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;[{ aliUid: 176618589410**** }]&quot;]</p>
             */
            public Builder scope(java.util.List<?> scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The ID of the Security Orchestration, Automation, and Response (SOAR) response policy.</p>
             * 
             * <strong>example:</strong>
             * <p>577bbf90-a770-44a7-8154-586aa2d3****</p>
             */
            public Builder sophonTaskId(String sophonTaskId) {
                this.sophonTaskId = sophonTaskId;
                return this;
            }

            /**
             * <p>The playbook invocation status. Valid values:</p>
             * <ul>
             * <li>200: Successful.</li>
             * <li>10: Deleted.</li>
             * <li>5: Failed.</li>
             * <li>0: Initial status.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud account that configured the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>176555323***</p>
             */
            public Builder subAliuid(Long subAliuid) {
                this.subAliuid = subAliuid;
                return this;
            }

            /**
             * <p>The parameters used to trigger the playbook in JSON format.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *       &quot;file&quot;: {
             *             &quot;op_code&quot;: &quot;2&quot;,
             *             &quot;file_path&quot;: &quot;/root/alert0913/a886.jsp&quot;,
             *             &quot;entity_type&quot;: &quot;file&quot;,
             *             &quot;entity_name&quot;: &quot;a886.jsp&quot;,
             *             &quot;file_name&quot;: &quot;a886.jsp&quot;,
             *             &quot;file_owner&quot;: &quot;USER:,GROUP:&quot;,
             *             &quot;hash_value&quot;: &quot;5def10c9a4287d0920d86b42420b20b0&quot;,
             *             &quot;op_level&quot;: &quot;2&quot;,
             *             &quot;entity_id&quot;: &quot;/root/alert0913/a886.jsp&quot;,
             *             &quot;host_uuid&quot;: {
             *                   &quot;entity_type&quot;: &quot;host&quot;,
             *                   &quot;entity_name&quot;: &quot;N/A&quot;,
             *                   &quot;is_comprised&quot;: &quot;1&quot;,
             *                   &quot;os_type&quot;: &quot;linux&quot;,
             *                   &quot;entity_id&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b****&quot;,
             *                   &quot;host_uuid&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b****&quot;,
             *                   &quot;host_name&quot;: &quot;N/A&quot;
             *             },
             *             &quot;malware_type&quot;: &quot;${aliyun.siem.sas.alert_tag.webshell}&quot;
             *       },
             *       &quot;_sys_siem&quot;: {
             *             &quot;cloudCode&quot;: &quot;aliyun&quot;,
             *             &quot;alertId&quot;: &quot;89416745494****&quot;
             *       },
             *       &quot;scope&quot;: [
             *             {
             *                   &quot;aliUid&quot;: 1766185894104****
             *             }
             *       ]
             * }</p>
             */
            public Builder taskParam(String taskParam) {
                this.taskParam = taskParam;
                return this;
            }

            /**
             * <p>The playbook URL.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;playbookUuid&quot;:&quot;system_aliyun_aegis_stop_container_book&quot;,&quot;requestUuid&quot;:&quot;e8924356-448b-4301-aee9-*******&quot;}</p>
             */
            public Builder taskUrl(String taskUrl) {
                this.taskUrl = taskUrl;
                return this;
            }

            public ResponseData build() {
                return new ResponseData(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisposeStrategyResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisposeStrategyResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Groups")
        private java.util.List<Groups> groups;

        @com.aliyun.core.annotation.NameInMap("PageInfo")
        private PageInfo pageInfo;

        @com.aliyun.core.annotation.NameInMap("ResponseData")
        private java.util.List<ResponseData> responseData;

        private Data(Builder builder) {
            this.groups = builder.groups;
            this.pageInfo = builder.pageInfo;
            this.responseData = builder.responseData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return groups
         */
        public java.util.List<Groups> getGroups() {
            return this.groups;
        }

        /**
         * @return pageInfo
         */
        public PageInfo getPageInfo() {
            return this.pageInfo;
        }

        /**
         * @return responseData
         */
        public java.util.List<ResponseData> getResponseData() {
            return this.responseData;
        }

        public static final class Builder {
            private java.util.List<Groups> groups; 
            private PageInfo pageInfo; 
            private java.util.List<ResponseData> responseData; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.groups = model.groups;
                this.pageInfo = model.pageInfo;
                this.responseData = model.responseData;
            } 

            /**
             * <p>The list of response record groups.</p>
             */
            public Builder groups(java.util.List<Groups> groups) {
                this.groups = groups;
                return this;
            }

            /**
             * <p>The pagination information.</p>
             */
            public Builder pageInfo(PageInfo pageInfo) {
                this.pageInfo = pageInfo;
                return this;
            }

            /**
             * <p>The detailed data.</p>
             */
            public Builder responseData(java.util.List<ResponseData> responseData) {
                this.responseData = responseData;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
