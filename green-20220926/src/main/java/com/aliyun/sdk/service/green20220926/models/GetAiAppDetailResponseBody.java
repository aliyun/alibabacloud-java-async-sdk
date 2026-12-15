// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220926.models;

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
 * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
 *
 * <p>GetAiAppDetailResponseBody</p>
 */
public class GetAiAppDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppId")
    private String appId;

    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.NameInMap("Channel")
    private String channel;

    @com.aliyun.core.annotation.NameInMap("Chart")
    private Chart chart;

    @com.aliyun.core.annotation.NameInMap("Property")
    private Property property;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RiskEvents")
    private java.util.List<RiskEvents> riskEvents;

    @com.aliyun.core.annotation.NameInMap("RiskStats")
    private java.util.List<RiskStats> riskStats;

    @com.aliyun.core.annotation.NameInMap("Score")
    private Integer score;

    @com.aliyun.core.annotation.NameInMap("Uid")
    private String uid;

    private GetAiAppDetailResponseBody(Builder builder) {
        this.appId = builder.appId;
        this.appName = builder.appName;
        this.channel = builder.channel;
        this.chart = builder.chart;
        this.property = builder.property;
        this.requestId = builder.requestId;
        this.riskEvents = builder.riskEvents;
        this.riskStats = builder.riskStats;
        this.score = builder.score;
        this.uid = builder.uid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAiAppDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return channel
     */
    public String getChannel() {
        return this.channel;
    }

    /**
     * @return chart
     */
    public Chart getChart() {
        return this.chart;
    }

    /**
     * @return property
     */
    public Property getProperty() {
        return this.property;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return riskEvents
     */
    public java.util.List<RiskEvents> getRiskEvents() {
        return this.riskEvents;
    }

    /**
     * @return riskStats
     */
    public java.util.List<RiskStats> getRiskStats() {
        return this.riskStats;
    }

    /**
     * @return score
     */
    public Integer getScore() {
        return this.score;
    }

    /**
     * @return uid
     */
    public String getUid() {
        return this.uid;
    }

    public static final class Builder {
        private String appId; 
        private String appName; 
        private String channel; 
        private Chart chart; 
        private Property property; 
        private String requestId; 
        private java.util.List<RiskEvents> riskEvents; 
        private java.util.List<RiskStats> riskStats; 
        private Integer score; 
        private String uid; 

        private Builder() {
        } 

        private Builder(GetAiAppDetailResponseBody model) {
            this.appId = model.appId;
            this.appName = model.appName;
            this.channel = model.channel;
            this.chart = model.chart;
            this.property = model.property;
            this.requestId = model.requestId;
            this.riskEvents = model.riskEvents;
            this.riskStats = model.riskStats;
            this.score = model.score;
            this.uid = model.uid;
        } 

        /**
         * <p>The ID of the AI application.</p>
         * 
         * <strong>example:</strong>
         * <p>id-xxx</p>
         */
        public Builder appId(String appId) {
            this.appId = appId;
            return this;
        }

        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>app-xxx</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The channel information.</p>
         * 
         * <strong>example:</strong>
         * <p>qoder</p>
         */
        public Builder channel(String channel) {
            this.channel = channel;
            return this;
        }

        /**
         * <p>The chart.</p>
         */
        public Builder chart(Chart chart) {
            this.chart = chart;
            return this;
        }

        /**
         * <p>The properties.</p>
         */
        public Builder property(Property property) {
            this.property = property;
            return this;
        }

        /**
         * <p>The ID of the request. It is generated by the server and uniquely identifies the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The risk events.</p>
         */
        public Builder riskEvents(java.util.List<RiskEvents> riskEvents) {
            this.riskEvents = riskEvents;
            return this;
        }

        /**
         * <p>The risk statistics information.</p>
         */
        public Builder riskStats(java.util.List<RiskStats> riskStats) {
            this.riskStats = riskStats;
            return this;
        }

        /**
         * <p>The score.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder score(Integer score) {
            this.score = score;
            return this;
        }

        /**
         * <p>The UID of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>17726*****370735</p>
         */
        public Builder uid(String uid) {
            this.uid = uid;
            return this;
        }

        public GetAiAppDetailResponseBody build() {
            return new GetAiAppDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAiAppDetailResponseBody</p>
     */
    public static class Y extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<Long> data;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Y(Builder builder) {
            this.data = builder.data;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Y create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<Long> getData() {
            return this.data;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private java.util.List<Long> data; 
            private String name; 

            private Builder() {
            } 

            private Builder(Y model) {
                this.data = model.data;
                this.name = model.name;
            } 

            /**
             * <p>The returned collection.</p>
             */
            public Builder data(java.util.List<Long> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The name.</p>
             * 
             * <strong>example:</strong>
             * <p>score</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Y build() {
                return new Y(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAiAppDetailResponseBody</p>
     */
    public static class Chart extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("X")
        private java.util.List<String> x;

        @com.aliyun.core.annotation.NameInMap("Y")
        private java.util.List<Y> y;

        private Chart(Builder builder) {
            this.x = builder.x;
            this.y = builder.y;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Chart create() {
            return builder().build();
        }

        /**
         * @return x
         */
        public java.util.List<String> getX() {
            return this.x;
        }

        /**
         * @return y
         */
        public java.util.List<Y> getY() {
            return this.y;
        }

        public static final class Builder {
            private java.util.List<String> x; 
            private java.util.List<Y> y; 

            private Builder() {
            } 

            private Builder(Chart model) {
                this.x = model.x;
                this.y = model.y;
            } 

            /**
             * <p>The X-axis value of the coordinate point.</p>
             */
            public Builder x(java.util.List<String> x) {
                this.x = x;
                return this;
            }

            /**
             * <p>The Y-axis value of the coordinate point.</p>
             */
            public Builder y(java.util.List<Y> y) {
                this.y = y;
                return this;
            }

            public Chart build() {
                return new Chart(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAiAppDetailResponseBody</p>
     */
    public static class Property extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("Hostname")
        private String hostname;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("Mac")
        private String mac;

        private Property(Builder builder) {
            this.email = builder.email;
            this.hostname = builder.hostname;
            this.ip = builder.ip;
            this.mac = builder.mac;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Property create() {
            return builder().build();
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return hostname
         */
        public String getHostname() {
            return this.hostname;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return mac
         */
        public String getMac() {
            return this.mac;
        }

        public static final class Builder {
            private String email; 
            private String hostname; 
            private String ip; 
            private String mac; 

            private Builder() {
            } 

            private Builder(Property model) {
                this.email = model.email;
                this.hostname = model.hostname;
                this.ip = model.ip;
                this.mac = model.mac;
            } 

            /**
             * <p>The email address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:xx@qoder.alibaba-inc.com">xx@qoder.alibaba-inc.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The hostname.</p>
             * 
             * <strong>example:</strong>
             * <p>xx.local</p>
             */
            public Builder hostname(String hostname) {
                this.hostname = hostname;
                return this;
            }

            /**
             * <p>The IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>1.xx.xx</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The MAC address.</p>
             * 
             * <strong>example:</strong>
             * <p>xx.xx.xx</p>
             */
            public Builder mac(String mac) {
                this.mac = mac;
                return this;
            }

            public Property build() {
                return new Property(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAiAppDetailResponseBody</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("LabelDesc")
        private String labelDesc;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Labels(Builder builder) {
            this.label = builder.label;
            this.labelDesc = builder.labelDesc;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return labelDesc
         */
        public String getLabelDesc() {
            return this.labelDesc;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String label; 
            private String labelDesc; 
            private String type; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.label = model.label;
                this.labelDesc = model.labelDesc;
                this.type = model.type;
            } 

            /**
             * <p>The labels.</p>
             * 
             * <strong>example:</strong>
             * <p>inappropriate_profanity</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The description of the label.</p>
             * 
             * <strong>example:</strong>
             * <p>The output content contains insulting or discriminatory remarks</p>
             */
            public Builder labelDesc(String labelDesc) {
                this.labelDesc = labelDesc;
                return this;
            }

            /**
             * <p>The type.</p>
             * 
             * <strong>example:</strong>
             * <p>contentModeration</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAiAppDetailResponseBody</p>
     */
    public static class RiskEvents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventCode")
        private String eventCode;

        @com.aliyun.core.annotation.NameInMap("EventCount")
        private Long eventCount;

        @com.aliyun.core.annotation.NameInMap("EventIds")
        private java.util.List<String> eventIds;

        @com.aliyun.core.annotation.NameInMap("EventName")
        private String eventName;

        @com.aliyun.core.annotation.NameInMap("EventStatus")
        private String eventStatus;

        @com.aliyun.core.annotation.NameInMap("Labels")
        private java.util.List<Labels> labels;

        private RiskEvents(Builder builder) {
            this.eventCode = builder.eventCode;
            this.eventCount = builder.eventCount;
            this.eventIds = builder.eventIds;
            this.eventName = builder.eventName;
            this.eventStatus = builder.eventStatus;
            this.labels = builder.labels;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RiskEvents create() {
            return builder().build();
        }

        /**
         * @return eventCode
         */
        public String getEventCode() {
            return this.eventCode;
        }

        /**
         * @return eventCount
         */
        public Long getEventCount() {
            return this.eventCount;
        }

        /**
         * @return eventIds
         */
        public java.util.List<String> getEventIds() {
            return this.eventIds;
        }

        /**
         * @return eventName
         */
        public String getEventName() {
            return this.eventName;
        }

        /**
         * @return eventStatus
         */
        public String getEventStatus() {
            return this.eventStatus;
        }

        /**
         * @return labels
         */
        public java.util.List<Labels> getLabels() {
            return this.labels;
        }

        public static final class Builder {
            private String eventCode; 
            private Long eventCount; 
            private java.util.List<String> eventIds; 
            private String eventName; 
            private String eventStatus; 
            private java.util.List<Labels> labels; 

            private Builder() {
            } 

            private Builder(RiskEvents model) {
                this.eventCode = model.eventCode;
                this.eventCount = model.eventCount;
                this.eventIds = model.eventIds;
                this.eventName = model.eventName;
                this.eventStatus = model.eventStatus;
                this.labels = model.labels;
            } 

            /**
             * <p>The code of the risk event.</p>
             * 
             * <strong>example:</strong>
             * <p>hit_xxx</p>
             */
            public Builder eventCode(String eventCode) {
                this.eventCode = eventCode;
                return this;
            }

            /**
             * <p>The number of events.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder eventCount(Long eventCount) {
                this.eventCount = eventCount;
                return this;
            }

            /**
             * <p>The list of risk event IDs.</p>
             */
            public Builder eventIds(java.util.List<String> eventIds) {
                this.eventIds = eventIds;
                return this;
            }

            /**
             * <p>The name of the risk event.</p>
             * 
             * <strong>example:</strong>
             * <p>Verbal abuse and personal attacks</p>
             */
            public Builder eventName(String eventName) {
                this.eventName = eventName;
                return this;
            }

            /**
             * <p>The status of the event. Valid values:</p>
             * <ul>
             * <li><strong>unhandled</strong>: Unhandled.</li>
             * <li><strong>resolved</strong>: Resolved.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>resolved</p>
             */
            public Builder eventStatus(String eventStatus) {
                this.eventStatus = eventStatus;
                return this;
            }

            /**
             * <p>The labels.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            public RiskEvents build() {
                return new RiskEvents(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAiAppDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAiAppDetailResponseBody</p>
     */
    public static class RiskStats extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RequestCount")
        private Long requestCount;

        @com.aliyun.core.annotation.NameInMap("RiskCount")
        private Long riskCount;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private RiskStats(Builder builder) {
            this.requestCount = builder.requestCount;
            this.riskCount = builder.riskCount;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RiskStats create() {
            return builder().build();
        }

        /**
         * @return requestCount
         */
        public Long getRequestCount() {
            return this.requestCount;
        }

        /**
         * @return riskCount
         */
        public Long getRiskCount() {
            return this.riskCount;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long requestCount; 
            private Long riskCount; 
            private String type; 

            private Builder() {
            } 

            private Builder(RiskStats model) {
                this.requestCount = model.requestCount;
                this.riskCount = model.riskCount;
                this.type = model.type;
            } 

            /**
             * <p>The number of requests.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder requestCount(Long requestCount) {
                this.requestCount = requestCount;
                return this;
            }

            /**
             * <p>The number of risks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder riskCount(Long riskCount) {
                this.riskCount = riskCount;
                return this;
            }

            /**
             * <p>The type of the risk statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>content_moderation</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public RiskStats build() {
                return new RiskStats(this);
            } 

        } 

    }
}
