// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link UpdateGatewayElasticPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateGatewayElasticPolicyRequest</p>
 */
public class UpdateGatewayElasticPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcceptLanguage")
    private String acceptLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Elastic")
    private Boolean elastic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticType")
    private String elasticType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableScaleTimePolicyList")
    private java.util.List<EnableScaleTimePolicyList> enableScaleTimePolicyList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayUniqueId")
    private String gatewayUniqueId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoadWarningThreshold")
    private Boolean loadWarningThreshold;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxReplica")
    private Integer maxReplica;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimePolicyList")
    private java.util.List<TimePolicyList> timePolicyList;

    private UpdateGatewayElasticPolicyRequest(Builder builder) {
        super(builder);
        this.acceptLanguage = builder.acceptLanguage;
        this.elastic = builder.elastic;
        this.elasticType = builder.elasticType;
        this.enableScaleTimePolicyList = builder.enableScaleTimePolicyList;
        this.gatewayUniqueId = builder.gatewayUniqueId;
        this.loadWarningThreshold = builder.loadWarningThreshold;
        this.maxReplica = builder.maxReplica;
        this.timePolicyList = builder.timePolicyList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateGatewayElasticPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acceptLanguage
     */
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    /**
     * @return elastic
     */
    public Boolean getElastic() {
        return this.elastic;
    }

    /**
     * @return elasticType
     */
    public String getElasticType() {
        return this.elasticType;
    }

    /**
     * @return enableScaleTimePolicyList
     */
    public java.util.List<EnableScaleTimePolicyList> getEnableScaleTimePolicyList() {
        return this.enableScaleTimePolicyList;
    }

    /**
     * @return gatewayUniqueId
     */
    public String getGatewayUniqueId() {
        return this.gatewayUniqueId;
    }

    /**
     * @return loadWarningThreshold
     */
    public Boolean getLoadWarningThreshold() {
        return this.loadWarningThreshold;
    }

    /**
     * @return maxReplica
     */
    public Integer getMaxReplica() {
        return this.maxReplica;
    }

    /**
     * @return timePolicyList
     */
    public java.util.List<TimePolicyList> getTimePolicyList() {
        return this.timePolicyList;
    }

    public static final class Builder extends Request.Builder<UpdateGatewayElasticPolicyRequest, Builder> {
        private String acceptLanguage; 
        private Boolean elastic; 
        private String elasticType; 
        private java.util.List<EnableScaleTimePolicyList> enableScaleTimePolicyList; 
        private String gatewayUniqueId; 
        private Boolean loadWarningThreshold; 
        private Integer maxReplica; 
        private java.util.List<TimePolicyList> timePolicyList; 

        private Builder() {
            super();
        } 

        private Builder(UpdateGatewayElasticPolicyRequest request) {
            super(request);
            this.acceptLanguage = request.acceptLanguage;
            this.elastic = request.elastic;
            this.elasticType = request.elasticType;
            this.enableScaleTimePolicyList = request.enableScaleTimePolicyList;
            this.gatewayUniqueId = request.gatewayUniqueId;
            this.loadWarningThreshold = request.loadWarningThreshold;
            this.maxReplica = request.maxReplica;
            this.timePolicyList = request.timePolicyList;
        } 

        /**
         * <p>The language of the response. A value of zh indicates Chinese, and a value of en indicates English. Default value: zh.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder acceptLanguage(String acceptLanguage) {
            this.putQueryParameter("AcceptLanguage", acceptLanguage);
            this.acceptLanguage = acceptLanguage;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto scaling. This parameter is required. A value of true indicates that auto scaling is enabled or the policy is updated. A value of false indicates shutdown. After auto scaling is disabled, no automatic release is performed on existing elastic nodes, and they continue to incur charges.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder elastic(Boolean elastic) {
            this.putQueryParameter("Elastic", elastic);
            this.elastic = elastic;
            return this;
        }

        /**
         * <p>The scaling method. This parameter is required when auto scaling is enabled. CronHPA indicates time-based scaling, and AutoHPA indicates load-based scaling.</p>
         * 
         * <strong>example:</strong>
         * <p>CronHPA</p>
         */
        public Builder elasticType(String elasticType) {
            this.putQueryParameter("ElasticType", elasticType);
            this.elasticType = elasticType;
            return this;
        }

        /**
         * <p>The time periods during which automatic scale-in is allowed daily. This parameter is required when you use AutoHPA. You can configure 1 to 3 non-overlapping time periods, which cannot cover the entire day. Automatic scale-out is still allowed outside these time periods.</p>
         */
        public Builder enableScaleTimePolicyList(java.util.List<EnableScaleTimePolicyList> enableScaleTimePolicyList) {
            String enableScaleTimePolicyListShrink = shrink(enableScaleTimePolicyList, "EnableScaleTimePolicyList", "json");
            this.putQueryParameter("EnableScaleTimePolicyList", enableScaleTimePolicyListShrink);
            this.enableScaleTimePolicyList = enableScaleTimePolicyList;
            return this;
        }

        /**
         * <p>The unique ID of the target gateway. This parameter is required. You can view the ID in the cloud-native gateway list in the MSE console.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-1a2b3c4d5e6f****</p>
         */
        public Builder gatewayUniqueId(String gatewayUniqueId) {
            this.putQueryParameter("GatewayUniqueId", gatewayUniqueId);
            this.gatewayUniqueId = gatewayUniqueId;
            return this;
        }

        /**
         * <p>Specifies the load watermark for scaling when you use AutoHPA. A value of true indicates that the warning watermark is used. A value of false indicates that the safe watermark is used.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder loadWarningThreshold(Boolean loadWarningThreshold) {
            this.putQueryParameter("LoadWarningThreshold", loadWarningThreshold);
            this.loadWarningThreshold = loadWarningThreshold;
            return this;
        }

        /**
         * <p>The maximum total number of nodes for the gateway when scaling based on load watermarks, including fixed nodes. This parameter is required when you use AutoHPA. The value must be greater than the number of fixed nodes. The default upper limit is twice the number of fixed nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxReplica(Integer maxReplica) {
            this.putQueryParameter("MaxReplica", maxReplica);
            this.maxReplica = maxReplica;
            return this;
        }

        /**
         * <p>The scheduled scaling policy executed daily based on UTC+8. This parameter is required when you use CronHPA. You can configure Settings for 1 to 3 time periods. Each period must be at least 2 hours long and can span across days. Time periods cannot overlap, and the start and end times cannot be duplicated. Commit the complete list of time periods when you update the policy.</p>
         */
        public Builder timePolicyList(java.util.List<TimePolicyList> timePolicyList) {
            String timePolicyListShrink = shrink(timePolicyList, "TimePolicyList", "json");
            this.putQueryParameter("TimePolicyList", timePolicyListShrink);
            this.timePolicyList = timePolicyList;
            return this;
        }

        @Override
        public UpdateGatewayElasticPolicyRequest build() {
            return new UpdateGatewayElasticPolicyRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateGatewayElasticPolicyRequest} extends {@link TeaModel}
     *
     * <p>UpdateGatewayElasticPolicyRequest</p>
     */
    public static class EnableScaleTimePolicyList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        private EnableScaleTimePolicyList(Builder builder) {
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnableScaleTimePolicyList create() {
            return builder().build();
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private String endTime; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(EnableScaleTimePolicyList model) {
                this.endTime = model.endTime;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The end time for allowed automatic scale-in, based on UTC+8. The format is HH:mm in the 24-hour clock system. If the end time is earlier than the start time, it indicates that the period ends on the next day.</p>
             * 
             * <strong>example:</strong>
             * <p>06:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The start time for allowed automatic scale-in, based on UTC+8. The format is HH:mm in the 24-hour clock system.</p>
             * 
             * <strong>example:</strong>
             * <p>01:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public EnableScaleTimePolicyList build() {
                return new EnableScaleTimePolicyList(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateGatewayElasticPolicyRequest} extends {@link TeaModel}
     *
     * <p>UpdateGatewayElasticPolicyRequest</p>
     */
    public static class TimePolicyList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DesiredReplica")
        private Integer desiredReplica;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        private TimePolicyList(Builder builder) {
            this.desiredReplica = builder.desiredReplica;
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimePolicyList create() {
            return builder().build();
        }

        /**
         * @return desiredReplica
         */
        public Integer getDesiredReplica() {
            return this.desiredReplica;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private Integer desiredReplica; 
            private String endTime; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(TimePolicyList model) {
                this.desiredReplica = model.desiredReplica;
                this.endTime = model.endTime;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The target total number of nodes for the gateway during the time period, including fixed nodes. The value must be greater than the number of fixed nodes. The default upper limit is twice the number of fixed nodes. For example, if the gateway has 10 fixed nodes, setting this parameter to 20 indicates that 10 elastic nodes are added.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder desiredReplica(Integer desiredReplica) {
                this.desiredReplica = desiredReplica;
                return this;
            }

            /**
             * <p>The end time for scheduled scale-out, based on UTC+8. The format is HH:mm in the 24-hour clock system. If the end time is earlier than the start time, it indicates that the period ends on the next day. After the time period ends, the gateway is scaled in to the fixed number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>14:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The start time for scheduled scale-out, based on UTC+8. The format is HH:mm in the 24-hour clock system.</p>
             * 
             * <strong>example:</strong>
             * <p>11:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public TimePolicyList build() {
                return new TimePolicyList(this);
            } 

        } 

    }
}
