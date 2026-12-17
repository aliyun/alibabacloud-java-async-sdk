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
 * {@link DescribeHistoryEventsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeHistoryEventsResponseBody</p>
 */
public class DescribeHistoryEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Events")
    private java.util.List<Events> events;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeHistoryEventsResponseBody(Builder builder) {
        this.events = builder.events;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeHistoryEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return events
     */
    public java.util.List<Events> getEvents() {
        return this.events;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Events> events; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeHistoryEventsResponseBody model) {
            this.events = model.events;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The events.</p>
         */
        public Builder events(java.util.List<Events> events) {
            this.events = events;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5359599C-F656-57BD-8A0D-329A2FD511A6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeHistoryEventsResponseBody build() {
            return new DescribeHistoryEventsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeHistoryEventsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHistoryEventsResponseBody</p>
     */
    public static class Events extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventId")
        private String eventId;

        @com.aliyun.core.annotation.NameInMap("EventLevel")
        private String eventLevel;

        @com.aliyun.core.annotation.NameInMap("EventStatus")
        private String eventStatus;

        @com.aliyun.core.annotation.NameInMap("EventType")
        private String eventType;

        @com.aliyun.core.annotation.NameInMap("ExtendedAttribute")
        private String extendedAttribute;

        @com.aliyun.core.annotation.NameInMap("NotBefore")
        private Long notBefore;

        @com.aliyun.core.annotation.NameInMap("NotBeforeUtcTime")
        private String notBeforeUtcTime;

        @com.aliyun.core.annotation.NameInMap("PublishTime")
        private Long publishTime;

        @com.aliyun.core.annotation.NameInMap("PublishUtcTime")
        private String publishUtcTime;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        private Events(Builder builder) {
            this.eventId = builder.eventId;
            this.eventLevel = builder.eventLevel;
            this.eventStatus = builder.eventStatus;
            this.eventType = builder.eventType;
            this.extendedAttribute = builder.extendedAttribute;
            this.notBefore = builder.notBefore;
            this.notBeforeUtcTime = builder.notBeforeUtcTime;
            this.publishTime = builder.publishTime;
            this.publishUtcTime = builder.publishUtcTime;
            this.reason = builder.reason;
            this.resourceId = builder.resourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Events create() {
            return builder().build();
        }

        /**
         * @return eventId
         */
        public String getEventId() {
            return this.eventId;
        }

        /**
         * @return eventLevel
         */
        public String getEventLevel() {
            return this.eventLevel;
        }

        /**
         * @return eventStatus
         */
        public String getEventStatus() {
            return this.eventStatus;
        }

        /**
         * @return eventType
         */
        public String getEventType() {
            return this.eventType;
        }

        /**
         * @return extendedAttribute
         */
        public String getExtendedAttribute() {
            return this.extendedAttribute;
        }

        /**
         * @return notBefore
         */
        public Long getNotBefore() {
            return this.notBefore;
        }

        /**
         * @return notBeforeUtcTime
         */
        public String getNotBeforeUtcTime() {
            return this.notBeforeUtcTime;
        }

        /**
         * @return publishTime
         */
        public Long getPublishTime() {
            return this.publishTime;
        }

        /**
         * @return publishUtcTime
         */
        public String getPublishUtcTime() {
            return this.publishUtcTime;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        public static final class Builder {
            private String eventId; 
            private String eventLevel; 
            private String eventStatus; 
            private String eventType; 
            private String extendedAttribute; 
            private Long notBefore; 
            private String notBeforeUtcTime; 
            private Long publishTime; 
            private String publishUtcTime; 
            private String reason; 
            private String resourceId; 

            private Builder() {
            } 

            private Builder(Events model) {
                this.eventId = model.eventId;
                this.eventLevel = model.eventLevel;
                this.eventStatus = model.eventStatus;
                this.eventType = model.eventType;
                this.extendedAttribute = model.extendedAttribute;
                this.notBefore = model.notBefore;
                this.notBeforeUtcTime = model.notBeforeUtcTime;
                this.publishTime = model.publishTime;
                this.publishUtcTime = model.publishUtcTime;
                this.reason = model.reason;
                this.resourceId = model.resourceId;
            } 

            /**
             * <p>The event ID.</p>
             * 
             * <strong>example:</strong>
             * <p>e-d71ff150945b9c02eb6ebc0016328468</p>
             */
            public Builder eventId(String eventId) {
                this.eventId = eventId;
                return this;
            }

            /**
             * <p>The specific event level. Valid values:</p>
             * <ul>
             * <li>CRITICAL: Critical.</li>
             * <li>WARN: Warning.</li>
             * <li>INFO: Information.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>WARN</p>
             */
            public Builder eventLevel(String eventLevel) {
                this.eventLevel = eventLevel;
                return this;
            }

            /**
             * <p>The event status. Valid values:</p>
             * <ul>
             * <li>Inquiring: Inquiring.</li>
             * <li>Scheduled: Scheduled.</li>
             * <li>Executing: Executing.</li>
             * <li>Executed: Executed.</li>
             * <li>Failed: Failed.</li>
             * <li>Canceled: Canceled.</li>
             * <li>Avoided: Avoided.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Inquiring</p>
             */
            public Builder eventStatus(String eventStatus) {
                this.eventStatus = eventStatus;
                return this;
            }

            /**
             * <p>The event type. Valid values:</p>
             * <ul>
             * <li>Instance:SystemFailure.Redeploy: The instance undergoes a new deployment due to a system failure.</li>
             * <li>Instance:SystemFailure.Reboot: The instance is restarted due to a system fault.</li>
             * <li>Instance:RegionNetworkDown: Edge zone network break.</li>
             * <li>Disk:Stalled: The cloud disk performance is impaired.</li>
             * <li>EnsRegion:NetworkMigration: Instance migration due to a system fault.</li>
             * <li>IP:SafeRisk: IP address alerting.</li>
             * <li>IP:SafeBan: The IP address is blocked.</li>
             * <li>Instance:SystemUpgrade.Migrate: Instance migration due to an underlying upgrade.</li>
             * <li>Instance:SystemMaintenance.Redeploy: The instance undergoes a new deployment due to system maintenance.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Instance:SystemFailure.Reboot</p>
             */
            public Builder eventType(String eventType) {
                this.eventType = eventType;
                return this;
            }

            /**
             * <p>The extended attributes.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder extendedAttribute(String extendedAttribute) {
                this.extendedAttribute = extendedAttribute;
                return this;
            }

            /**
             * <p>The scheduled execution time of the event, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1715578245000</p>
             */
            public Builder notBefore(Long notBefore) {
                this.notBefore = notBefore;
                return this;
            }

            /**
             * <p>The scheduled execution time of the event in UTC. The format is yyyy-MM-ddTHH:mm:ssZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-03-25T15:42:09Z</p>
             */
            public Builder notBeforeUtcTime(String notBeforeUtcTime) {
                this.notBeforeUtcTime = notBeforeUtcTime;
                return this;
            }

            /**
             * <p>The time when the event was published, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1715578245000</p>
             */
            public Builder publishTime(Long publishTime) {
                this.publishTime = publishTime;
                return this;
            }

            /**
             * <p>The time when the event was published in UTC. The format is yyyy-MM-ddTHH:mm:ssZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-03-20T15:42:09Z</p>
             */
            public Builder publishUtcTime(String publishUtcTime) {
                this.publishUtcTime = publishUtcTime;
                return this;
            }

            /**
             * <p>The cause of the event.</p>
             * 
             * <strong>example:</strong>
             * <p>The current system policy quota is insufficient</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The ID of the associated resource.</p>
             * 
             * <strong>example:</strong>
             * <p>i-55qi8m11rr53c4i964md8a00l</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            public Events build() {
                return new Events(this);
            } 

        } 

    }
}
