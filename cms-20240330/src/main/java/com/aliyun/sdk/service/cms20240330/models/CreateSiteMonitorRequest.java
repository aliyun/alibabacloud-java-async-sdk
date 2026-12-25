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
 * {@link CreateSiteMonitorRequest} extends {@link RequestModel}
 *
 * <p>CreateSiteMonitorRequest</p>
 */
public class CreateSiteMonitorRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("address")
    @com.aliyun.core.annotation.Validation(required = true)
    private String address;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agentGroup")
    private String agentGroup;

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
    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tags> tags;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskLabels")
    private String taskLabels;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("vpcConfig")
    private VpcConfig vpcConfig;

    private CreateSiteMonitorRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.address = builder.address;
        this.agentGroup = builder.agentGroup;
        this.customSchedule = builder.customSchedule;
        this.interval = builder.interval;
        this.intervalUnit = builder.intervalUnit;
        this.ispCities = builder.ispCities;
        this.option = builder.option;
        this.resourceGroupId = builder.resourceGroupId;
        this.tags = builder.tags;
        this.taskLabels = builder.taskLabels;
        this.taskName = builder.taskName;
        this.taskType = builder.taskType;
        this.vpcConfig = builder.vpcConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSiteMonitorRequest create() {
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
     * @return taskLabels
     */
    public String getTaskLabels() {
        return this.taskLabels;
    }

    /**
     * @return taskName
     */
    public String getTaskName() {
        return this.taskName;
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

    public static final class Builder extends Request.Builder<CreateSiteMonitorRequest, Builder> {
        private String regionId; 
        private String address; 
        private String agentGroup; 
        private CustomSchedule customSchedule; 
        private Integer interval; 
        private String intervalUnit; 
        private java.util.List<IspCities> ispCities; 
        private String option; 
        private String resourceGroupId; 
        private java.util.List<Tags> tags; 
        private String taskLabels; 
        private String taskName; 
        private String taskType; 
        private VpcConfig vpcConfig; 

        private Builder() {
            super();
        } 

        private Builder(CreateSiteMonitorRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.address = request.address;
            this.agentGroup = request.agentGroup;
            this.customSchedule = request.customSchedule;
            this.interval = request.interval;
            this.intervalUnit = request.intervalUnit;
            this.ispCities = request.ispCities;
            this.option = request.option;
            this.resourceGroupId = request.resourceGroupId;
            this.tags = request.tags;
            this.taskLabels = request.taskLabels;
            this.taskName = request.taskName;
            this.taskType = request.taskType;
            this.vpcConfig = request.vpcConfig;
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
         * <p>The address of the monitored object. For HTTP probing, you can specify an HTTP or HTTPS URL.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com">http://www.aliyun.com</a></p>
         */
        public Builder address(String address) {
            this.putBodyParameter("address", address);
            this.address = address;
            return this;
        }

        /**
         * <p>The detection point group used by the probing task. For example, <code>PC</code> indicates the PC client, and <code>FC</code> indicates VPC internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        public Builder agentGroup(String agentGroup) {
            this.putBodyParameter("agentGroup", agentGroup);
            this.agentGroup = agentGroup;
            return this;
        }

        /**
         * <p>The custom probing period. You can set when to execute probing by day of the week, start and end hours, and time zone.</p>
         */
        public Builder customSchedule(CustomSchedule customSchedule) {
            this.putBodyParameter("customSchedule", customSchedule);
            this.customSchedule = customSchedule;
            return this;
        }

        /**
         * <p>The polling interval. For scheduled probing, the unit is determined by the server based on the value. For example, <code>1</code> indicates probing once per minute. For one-time public network probing, you can set this parameter to <code>0</code>. For VPC internal network probing, the interval must be a non-zero value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder interval(Integer interval) {
            this.putBodyParameter("interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The unit of the polling interval. <code>min</code> indicates minutes, and <code>ms</code> indicates milliseconds. For scheduled probing, the actual unit is determined by the server based on the value of <code>interval</code>.</p>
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
         * <p>The list of detection points used for probing. Each detection point can be specified by city, carrier, and network type.</p>
         */
        public Builder ispCities(java.util.List<IspCities> ispCities) {
            this.putBodyParameter("ispCities", ispCities);
            this.ispCities = ispCities;
            return this;
        }

        /**
         * <p>The advanced options corresponding to the probe type. Pass a JSON object string. The options vary depending on <code>taskType</code>.</p>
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
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2y7k4m6n8zq</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putBodyParameter("resourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The resource tags.</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.putBodyParameter("tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The labels of the site monitoring task. Pass a JSON object string consisting of string keys and values. When specifying a workspace, you must provide both <code>workspace</code> and <code>workspace_region</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;service&quot;:&quot;website&quot;}</p>
         */
        public Builder taskLabels(String taskLabels) {
            this.putBodyParameter("taskLabels", taskLabels);
            this.taskLabels = taskLabels;
            return this;
        }

        /**
         * <p>The name of the site monitoring task to be created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>homepage_probe</p>
         */
        public Builder taskName(String taskName) {
            this.putBodyParameter("taskName", taskName);
            this.taskName = taskName;
            return this;
        }

        /**
         * <p>The type of probe to execute, such as <code>HTTP</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        public Builder taskType(String taskType) {
            this.putBodyParameter("taskType", taskType);
            this.taskType = taskType;
            return this;
        }

        /**
         * <p>The network configuration used for VPC internal network probing. When performing internal network probing, you must provide the region, VPC, vSwitch, and security group at the same time.</p>
         */
        public Builder vpcConfig(VpcConfig vpcConfig) {
            this.putBodyParameter("vpcConfig", vpcConfig);
            this.vpcConfig = vpcConfig;
            return this;
        }

        @Override
        public CreateSiteMonitorRequest build() {
            return new CreateSiteMonitorRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateSiteMonitorRequest} extends {@link TeaModel}
     *
     * <p>CreateSiteMonitorRequest</p>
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
             * <p>The list of days of the week when probing is executed. Specify the days by using day-of-week codes.</p>
             */
            public Builder days(java.util.List<Integer> days) {
                this.days = days;
                return this;
            }

            /**
             * <p>The end time of the custom probing period, in hours.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
             */
            public Builder endHour(Integer endHour) {
                this.endHour = endHour;
                return this;
            }

            /**
             * <p>The start time of the custom probing period, in hours.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startHour(Integer startHour) {
                this.startHour = startHour;
                return this;
            }

            /**
             * <p>The time zone used for the custom probing period.</p>
             * 
             * <strong>example:</strong>
             * <p>Local</p>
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
     * {@link CreateSiteMonitorRequest} extends {@link TeaModel}
     *
     * <p>CreateSiteMonitorRequest</p>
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
             * <p>379</p>
             */
            public Builder city(String city) {
                this.city = city;
                return this;
            }

            /**
             * <p>The code of the carrier to which the detection point belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder isp(String isp) {
                this.isp = isp;
                return this;
            }

            /**
             * <p>The network type of the detection point.</p>
             * 
             * <strong>example:</strong>
             * <p>LASTMILE</p>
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
     * {@link CreateSiteMonitorRequest} extends {@link TeaModel}
     *
     * <p>CreateSiteMonitorRequest</p>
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
             * <p>The key of the cloud resource tag.</p>
             * 
             * <strong>example:</strong>
             * <p>team</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value corresponding to the cloud resource tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>observability</p>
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
     * {@link CreateSiteMonitorRequest} extends {@link TeaModel}
     *
     * <p>CreateSiteMonitorRequest</p>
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
             * <p>The ID of the Alibaba Cloud region where the VPC resources used for internal network probing are located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The ID of the security group used when connecting to the VPC for internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-2ze9r5p8k3m7x4n6q2da</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The ID of the virtual private cloud (VPC) used for internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-2ze7m3q9k4n6r8x2p5da</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The ID of the vSwitch used when connecting to the VPC for internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-2ze8q4n7k2m9p5x6r3ca</p>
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
}
