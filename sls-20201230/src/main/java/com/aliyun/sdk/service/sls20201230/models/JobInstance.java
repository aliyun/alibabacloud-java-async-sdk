// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link JobInstance} extends {@link TeaModel}
 *
 * <p>JobInstance</p>
 */
public class JobInstance extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("beginTimeInMillis")
    private Long beginTimeInMillis;

    @com.aliyun.core.annotation.NameInMap("createTimeInMillis")
    private Long createTimeInMillis;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("jobName")
    private String jobName;

    @com.aliyun.core.annotation.NameInMap("jobScheduleId")
    private String jobScheduleId;

    @com.aliyun.core.annotation.NameInMap("result")
    private String result;

    @com.aliyun.core.annotation.NameInMap("scheduleTimeInMillis")
    private Long scheduleTimeInMillis;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    @com.aliyun.core.annotation.NameInMap("summary")
    private String summary;

    @com.aliyun.core.annotation.NameInMap("updateTimeInMillis")
    private Long updateTimeInMillis;

    private JobInstance(Builder builder) {
        this.beginTimeInMillis = builder.beginTimeInMillis;
        this.createTimeInMillis = builder.createTimeInMillis;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.instanceId = builder.instanceId;
        this.jobName = builder.jobName;
        this.jobScheduleId = builder.jobScheduleId;
        this.result = builder.result;
        this.scheduleTimeInMillis = builder.scheduleTimeInMillis;
        this.state = builder.state;
        this.summary = builder.summary;
        this.updateTimeInMillis = builder.updateTimeInMillis;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobInstance create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return beginTimeInMillis
     */
    public Long getBeginTimeInMillis() {
        return this.beginTimeInMillis;
    }

    /**
     * @return createTimeInMillis
     */
    public Long getCreateTimeInMillis() {
        return this.createTimeInMillis;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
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
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return jobName
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * @return jobScheduleId
     */
    public String getJobScheduleId() {
        return this.jobScheduleId;
    }

    /**
     * @return result
     */
    public String getResult() {
        return this.result;
    }

    /**
     * @return scheduleTimeInMillis
     */
    public Long getScheduleTimeInMillis() {
        return this.scheduleTimeInMillis;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return summary
     */
    public String getSummary() {
        return this.summary;
    }

    /**
     * @return updateTimeInMillis
     */
    public Long getUpdateTimeInMillis() {
        return this.updateTimeInMillis;
    }

    public static final class Builder {
        private Long beginTimeInMillis; 
        private Long createTimeInMillis; 
        private String description; 
        private String displayName; 
        private String errorCode; 
        private String errorMessage; 
        private String instanceId; 
        private String jobName; 
        private String jobScheduleId; 
        private String result; 
        private Long scheduleTimeInMillis; 
        private String state; 
        private String summary; 
        private Long updateTimeInMillis; 

        private Builder() {
        } 

        private Builder(JobInstance model) {
            this.beginTimeInMillis = model.beginTimeInMillis;
            this.createTimeInMillis = model.createTimeInMillis;
            this.description = model.description;
            this.displayName = model.displayName;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.instanceId = model.instanceId;
            this.jobName = model.jobName;
            this.jobScheduleId = model.jobScheduleId;
            this.result = model.result;
            this.scheduleTimeInMillis = model.scheduleTimeInMillis;
            this.state = model.state;
            this.summary = model.summary;
            this.updateTimeInMillis = model.updateTimeInMillis;
        } 

        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784045339385</p>
         */
        public Builder beginTimeInMillis(Long beginTimeInMillis) {
            this.beginTimeInMillis = beginTimeInMillis;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784045339385</p>
         */
        public Builder createTimeInMillis(Long createTimeInMillis) {
            this.createTimeInMillis = createTimeInMillis;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Data transformation job</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The display name.</p>
         * 
         * <strong>example:</strong>
         * <p>filter-get-request</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>401</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>QueryErr(InvalidQuery): invalid metric keys provided: [metric_key1, metric_key2]</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>467b2b2cb7de2a9-656946cb235f3-52f6f88</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>alimm_onebp_dtc_scs_prod_m_i_1561_p_x_1</p>
         */
        public Builder jobName(String jobName) {
            this.jobName = jobName;
            return this;
        }

        /**
         * <p>The scheduled job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5a4093d6cb4ed7e8bca3745b221af4c8</p>
         */
        public Builder jobScheduleId(String jobScheduleId) {
            this.jobScheduleId = jobScheduleId;
            return this;
        }

        /**
         * <p>The returned result.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder result(String result) {
            this.result = result;
            return this;
        }

        /**
         * <p>The scheduled time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784045339385</p>
         */
        public Builder scheduleTimeInMillis(Long scheduleTimeInMillis) {
            this.scheduleTimeInMillis = scheduleTimeInMillis;
            return this;
        }

        /**
         * <p>The current execution state.</p>
         * 
         * <strong>example:</strong>
         * <p>FAILED</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>The schedule title.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pubNet&quot;:0,&quot;queryId&quot;:&quot;6A565F1DD71457AD541DEC77_76&quot;,&quot;shipBytes&quot;:0,&quot;shipLines&quot;:0,&quot;sqlCPUMillis&quot;:0,&quot;sqlCostMillis&quot;:0,&quot;sqlFromTime&quot;:1784041200,&quot;sqlProcessedBytes&quot;:0,&quot;sqlProcessedLines&quot;:0,&quot;sqlProgress&quot;:&quot;&quot;,&quot;sqlResultLines&quot;:0,&quot;sqlState&quot;:&quot;FAILED&quot;,&quot;sqlToTime&quot;:1784044800,&quot;userInfo&quot;:&quot;&quot;}</p>
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784045339385</p>
         */
        public Builder updateTimeInMillis(Long updateTimeInMillis) {
            this.updateTimeInMillis = updateTimeInMillis;
            return this;
        }

        public JobInstance build() {
            return new JobInstance(this);
        } 

    } 

}
