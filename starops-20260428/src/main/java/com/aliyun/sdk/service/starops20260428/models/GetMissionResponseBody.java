// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link GetMissionResponseBody} extends {@link TeaModel}
 *
 * <p>GetMissionResponseBody</p>
 */
public class GetMissionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("blueprint")
    private Blueprint blueprint;

    @com.aliyun.core.annotation.NameInMap("configuration")
    private Configuration configuration;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
    private String digitalEmployeeName;

    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("notification")
    private Notification notification;

    @com.aliyun.core.annotation.NameInMap("notificationPolicy")
    private NotificationPolicy notificationPolicy;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("variables")
    private java.util.Map<String, ?> variables;

    private GetMissionResponseBody(Builder builder) {
        this.blueprint = builder.blueprint;
        this.configuration = builder.configuration;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.digitalEmployeeName = builder.digitalEmployeeName;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.notification = builder.notification;
        this.notificationPolicy = builder.notificationPolicy;
        this.requestId = builder.requestId;
        this.updateTime = builder.updateTime;
        this.variables = builder.variables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMissionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return blueprint
     */
    public Blueprint getBlueprint() {
        return this.blueprint;
    }

    /**
     * @return configuration
     */
    public Configuration getConfiguration() {
        return this.configuration;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return digitalEmployeeName
     */
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return notification
     */
    public Notification getNotification() {
        return this.notification;
    }

    /**
     * @return notificationPolicy
     */
    public NotificationPolicy getNotificationPolicy() {
        return this.notificationPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    /**
     * @return variables
     */
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static final class Builder {
        private Blueprint blueprint; 
        private Configuration configuration; 
        private String createTime; 
        private String description; 
        private String digitalEmployeeName; 
        private String displayName; 
        private Boolean enabled; 
        private String name; 
        private Notification notification; 
        private NotificationPolicy notificationPolicy; 
        private String requestId; 
        private String updateTime; 
        private java.util.Map<String, ?> variables; 

        private Builder() {
        } 

        private Builder(GetMissionResponseBody model) {
            this.blueprint = model.blueprint;
            this.configuration = model.configuration;
            this.createTime = model.createTime;
            this.description = model.description;
            this.digitalEmployeeName = model.digitalEmployeeName;
            this.displayName = model.displayName;
            this.enabled = model.enabled;
            this.name = model.name;
            this.notification = model.notification;
            this.notificationPolicy = model.notificationPolicy;
            this.requestId = model.requestId;
            this.updateTime = model.updateTime;
            this.variables = model.variables;
        } 

        /**
         * <p>The blueprint scheduling configuration of the mission. Currently, cron (scheduled) and event (event-triggered) types are supported. The calendar type is not supported. The total number of blueprints under a single mission cannot exceed 10.</p>
         */
        public Builder blueprint(Blueprint blueprint) {
            this.blueprint = blueprint;
            return this;
        }

        /**
         * <p>The runtime configuration of the mission.</p>
         */
        public Builder configuration(Configuration configuration) {
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The creation time of the mission in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:00:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>Automatically checks the health status of core services daily and summarizes alerts</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the associated digital employee.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        public Builder digitalEmployeeName(String digitalEmployeeName) {
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }

        /**
         * <p>The display name of the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily inspection task</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>Indicates whether the mission is enabled.</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The name of the mission. The name can contain lowercase letters, digits, hyphens (-), and underscores (_). It must start with a lowercase letter or a digit and cannot exceed 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-ops-mission</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The task notification configuration of the mission, including the list of CloudMonitor notification recipient IDs (the total number of recipients excluding connectors cannot exceed 10) and the IM connector receiving targets.</p>
         */
        public Builder notification(Notification notification) {
            this.notification = notification;
            return this;
        }

        /**
         * <p>The notification policy configuration for the mission, including the event routing region, workspace, and human-in-the-loop (HIL) notification channels.</p>
         */
        public Builder notificationPolicy(NotificationPolicy notificationPolicy) {
            this.notificationPolicy = notificationPolicy;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The last update time of the mission in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:00:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The custom variable key-value pairs at the mission level. This is a JSON object where the values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder variables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }

        public GetMissionResponseBody build() {
            return new GetMissionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class Calendar extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("concurrencyPolicy")
        private String concurrencyPolicy;

        @com.aliyun.core.annotation.NameInMap("delay")
        private Integer delay;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("prompt")
        private String prompt;

        @com.aliyun.core.annotation.NameInMap("rrule")
        private String rrule;

        @com.aliyun.core.annotation.NameInMap("runImmediately")
        private Boolean runImmediately;

        @com.aliyun.core.annotation.NameInMap("timeZone")
        private String timeZone;

        @com.aliyun.core.annotation.NameInMap("timeoutSeconds")
        private Integer timeoutSeconds;

        @com.aliyun.core.annotation.NameInMap("variables")
        private java.util.Map<String, ?> variables;

        private Calendar(Builder builder) {
            this.concurrencyPolicy = builder.concurrencyPolicy;
            this.delay = builder.delay;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.id = builder.id;
            this.priority = builder.priority;
            this.prompt = builder.prompt;
            this.rrule = builder.rrule;
            this.runImmediately = builder.runImmediately;
            this.timeZone = builder.timeZone;
            this.timeoutSeconds = builder.timeoutSeconds;
            this.variables = builder.variables;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Calendar create() {
            return builder().build();
        }

        /**
         * @return concurrencyPolicy
         */
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        /**
         * @return delay
         */
        public Integer getDelay() {
            return this.delay;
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
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        /**
         * @return rrule
         */
        public String getRrule() {
            return this.rrule;
        }

        /**
         * @return runImmediately
         */
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        /**
         * @return timeZone
         */
        public String getTimeZone() {
            return this.timeZone;
        }

        /**
         * @return timeoutSeconds
         */
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        /**
         * @return variables
         */
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        public static final class Builder {
            private String concurrencyPolicy; 
            private Integer delay; 
            private String description; 
            private String displayName; 
            private Boolean enabled; 
            private String id; 
            private Integer priority; 
            private String prompt; 
            private String rrule; 
            private Boolean runImmediately; 
            private String timeZone; 
            private Integer timeoutSeconds; 
            private java.util.Map<String, ?> variables; 

            private Builder() {
            } 

            private Builder(Calendar model) {
                this.concurrencyPolicy = model.concurrencyPolicy;
                this.delay = model.delay;
                this.description = model.description;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.id = model.id;
                this.priority = model.priority;
                this.prompt = model.prompt;
                this.rrule = model.rrule;
                this.runImmediately = model.runImmediately;
                this.timeZone = model.timeZone;
                this.timeoutSeconds = model.timeoutSeconds;
                this.variables = model.variables;
            } 

            /**
             * <p>(Reserved field. Not currently supported.) The concurrent execution policy. Valid values:</p>
             * <ul>
             * <li>skip: Skips the current trigger if the previous task is not completed.</li>
             * <li>queue: Queues the task for execution.
             * Default value: skip.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The trigger delay time in seconds. Valid values: 0 to 86400. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The description of the blueprint. The length cannot exceed 512 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The display name of the blueprint. The length cannot exceed 255 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily health inspection</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) Specifies whether the blueprint is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The unique identifier of the blueprint. It must be unique within the current mission and be 1 to 64 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>calendar-daily-check</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The execution instruction (prompt) passed to the digital employee when the task is triggered. The length cannot exceed 65,536 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Check the error logs and latency metrics of core services over the past 24 hours, and output an inspection summary</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The iCalendar RRULE recurrence rule expression that complies with RFC 5545. The length cannot exceed 1,024 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>FREQ=WEEKLY;BYDAY=MO,WE,FR;BYHOUR=9;BYMINUTE=0</p>
             */
            public Builder rrule(String rrule) {
                this.rrule = rrule;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) Specifies whether to trigger execution immediately after creation or enabling. Do not use this field.</p>
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The scheduling time zone in the ±HHMM format. Default value: +0800.</p>
             * 
             * <strong>example:</strong>
             * <p>+0800</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The timeout period for a single task execution in seconds. Valid values: 60 to 7200. Default value: 3600.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>(Reserved field. Not currently supported.) The custom variable key-value pairs passed to the blueprint task. The value is a JSON object where values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            public Calendar build() {
                return new Calendar(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class Cron extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("concurrencyPolicy")
        private String concurrencyPolicy;

        @com.aliyun.core.annotation.NameInMap("cronExpression")
        private String cronExpression;

        @com.aliyun.core.annotation.NameInMap("delay")
        private Integer delay;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("prompt")
        private String prompt;

        @com.aliyun.core.annotation.NameInMap("runImmediately")
        private Boolean runImmediately;

        @com.aliyun.core.annotation.NameInMap("timeZone")
        private String timeZone;

        @com.aliyun.core.annotation.NameInMap("timeoutSeconds")
        private Integer timeoutSeconds;

        @com.aliyun.core.annotation.NameInMap("variables")
        private java.util.Map<String, ?> variables;

        private Cron(Builder builder) {
            this.concurrencyPolicy = builder.concurrencyPolicy;
            this.cronExpression = builder.cronExpression;
            this.delay = builder.delay;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.id = builder.id;
            this.priority = builder.priority;
            this.prompt = builder.prompt;
            this.runImmediately = builder.runImmediately;
            this.timeZone = builder.timeZone;
            this.timeoutSeconds = builder.timeoutSeconds;
            this.variables = builder.variables;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Cron create() {
            return builder().build();
        }

        /**
         * @return concurrencyPolicy
         */
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        /**
         * @return cronExpression
         */
        public String getCronExpression() {
            return this.cronExpression;
        }

        /**
         * @return delay
         */
        public Integer getDelay() {
            return this.delay;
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
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        /**
         * @return runImmediately
         */
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        /**
         * @return timeZone
         */
        public String getTimeZone() {
            return this.timeZone;
        }

        /**
         * @return timeoutSeconds
         */
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        /**
         * @return variables
         */
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        public static final class Builder {
            private String concurrencyPolicy; 
            private String cronExpression; 
            private Integer delay; 
            private String description; 
            private String displayName; 
            private Boolean enabled; 
            private String id; 
            private Integer priority; 
            private String prompt; 
            private Boolean runImmediately; 
            private String timeZone; 
            private Integer timeoutSeconds; 
            private java.util.Map<String, ?> variables; 

            private Builder() {
            } 

            private Builder(Cron model) {
                this.concurrencyPolicy = model.concurrencyPolicy;
                this.cronExpression = model.cronExpression;
                this.delay = model.delay;
                this.description = model.description;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.id = model.id;
                this.priority = model.priority;
                this.prompt = model.prompt;
                this.runImmediately = model.runImmediately;
                this.timeZone = model.timeZone;
                this.timeoutSeconds = model.timeoutSeconds;
                this.variables = model.variables;
            } 

            /**
             * <p>The concurrent execution policy. Valid values:</p>
             * <ul>
             * <li>skip: Skips the current trigger if the previous task is not completed.</li>
             * <li>queue: Queues the task for execution.
             * Default value: skip.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The standard cron expression. The minimum trigger interval is 5 minutes, and the length cannot exceed 256 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>0 9 * * *</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>The trigger delay time in seconds. Valid values: 0 to 86400. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>The description of the blueprint. The length cannot exceed 512 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the blueprint. The length cannot exceed 255 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily health inspection</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Specifies whether the blueprint is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The unique identifier of the blueprint. It must be unique within the current mission and be 1 to 64 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>cron-daily-check</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The execution instruction (prompt) passed to the digital employee when the task is triggered. The length cannot exceed 65,536 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Check the error logs and latency metrics of core services over the past 24 hours, and output an inspection summary</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>Reserved field. Not currently supported. Specifies whether to trigger execution immediately after creation or enabling. Do not use this field.</p>
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * <p>The scheduling time zone in the ±HHMM format. Default value: +0800.</p>
             * 
             * <strong>example:</strong>
             * <p>+0800</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>The timeout period for a single task execution in seconds. Valid values: 60 to 7200. Default value: 3600.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The custom variable key-value pairs passed to the blueprint task. The value is a JSON object where values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            public Cron build() {
                return new Cron(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class Event extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("concurrencyPolicy")
        private String concurrencyPolicy;

        @com.aliyun.core.annotation.NameInMap("debounceSeconds")
        private Integer debounceSeconds;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("logstore")
        private String logstore;

        @com.aliyun.core.annotation.NameInMap("maxConcurrency")
        private Integer maxConcurrency;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("prompt")
        private String prompt;

        @com.aliyun.core.annotation.NameInMap("spl")
        private String spl;

        @com.aliyun.core.annotation.NameInMap("timeoutSeconds")
        private Integer timeoutSeconds;

        @com.aliyun.core.annotation.NameInMap("variables")
        private java.util.Map<String, ?> variables;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Event(Builder builder) {
            this.concurrencyPolicy = builder.concurrencyPolicy;
            this.debounceSeconds = builder.debounceSeconds;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.id = builder.id;
            this.logstore = builder.logstore;
            this.maxConcurrency = builder.maxConcurrency;
            this.priority = builder.priority;
            this.project = builder.project;
            this.prompt = builder.prompt;
            this.spl = builder.spl;
            this.timeoutSeconds = builder.timeoutSeconds;
            this.variables = builder.variables;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Event create() {
            return builder().build();
        }

        /**
         * @return concurrencyPolicy
         */
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        /**
         * @return debounceSeconds
         */
        public Integer getDebounceSeconds() {
            return this.debounceSeconds;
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
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return logstore
         */
        public String getLogstore() {
            return this.logstore;
        }

        /**
         * @return maxConcurrency
         */
        public Integer getMaxConcurrency() {
            return this.maxConcurrency;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        /**
         * @return spl
         */
        public String getSpl() {
            return this.spl;
        }

        /**
         * @return timeoutSeconds
         */
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        /**
         * @return variables
         */
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String concurrencyPolicy; 
            private Integer debounceSeconds; 
            private String description; 
            private String displayName; 
            private Boolean enabled; 
            private String id; 
            private String logstore; 
            private Integer maxConcurrency; 
            private Integer priority; 
            private String project; 
            private String prompt; 
            private String spl; 
            private Integer timeoutSeconds; 
            private java.util.Map<String, ?> variables; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Event model) {
                this.concurrencyPolicy = model.concurrencyPolicy;
                this.debounceSeconds = model.debounceSeconds;
                this.description = model.description;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.id = model.id;
                this.logstore = model.logstore;
                this.maxConcurrency = model.maxConcurrency;
                this.priority = model.priority;
                this.project = model.project;
                this.prompt = model.prompt;
                this.spl = model.spl;
                this.timeoutSeconds = model.timeoutSeconds;
                this.variables = model.variables;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The concurrent execution control policy for event triggers. Settings:</p>
             * <ul>
             * <li>skip: skips the current trigger if the number of nodes in concurrent execution reaches maxConcurrency.</li>
             * <li>queue: does not queue the node currently and will execute as a direct trigger.
             * Default value: skip.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The event aggregation debounce time window in seconds. Valid values: 60 to 3600. Default value: 300.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder debounceSeconds(Integer debounceSeconds) {
                this.debounceSeconds = debounceSeconds;
                return this;
            }

            /**
             * <p>The description of the blueprint. The length cannot exceed 512 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the blueprint. The length cannot exceed 255 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily health inspection</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Specifies whether the blueprint is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The unique identifier of the blueprint. It must be unique within the current mission and be 1 to 64 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>event-daily-check</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the Simple Log Service (SLS) Logstore to which the event source belongs. This parameter must be specified together with project.</p>
             * 
             * <strong>example:</strong>
             * <p>service-error-logstore</p>
             */
            public Builder logstore(String logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * <p>The maximum number of concurrent event-triggered tasks. Valid values: 1 to 100. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxConcurrency(Integer maxConcurrency) {
                this.maxConcurrency = maxConcurrency;
                return this;
            }

            /**
             * <p>The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The name of the Simple Log Service (SLS) project to which the event source belongs. This parameter must be specified together with logstore.</p>
             * 
             * <strong>example:</strong>
             * <p>ops-log-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The execution instruction (prompt) passed to the digital employee when the task is triggered. The length cannot exceed 65,536 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Check the error logs and latency metrics of core services over the past 24 hours, and output an inspection summary</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The SPL statement for event filtering. It must start with an asterisk (*) and use pipe filtering (for example, * | where level = &quot;ERROR&quot;). If this parameter is left empty, all events are forwarded.</p>
             * 
             * <strong>example:</strong>
             * <ul>
             * <li>| where level = &quot;ERROR&quot;</li>
             * </ul>
             */
            public Builder spl(String spl) {
                this.spl = spl;
                return this;
            }

            /**
             * <p>The task timeout period in seconds. Valid values: 60 to 7200. Default value: 3600. Automatic event triggers do not currently enforce timeout cancellation based on this value. It is only used to check the time window for incomplete tasks when manually triggered through RunMissionTask.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The custom variable key-value pairs passed to the blueprint task. The value is a JSON object where values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            /**
             * <p>The name of the observable workspace to which the listened events belong. You can specify this parameter alone or in combination with project or logstore.</p>
             * 
             * <strong>example:</strong>
             * <p>default-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Event build() {
                return new Event(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class Blueprint extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("calendar")
        private java.util.List<Calendar> calendar;

        @com.aliyun.core.annotation.NameInMap("cron")
        private java.util.List<Cron> cron;

        @com.aliyun.core.annotation.NameInMap("event")
        private java.util.List<Event> event;

        private Blueprint(Builder builder) {
            this.calendar = builder.calendar;
            this.cron = builder.cron;
            this.event = builder.event;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Blueprint create() {
            return builder().build();
        }

        /**
         * @return calendar
         */
        public java.util.List<Calendar> getCalendar() {
            return this.calendar;
        }

        /**
         * @return cron
         */
        public java.util.List<Cron> getCron() {
            return this.cron;
        }

        /**
         * @return event
         */
        public java.util.List<Event> getEvent() {
            return this.event;
        }

        public static final class Builder {
            private java.util.List<Calendar> calendar; 
            private java.util.List<Cron> cron; 
            private java.util.List<Event> event; 

            private Builder() {
            } 

            private Builder(Blueprint model) {
                this.calendar = model.calendar;
                this.cron = model.cron;
                this.event = model.event;
            } 

            /**
             * <p>Reserved field. Not currently supported. The list of calendar-based scheduled blueprints. Do not use this field.</p>
             */
            public Builder calendar(java.util.List<Calendar> calendar) {
                this.calendar = calendar;
                return this;
            }

            /**
             * <p>The list of cron timed scheduling blueprints.</p>
             */
            public Builder cron(java.util.List<Cron> cron) {
                this.cron = cron;
                return this;
            }

            /**
             * <p>The list of event-triggered blueprints based on log or workspace events.</p>
             */
            public Builder event(java.util.List<Event> event) {
                this.event = event;
                return this;
            }

            public Blueprint build() {
                return new Blueprint(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class Configuration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("credits")
        private Integer credits;

        @com.aliyun.core.annotation.NameInMap("customConfig")
        private java.util.Map<String, ?> customConfig;

        @com.aliyun.core.annotation.NameInMap("enableShareToken")
        private Boolean enableShareToken;

        @com.aliyun.core.annotation.NameInMap("modelConfig")
        private String modelConfig;

        @com.aliyun.core.annotation.NameInMap("plan")
        private String plan;

        private Configuration(Builder builder) {
            this.credits = builder.credits;
            this.customConfig = builder.customConfig;
            this.enableShareToken = builder.enableShareToken;
            this.modelConfig = builder.modelConfig;
            this.plan = builder.plan;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Configuration create() {
            return builder().build();
        }

        /**
         * @return credits
         */
        public Integer getCredits() {
            return this.credits;
        }

        /**
         * @return customConfig
         */
        public java.util.Map<String, ?> getCustomConfig() {
            return this.customConfig;
        }

        /**
         * @return enableShareToken
         */
        public Boolean getEnableShareToken() {
            return this.enableShareToken;
        }

        /**
         * @return modelConfig
         */
        public String getModelConfig() {
            return this.modelConfig;
        }

        /**
         * @return plan
         */
        public String getPlan() {
            return this.plan;
        }

        public static final class Builder {
            private Integer credits; 
            private java.util.Map<String, ?> customConfig; 
            private Boolean enableShareToken; 
            private String modelConfig; 
            private String plan; 

            private Builder() {
            } 

            private Builder(Configuration model) {
                this.credits = model.credits;
                this.customConfig = model.customConfig;
                this.enableShareToken = model.enableShareToken;
                this.modelConfig = model.modelConfig;
                this.plan = model.plan;
            } 

            /**
             * <p>Reserved field. Not currently supported. The maximum credit quota for the mission. Currently, this value is only saved and echoed back, and does not trigger quota interception. Do not rely on this field.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder credits(Integer credits) {
                this.credits = credits;
                return this;
            }

            /**
             * <p>The user-defined extended configuration key-value pairs. The value is a JSON object where values only support strings. The platform only persistently saves and echoes back the configuration without parsing the specific content.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;reportLanguage&quot;:&quot;zh-CN&quot;}</p>
             */
            public Builder customConfig(java.util.Map<String, ?> customConfig) {
                this.customConfig = customConfig;
                return this;
            }

            /**
             * <p>Specifies whether to enable login-free share links for task report artifacts.</p>
             */
            public Builder enableShareToken(Boolean enableShareToken) {
                this.enableShareToken = enableShareToken;
                return this;
            }

            /**
             * <p>The JSON string for model configuration. It supports specifying provider and modelId (which must be provided in pairs), as well as inference parameters such as temperature, maxTokens, contextWindow, enableThinking, thinkingBudget, preserveThinking, and reasoningEffort.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;provider&quot;:&quot;qwen&quot;,&quot;modelId&quot;:&quot;qwen3-max&quot;,&quot;temperature&quot;:0.3}</p>
             */
            public Builder modelConfig(String modelConfig) {
                this.modelConfig = modelConfig;
                return this;
            }

            /**
             * <p>The execution plan description of the mission in Markdown text. This parameter is optional and is used to guide task execution after configuration. If it is not empty, the length must be 256 to 40,960 bytes.</p>
             * 
             * <strong>example:</strong>
             * <h1>Daily inspection plan</h1>
             * <ol>
             * <li>Check the error rate and latency changes of core services in the target workspace over the past 24 hours.</li>
             * <li>Summarize anomaly alerts, locate the root cause, generate an inspection report, and send it to the notification channel.</li>
             * </ol>
             */
            public Builder plan(String plan) {
                this.plan = plan;
                return this;
            }

            public Configuration build() {
                return new Configuration(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class Notification extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("call")
        private java.util.List<String> call;

        @com.aliyun.core.annotation.NameInMap("connector")
        private java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        @com.aliyun.core.annotation.NameInMap("contactGroup")
        private java.util.List<String> contactGroup;

        @com.aliyun.core.annotation.NameInMap("dingtalk")
        private java.util.List<String> dingtalk;

        @com.aliyun.core.annotation.NameInMap("email")
        private java.util.List<String> email;

        @com.aliyun.core.annotation.NameInMap("feishu")
        private java.util.List<String> feishu;

        @com.aliyun.core.annotation.NameInMap("slack")
        private java.util.List<String> slack;

        @com.aliyun.core.annotation.NameInMap("sms")
        private java.util.List<String> sms;

        @com.aliyun.core.annotation.NameInMap("webhook")
        private java.util.List<String> webhook;

        @com.aliyun.core.annotation.NameInMap("wechat")
        private java.util.List<String> wechat;

        private Notification(Builder builder) {
            this.call = builder.call;
            this.connector = builder.connector;
            this.contactGroup = builder.contactGroup;
            this.dingtalk = builder.dingtalk;
            this.email = builder.email;
            this.feishu = builder.feishu;
            this.slack = builder.slack;
            this.sms = builder.sms;
            this.webhook = builder.webhook;
            this.wechat = builder.wechat;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Notification create() {
            return builder().build();
        }

        /**
         * @return call
         */
        public java.util.List<String> getCall() {
            return this.call;
        }

        /**
         * @return connector
         */
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getConnector() {
            return this.connector;
        }

        /**
         * @return contactGroup
         */
        public java.util.List<String> getContactGroup() {
            return this.contactGroup;
        }

        /**
         * @return dingtalk
         */
        public java.util.List<String> getDingtalk() {
            return this.dingtalk;
        }

        /**
         * @return email
         */
        public java.util.List<String> getEmail() {
            return this.email;
        }

        /**
         * @return feishu
         */
        public java.util.List<String> getFeishu() {
            return this.feishu;
        }

        /**
         * @return slack
         */
        public java.util.List<String> getSlack() {
            return this.slack;
        }

        /**
         * @return sms
         */
        public java.util.List<String> getSms() {
            return this.sms;
        }

        /**
         * @return webhook
         */
        public java.util.List<String> getWebhook() {
            return this.webhook;
        }

        /**
         * @return wechat
         */
        public java.util.List<String> getWechat() {
            return this.wechat;
        }

        public static final class Builder {
            private java.util.List<String> call; 
            private java.util.Map<String, java.util.List<MissionConnectorTarget>> connector; 
            private java.util.List<String> contactGroup; 
            private java.util.List<String> dingtalk; 
            private java.util.List<String> email; 
            private java.util.List<String> feishu; 
            private java.util.List<String> slack; 
            private java.util.List<String> sms; 
            private java.util.List<String> webhook; 
            private java.util.List<String> wechat; 

            private Builder() {
            } 

            private Builder(Notification model) {
                this.call = model.call;
                this.connector = model.connector;
                this.contactGroup = model.contactGroup;
                this.dingtalk = model.dingtalk;
                this.email = model.email;
                this.feishu = model.feishu;
                this.slack = model.slack;
                this.sms = model.sms;
                this.webhook = model.webhook;
                this.wechat = model.wechat;
            } 

            /**
             * <p>Reserved field. This field is not currently supported. The voice call notification channel is disabled. Do not use this field.</p>
             */
            public Builder call(java.util.List<String> call) {
                this.call = call;
                return this;
            }

            /**
             * <p>The notification receiving target mapping grouped by IM platform identifier. The identifier is in lowercase and supports dingtalk, feishu, lark, wecom, slack, and msteams.</p>
             */
            public Builder connector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
                this.connector = connector;
                return this;
            }

            /**
             * <p>Reserved field. This field is not currently supported. The contact group notification channel is not active. Do not use this field.</p>
             */
            public Builder contactGroup(java.util.List<String> contactGroup) {
                this.contactGroup = contactGroup;
                return this;
            }

            /**
             * <p>The list of CloudMonitor DingTalk chatbot IDs.</p>
             */
            public Builder dingtalk(java.util.List<String> dingtalk) {
                this.dingtalk = dingtalk;
                return this;
            }

            /**
             * <p>The list of CloudMonitor contact IDs. Each contact must have an email address configured.</p>
             */
            public Builder email(java.util.List<String> email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The list of CloudMonitor Lark chatbot IDs.</p>
             */
            public Builder feishu(java.util.List<String> feishu) {
                this.feishu = feishu;
                return this;
            }

            /**
             * <p>The list of CloudMonitor Slack chatbot IDs.</p>
             */
            public Builder slack(java.util.List<String> slack) {
                this.slack = slack;
                return this;
            }

            /**
             * <p>The list of CloudMonitor contact IDs. Each contact must have a phone number configured.</p>
             */
            public Builder sms(java.util.List<String> sms) {
                this.sms = sms;
                return this;
            }

            /**
             * <p>The list of CloudMonitor custom alert webhook IDs.</p>
             */
            public Builder webhook(java.util.List<String> webhook) {
                this.webhook = webhook;
                return this;
            }

            /**
             * <p>The list of CloudMonitor WeCom chatbot IDs.</p>
             */
            public Builder wechat(java.util.List<String> wechat) {
                this.wechat = wechat;
                return this;
            }

            public Notification build() {
                return new Notification(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMissionResponseBody} extends {@link TeaModel}
     *
     * <p>GetMissionResponseBody</p>
     */
    public static class NotificationPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hilChannels")
        private java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private NotificationPolicy(Builder builder) {
            this.hilChannels = builder.hilChannels;
            this.region = builder.region;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NotificationPolicy create() {
            return builder().build();
        }

        /**
         * @return hilChannels
         */
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getHilChannels() {
            return this.hilChannels;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels; 
            private String region; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(NotificationPolicy model) {
                this.hilChannels = model.hilChannels;
                this.region = model.region;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The mapping of human-in-the-loop (HIL) interactive card recipients grouped by IM platform identifier. The identifiers are in lowercase and support dingtalk, feishu, lark, wecom, slack, and msteams.</p>
             */
            public Builder hilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
                this.hilChannels = hilChannels;
                return this;
            }

            /**
             * <p>The ID of the region associated with the notification policy. You must specify this parameter together with workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The name of the observability workspace associated with the notification policy. You must specify this parameter together with region.</p>
             * 
             * <strong>example:</strong>
             * <p>default-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public NotificationPolicy build() {
                return new NotificationPolicy(this);
            } 

        } 

    }
}
