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
 * {@link CreateMissionRequest} extends {@link RequestModel}
 *
 * <p>CreateMissionRequest</p>
 */
public class CreateMissionRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("blueprint")
    private Blueprint blueprint;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configuration")
    private Configuration configuration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 512)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String digitalEmployeeName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(maxLength = 512)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("notification")
    private Notification notification;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("notificationPolicy")
    private NotificationPolicy notificationPolicy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("variables")
    private java.util.Map<String, ?> variables;

    private CreateMissionRequest(Builder builder) {
        super(builder);
        this.blueprint = builder.blueprint;
        this.configuration = builder.configuration;
        this.description = builder.description;
        this.digitalEmployeeName = builder.digitalEmployeeName;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.notification = builder.notification;
        this.notificationPolicy = builder.notificationPolicy;
        this.variables = builder.variables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMissionRequest create() {
        return builder().build();
    }

@Override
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
     * @return variables
     */
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static final class Builder extends Request.Builder<CreateMissionRequest, Builder> {
        private Blueprint blueprint; 
        private Configuration configuration; 
        private String description; 
        private String digitalEmployeeName; 
        private String displayName; 
        private Boolean enabled; 
        private String name; 
        private Notification notification; 
        private NotificationPolicy notificationPolicy; 
        private java.util.Map<String, ?> variables; 

        private Builder() {
            super();
        } 

        private Builder(CreateMissionRequest request) {
            super(request);
            this.blueprint = request.blueprint;
            this.configuration = request.configuration;
            this.description = request.description;
            this.digitalEmployeeName = request.digitalEmployeeName;
            this.displayName = request.displayName;
            this.enabled = request.enabled;
            this.name = request.name;
            this.notification = request.notification;
            this.notificationPolicy = request.notificationPolicy;
            this.variables = request.variables;
        } 

        /**
         * <p>The execution blueprint of the long-term mission. You can configure Cron schedules or event triggers. Omit the calendar schedule configuration or pass an empty list.</p>
         */
        public Builder blueprint(Blueprint blueprint) {
            this.putBodyParameter("blueprint", blueprint);
            this.blueprint = blueprint;
            return this;
        }

        /**
         * <p>The runtime configuration of the long-term mission, including the execution plan, model parameters, and custom configurations.</p>
         */
        public Builder configuration(Configuration configuration) {
            this.putBodyParameter("configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The description of the long-term mission.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks the service error rate daily and summarizes exceptions</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the digital employee responsible for executing the long-term mission. The system verifies that the digital employee is in an available state during creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-employee</p>
         */
        public Builder digitalEmployeeName(String digitalEmployeeName) {
            this.putBodyParameter("digitalEmployeeName", digitalEmployeeName);
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }

        /**
         * <p>The display name of the long-term mission in the user interface.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily service inspection</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The enabled status of the long-term task. When using an event-triggered blueprint, the task in the creation request must be enabled.</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putBodyParameter("enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The name of the long-term mission, used to identify the mission. It must start with a lowercase letter or a digit, and can contain lowercase letters, digits, hyphens, and underscores. Maximum length: 64 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-check</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The notification target configuration for a long-term task, including target identifiers for each channel and IM Connector receiving targets.</p>
         */
        public Builder notification(Notification notification) {
            this.putBodyParameter("notification", notification);
            this.notification = notification;
            return this;
        }

        /**
         * <p>The notification policy for the long-term task. You can associate it with the region of a workspace and set the recipients for human-in-the-loop notifications.</p>
         */
        public Builder notificationPolicy(NotificationPolicy notificationPolicy) {
            this.putBodyParameter("notificationPolicy", notificationPolicy);
            this.notificationPolicy = notificationPolicy;
            return this;
        }

        /**
         * <p>The custom key-value pairs at the long-term task level. Use a JSON object with string values. You can configure workspace or project to specify the observability context.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportFormat&quot;:&quot;summary&quot;,&quot;Message&quot;:&quot;api success&quot;,&quot;source&quot;:&quot;console&quot;}</p>
         */
        public Builder variables(java.util.Map<String, ?> variables) {
            this.putBodyParameter("variables", variables);
            this.variables = variables;
            return this;
        }

        @Override
        public CreateMissionRequest build() {
            return new CreateMissionRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
             * <p>The concurrent execution policy of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The trigger delay for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>The description of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarizes the error rate of core services daily</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>Calendar inspection</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The identifier of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>calendar-daily-check</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The scheduling priority of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The execution instruction intended for the digital employee upon a calendar trigger. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>Check the error logs of core services and summarize exceptions</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The recurrence rule expression for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>FREQ=DAILY</p>
             */
            public Builder rrule(String rrule) {
                this.rrule = rrule;
                return this;
            }

            /**
             * <p>The immediate trigger flag for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * <p>The time zone for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>+0800</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>The task timeout setting for the calendar blueprint, in seconds. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The task variables for the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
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
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
                this.id = model.id;
                this.priority = model.priority;
                this.prompt = model.prompt;
                this.runImmediately = model.runImmediately;
                this.timeZone = model.timeZone;
                this.timeoutSeconds = model.timeoutSeconds;
                this.variables = model.variables;
            } 

            /**
             * <p>The processing policy when the previous run is still executing upon a Cron trigger. skip indicates skipping the current run, and queue indicates queuing the current run.</p>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The Cron expression that controls the trigger time.</p>
             * 
             * <strong>example:</strong>
             * <p>0 9 * * *</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>The additional waiting time from the scheduled trigger time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>The description of the Cron blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Checks the service error rate on a daily schedule</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the Cron blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily scheduled inspection</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The unique identifier of the Cron blueprint in the current mission.</p>
             * 
             * <strong>example:</strong>
             * <p>daily-cron</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The scheduling priority of the Cron task.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The execution instruction passed to the digital employee after the scheduled trigger.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize service errors from the past day and highlight abnormal trends</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>Specifies whether the Cron schedule requests an immediate execution.</p>
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * <p>The UTC offset used to interpret the Cron expression, in the format of ±HHMM.</p>
             * 
             * <strong>example:</strong>
             * <p>+0800</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>The execution timeout setting for a single Cron task, in seconds. Valid values: 60 to 7200.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The custom key-value pairs passed to the Cron blueprint task. Use a JSON object with string values.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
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
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
             * <p>The concurrency control policy for event triggers. skip indicates skipping the current trigger when maxConcurrency is reached.</p>
             * 
             * <strong>example:</strong>
             * <p>skip</p>
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * <p>The waiting time to aggregate subsequent events after the first event enters the pending state, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder debounceSeconds(Integer debounceSeconds) {
                this.debounceSeconds = debounceSeconds;
                return this;
            }

            /**
             * <p>The description of the event blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarizes service exceptions when error logs are received</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name of the event blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>Error log analysis</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The unique identifier of the event blueprint in the current mission.</p>
             * 
             * <strong>example:</strong>
             * <p>error-event</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the Simple Log Service Logstore that serves as the event source. Specify this parameter together with project.</p>
             * 
             * <strong>example:</strong>
             * <p>test-logstore</p>
             */
            public Builder logstore(String logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * <p>The maximum number of tasks allowed to execute concurrently for the same event blueprint.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxConcurrency(Integer maxConcurrency) {
                this.maxConcurrency = maxConcurrency;
                return this;
            }

            /**
             * <p>The scheduling priority of the event task.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The name of the Simple Log Service project to which the event source logstore belongs. Specify this parameter together with logstore.</p>
             * 
             * <strong>example:</strong>
             * <p>test-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The execution instruction passed to the digital employee after the event is triggered.</p>
             * 
             * <strong>example:</strong>
             * <p>Analyze the received error logs and provide an exception summary</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The SPL filter expression executed before event forwarding. It must start with an asterisk (*), and you can use pipes to add filter conditions. If left empty, all events are forwarded.</p>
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
             * <p>The task execution timeout setting, in seconds. Valid values: 60 to 7200. For manual triggers, this value is used to calculate the time window for checking incomplete tasks.</p>
             * 
             * <strong>example:</strong>
             * <p>600</p>
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>The custom key-value pairs passed to the event blueprint task. Use a JSON object with string values.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            /**
             * <p>The name of the observability workspace for the event source. If project and logstore are not specified, provide workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>ws</p>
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
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
             * <p>The reserved list of calendar schedule blueprints. When creating a mission, omit this field or pass an empty list. Non-empty lists will be rejected. Sub-field examples are provided to demonstrate the format of the reserved model.</p>
             */
            public Builder calendar(java.util.List<Calendar> calendar) {
                this.calendar = calendar;
                return this;
            }

            /**
             * <p>The list of execution blueprints triggered by Cron expressions.</p>
             */
            public Builder cron(java.util.List<Cron> cron) {
                this.cron = cron;
                return this;
            }

            /**
             * <p>The list of execution blueprints triggered by events from an observability workspace or logstore.</p>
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
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
             * <p>The reserved credit quota configuration. The entered integer will be saved.</p>
             * 
             * <strong>example:</strong>
             * <p>99</p>
             */
            public Builder credits(Integer credits) {
                this.credits = credits;
                return this;
            }

            /**
             * <p>The user-defined runtime configuration. Pass a JSON object with string values. The system saves the configuration content.</p>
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
             * <p>The JSON string for model configuration. When specifying a model, provide both provider and modelId. Alternatively, you can provide only inference parameters such as temperature.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;temperature&quot;:0.3}</p>
             */
            public Builder modelConfig(String modelConfig) {
                this.modelConfig = modelConfig;
                return this;
            }

            /**
             * <p>The plan description that guides task execution. Markdown is supported. If not empty, provide 256 to 40,960 bytes.</p>
             * 
             * <strong>example:</strong>
             * <h1>Daily inspection plan</h1>
             * <ol>
             * <li>Summarize the error rate, request latency, and availability of core services over the past day, and list the time periods when exceptions occurred by service.</li>
             * <li>Verify the impact scope of exceptions based on monitoring trends and corresponding logs, and record confirmed phenomena and information that requires further investigation.</li>
             * <li>Compile the inspection summary, write the findings, involved services, and subsequent investigation items into the report, and send the summary through the configured notification channels</li>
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
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
             * <p>The list of voice notification targets. Omit this configuration when creating a task.</p>
             */
            public Builder call(java.util.List<String> call) {
                this.call = call;
                return this;
            }

            /**
             * <p>The IM Connector notification targets.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;U0DEMO001&quot;,&quot;targetType&quot;:&quot;user&quot;}]}</p>
             */
            public Builder connector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
                this.connector = connector;
                return this;
            }

            /**
             * <p>The list of contact group notification targets. Omit this configuration when creating a task.</p>
             */
            public Builder contactGroup(java.util.List<String> contactGroup) {
                this.contactGroup = contactGroup;
                return this;
            }

            /**
             * <p>The list of notification targets for the DingTalk channel.</p>
             */
            public Builder dingtalk(java.util.List<String> dingtalk) {
                this.dingtalk = dingtalk;
                return this;
            }

            /**
             * <p>The list of notification targets for the email channel.</p>
             */
            public Builder email(java.util.List<String> email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The list of notification targets for the Lark channel.</p>
             */
            public Builder feishu(java.util.List<String> feishu) {
                this.feishu = feishu;
                return this;
            }

            /**
             * <p>The list of notification targets for the Slack channel.</p>
             */
            public Builder slack(java.util.List<String> slack) {
                this.slack = slack;
                return this;
            }

            /**
             * <p>The list of notification targets for the text message channel.</p>
             */
            public Builder sms(java.util.List<String> sms) {
                this.sms = sms;
                return this;
            }

            /**
             * <p>The list of notification targets for the webhook channel.</p>
             */
            public Builder webhook(java.util.List<String> webhook) {
                this.webhook = webhook;
                return this;
            }

            /**
             * <p>The list of notification targets for the WeCom channel.</p>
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
     * {@link CreateMissionRequest} extends {@link TeaModel}
     *
     * <p>CreateMissionRequest</p>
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
             * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;U0DEMO001&quot;,&quot;targetType&quot;:&quot;user&quot;}]}</p>
             */
            public Builder hilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
                this.hilChannels = hilChannels;
                return this;
            }

            /**
             * <p>The region ID associated with the notification policy. This must be specified when configuring a workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The name of the observability workspace associated with the notification policy. This must be specified when configuring a region.</p>
             * 
             * <strong>example:</strong>
             * <p>test_workspace</p>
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
