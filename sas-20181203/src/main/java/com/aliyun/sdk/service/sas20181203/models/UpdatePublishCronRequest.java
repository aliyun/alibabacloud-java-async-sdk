// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdatePublishCronRequest} extends {@link RequestModel}
 *
 * <p>UpdatePublishCronRequest</p>
 */
public class UpdatePublishCronRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Cron")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cron;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronDay")
    private String cronDay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronTime")
    private Long cronTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronType")
    private String cronType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Duration")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer duration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private UpdatePublishCronRequest(Builder builder) {
        super(builder);
        this.cron = builder.cron;
        this.cronDay = builder.cronDay;
        this.cronTime = builder.cronTime;
        this.cronType = builder.cronType;
        this.duration = builder.duration;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePublishCronRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cron
     */
    public String getCron() {
        return this.cron;
    }

    /**
     * @return cronDay
     */
    public String getCronDay() {
        return this.cronDay;
    }

    /**
     * @return cronTime
     */
    public Long getCronTime() {
        return this.cronTime;
    }

    /**
     * @return cronType
     */
    public String getCronType() {
        return this.cronType;
    }

    /**
     * @return duration
     */
    public Integer getDuration() {
        return this.duration;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<UpdatePublishCronRequest, Builder> {
        private String cron; 
        private String cronDay; 
        private Long cronTime; 
        private String cronType; 
        private Integer duration; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePublishCronRequest request) {
            super(request);
            this.cron = request.cron;
            this.cronDay = request.cronDay;
            this.cronTime = request.cronTime;
            this.cronType = request.cronType;
            this.duration = request.duration;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The cron expression for the upgrade start time.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0 5 10 * * ?</p>
         */
        public Builder cron(String cron) {
            this.putQueryParameter("Cron", cron);
            this.cron = cron;
            return this;
        }

        /**
         * <p>The day of the week for the upgrade time. Valid values:</p>
         * <ul>
         * <li><strong>MON</strong>: Monday.</li>
         * <li><strong>TUE</strong>: Tuesday.</li>
         * <li><strong>WED</strong>: Wednesday.</li>
         * <li><strong>THU</strong>: Thursday.</li>
         * <li><strong>FRI</strong>: Friday.</li>
         * <li><strong>SAT</strong>: Saturday.</li>
         * <li><strong>SUN</strong>: Sunday.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUN</p>
         */
        public Builder cronDay(String cronDay) {
            this.putQueryParameter("CronDay", cronDay);
            this.cronDay = cronDay;
            return this;
        }

        /**
         * <p>The start timestamp of the release, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1657407600000</p>
         */
        public Builder cronTime(Long cronTime) {
            this.putQueryParameter("CronTime", cronTime);
            this.cronTime = cronTime;
            return this;
        }

        /**
         * <p>The cycle type for the upgrade start time. Valid values:</p>
         * <ul>
         * <li><strong>day</strong>: Daily.</li>
         * <li><strong>week</strong>: Weekly.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        public Builder cronType(String cronType) {
            this.putQueryParameter("CronType", cronType);
            this.cronType = cronType;
            return this;
        }

        /**
         * <p>The duration of the upgrade, in hours.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        public Builder duration(Integer duration) {
            this.putQueryParameter("Duration", duration);
            this.duration = duration;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource folder. This is an Alibaba Cloud account.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public UpdatePublishCronRequest build() {
            return new UpdatePublishCronRequest(this);
        } 

    } 

}
