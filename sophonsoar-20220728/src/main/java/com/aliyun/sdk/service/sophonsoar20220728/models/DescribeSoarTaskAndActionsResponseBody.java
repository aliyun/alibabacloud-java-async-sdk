// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link DescribeSoarTaskAndActionsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSoarTaskAndActionsResponseBody</p>
 */
public class DescribeSoarTaskAndActionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Details")
    private Details details;

    @com.aliyun.core.annotation.NameInMap("Page")
    private Page page;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeSoarTaskAndActionsResponseBody(Builder builder) {
        this.details = builder.details;
        this.page = builder.page;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSoarTaskAndActionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return details
     */
    public Details getDetails() {
        return this.details;
    }

    /**
     * @return page
     */
    public Page getPage() {
        return this.page;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Details details; 
        private Page page; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeSoarTaskAndActionsResponseBody model) {
            this.details = model.details;
            this.page = model.page;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the task execution.</p>
         */
        public Builder details(Details details) {
            this.details = details;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder page(Page page) {
            this.page = page;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>18017A93-3D5D-503A-8308-914543F1CBA3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeSoarTaskAndActionsResponseBody build() {
            return new DescribeSoarTaskAndActionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSoarTaskAndActionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSoarTaskAndActionsResponseBody</p>
     */
    public static class Actions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("ActionUuid")
        private String actionUuid;

        @com.aliyun.core.annotation.NameInMap("AssetName")
        private String assetName;

        @com.aliyun.core.annotation.NameInMap("Component")
        private String component;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Actions(Builder builder) {
            this.action = builder.action;
            this.actionUuid = builder.actionUuid;
            this.assetName = builder.assetName;
            this.component = builder.component;
            this.endTime = builder.endTime;
            this.nodeName = builder.nodeName;
            this.startTime = builder.startTime;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Actions create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return actionUuid
         */
        public String getActionUuid() {
            return this.actionUuid;
        }

        /**
         * @return assetName
         */
        public String getAssetName() {
            return this.assetName;
        }

        /**
         * @return component
         */
        public String getComponent() {
            return this.component;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String action; 
            private String actionUuid; 
            private String assetName; 
            private String component; 
            private Long endTime; 
            private String nodeName; 
            private Long startTime; 
            private String status; 

            private Builder() {
            } 

            private Builder(Actions model) {
                this.action = model.action;
                this.actionUuid = model.actionUuid;
                this.assetName = model.assetName;
                this.component = model.component;
                this.endTime = model.endTime;
                this.nodeName = model.nodeName;
                this.startTime = model.startTime;
                this.status = model.status;
            } 

            /**
             * <p>The name of the component action.</p>
             * 
             * <strong>example:</strong>
             * <p>formatdata</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The UUID of the component action execution record.</p>
             * 
             * <strong>example:</strong>
             * <p>091be399-a937-4276-af78-xxxxxxxx</p>
             */
            public Builder actionUuid(String actionUuid) {
                this.actionUuid = actionUuid;
                return this;
            }

            /**
             * <p>The name of the asset used by the component.</p>
             * 
             * <strong>example:</strong>
             * <p>SLS Asset</p>
             */
            public Builder assetName(String assetName) {
                this.assetName = assetName;
                return this;
            }

            /**
             * <p>The name of the component.</p>
             * 
             * <strong>example:</strong>
             * <p>DataFormat</p>
             */
            public Builder component(String component) {
                this.component = component;
                return this;
            }

            /**
             * <p>The end time of the component run. This is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1699868848766</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The custom node name of the component.</p>
             * 
             * <strong>example:</strong>
             * <p>DataFormat_1</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The start time of the component run. This is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1699868848731</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The result of the component run. Valid values:</p>
             * <ul>
             * <li><p><strong>success</strong>: The run was successful.</p>
             * </li>
             * <li><p><strong>fail</strong>: The run failed.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Actions build() {
                return new Actions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSoarTaskAndActionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSoarTaskAndActionsResponseBody</p>
     */
    public static class Details extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionLogNum")
        private Integer actionLogNum;

        @com.aliyun.core.annotation.NameInMap("Actions")
        private java.util.List<Actions> actions;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("ErrorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("RawEventReq")
        private String rawEventReq;

        @com.aliyun.core.annotation.NameInMap("RequestUuid")
        private String requestUuid;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TaskFlowMd5")
        private String taskFlowMd5;

        @com.aliyun.core.annotation.NameInMap("TaskName")
        private String taskName;

        @com.aliyun.core.annotation.NameInMap("TriggerType")
        private String triggerType;

        @com.aliyun.core.annotation.NameInMap("TriggerUser")
        private String triggerUser;

        private Details(Builder builder) {
            this.actionLogNum = builder.actionLogNum;
            this.actions = builder.actions;
            this.endTime = builder.endTime;
            this.errorMsg = builder.errorMsg;
            this.rawEventReq = builder.rawEventReq;
            this.requestUuid = builder.requestUuid;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.taskFlowMd5 = builder.taskFlowMd5;
            this.taskName = builder.taskName;
            this.triggerType = builder.triggerType;
            this.triggerUser = builder.triggerUser;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Details create() {
            return builder().build();
        }

        /**
         * @return actionLogNum
         */
        public Integer getActionLogNum() {
            return this.actionLogNum;
        }

        /**
         * @return actions
         */
        public java.util.List<Actions> getActions() {
            return this.actions;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return errorMsg
         */
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /**
         * @return rawEventReq
         */
        public String getRawEventReq() {
            return this.rawEventReq;
        }

        /**
         * @return requestUuid
         */
        public String getRequestUuid() {
            return this.requestUuid;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskFlowMd5
         */
        public String getTaskFlowMd5() {
            return this.taskFlowMd5;
        }

        /**
         * @return taskName
         */
        public String getTaskName() {
            return this.taskName;
        }

        /**
         * @return triggerType
         */
        public String getTriggerType() {
            return this.triggerType;
        }

        /**
         * @return triggerUser
         */
        public String getTriggerUser() {
            return this.triggerUser;
        }

        public static final class Builder {
            private Integer actionLogNum; 
            private java.util.List<Actions> actions; 
            private Long endTime; 
            private String errorMsg; 
            private String rawEventReq; 
            private String requestUuid; 
            private Long startTime; 
            private String status; 
            private String taskFlowMd5; 
            private String taskName; 
            private String triggerType; 
            private String triggerUser; 

            private Builder() {
            } 

            private Builder(Details model) {
                this.actionLogNum = model.actionLogNum;
                this.actions = model.actions;
                this.endTime = model.endTime;
                this.errorMsg = model.errorMsg;
                this.rawEventReq = model.rawEventReq;
                this.requestUuid = model.requestUuid;
                this.startTime = model.startTime;
                this.status = model.status;
                this.taskFlowMd5 = model.taskFlowMd5;
                this.taskName = model.taskName;
                this.triggerType = model.triggerType;
                this.triggerUser = model.triggerUser;
            } 

            /**
             * <p>The total number of action logs.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder actionLogNum(Integer actionLogNum) {
                this.actionLogNum = actionLogNum;
                return this;
            }

            /**
             * <p>The list of component actions executed in the playbook.</p>
             */
            public Builder actions(java.util.List<Actions> actions) {
                this.actions = actions;
                return this;
            }

            /**
             * <p>The end time of the playbook run. This is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1699868848767</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The error message for the playbook task. This field is empty if the task is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>stime not match</p>
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * <p>The request parameters of the playbook task.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;input1&quot;: &quot;xx.xx.xx.xx&quot;,
             *     &quot;input2&quot;: &quot;7d&quot;
             * }</p>
             */
            public Builder rawEventReq(String rawEventReq) {
                this.rawEventReq = rawEventReq;
                return this;
            }

            /**
             * <p>The request ID of the playbook task. This is the unique ID for each task run.</p>
             * 
             * <strong>example:</strong>
             * <p>17f75844-75cc-4174-86da-cec07a690142</p>
             */
            public Builder requestUuid(String requestUuid) {
                this.requestUuid = requestUuid;
                return this;
            }

            /**
             * <p>The start time of the playbook run. This is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1699868848645</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The status of the playbook task. Valid values:</p>
             * <ul>
             * <li><p><strong>success</strong>: The task was successful.</p>
             * </li>
             * <li><p><strong>fail</strong>: The task failed.</p>
             * </li>
             * <li><p><strong>running</strong>: The task is running.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The MD5 value of the playbook configuration that was run.</p>
             * 
             * <strong>example:</strong>
             * <p>ed127287-6699-4e4d-b986-9f770879xxx</p>
             */
            public Builder taskFlowMd5(String taskFlowMd5) {
                this.taskFlowMd5 = taskFlowMd5;
                return this;
            }

            /**
             * <p>The name of the playbook task. This is the same as the playbook UUID.</p>
             * 
             * <strong>example:</strong>
             * <p>92af3c79-1754-4646-9366-9ddbd1e45536</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            /**
             * <p>The trigger type. Valid values:</p>
             * <ul>
             * <li><p><strong>debug</strong>: A task for debugging a playbook.</p>
             * </li>
             * <li><p><strong>manual</strong>: A manually triggered task.</p>
             * </li>
             * <li><p><strong>siem</strong>: An event-triggered task.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>siem</p>
             */
            public Builder triggerType(String triggerType) {
                this.triggerType = triggerType;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud account that triggered the playbook task.</p>
             * 
             * <strong>example:</strong>
             * <p>127xxxx4392</p>
             */
            public Builder triggerUser(String triggerUser) {
                this.triggerUser = triggerUser;
                return this;
            }

            public Details build() {
                return new Details(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSoarTaskAndActionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSoarTaskAndActionsResponseBody</p>
     */
    public static class Page extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private String pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private String pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private String totalCount;

        private Page(Builder builder) {
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Page create() {
            return builder().build();
        }

        /**
         * @return pageNumber
         */
        public String getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public String getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public String getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private String pageNumber; 
            private String pageSize; 
            private String totalCount; 

            private Builder() {
            } 

            private Builder(Page model) {
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The page number of the returned page.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(String pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries returned per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(String pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries returned.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder totalCount(String totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Page build() {
                return new Page(this);
            } 

        } 

    }
}
