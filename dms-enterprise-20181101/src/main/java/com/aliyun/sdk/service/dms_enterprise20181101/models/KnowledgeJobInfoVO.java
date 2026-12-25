// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link KnowledgeJobInfoVO} extends {@link TeaModel}
 *
 * <p>KnowledgeJobInfoVO</p>
 */
public class KnowledgeJobInfoVO extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private Integer jobId;

    @com.aliyun.core.annotation.NameInMap("KnowledgeCnt")
    private Integer knowledgeCnt;

    @com.aliyun.core.annotation.NameInMap("Progress")
    private Integer progress;

    @com.aliyun.core.annotation.NameInMap("ShowJobId")
    private String showJobId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Supplement")
    private String supplement;

    @com.aliyun.core.annotation.NameInMap("TableCnt")
    private Integer tableCnt;

    private KnowledgeJobInfoVO(Builder builder) {
        this.createTime = builder.createTime;
        this.creator = builder.creator;
        this.description = builder.description;
        this.endTime = builder.endTime;
        this.jobId = builder.jobId;
        this.knowledgeCnt = builder.knowledgeCnt;
        this.progress = builder.progress;
        this.showJobId = builder.showJobId;
        this.status = builder.status;
        this.supplement = builder.supplement;
        this.tableCnt = builder.tableCnt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static KnowledgeJobInfoVO create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return jobId
     */
    public Integer getJobId() {
        return this.jobId;
    }

    /**
     * @return knowledgeCnt
     */
    public Integer getKnowledgeCnt() {
        return this.knowledgeCnt;
    }

    /**
     * @return progress
     */
    public Integer getProgress() {
        return this.progress;
    }

    /**
     * @return showJobId
     */
    public String getShowJobId() {
        return this.showJobId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return supplement
     */
    public String getSupplement() {
        return this.supplement;
    }

    /**
     * @return tableCnt
     */
    public Integer getTableCnt() {
        return this.tableCnt;
    }

    public static final class Builder {
        private String createTime; 
        private String creator; 
        private String description; 
        private String endTime; 
        private Integer jobId; 
        private Integer knowledgeCnt; 
        private Integer progress; 
        private String showJobId; 
        private String status; 
        private String supplement; 
        private Integer tableCnt; 

        private Builder() {
        } 

        private Builder(KnowledgeJobInfoVO model) {
            this.createTime = model.createTime;
            this.creator = model.creator;
            this.description = model.description;
            this.endTime = model.endTime;
            this.jobId = model.jobId;
            this.knowledgeCnt = model.knowledgeCnt;
            this.progress = model.progress;
            this.showJobId = model.showJobId;
            this.status = model.status;
            this.supplement = model.supplement;
            this.tableCnt = model.tableCnt;
        } 

        /**
         * <p>The creation time of the task. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-22 10:00:00</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The creator of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>The description of the task provided when the task is created.</p>
         * 
         * <strong>example:</strong>
         * <p>Inventory the business knowledge of the order database</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The end time of the task. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-22 10:30:00</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The ID of the knowledge inventory task.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder jobId(Integer jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The number of knowledge items inventoried in the task, which is the sum of the counts of all knowledge types.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder knowledgeCnt(Integer knowledgeCnt) {
            this.knowledgeCnt = knowledgeCnt;
            return this;
        }

        /**
         * <p>The execution progress of the task, in percentage. It is calculated as the average progress of all subtasks. If there are no subtasks, the value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        /**
         * <p>The task number for display. If the task ID is less than 1000, it is padded to four digits. For example, if the task ID is 1, TASK_0001 is displayed.</p>
         * 
         * <strong>example:</strong>
         * <p>TASK_0001</p>
         */
        public Builder showJobId(String showJobId) {
            this.showJobId = showJobId;
            return this;
        }

        /**
         * <p>The status of the knowledge inventory task. Valid values:</p>
         * <ul>
         * <li>INIT: The task is created.</li>
         * <li>RUNNING: The task is running.</li>
         * <li>INTERCEPT: The task is interrupted.</li>
         * <li>FAILED: The task failed.</li>
         * <li>OVER: The task is terminated.</li>
         * <li>SUCCESS: The task succeeded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The supplementary information provided when the task is created.</p>
         * 
         * <strong>example:</strong>
         * <p>Focus on sorting out the relationship between order and payment data</p>
         */
        public Builder supplement(String supplement) {
            this.supplement = supplement;
            return this;
        }

        /**
         * <p>The number of tables involved in the task.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder tableCnt(Integer tableCnt) {
            this.tableCnt = tableCnt;
            return this;
        }

        public KnowledgeJobInfoVO build() {
            return new KnowledgeJobInfoVO(this);
        } 

    } 

}
