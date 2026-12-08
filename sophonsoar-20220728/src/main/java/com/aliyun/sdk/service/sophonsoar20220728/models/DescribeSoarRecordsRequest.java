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
 * {@link DescribeSoarRecordsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSoarRecordsRequest</p>
 */
public class DescribeSoarRecordsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CompletedBeginTime")
    private Long completedBeginTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CompletedEndTime")
    private Long completedEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndMillis")
    private Long endMillis;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlaybookUuid")
    private String playbookUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryValue")
    private String queryValue;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequestUuid")
    private String requestUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartMillis")
    private Long startMillis;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskStatus")
    private String taskStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskflowMd5")
    private String taskflowMd5;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TriggerType")
    private String triggerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TriggerUser")
    private String triggerUser;

    private DescribeSoarRecordsRequest(Builder builder) {
        super(builder);
        this.completedBeginTime = builder.completedBeginTime;
        this.completedEndTime = builder.completedEndTime;
        this.endMillis = builder.endMillis;
        this.lang = builder.lang;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.playbookUuid = builder.playbookUuid;
        this.queryValue = builder.queryValue;
        this.requestUuid = builder.requestUuid;
        this.startMillis = builder.startMillis;
        this.taskStatus = builder.taskStatus;
        this.taskflowMd5 = builder.taskflowMd5;
        this.triggerType = builder.triggerType;
        this.triggerUser = builder.triggerUser;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSoarRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return completedBeginTime
     */
    public Long getCompletedBeginTime() {
        return this.completedBeginTime;
    }

    /**
     * @return completedEndTime
     */
    public Long getCompletedEndTime() {
        return this.completedEndTime;
    }

    /**
     * @return endMillis
     */
    public Long getEndMillis() {
        return this.endMillis;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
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
     * @return playbookUuid
     */
    public String getPlaybookUuid() {
        return this.playbookUuid;
    }

    /**
     * @return queryValue
     */
    public String getQueryValue() {
        return this.queryValue;
    }

    /**
     * @return requestUuid
     */
    public String getRequestUuid() {
        return this.requestUuid;
    }

    /**
     * @return startMillis
     */
    public Long getStartMillis() {
        return this.startMillis;
    }

    /**
     * @return taskStatus
     */
    public String getTaskStatus() {
        return this.taskStatus;
    }

    /**
     * @return taskflowMd5
     */
    public String getTaskflowMd5() {
        return this.taskflowMd5;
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

    public static final class Builder extends Request.Builder<DescribeSoarRecordsRequest, Builder> {
        private Long completedBeginTime; 
        private Long completedEndTime; 
        private Long endMillis; 
        private String lang; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String playbookUuid; 
        private String queryValue; 
        private String requestUuid; 
        private Long startMillis; 
        private String taskStatus; 
        private String taskflowMd5; 
        private String triggerType; 
        private String triggerUser; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSoarRecordsRequest request) {
            super(request);
            this.completedBeginTime = request.completedBeginTime;
            this.completedEndTime = request.completedEndTime;
            this.endMillis = request.endMillis;
            this.lang = request.lang;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.playbookUuid = request.playbookUuid;
            this.queryValue = request.queryValue;
            this.requestUuid = request.requestUuid;
            this.startMillis = request.startMillis;
            this.taskStatus = request.taskStatus;
            this.taskflowMd5 = request.taskflowMd5;
            this.triggerType = request.triggerType;
            this.triggerUser = request.triggerUser;
        } 

        /**
         * <p>The start time when the task was completed. The value is a 13-digit UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1755676363777</p>
         */
        public Builder completedBeginTime(Long completedBeginTime) {
            this.putQueryParameter("CompletedBeginTime", completedBeginTime);
            this.completedBeginTime = completedBeginTime;
            return this;
        }

        /**
         * <p>The end time when the task was completed. The value is a 13-digit UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1683526284584</p>
         */
        public Builder completedEndTime(Long completedEndTime) {
            this.putQueryParameter("CompletedEndTime", completedEndTime);
            this.completedEndTime = completedEndTime;
            return this;
        }

        /**
         * <p>The end time of the task run. The value is a 13-digit UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1683772744953</p>
         */
        public Builder endMillis(Long endMillis) {
            this.putQueryParameter("EndMillis", endMillis);
            this.endMillis = endMillis;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>zh</strong>: Chinese</p>
         * </li>
         * <li><p><strong>en</strong>: English</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The page number. Pages start from page 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. Default value: 20. If you leave this parameter empty, 10 entries are returned on each page.</p>
         * <blockquote>
         * <p>Specify a value for PageSize.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The UUID of the playbook.</p>
         * <blockquote>
         * <p>For more information, see <a href="~~DescribePlaybooks~~">DescribePlaybooks</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>8f55e76d-b5d5-4720-9cd7-xxxxx</p>
         */
        public Builder playbookUuid(String playbookUuid) {
            this.putQueryParameter("PlaybookUuid", playbookUuid);
            this.playbookUuid = playbookUuid;
            return this;
        }

        /**
         * <p>The input parameter of the playbook.</p>
         * 
         * <strong>example:</strong>
         * <p>input</p>
         */
        public Builder queryValue(String queryValue) {
            this.putQueryParameter("QueryValue", queryValue);
            this.queryValue = queryValue;
            return this;
        }

        /**
         * <p>The UUID of the playbook task execution.</p>
         * <blockquote>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/2627455.html">DescribeSoarRecords</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>6d412cfa-0905-4567-8a83-xxxxxx</p>
         */
        public Builder requestUuid(String requestUuid) {
            this.putQueryParameter("RequestUuid", requestUuid);
            this.requestUuid = requestUuid;
            return this;
        }

        /**
         * <p>The start time of the task run. The value is a 13-digit UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1683526284584</p>
         */
        public Builder startMillis(Long startMillis) {
            this.putQueryParameter("StartMillis", startMillis);
            this.startMillis = startMillis;
            return this;
        }

        /**
         * <p>The status of the task run. Valid values:</p>
         * <ul>
         * <li><p><strong>success</strong>: The task is successful.</p>
         * </li>
         * <li><p><strong>failed</strong>: The task failed.</p>
         * </li>
         * <li><p><strong>inprogress</strong>: The task is in progress.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>inprogress</p>
         */
        public Builder taskStatus(String taskStatus) {
            this.putQueryParameter("TaskStatus", taskStatus);
            this.taskStatus = taskStatus;
            return this;
        }

        /**
         * <p>The MD5 value of the playbook configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>be0a4ef084dd174abe478df52xxxxx</p>
         */
        public Builder taskflowMd5(String taskflowMd5) {
            this.putQueryParameter("TaskflowMd5", taskflowMd5);
            this.taskflowMd5 = taskflowMd5;
            return this;
        }

        /**
         * <p>The trigger type of the task. Valid values:</p>
         * <ul>
         * <li><p><strong>stream</strong>: stream</p>
         * </li>
         * <li><p><strong>debug</strong>: test</p>
         * </li>
         * <li><p><strong>manual</strong>: manual</p>
         * </li>
         * <li><p><strong>timer</strong>: scheduled</p>
         * </li>
         * <li><p><strong>SubInvoke</strong>: child flow</p>
         * </li>
         * <li><p><strong>siem</strong>: triggered by a SIEM product</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>debug</p>
         */
        public Builder triggerType(String triggerType) {
            this.putQueryParameter("TriggerType", triggerType);
            this.triggerType = triggerType;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud account that runs the playbook task.</p>
         * 
         * <strong>example:</strong>
         * <p>127xxxx4392</p>
         */
        public Builder triggerUser(String triggerUser) {
            this.putQueryParameter("TriggerUser", triggerUser);
            this.triggerUser = triggerUser;
            return this;
        }

        @Override
        public DescribeSoarRecordsRequest build() {
            return new DescribeSoarRecordsRequest(this);
        } 

    } 

}
