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
 * {@link UpdateSiteMonitorRequest} extends {@link RequestModel}
 *
 * <p>UpdateSiteMonitorRequest</p>
 */
public class UpdateSiteMonitorRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("taskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("address")
    private String address;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("customSchedule")
    private CustomSchedule customSchedule;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("interval")
    private Integer interval;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("intervalUnit")
    private String intervalUnit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ispCities")
    private java.util.List<IspCities> ispCities;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("option")
    private String option;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskName")
    private String taskName;

    private UpdateSiteMonitorRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.taskId = builder.taskId;
        this.address = builder.address;
        this.customSchedule = builder.customSchedule;
        this.interval = builder.interval;
        this.intervalUnit = builder.intervalUnit;
        this.ispCities = builder.ispCities;
        this.option = builder.option;
        this.taskName = builder.taskName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSiteMonitorRequest create() {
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
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return address
     */
    public String getAddress() {
        return this.address;
    }

    /**
     * @return customSchedule
     */
    public CustomSchedule getCustomSchedule() {
        return this.customSchedule;
    }

    /**
     * @return interval
     */
    public Integer getInterval() {
        return this.interval;
    }

    /**
     * @return intervalUnit
     */
    public String getIntervalUnit() {
        return this.intervalUnit;
    }

    /**
     * @return ispCities
     */
    public java.util.List<IspCities> getIspCities() {
        return this.ispCities;
    }

    /**
     * @return option
     */
    public String getOption() {
        return this.option;
    }

    /**
     * @return taskName
     */
    public String getTaskName() {
        return this.taskName;
    }

    public static final class Builder extends Request.Builder<UpdateSiteMonitorRequest, Builder> {
        private String regionId; 
        private String taskId; 
        private String address; 
        private CustomSchedule customSchedule; 
        private Integer interval; 
        private String intervalUnit; 
        private java.util.List<IspCities> ispCities; 
        private String option; 
        private String taskName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSiteMonitorRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.taskId = request.taskId;
            this.address = request.address;
            this.customSchedule = request.customSchedule;
            this.interval = request.interval;
            this.intervalUnit = request.intervalUnit;
            this.ispCities = request.ispCities;
            this.option = request.option;
            this.taskName = request.taskName;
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
         * <p>The ID of the site monitoring task to update, passed in the request path.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4abc-8def-1234567890ab</p>
         */
        public Builder taskId(String taskId) {
            this.putPathParameter("taskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The target address to monitor. Specify a URL, domain name, or IP address based on the probing protocol of the task.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder address(String address) {
            this.putBodyParameter("address", address);
            this.address = address;
            return this;
        }

        /**
         * <p>The custom probing schedule, which specifies the probing days of the week, start and end hours, and time zone.</p>
         */
        public Builder customSchedule(CustomSchedule customSchedule) {
            this.putBodyParameter("customSchedule", customSchedule);
            this.customSchedule = customSchedule;
            return this;
        }

        /**
         * <p>The time interval between two consecutive probes. Values from 1 to 60 are interpreted as minutes, and values from 1000 to 60000 are interpreted as milliseconds. Available values in milliseconds are subject to account permissions and probe types.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder interval(Integer interval) {
            this.putBodyParameter("interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The unit of the probing interval. min indicates minutes, and ms indicates milliseconds. When updating interval, the server determines the actual unit based on its value.</p>
         * 
         * <strong>example:</strong>
         * <p>min</p>
         */
        public Builder intervalUnit(String intervalUnit) {
            this.putBodyParameter("intervalUnit", intervalUnit);
            this.intervalUnit = intervalUnit;
            return this;
        }

        /**
         * <p>The list of detection points used to perform probes. Each item describes the city, carrier, and network type of a detection point.</p>
         */
        public Builder ispCities(java.util.List<IspCities> ispCities) {
            this.putBodyParameter("ispCities", ispCities);
            this.ispCities = ispCities;
            return this;
        }

        /**
         * <p>The extended configuration corresponding to the probing protocol, passed as a JSON string. The supported configuration items vary depending on the probing protocol of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;http_method&quot;:&quot;get&quot;}</p>
         */
        public Builder option(String option) {
            this.putBodyParameter("option", option);
            this.option = option;
            return this;
        }

        /**
         * <p>The updated name of the site monitoring task.</p>
         * 
         * <strong>example:</strong>
         * <p>test_with_api_v2</p>
         */
        public Builder taskName(String taskName) {
            this.putBodyParameter("taskName", taskName);
            this.taskName = taskName;
            return this;
        }

        @Override
        public UpdateSiteMonitorRequest build() {
            return new UpdateSiteMonitorRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateSiteMonitorRequest} extends {@link TeaModel}
     *
     * <p>UpdateSiteMonitorRequest</p>
     */
    public static class CustomSchedule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("days")
        private java.util.List<Integer> days;

        @com.aliyun.core.annotation.NameInMap("endHour")
        private Integer endHour;

        @com.aliyun.core.annotation.NameInMap("startHour")
        private Integer startHour;

        @com.aliyun.core.annotation.NameInMap("timeZone")
        private String timeZone;

        private CustomSchedule(Builder builder) {
            this.days = builder.days;
            this.endHour = builder.endHour;
            this.startHour = builder.startHour;
            this.timeZone = builder.timeZone;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomSchedule create() {
            return builder().build();
        }

        /**
         * @return days
         */
        public java.util.List<Integer> getDays() {
            return this.days;
        }

        /**
         * @return endHour
         */
        public Integer getEndHour() {
            return this.endHour;
        }

        /**
         * @return startHour
         */
        public Integer getStartHour() {
            return this.startHour;
        }

        /**
         * @return timeZone
         */
        public String getTimeZone() {
            return this.timeZone;
        }

        public static final class Builder {
            private java.util.List<Integer> days; 
            private Integer endHour; 
            private Integer startHour; 
            private String timeZone; 

            private Builder() {
            } 

            private Builder(CustomSchedule model) {
                this.days = model.days;
                this.endHour = model.endHour;
                this.startHour = model.startHour;
                this.timeZone = model.timeZone;
            } 

            /**
             * <p>The list of day numbers of the week when probes are executed.</p>
             */
            public Builder days(java.util.List<Integer> days) {
                this.days = days;
                return this;
            }

            /**
             * <p>The end hour of the probing period, using the time zone specified by timeZone.</p>
             * 
             * <strong>example:</strong>
             * <p>9</p>
             */
            public Builder endHour(Integer endHour) {
                this.endHour = endHour;
                return this;
            }

            /**
             * <p>The start hour of the probing period, using the time zone specified by timeZone.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder startHour(Integer startHour) {
                this.startHour = startHour;
                return this;
            }

            /**
             * <p>The time zone of the probing schedule, used to interpret startHour and endHour.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            public CustomSchedule build() {
                return new CustomSchedule(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSiteMonitorRequest} extends {@link TeaModel}
     *
     * <p>UpdateSiteMonitorRequest</p>
     */
    public static class IspCities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("city")
        private String city;

        @com.aliyun.core.annotation.NameInMap("isp")
        private String isp;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private IspCities(Builder builder) {
            this.city = builder.city;
            this.isp = builder.isp;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IspCities create() {
            return builder().build();
        }

        /**
         * @return city
         */
        public String getCity() {
            return this.city;
        }

        /**
         * @return isp
         */
        public String getIsp() {
            return this.isp;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String city; 
            private String isp; 
            private String type; 

            private Builder() {
            } 

            private Builder(IspCities model) {
                this.city = model.city;
                this.isp = model.isp;
                this.type = model.type;
            } 

            /**
             * <p>The code of the city where the detection point is located.</p>
             * 
             * <strong>example:</strong>
             * <p>571</p>
             */
            public Builder city(String city) {
                this.city = city;
                return this;
            }

            /**
             * <p>The code of the carrier to which the detection point belongs. isp and city are used together to match detection points.</p>
             * 
             * <strong>example:</strong>
             * <p>464</p>
             */
            public Builder isp(String isp) {
                this.isp = isp;
                return this;
            }

            /**
             * <p>The network type of the detection point, such as IDC (data center), LASTMILE (last mile), and MOBILE (mobile network). Available types depend on the detection point and task type.</p>
             * 
             * <strong>example:</strong>
             * <p>IDC</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public IspCities build() {
                return new IspCities(this);
            } 

        } 

    }
}
