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
 * {@link UpdateTaskFlowScheduleRequest} extends {@link RequestModel}
 *
 * <p>UpdateTaskFlowScheduleRequest</p>
 */
public class UpdateTaskFlowScheduleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronBeginDate")
    private String cronBeginDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronEndDate")
    private String cronEndDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronStr")
    private String cronStr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronType")
    private String cronType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DagId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long dagId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduleParam")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scheduleParam;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduleSwitch")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean scheduleSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    @com.aliyun.core.annotation.Validation(minimum = 1)
    private Long tid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeZoneId")
    private String timeZoneId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TriggerType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String triggerType;

    private UpdateTaskFlowScheduleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.cronBeginDate = builder.cronBeginDate;
        this.cronEndDate = builder.cronEndDate;
        this.cronStr = builder.cronStr;
        this.cronType = builder.cronType;
        this.dagId = builder.dagId;
        this.scheduleParam = builder.scheduleParam;
        this.scheduleSwitch = builder.scheduleSwitch;
        this.tid = builder.tid;
        this.timeZoneId = builder.timeZoneId;
        this.triggerType = builder.triggerType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTaskFlowScheduleRequest create() {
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
     * @return cronBeginDate
     */
    public String getCronBeginDate() {
        return this.cronBeginDate;
    }

    /**
     * @return cronEndDate
     */
    public String getCronEndDate() {
        return this.cronEndDate;
    }

    /**
     * @return cronStr
     */
    public String getCronStr() {
        return this.cronStr;
    }

    /**
     * @return cronType
     */
    public String getCronType() {
        return this.cronType;
    }

    /**
     * @return dagId
     */
    public Long getDagId() {
        return this.dagId;
    }

    /**
     * @return scheduleParam
     */
    public String getScheduleParam() {
        return this.scheduleParam;
    }

    /**
     * @return scheduleSwitch
     */
    public Boolean getScheduleSwitch() {
        return this.scheduleSwitch;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    /**
     * @return timeZoneId
     */
    public String getTimeZoneId() {
        return this.timeZoneId;
    }

    /**
     * @return triggerType
     */
    public String getTriggerType() {
        return this.triggerType;
    }

    public static final class Builder extends Request.Builder<UpdateTaskFlowScheduleRequest, Builder> {
        private String regionId; 
        private String cronBeginDate; 
        private String cronEndDate; 
        private String cronStr; 
        private String cronType; 
        private Long dagId; 
        private String scheduleParam; 
        private Boolean scheduleSwitch; 
        private Long tid; 
        private String timeZoneId; 
        private String triggerType; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTaskFlowScheduleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.cronBeginDate = request.cronBeginDate;
            this.cronEndDate = request.cronEndDate;
            this.cronStr = request.cronStr;
            this.cronType = request.cronType;
            this.dagId = request.dagId;
            this.scheduleParam = request.scheduleParam;
            this.scheduleSwitch = request.scheduleSwitch;
            this.tid = request.tid;
            this.timeZoneId = request.timeZoneId;
            this.triggerType = request.triggerType;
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
         * <p>The start time of timed scheduling. The task flow is not scheduled before this point in time.</p>
         * 
         * <strong>example:</strong>
         * <p>CronBeginDate_test</p>
         */
        public Builder cronBeginDate(String cronBeginDate) {
            this.putQueryParameter("CronBeginDate", cronBeginDate);
            this.cronBeginDate = cronBeginDate;
            return this;
        }

        /**
         * <p>The end time of timed scheduling. The task flow is not scheduled after this point in time.</p>
         * 
         * <strong>example:</strong>
         * <p>CronEndDate_test</p>
         */
        public Builder cronEndDate(String cronEndDate) {
            this.putQueryParameter("CronEndDate", cronEndDate);
            this.cronEndDate = cronEndDate;
            return this;
        }

        /**
         * <p>The cron expression for timed scheduling.</p>
         * 
         * <strong>example:</strong>
         * <p>CronStr_test</p>
         */
        public Builder cronStr(String cronStr) {
            this.putQueryParameter("CronStr", cronStr);
            this.cronStr = cronStr;
            return this;
        }

        /**
         * <p>The scheduling cycle type. Valid values:</p>
         * <ul>
         * <li><strong>HOUR</strong>: hourly scheduling</li>
         * <li><strong>DAY</strong>: daily scheduling</li>
         * <li><strong>WEEK</strong>: weekly scheduling</li>
         * <li><strong>MONTH</strong>: monthly scheduling</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HOUR</p>
         */
        public Builder cronType(String cronType) {
            this.putQueryParameter("CronType", cronType);
            this.cronType = cronType;
            return this;
        }

        /**
         * <p>The task flow ID, which is the unique identifier of the task flow.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7***</p>
         */
        public Builder dagId(Long dagId) {
            this.putQueryParameter("DagId", dagId);
            this.dagId = dagId;
            return this;
        }

        /**
         * <p>The event scheduling configuration in JSON string format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ScheduleParam_test</p>
         */
        public Builder scheduleParam(String scheduleParam) {
            this.putQueryParameter("ScheduleParam", scheduleParam);
            this.scheduleParam = scheduleParam;
            return this;
        }

        /**
         * <p>Specifies whether to enable scheduling.</p>
         * <ul>
         * <li><strong>true</strong></li>
         * <li><strong>false</strong></li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder scheduleSwitch(Boolean scheduleSwitch) {
            this.putQueryParameter("ScheduleSwitch", scheduleSwitch);
            this.scheduleSwitch = scheduleSwitch;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <blockquote>
         * <p>Move the pointer over the profile picture in the upper-right corner of the console to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        /**
         * <p>The time zone setting. Default value: Asia/Shanghai (UTC+8).</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        public Builder timeZoneId(String timeZoneId) {
            this.putQueryParameter("TimeZoneId", timeZoneId);
            this.timeZoneId = timeZoneId;
            return this;
        }

        /**
         * <p>The trigger type. Valid values:</p>
         * <ul>
         * <li><strong>Cron</strong>: timed scheduling</li>
         * <li><strong>Event</strong>: event-triggered</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Event</p>
         */
        public Builder triggerType(String triggerType) {
            this.putQueryParameter("TriggerType", triggerType);
            this.triggerType = triggerType;
            return this;
        }

        @Override
        public UpdateTaskFlowScheduleRequest build() {
            return new UpdateTaskFlowScheduleRequest(this);
        } 

    } 

}
