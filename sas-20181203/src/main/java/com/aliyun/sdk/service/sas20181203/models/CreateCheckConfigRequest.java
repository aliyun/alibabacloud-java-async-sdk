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
 * {@link CreateCheckConfigRequest} extends {@link RequestModel}
 *
 * <p>CreateCheckConfigRequest</p>
 */
public class CreateCheckConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddedCheck")
    private java.util.List<AddedCheck> addedCheck;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigRequirementIds")
    private ConfigRequirementIds configRequirementIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigStandardIds")
    private ConfigStandardIds configStandardIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CycleDays")
    private java.util.List<Integer> cycleDays;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DaysOfMonth")
    private java.util.List<Integer> daysOfMonth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableAddCheck")
    private Boolean enableAddCheck;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableAutoCheck")
    private Boolean enableAutoCheck;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Integer endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTimeSeconds")
    private Integer endTimeSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Frequency")
    private String frequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemovedCheck")
    private java.util.List<RemovedCheck> removedCheck;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Integer startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTimeSeconds")
    private Integer startTimeSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StrategyName")
    @com.aliyun.core.annotation.Validation(maxLength = 30)
    private String strategyName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SystemConfig")
    private Boolean systemConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Vendors")
    private java.util.List<String> vendors;

    private CreateCheckConfigRequest(Builder builder) {
        super(builder);
        this.addedCheck = builder.addedCheck;
        this.configRequirementIds = builder.configRequirementIds;
        this.configStandardIds = builder.configStandardIds;
        this.cycleDays = builder.cycleDays;
        this.daysOfMonth = builder.daysOfMonth;
        this.enableAddCheck = builder.enableAddCheck;
        this.enableAutoCheck = builder.enableAutoCheck;
        this.endTime = builder.endTime;
        this.endTimeSeconds = builder.endTimeSeconds;
        this.frequency = builder.frequency;
        this.removedCheck = builder.removedCheck;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.startTime = builder.startTime;
        this.startTimeSeconds = builder.startTimeSeconds;
        this.strategyName = builder.strategyName;
        this.systemConfig = builder.systemConfig;
        this.type = builder.type;
        this.vendors = builder.vendors;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCheckConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addedCheck
     */
    public java.util.List<AddedCheck> getAddedCheck() {
        return this.addedCheck;
    }

    /**
     * @return configRequirementIds
     */
    public ConfigRequirementIds getConfigRequirementIds() {
        return this.configRequirementIds;
    }

    /**
     * @return configStandardIds
     */
    public ConfigStandardIds getConfigStandardIds() {
        return this.configStandardIds;
    }

    /**
     * @return cycleDays
     */
    public java.util.List<Integer> getCycleDays() {
        return this.cycleDays;
    }

    /**
     * @return daysOfMonth
     */
    public java.util.List<Integer> getDaysOfMonth() {
        return this.daysOfMonth;
    }

    /**
     * @return enableAddCheck
     */
    public Boolean getEnableAddCheck() {
        return this.enableAddCheck;
    }

    /**
     * @return enableAutoCheck
     */
    public Boolean getEnableAutoCheck() {
        return this.enableAutoCheck;
    }

    /**
     * @return endTime
     */
    public Integer getEndTime() {
        return this.endTime;
    }

    /**
     * @return endTimeSeconds
     */
    public Integer getEndTimeSeconds() {
        return this.endTimeSeconds;
    }

    /**
     * @return frequency
     */
    public String getFrequency() {
        return this.frequency;
    }

    /**
     * @return removedCheck
     */
    public java.util.List<RemovedCheck> getRemovedCheck() {
        return this.removedCheck;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return startTime
     */
    public Integer getStartTime() {
        return this.startTime;
    }

    /**
     * @return startTimeSeconds
     */
    public Integer getStartTimeSeconds() {
        return this.startTimeSeconds;
    }

    /**
     * @return strategyName
     */
    public String getStrategyName() {
        return this.strategyName;
    }

    /**
     * @return systemConfig
     */
    public Boolean getSystemConfig() {
        return this.systemConfig;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return vendors
     */
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

    public static final class Builder extends Request.Builder<CreateCheckConfigRequest, Builder> {
        private java.util.List<AddedCheck> addedCheck; 
        private ConfigRequirementIds configRequirementIds; 
        private ConfigStandardIds configStandardIds; 
        private java.util.List<Integer> cycleDays; 
        private java.util.List<Integer> daysOfMonth; 
        private Boolean enableAddCheck; 
        private Boolean enableAutoCheck; 
        private Integer endTime; 
        private Integer endTimeSeconds; 
        private String frequency; 
        private java.util.List<RemovedCheck> removedCheck; 
        private Long resourceDirectoryAccountId; 
        private Integer startTime; 
        private Integer startTimeSeconds; 
        private String strategyName; 
        private Boolean systemConfig; 
        private String type; 
        private java.util.List<String> vendors; 

        private Builder() {
            super();
        } 

        private Builder(CreateCheckConfigRequest request) {
            super(request);
            this.addedCheck = request.addedCheck;
            this.configRequirementIds = request.configRequirementIds;
            this.configStandardIds = request.configStandardIds;
            this.cycleDays = request.cycleDays;
            this.daysOfMonth = request.daysOfMonth;
            this.enableAddCheck = request.enableAddCheck;
            this.enableAutoCheck = request.enableAutoCheck;
            this.endTime = request.endTime;
            this.endTimeSeconds = request.endTimeSeconds;
            this.frequency = request.frequency;
            this.removedCheck = request.removedCheck;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.startTime = request.startTime;
            this.startTimeSeconds = request.startTimeSeconds;
            this.strategyName = request.strategyName;
            this.systemConfig = request.systemConfig;
            this.type = request.type;
            this.vendors = request.vendors;
        } 

        /**
         * <p>The list of check items added to the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CheckId&quot;:&quot;3&quot;,&quot;SectionId&quot;:513}]</p>
         */
        public Builder addedCheck(java.util.List<AddedCheck> addedCheck) {
            this.putQueryParameter("AddedCheck", addedCheck);
            this.addedCheck = addedCheck;
            return this;
        }

        /**
         * <p>Configures the check policy by using the specified regulation IDs.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the regulation IDs. If the ConfigStandardIds parameter is configured, this parameter does not take effect.</p>
         * </blockquote>
         */
        public Builder configRequirementIds(ConfigRequirementIds configRequirementIds) {
            String configRequirementIdsShrink = shrink(configRequirementIds, "ConfigRequirementIds", "json");
            this.putQueryParameter("ConfigRequirementIds", configRequirementIdsShrink);
            this.configRequirementIds = configRequirementIds;
            return this;
        }

        /**
         * <p>Configures the check policy by using the specified standard IDs.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the standard IDs.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AddIds&quot;:[17,20,5,2,9]}</p>
         */
        public Builder configStandardIds(ConfigStandardIds configStandardIds) {
            String configStandardIdsShrink = shrink(configStandardIds, "ConfigStandardIds", "json");
            this.putQueryParameter("ConfigStandardIds", configStandardIdsShrink);
            this.configStandardIds = configStandardIds;
            return this;
        }

        /**
         * <p>The execution time in a cycle. The value indicates the day of the week.</p>
         * 
         * <strong>example:</strong>
         * <p>[1, 2, 3, 4, 5]</p>
         */
        public Builder cycleDays(java.util.List<Integer> cycleDays) {
            this.putQueryParameter("CycleDays", cycleDays);
            this.cycleDays = cycleDays;
            return this;
        }

        /**
         * <p>The specific days of the month for reminders. Valid values: 1 to 31.</p>
         * 
         * <strong>example:</strong>
         * <p>[1,2]</p>
         */
        public Builder daysOfMonth(java.util.List<Integer> daysOfMonth) {
            this.putQueryParameter("DaysOfMonth", daysOfMonth);
            this.daysOfMonth = daysOfMonth;
            return this;
        }

        /**
         * <p>Specifies whether to check new check items by default when new check items are added to the selected regulations. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Enabled.</li>
         * <li><strong>false</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableAddCheck(Boolean enableAddCheck) {
            this.putQueryParameter("EnableAddCheck", enableAddCheck);
            this.enableAddCheck = enableAddCheck;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic periodic detection. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Enabled.</li>
         * <li><strong>false</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableAutoCheck(Boolean enableAutoCheck) {
            this.putQueryParameter("EnableAutoCheck", enableAutoCheck);
            this.enableAutoCheck = enableAutoCheck;
            return this;
        }

        /**
         * <p>The timestamp of the end time. Unit: milliseconds.</p>
         * <blockquote>
         * <p>The interval between the start timestamp and the end timestamp cannot exceed <strong>7</strong> days.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder endTime(Integer endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The end time of the policy execution.</p>
         * 
         * <strong>example:</strong>
         * <p>32399</p>
         */
        public Builder endTimeSeconds(Integer endTimeSeconds) {
            this.putQueryParameter("EndTimeSeconds", endTimeSeconds);
            this.endTimeSeconds = endTimeSeconds;
            return this;
        }

        /**
         * <p>The frequency type. Valid values:</p>
         * <ul>
         * <li>DAILY: Daily.</li>
         * <li>WEEKLY: Weekly.</li>
         * <li>MONTHLY: Monthly.</li>
         * <li>6HOURLY: Every 6 hours.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        public Builder frequency(String frequency) {
            this.putQueryParameter("Frequency", frequency);
            this.frequency = frequency;
            return this;
        }

        /**
         * <p>The list of check items removed from the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CheckId&quot;:&quot;3&quot;,&quot;SectionId&quot;:513}]</p>
         */
        public Builder removedCheck(java.util.List<RemovedCheck> removedCheck) {
            this.putQueryParameter("RemovedCheck", removedCheck);
            this.removedCheck = removedCheck;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1766185894104xxx</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The timestamp of the start time. Unit: milliseconds.</p>
         * <blockquote>
         * <p>The interval between the start timestamp and the end timestamp cannot exceed <strong>7</strong> days.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder startTime(Integer startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The start time of the policy execution.</p>
         * 
         * <strong>example:</strong>
         * <p>25200</p>
         */
        public Builder startTimeSeconds(Integer startTimeSeconds) {
            this.putQueryParameter("StartTimeSeconds", startTimeSeconds);
            this.startTimeSeconds = startTimeSeconds;
            return this;
        }

        /**
         * <p>The policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom baseline policy</p>
         */
        public Builder strategyName(String strategyName) {
            this.putQueryParameter("StrategyName", strategyName);
            this.strategyName = strategyName;
            return this;
        }

        /**
         * <p>Specifies whether to use the automatically generated system configuration. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder systemConfig(Boolean systemConfig) {
            this.putQueryParameter("SystemConfig", systemConfig);
            this.systemConfig = systemConfig;
            return this;
        }

        /**
         * <p>This parameter is not required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The list of cloud service providers.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ALIYUN&quot;]</p>
         */
        public Builder vendors(java.util.List<String> vendors) {
            this.putQueryParameter("Vendors", vendors);
            this.vendors = vendors;
            return this;
        }

        @Override
        public CreateCheckConfigRequest build() {
            return new CreateCheckConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateCheckConfigRequest} extends {@link TeaModel}
     *
     * <p>CreateCheckConfigRequest</p>
     */
    public static class AddedCheck extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckId")
        private Long checkId;

        @com.aliyun.core.annotation.NameInMap("SectionId")
        private Long sectionId;

        private AddedCheck(Builder builder) {
            this.checkId = builder.checkId;
            this.sectionId = builder.sectionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddedCheck create() {
            return builder().build();
        }

        /**
         * @return checkId
         */
        public Long getCheckId() {
            return this.checkId;
        }

        /**
         * @return sectionId
         */
        public Long getSectionId() {
            return this.sectionId;
        }

        public static final class Builder {
            private Long checkId; 
            private Long sectionId; 

            private Builder() {
            } 

            private Builder(AddedCheck model) {
                this.checkId = model.checkId;
                this.sectionId = model.sectionId;
            } 

            /**
             * <p>The ID of the check item.</p>
             * <blockquote>
             * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the check item ID.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder checkId(Long checkId) {
                this.checkId = checkId;
                return this;
            }

            /**
             * <p>The section ID of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>513</p>
             */
            public Builder sectionId(Long sectionId) {
                this.sectionId = sectionId;
                return this;
            }

            public AddedCheck build() {
                return new AddedCheck(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateCheckConfigRequest} extends {@link TeaModel}
     *
     * <p>CreateCheckConfigRequest</p>
     */
    public static class ConfigRequirementIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddIds")
        private java.util.List<Long> addIds;

        @com.aliyun.core.annotation.NameInMap("RemoveIds")
        private java.util.List<Long> removeIds;

        private ConfigRequirementIds(Builder builder) {
            this.addIds = builder.addIds;
            this.removeIds = builder.removeIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigRequirementIds create() {
            return builder().build();
        }

        /**
         * @return addIds
         */
        public java.util.List<Long> getAddIds() {
            return this.addIds;
        }

        /**
         * @return removeIds
         */
        public java.util.List<Long> getRemoveIds() {
            return this.removeIds;
        }

        public static final class Builder {
            private java.util.List<Long> addIds; 
            private java.util.List<Long> removeIds; 

            private Builder() {
            } 

            private Builder(ConfigRequirementIds model) {
                this.addIds = model.addIds;
                this.removeIds = model.removeIds;
            } 

            /**
             * <p>The regulation IDs to be added to the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>[17,20,5,2,9]</p>
             */
            public Builder addIds(java.util.List<Long> addIds) {
                this.addIds = addIds;
                return this;
            }

            /**
             * <p>The regulation IDs to be removed from the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>[1,5,29,91]</p>
             */
            public Builder removeIds(java.util.List<Long> removeIds) {
                this.removeIds = removeIds;
                return this;
            }

            public ConfigRequirementIds build() {
                return new ConfigRequirementIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateCheckConfigRequest} extends {@link TeaModel}
     *
     * <p>CreateCheckConfigRequest</p>
     */
    public static class ConfigStandardIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddIds")
        private java.util.List<Long> addIds;

        @com.aliyun.core.annotation.NameInMap("RemoveIds")
        private java.util.List<Long> removeIds;

        private ConfigStandardIds(Builder builder) {
            this.addIds = builder.addIds;
            this.removeIds = builder.removeIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigStandardIds create() {
            return builder().build();
        }

        /**
         * @return addIds
         */
        public java.util.List<Long> getAddIds() {
            return this.addIds;
        }

        /**
         * @return removeIds
         */
        public java.util.List<Long> getRemoveIds() {
            return this.removeIds;
        }

        public static final class Builder {
            private java.util.List<Long> addIds; 
            private java.util.List<Long> removeIds; 

            private Builder() {
            } 

            private Builder(ConfigStandardIds model) {
                this.addIds = model.addIds;
                this.removeIds = model.removeIds;
            } 

            /**
             * <p>The standard IDs to be added to the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>[17,20,5,2,9]</p>
             */
            public Builder addIds(java.util.List<Long> addIds) {
                this.addIds = addIds;
                return this;
            }

            /**
             * <p>The standard IDs to be removed from the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>[1,5,29,91]</p>
             */
            public Builder removeIds(java.util.List<Long> removeIds) {
                this.removeIds = removeIds;
                return this;
            }

            public ConfigStandardIds build() {
                return new ConfigStandardIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateCheckConfigRequest} extends {@link TeaModel}
     *
     * <p>CreateCheckConfigRequest</p>
     */
    public static class RemovedCheck extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckId")
        private Long checkId;

        @com.aliyun.core.annotation.NameInMap("SectionId")
        private Long sectionId;

        private RemovedCheck(Builder builder) {
            this.checkId = builder.checkId;
            this.sectionId = builder.sectionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RemovedCheck create() {
            return builder().build();
        }

        /**
         * @return checkId
         */
        public Long getCheckId() {
            return this.checkId;
        }

        /**
         * @return sectionId
         */
        public Long getSectionId() {
            return this.sectionId;
        }

        public static final class Builder {
            private Long checkId; 
            private Long sectionId; 

            private Builder() {
            } 

            private Builder(RemovedCheck model) {
                this.checkId = model.checkId;
                this.sectionId = model.sectionId;
            } 

            /**
             * <p>The ID of the check item.</p>
             * <blockquote>
             * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the check item ID.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder checkId(Long checkId) {
                this.checkId = checkId;
                return this;
            }

            /**
             * <p>The section ID of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>513</p>
             */
            public Builder sectionId(Long sectionId) {
                this.sectionId = sectionId;
                return this;
            }

            public RemovedCheck build() {
                return new RemovedCheck(this);
            } 

        } 

    }
}
