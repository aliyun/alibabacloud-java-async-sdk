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
 * {@link GetSiteMonitorResponseBody} extends {@link TeaModel}
 *
 * <p>GetSiteMonitorResponseBody</p>
 */
public class GetSiteMonitorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("siteMonitor")
    private SiteMonitor siteMonitor;

    private GetSiteMonitorResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.siteMonitor = builder.siteMonitor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSiteMonitorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return siteMonitor
     */
    public SiteMonitor getSiteMonitor() {
        return this.siteMonitor;
    }

    public static final class Builder {
        private String requestId; 
        private SiteMonitor siteMonitor; 

        private Builder() {
        } 

        private Builder(GetSiteMonitorResponseBody model) {
            this.requestId = model.requestId;
            this.siteMonitor = model.siteMonitor;
        } 

        /**
         * <p>The unique identifier of the API request, which can be used to locate the call.</p>
         * 
         * <strong>example:</strong>
         * <p>69AA0000-0012-4ED1-8100-0123456789AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The details of the site monitoring task, including the probing configuration, scheduling settings, and task status.</p>
         */
        public Builder siteMonitor(SiteMonitor siteMonitor) {
            this.siteMonitor = siteMonitor;
            return this;
        }

        public GetSiteMonitorResponseBody build() {
            return new GetSiteMonitorResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSiteMonitorResponseBody} extends {@link TeaModel}
     *
     * <p>GetSiteMonitorResponseBody</p>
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
             * <p>The list of day numbers of the week when probing is executed.</p>
             */
            public Builder days(java.util.List<Integer> days) {
                this.days = days;
                return this;
            }

            /**
             * <p>The end hour of the daily probing period, interpreted in the time zone specified by <code>timeZone</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>9</p>
             */
            public Builder endHour(Integer endHour) {
                this.endHour = endHour;
                return this;
            }

            /**
             * <p>The start hour of the daily probing period, interpreted in the time zone specified by <code>timeZone</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder startHour(Integer startHour) {
                this.startHour = startHour;
                return this;
            }

            /**
             * <p>The time zone used for the daily probing period.</p>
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
     * {@link GetSiteMonitorResponseBody} extends {@link TeaModel}
     *
     * <p>GetSiteMonitorResponseBody</p>
     */
    public static class IspCities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("city")
        private String city;

        @com.aliyun.core.annotation.NameInMap("cityName")
        private String cityName;

        @com.aliyun.core.annotation.NameInMap("isp")
        private String isp;

        @com.aliyun.core.annotation.NameInMap("ispName")
        private String ispName;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private IspCities(Builder builder) {
            this.city = builder.city;
            this.cityName = builder.cityName;
            this.isp = builder.isp;
            this.ispName = builder.ispName;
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
         * @return cityName
         */
        public String getCityName() {
            return this.cityName;
        }

        /**
         * @return isp
         */
        public String getIsp() {
            return this.isp;
        }

        /**
         * @return ispName
         */
        public String getIspName() {
            return this.ispName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String city; 
            private String cityName; 
            private String isp; 
            private String ispName; 
            private String type; 

            private Builder() {
            } 

            private Builder(IspCities model) {
                this.city = model.city;
                this.cityName = model.cityName;
                this.isp = model.isp;
                this.ispName = model.ispName;
                this.type = model.type;
            } 

            /**
             * <p>The code of the city where the detection point is located.</p>
             * 
             * <strong>example:</strong>
             * <p>546</p>
             */
            public Builder city(String city) {
                this.city = city;
                return this;
            }

            /**
             * <p>The name of the city where the detection point is located.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou</p>
             */
            public Builder cityName(String cityName) {
                this.cityName = cityName;
                return this;
            }

            /**
             * <p>The code of the carrier to which the detection point belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>465</p>
             */
            public Builder isp(String isp) {
                this.isp = isp;
                return this;
            }

            /**
             * <p>The name of the carrier to which the detection point belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba</p>
             */
            public Builder ispName(String ispName) {
                this.ispName = ispName;
                return this;
            }

            /**
             * <p>The node type of the detection point. For example, <code>IDC</code> indicates a data center detection node.</p>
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
    /**
     * 
     * {@link GetSiteMonitorResponseBody} extends {@link TeaModel}
     *
     * <p>GetSiteMonitorResponseBody</p>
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
             * <p>The value of the resource tag.</p>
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
     * {@link GetSiteMonitorResponseBody} extends {@link TeaModel}
     *
     * <p>GetSiteMonitorResponseBody</p>
     */
    public static class VpcConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("securityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("vswitchId")
        private String vswitchId;

        private VpcConfig(Builder builder) {
            this.region = builder.region;
            this.securityGroupId = builder.securityGroupId;
            this.vpcId = builder.vpcId;
            this.vswitchId = builder.vswitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VpcConfig create() {
            return builder().build();
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vswitchId
         */
        public String getVswitchId() {
            return this.vswitchId;
        }

        public static final class Builder {
            private String region; 
            private String securityGroupId; 
            private String vpcId; 
            private String vswitchId; 

            private Builder() {
            } 

            private Builder(VpcConfig model) {
                this.region = model.region;
                this.securityGroupId = model.securityGroupId;
                this.vpcId = model.vpcId;
                this.vswitchId = model.vswitchId;
            } 

            /**
             * <p>The region ID of the VPC used for internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The ID of the security group used in the internal network probing configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1000000000000000001</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The ID of the VPC used for internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1000000000000000002</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The ID of the vSwitch used for internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1000000000000000003</p>
             */
            public Builder vswitchId(String vswitchId) {
                this.vswitchId = vswitchId;
                return this;
            }

            public VpcConfig build() {
                return new VpcConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSiteMonitorResponseBody} extends {@link TeaModel}
     *
     * <p>GetSiteMonitorResponseBody</p>
     */
    public static class SiteMonitor extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("agentGroup")
        private String agentGroup;

        @com.aliyun.core.annotation.NameInMap("customSchedule")
        private CustomSchedule customSchedule;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Integer interval;

        @com.aliyun.core.annotation.NameInMap("intervalUnit")
        private String intervalUnit;

        @com.aliyun.core.annotation.NameInMap("ispCities")
        private java.util.List<IspCities> ispCities;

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

        @com.aliyun.core.annotation.NameInMap("vpcConfig")
        private VpcConfig vpcConfig;

        private SiteMonitor(Builder builder) {
            this.address = builder.address;
            this.agentGroup = builder.agentGroup;
            this.customSchedule = builder.customSchedule;
            this.interval = builder.interval;
            this.intervalUnit = builder.intervalUnit;
            this.ispCities = builder.ispCities;
            this.option = builder.option;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.tags = builder.tags;
            this.taskId = builder.taskId;
            this.taskName = builder.taskName;
            this.taskState = builder.taskState;
            this.taskType = builder.taskType;
            this.vpcConfig = builder.vpcConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SiteMonitor create() {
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
         * @return vpcConfig
         */
        public VpcConfig getVpcConfig() {
            return this.vpcConfig;
        }

        public static final class Builder {
            private String address; 
            private String agentGroup; 
            private CustomSchedule customSchedule; 
            private Integer interval; 
            private String intervalUnit; 
            private java.util.List<IspCities> ispCities; 
            private String option; 
            private String regionId; 
            private String resourceGroupId; 
            private java.util.List<Tags> tags; 
            private String taskId; 
            private String taskName; 
            private Integer taskState; 
            private String taskType; 
            private VpcConfig vpcConfig; 

            private Builder() {
            } 

            private Builder(SiteMonitor model) {
                this.address = model.address;
                this.agentGroup = model.agentGroup;
                this.customSchedule = model.customSchedule;
                this.interval = model.interval;
                this.intervalUnit = model.intervalUnit;
                this.ispCities = model.ispCities;
                this.option = model.option;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.tags = model.tags;
                this.taskId = model.taskId;
                this.taskName = model.taskName;
                this.taskState = model.taskState;
                this.taskType = model.taskType;
                this.vpcConfig = model.vpcConfig;
            } 

            /**
             * <p>The target address for task probing. HTTP(S) probing uses a URL, and PING probing uses a domain name or an IP address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.aliyun.com">www.aliyun.com</a></p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The type of detection points used by the task. For example, <code>PC</code> indicates PC-based detection.</p>
             * 
             * <strong>example:</strong>
             * <p>PC</p>
             */
            public Builder agentGroup(String agentGroup) {
                this.agentGroup = agentGroup;
                return this;
            }

            /**
             * <p>The scheduling configuration for executing probing on specified days of the week and daily time periods.</p>
             */
            public Builder customSchedule(CustomSchedule customSchedule) {
                this.customSchedule = customSchedule;
                return this;
            }

            /**
             * <p>The probing interval value configured for the task. The <code>intervalUnit</code> parameter returns the unit marker.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder interval(Integer interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The unit marker of the probing interval returned by the API operation. <code>min</code> indicates minutes, and <code>ms</code> indicates milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>min</p>
             */
            public Builder intervalUnit(String intervalUnit) {
                this.intervalUnit = intervalUnit;
                return this;
            }

            /**
             * <p>The list of detection points used by the task, including the city, carrier, and node type of each detection point.</p>
             */
            public Builder ispCities(java.util.List<IspCities> ispCities) {
                this.ispCities = ispCities;
                return this;
            }

            /**
             * <p>The extended probing configuration of the task, returned as a JSON string. The configuration items vary depending on the task type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;diagnosis_ping&quot;:false,&quot;failure_rate&quot;:0.5,&quot;ping_num&quot;:13,&quot;diagnosis_mtr&quot;:false,&quot;hops&quot;:30,&quot;traceroute&quot;:0}</p>
             */
            public Builder option(String option) {
                this.option = option;
                return this;
            }

            /**
             * <p>The region of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acf000000000001</p>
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
             * <p>The returned ID of the site monitoring task, which corresponds to the <code>taskId</code> in the request path.</p>
             * 
             * <strong>example:</strong>
             * <p>3a64aa01-02bc-4e6d-8f00-0123456789ab</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The name of the site monitoring task.</p>
             * 
             * <strong>example:</strong>
             * <p>test_customScheduleTask</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            /**
             * <p>The status code of the site monitoring task. For example, <code>1</code> indicates that the task is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder taskState(Integer taskState) {
                this.taskState = taskState;
                return this;
            }

            /**
             * <p>The probing type of the site monitoring task. For example, <code>PING</code> indicates Ping probing.</p>
             * 
             * <strong>example:</strong>
             * <p>PING</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The internal network probing configuration in a VPC, including the VPC, vSwitch, security group, and region.</p>
             */
            public Builder vpcConfig(VpcConfig vpcConfig) {
                this.vpcConfig = vpcConfig;
                return this;
            }

            public SiteMonitor build() {
                return new SiteMonitor(this);
            } 

        } 

    }
}
