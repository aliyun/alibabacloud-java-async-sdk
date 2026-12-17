// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ens20171110.models;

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
 * {@link BatchEventRebootInstanceRequest} extends {@link RequestModel}
 *
 * <p>BatchEventRebootInstanceRequest</p>
 */
public class BatchEventRebootInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventInfos")
    private java.util.List<EventInfos> eventInfos;

    private BatchEventRebootInstanceRequest(Builder builder) {
        super(builder);
        this.eventInfos = builder.eventInfos;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchEventRebootInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventInfos
     */
    public java.util.List<EventInfos> getEventInfos() {
        return this.eventInfos;
    }

    public static final class Builder extends Request.Builder<BatchEventRebootInstanceRequest, Builder> {
        private java.util.List<EventInfos> eventInfos; 

        private Builder() {
            super();
        } 

        private Builder(BatchEventRebootInstanceRequest request) {
            super(request);
            this.eventInfos = request.eventInfos;
        } 

        /**
         * <p>The list of events.</p>
         */
        public Builder eventInfos(java.util.List<EventInfos> eventInfos) {
            String eventInfosShrink = shrink(eventInfos, "EventInfos", "json");
            this.putQueryParameter("EventInfos", eventInfosShrink);
            this.eventInfos = eventInfos;
            return this;
        }

        @Override
        public BatchEventRebootInstanceRequest build() {
            return new BatchEventRebootInstanceRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchEventRebootInstanceRequest} extends {@link TeaModel}
     *
     * <p>BatchEventRebootInstanceRequest</p>
     */
    public static class EventInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventId")
        private String eventId;

        @com.aliyun.core.annotation.NameInMap("OpsType")
        private String opsType;

        @com.aliyun.core.annotation.NameInMap("PlanTime")
        private Long planTime;

        @com.aliyun.core.annotation.NameInMap("PlanUtcTime")
        private String planUtcTime;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        private EventInfos(Builder builder) {
            this.eventId = builder.eventId;
            this.opsType = builder.opsType;
            this.planTime = builder.planTime;
            this.planUtcTime = builder.planUtcTime;
            this.resourceId = builder.resourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EventInfos create() {
            return builder().build();
        }

        /**
         * @return eventId
         */
        public String getEventId() {
            return this.eventId;
        }

        /**
         * @return opsType
         */
        public String getOpsType() {
            return this.opsType;
        }

        /**
         * @return planTime
         */
        public Long getPlanTime() {
            return this.planTime;
        }

        /**
         * @return planUtcTime
         */
        public String getPlanUtcTime() {
            return this.planUtcTime;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        public static final class Builder {
            private String eventId; 
            private String opsType; 
            private Long planTime; 
            private String planUtcTime; 
            private String resourceId; 

            private Builder() {
            } 

            private Builder(EventInfos model) {
                this.eventId = model.eventId;
                this.opsType = model.opsType;
                this.planTime = model.planTime;
                this.planUtcTime = model.planUtcTime;
                this.resourceId = model.resourceId;
            } 

            /**
             * <p>The ID of the system event.</p>
             * 
             * <strong>example:</strong>
             * <p>e-4452cec5a8f8eb9b2879a054207687d6</p>
             */
            public Builder eventId(String eventId) {
                this.eventId = eventId;
                return this;
            }

            /**
             * <p>The type of the O&amp;M task. Valid values:</p>
             * <ul>
             * <li><p>immediate: Executes the task immediately.</p>
             * </li>
             * <li><p>scheduled: Executes the task on a schedule.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>immediate</p>
             */
            public Builder opsType(String opsType) {
                this.opsType = opsType;
                return this;
            }

            /**
             * <p>The scheduled execution time, which is a timestamp in milliseconds. This parameter is required when OpsType is set to scheduled. This parameter is deprecated.</p>
             * 
             * <strong>example:</strong>
             * <p>1742452232000</p>
             */
            public Builder planTime(Long planTime) {
                this.planTime = planTime;
                return this;
            }

            /**
             * <p>The scheduled execution time in UTC. The format is YYYY-MM-DDThh:mm:ssZ. If both this parameter and PlanTime are specified, PlanUtcTime takes precedence.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-03-20T15:42:09Z</p>
             */
            public Builder planUtcTime(String planUtcTime) {
                this.planUtcTime = planUtcTime;
                return this;
            }

            /**
             * <p>The ID of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>n-54hi3ffi63zrjt4wzx9mepeyh</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            public EventInfos build() {
                return new EventInfos(this);
            } 

        } 

    }
}
