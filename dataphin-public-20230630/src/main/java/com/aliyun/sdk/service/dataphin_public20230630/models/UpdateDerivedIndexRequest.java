// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link UpdateDerivedIndexRequest} extends {@link RequestModel}
 *
 * <p>UpdateDerivedIndexRequest</p>
 */
public class UpdateDerivedIndexRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Command")
    @com.aliyun.core.annotation.Validation(required = true)
    private Command command;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DerivedIndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long derivedIndexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private UpdateDerivedIndexRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.command = builder.command;
        this.derivedIndexId = builder.derivedIndexId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDerivedIndexRequest create() {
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
     * @return command
     */
    public Command getCommand() {
        return this.command;
    }

    /**
     * @return derivedIndexId
     */
    public Long getDerivedIndexId() {
        return this.derivedIndexId;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<UpdateDerivedIndexRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long derivedIndexId; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDerivedIndexRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.command = request.command;
            this.derivedIndexId = request.derivedIndexId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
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
         * <p>Required. Pass this parameter as a JSON object. Specify at least one field to modify. Unspecified fields retain their original values. Example: {&quot;MetricDefinition&quot;:&quot;Statistics by actual paid amount&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
            return this;
        }

        /**
         * <p>Required. The ID of a single automatically calculated derived metric. Obtain this value from Data.Items[].DerivedIndexId in the response of BatchCreateDerivedIndexes or from ListDerivedIndex.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223556</p>
         */
        public Builder derivedIndexId(Long derivedIndexId) {
            this.putQueryParameter("DerivedIndexId", derivedIndexId);
            this.derivedIndexId = derivedIndexId;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to specify the Env parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public UpdateDerivedIndexRequest build() {
            return new UpdateDerivedIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>UpdateDerivedIndexRequest</p>
     */
    public static class Parents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private Long bizConditionId;

        private Parents(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.bizConditionId = builder.bizConditionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parents create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        /**
         * @return bizConditionId
         */
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public static final class Builder {
            private Long atomicIndexId; 
            private Long bizConditionId; 

            private Builder() {
            } 

            private Builder(Parents model) {
                this.atomicIndexId = model.atomicIndexId;
                this.bizConditionId = model.bizConditionId;
            } 

            /**
             * <p>Required for each source. Pass the corresponding Parents[].AtomicIndexId returned by GetDerivedIndexOptions. Each source can appear only once. For derived atomic metrics, you must specify the actual source IDs separately.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>You can select at most one business filter for each source. You can only use a BizConditionId from the BizConditions list of the same source. If Parents is provided, leaving this field empty or omitting the source clears its original filter.</p>
             * 
             * <strong>example:</strong>
             * <p>223544</p>
             */
            public Builder bizConditionId(Long bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            public Parents build() {
                return new Parents(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>UpdateDerivedIndexRequest</p>
     */
    public static class Schedule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CronExpression")
        private String cronExpression;

        @com.aliyun.core.annotation.NameInMap("ScheduleIntervalType")
        private String scheduleIntervalType;

        private Schedule(Builder builder) {
            this.cronExpression = builder.cronExpression;
            this.scheduleIntervalType = builder.scheduleIntervalType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Schedule create() {
            return builder().build();
        }

        /**
         * @return cronExpression
         */
        public String getCronExpression() {
            return this.cronExpression;
        }

        /**
         * @return scheduleIntervalType
         */
        public String getScheduleIntervalType() {
            return this.scheduleIntervalType;
        }

        public static final class Builder {
            private String cronExpression; 
            private String scheduleIntervalType; 

            private Builder() {
            } 

            private Builder(Schedule model) {
                this.cronExpression = model.cronExpression;
                this.scheduleIntervalType = model.scheduleIntervalType;
            } 

            /**
             * <p>Optional. The cron expression for scheduling the derived metric. It must match the scheduling period set in this request. If the period is not modified, it must match the original period. If omitted, the original expression is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>0 0 0 * * ?</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>Optional. The scheduling period of the derived metric. Valid values:</p>
             * <ul>
             * <li>DAILY: Daily.</li>
             * <li>HOURLY: Hourly.</li>
             * <li>MINUTELY: Minutely.
             * When adjusting the period, you must also provide a CronExpression that matches the new period. If omitted, the original period is retained.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DAILY</p>
             */
            public Builder scheduleIntervalType(String scheduleIntervalType) {
                this.scheduleIntervalType = scheduleIntervalType;
                return this;
            }

            public Schedule build() {
                return new Schedule(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>UpdateDerivedIndexRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("MetricDefinition")
        private String metricDefinition;

        @com.aliyun.core.annotation.NameInMap("Parents")
        private java.util.List<Parents> parents;

        @com.aliyun.core.annotation.NameInMap("Schedule")
        private Schedule schedule;

        private Command(Builder builder) {
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.metricDefinition = builder.metricDefinition;
            this.parents = builder.parents;
            this.schedule = builder.schedule;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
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
         * @return metricDefinition
         */
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        /**
         * @return parents
         */
        public java.util.List<Parents> getParents() {
            return this.parents;
        }

        /**
         * @return schedule
         */
        public Schedule getSchedule() {
            return this.schedule;
        }

        public static final class Builder {
            private String description; 
            private String displayName; 
            private String metricDefinition; 
            private java.util.List<Parents> parents; 
            private Schedule schedule; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.description = model.description;
                this.displayName = model.displayName;
                this.metricDefinition = model.metricDefinition;
                this.parents = model.parents;
                this.schedule = model.schedule;
            } 

            /**
             * <p>Optional. The business meaning of the metric. If omitted, the current description is retained. Maximum length: 1,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Debug c21c3ac0ad</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still provide other required parameters. Maximum length: 128 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Update c21c3ac0ad</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional. The business definition of the metric, such as &quot;Statistics by actual paid amount of orders, excluding refunds&quot;. This field is not used for calculation. Maximum length: 1,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Definition c21c3ac0ad</p>
             */
            public Builder metricDefinition(String metricDefinition) {
                this.metricDefinition = metricDefinition;
                return this;
            }

            /**
             * <p>Optional. If omitted, the original filters are retained. If provided, it replaces the filters for all sources. An empty array [] clears all filters, and sources not listed will also have their filters cleared. This does not change dimensions and statistical paths.</p>
             */
            public Builder parents(java.util.List<Parents> parents) {
                this.parents = parents;
                return this;
            }

            /**
             * <p>Optional. Updates the existing scheduling configuration as needed. Omitted sub-fields retain their original values. You must provide at least one scheduling field to modify the schedule.</p>
             */
            public Builder schedule(Schedule schedule) {
                this.schedule = schedule;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
