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
         * <p>The scheduling blueprint configuration of the long-term task, grouped by Cron, calendar, and event triggers.</p>
         */
        public Builder blueprint(Blueprint blueprint) {
            this.blueprint = blueprint;
            return this;
        }

        /**
         * <p>The runtime configuration of the long-term task, including the execution plan, model configuration, and user-defined configuration.</p>
         */
        public Builder configuration(Configuration configuration) {
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The creation time of the long-term task, returned in the <code>YYYY-MM-DD HH:mm:ss</code> format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01 08:00:00</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the long-term task, which describes the task objectives and execution content.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks application error rates and response latencies, and summarizes anomalies</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the digital employee associated with the long-term task.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        public Builder digitalEmployeeName(String digitalEmployeeName) {
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }

        /**
         * <p>The display name of the long-term task.</p>
         * 
         * <strong>example:</strong>
         * <p>Application health inspection</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The overall enabled status of the long-term task.</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The name of the long-term task, which identifies the task within the associated account.</p>
         * 
         * <strong>example:</strong>
         * <p>m-plain</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The notification recipient configuration for the long-term task, including CloudMonitor notification recipient IDs and IM connector receiving targets.</p>
         */
        public Builder notification(Notification notification) {
            this.notification = notification;
            return this;
        }

        /**
         * <p>The notification policy configuration for the long-term task, including the associated region, workspace, and human-in-the-loop (HIL) notification channels.</p>
         */
        public Builder notificationPolicy(NotificationPolicy notificationPolicy) {
            this.notificationPolicy = notificationPolicy;
            return this;
        }

        /**
         * <p>The request ID for the current query, used to trace call records.</p>
         * 
         * <strong>example:</strong>
         * <p>41A7F2BC-7C30-49A2-8E11-10AB32CD45EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The last update time of the long-term task, returned in the <code>YYYY-MM-DD HH:mm:ss</code> format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-02 09:30:00</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The variable object at the long-term task level. The value is a string, such as the workspace or region used by the task.</p>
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
             * <p>The concurrency policy configuration saved for the calendar blueprint. Valid values: <code>skip</code> and <code>queue</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The delay in seconds after the scheduled trigger time for the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>The description of the calendar blueprint, which describes the execution content of the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Periodically checks the application health status based on calendar rules</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the calendar blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Calendar health check</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Indicates whether the calendar blueprint is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The unique identifier of the blueprint in the current long-term task.</p>
             * 
             * <strong>example:</strong>
             * <p>ca</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The scheduling priority configuration when the blueprint triggers a task.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The execution instruction passed to the digital employee when the blueprint triggers a task.</p>
             * 
             * <strong>example:</strong>
             * <p>Checks the application health status and records anomalies</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The iCalendar RRULE recurrence rule for calendar scheduling.</p>
             * 
             * <strong>example:</strong>
             * <p>FREQ=DAILY</p>
             */
            public Builder rrule(String rrule) {
                this.rrule = rrule;
                return this;
            }

            /**
             * <p>Indicates whether the task is configured to run immediately when the schedule is created or enabled.</p>
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * <p>The scheduling time zone of the blueprint, represented as a <code>±HHMM</code> offset from UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>+0800</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>The timeout configuration in seconds for a single task triggered by the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The variable object passed to the task triggered by the blueprint, where both keys and values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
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
             * <p>The concurrent execution policy of the blueprint. A value of <code>skip</code> indicates that the current trigger is skipped if a task is already running. A value of <code>queue</code> indicates that the task is queued.</p>
             * 
             * <strong>example:</strong>
             * <p>queue</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The Cron expression used to determine the trigger time of the scheduled task.</p>
             * 
             * <strong>example:</strong>
             * <p>0 * * * *</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>The delay in seconds after the scheduled trigger time for the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>The description of the Cron blueprint, which describes the execution content of the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Checks application error logs and response latencies every hour</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the Cron blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Hourly health check</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Indicates whether the Cron blueprint is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The unique identifier of the blueprint in the current long-term task.</p>
             * 
             * <strong>example:</strong>
             * <p>id1</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The scheduling priority configuration when the blueprint triggers a task.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The execution instruction passed to the digital employee when the blueprint triggers a task.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize application errors and slow requests from the past hour</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>Indicates whether the task is configured to run immediately when the schedule is created or enabled.</p>
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * <p>The scheduling time zone of the blueprint, represented as a <code>±HHMM</code> offset from UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>+0000</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>The timeout configuration in seconds for a single task triggered by the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The variable object passed to the task triggered by the blueprint, where both keys and values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;k&quot;:&quot;v&quot;}</p>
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
             * <p>The concurrency control policy for event triggers. Valid values: <code>skip</code> and <code>queue</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The window length in seconds used to aggregate events after the first event enters the waiting state.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder debounceSeconds(Integer debounceSeconds) {
                this.debounceSeconds = debounceSeconds;
                return this;
            }

            /**
             * <p>The description of the event blueprint, which describes the execution content of the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Aggregates application error events and generates anomaly analysis</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the event blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Application alert analysis</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Indicates whether the event blueprint is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The unique identifier of the blueprint in the current long-term task.</p>
             * 
             * <strong>example:</strong>
             * <p>e1</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the Simple Log Service Logstore where the custom event source is located, paired with <code>project</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>test-logstore</p>
             */
            public Builder logstore(String logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * <p>The maximum number of event-triggered tasks allowed to run concurrently for the blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxConcurrency(Integer maxConcurrency) {
                this.maxConcurrency = maxConcurrency;
                return this;
            }

            /**
             * <p>The scheduling priority configuration when the blueprint triggers a task.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The name of the Simple Log Service project where the custom event source is located, paired with <code>logstore</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>test-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The execution instruction passed to the digital employee when the blueprint triggers a task.</p>
             * 
             * <strong>example:</strong>
             * <p>Analyzes aggregated application error events and provides troubleshooting clues</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The SPL filter statement executed before events enter the trigger log. It starts with <code>*</code> and can include filter conditions added through pipes.</p>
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
             * <p>The timeout configuration in seconds for the event blueprint. When triggered manually, it is used to check whether unfinished tasks exist within the specified time.</p>
             * 
             * <strong>example:</strong>
             * <p>600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The variable object passed to the task triggered by the blueprint, where both keys and values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            /**
             * <p>The name of the observability workspace associated with the event blueprint, returned with the blueprint if configured.</p>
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
             * <p>The list of saved calendar scheduling blueprints, which use RRULE to describe recurrence rules.</p>
             */
            public Builder calendar(java.util.List<Calendar> calendar) {
                this.calendar = calendar;
                return this;
            }

            /**
             * <p>The list of blueprints that are triggered on a schedule by using Cron expressions.</p>
             */
            public Builder cron(java.util.List<Cron> cron) {
                this.cron = cron;
                return this;
            }

            /**
             * <p>The list of blueprints triggered by logs or events within the workspace.</p>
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
             * <p>The reserved credit limit for the long-term task, echoed based on the saved configuration value.</p>
             * 
             * <strong>example:</strong>
             * <p>42</p>
             */
            public Builder credits(Integer credits) {
                this.credits = credits;
                return this;
            }

            /**
             * <p>The user-defined extended configuration object, where all values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;reportLanguage&quot;:&quot;zh-CN&quot;}</p>
             */
            public Builder customConfig(java.util.Map<String, ?> customConfig) {
                this.customConfig = customConfig;
                return this;
            }

            /**
             * <p>Specifies whether to enable a login-free sharing link for task report artifacts.</p>
             */
            public Builder enableShareToken(Boolean enableShareToken) {
                this.enableShareToken = enableShareToken;
                return this;
            }

            /**
             * <p>The model configuration, returned as a JSON string. When a model is specified, <code>provider</code> and <code>modelId</code> appear in pairs.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;temperature&quot;:0.3}</p>
             */
            public Builder modelConfig(String modelConfig) {
                this.modelConfig = modelConfig;
                return this;
            }

            /**
             * <p>The execution plan of the long-term task, returned as Markdown text.</p>
             * 
             * <strong>example:</strong>
             * <h1>Application health inspection plan</h1>
             * <ol>
             * <li>Query application error logs, request volumes, and response latencies from the past hour in the task workspace, and record services with anomalies.</li>
             * <li>Compare the anomalies with time series metrics from the same time period to organize the occurrence time, impact scope, and troubleshooting clues.</li>
             * <li>Summarize the inspection results, generate an inspection report, and send it to the configured notification recipients for this task</li>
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
             * <p>Reserved field. The IDs of voice notification recipients.</p>
             */
            public Builder call(java.util.List<String> call) {
                this.call = call;
                return this;
            }

            /**
             * <p>The IM connector notification targets.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C01EXAMPLE1&quot;,&quot;displayName&quot;:&quot;On-call notification group&quot;,&quot;targetType&quot;:&quot;group&quot;}]}</p>
             */
            public Builder connector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
                this.connector = connector;
                return this;
            }

            /**
             * <p>Reserved field. The IDs of CloudMonitor contact groups.</p>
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
             * <p>The IDs of CloudMonitor contacts configured with email addresses.</p>
             */
            public Builder email(java.util.List<String> email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The IDs of CloudMonitor Lark chatbots.</p>
             */
            public Builder feishu(java.util.List<String> feishu) {
                this.feishu = feishu;
                return this;
            }

            /**
             * <p>The list of CloudMonitor Slack bot IDs.</p>
             */
            public Builder slack(java.util.List<String> slack) {
                this.slack = slack;
                return this;
            }

            /**
             * <p>The IDs of CloudMonitor contacts configured with phone numbers.</p>
             */
            public Builder sms(java.util.List<String> sms) {
                this.sms = sms;
                return this;
            }

            /**
             * <p>The IDs of CloudMonitor custom webhook objects.</p>
             */
            public Builder webhook(java.util.List<String> webhook) {
                this.webhook = webhook;
                return this;
            }

            /**
             * <p>The list of CloudMonitor WeCom bot IDs.</p>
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
             * <p>The HIL IM notification channels.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C02EXAMPLE2&quot;,&quot;displayName&quot;:&quot;On-call confirmation group&quot;,&quot;targetType&quot;:&quot;group&quot;}]}</p>
             */
            public Builder hilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
                this.hilChannels = hilChannels;
                return this;
            }

            /**
             * <p>The ID of the region associated with the notification policy, paired with <code>workspace</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The name of the observability workspace associated with the notification policy, paired with <code>region</code>.</p>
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
