// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link TimeTrigger} extends {@link TeaModel}
 *
 * <p>TimeTrigger</p>
 */
public class TimeTrigger extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.NameInMap("LaunchExpirationTime")
    private Integer launchExpirationTime;

    @com.aliyun.core.annotation.NameInMap("LaunchTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String launchTime;

    @com.aliyun.core.annotation.NameInMap("RecurrenceType")
    private String recurrenceType;

    @com.aliyun.core.annotation.NameInMap("RecurrenceValue")
    private String recurrenceValue;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    private TimeTrigger(Builder builder) {
        this.endTime = builder.endTime;
        this.launchExpirationTime = builder.launchExpirationTime;
        this.launchTime = builder.launchTime;
        this.recurrenceType = builder.recurrenceType;
        this.recurrenceValue = builder.recurrenceValue;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TimeTrigger create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return launchExpirationTime
     */
    public Integer getLaunchExpirationTime() {
        return this.launchExpirationTime;
    }

    /**
     * @return launchTime
     */
    public String getLaunchTime() {
        return this.launchTime;
    }

    /**
     * @return recurrenceType
     */
    public String getRecurrenceType() {
        return this.recurrenceType;
    }

    /**
     * @return recurrenceValue
     */
    public String getRecurrenceValue() {
        return this.recurrenceValue;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder {
        private Long endTime; 
        private Integer launchExpirationTime; 
        private String launchTime; 
        private String recurrenceType; 
        private String recurrenceValue; 
        private Long startTime; 

        private Builder() {
        } 

        private Builder(TimeTrigger model) {
            this.endTime = model.endTime;
            this.launchExpirationTime = model.launchExpirationTime;
            this.launchTime = model.launchTime;
            this.recurrenceType = model.recurrenceType;
            this.recurrenceValue = model.recurrenceValue;
            this.startTime = model.startTime;
        } 

        /**
         * <p>The end timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1639714800000</p>
         */
        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The period of time during which the system retries after a scheduled task fails to be triggered. Unit: seconds. Valid values: 0 to 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        public Builder launchExpirationTime(Integer launchExpirationTime) {
            this.launchExpirationTime = launchExpirationTime;
            return this;
        }

        /**
         * <p>The time when the scaling rule is executed. This parameter is required. The value is a string in the HH:MM format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>17:30</p>
         */
        public Builder launchTime(String launchTime) {
            this.launchTime = launchTime;
            return this;
        }

        /**
         * <p>The execution type of the time-based rule. Valid values:</p>
         * <ul>
         * <li>DAILY: repeats daily.</li>
         * <li>WEEKLY: repeats weekly.</li>
         * <li>MONTHLY: repeats monthly.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>WEEKLY</p>
         */
        public Builder recurrenceType(String recurrenceType) {
            this.recurrenceType = recurrenceType;
            return this;
        }

        /**
         * <p>The recurrence value of the scheduled task. The specific value depends on the RecurrenceType setting.</p>
         * <ul>
         * <li>If RecurrenceType is set to DAILY, you can specify only one value. Valid values: 1 to 31.</li>
         * <li>If RecurrenceType is set to WEEKLY, you can specify multiple values separated by commas (,). MON, TUE, WED, THU, FRI, SAT, and SUN represent Monday through Sunday. For example, MON,FRI,SUN represents Monday, Friday, and Sunday.</li>
         * <li>If RecurrenceType is set to MONTHLY, the format is A-B or A,B. Valid values of A and B: 1 to 31. If you use the A-B format, B must be greater than A.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MON,FRI,SUN</p>
         */
        public Builder recurrenceValue(String recurrenceValue) {
            this.recurrenceValue = recurrenceValue;
            return this;
        }

        /**
         * <p>The start timestamp. This parameter is required. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1639714800000</p>
         */
        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        public TimeTrigger build() {
            return new TimeTrigger(this);
        } 

    } 

}
