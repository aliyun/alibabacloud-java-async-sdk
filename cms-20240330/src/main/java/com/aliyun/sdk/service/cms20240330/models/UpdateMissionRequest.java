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
 * {@link UpdateMissionRequest} extends {@link RequestModel}
 *
 * <p>UpdateMissionRequest</p>
 */
public class UpdateMissionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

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
    @com.aliyun.core.annotation.NameInMap("notification")
    private Notification notification;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("notificationPolicy")
    private NotificationPolicy notificationPolicy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("variables")
    private java.util.Map<String, ?> variables;

    private UpdateMissionRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.blueprint = builder.blueprint;
        this.configuration = builder.configuration;
        this.description = builder.description;
        this.digitalEmployeeName = builder.digitalEmployeeName;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.notification = builder.notification;
        this.notificationPolicy = builder.notificationPolicy;
        this.variables = builder.variables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMissionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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

    public static final class Builder extends Request.Builder<UpdateMissionRequest, Builder> {
        private String name; 
        private Blueprint blueprint; 
        private Configuration configuration; 
        private String description; 
        private String digitalEmployeeName; 
        private String displayName; 
        private Boolean enabled; 
        private Notification notification; 
        private NotificationPolicy notificationPolicy; 
        private java.util.Map<String, ?> variables; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMissionRequest request) {
            super(request);
            this.name = request.name;
            this.blueprint = request.blueprint;
            this.configuration = request.configuration;
            this.description = request.description;
            this.digitalEmployeeName = request.digitalEmployeeName;
            this.displayName = request.displayName;
            this.enabled = request.enabled;
            this.notification = request.notification;
            this.notificationPolicy = request.notificationPolicy;
            this.variables = request.variables;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>obs-mission</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * blueprint.
         */
        public Builder blueprint(Blueprint blueprint) {
            this.putBodyParameter("blueprint", blueprint);
            this.blueprint = blueprint;
            return this;
        }

        /**
         * configuration.
         */
        public Builder configuration(Configuration configuration) {
            this.putBodyParameter("configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * description.
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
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
         * displayName.
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * enabled.
         */
        public Builder enabled(Boolean enabled) {
            this.putBodyParameter("enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * notification.
         */
        public Builder notification(Notification notification) {
            this.putBodyParameter("notification", notification);
            this.notification = notification;
            return this;
        }

        /**
         * notificationPolicy.
         */
        public Builder notificationPolicy(NotificationPolicy notificationPolicy) {
            this.putBodyParameter("notificationPolicy", notificationPolicy);
            this.notificationPolicy = notificationPolicy;
            return this;
        }

        /**
         * variables.
         */
        public Builder variables(java.util.Map<String, ?> variables) {
            this.putBodyParameter("variables", variables);
            this.variables = variables;
            return this;
        }

        @Override
        public UpdateMissionRequest build() {
            return new UpdateMissionRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * concurrencyPolicy.
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * delay.
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * displayName.
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * id.
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * prompt.
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * rrule.
             */
            public Builder rrule(String rrule) {
                this.rrule = rrule;
                return this;
            }

            /**
             * runImmediately.
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * timeZone.
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * timeoutSeconds.
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * variables.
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
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * concurrencyPolicy.
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * cronExpression.
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * delay.
             */
            public Builder delay(Integer delay) {
                this.delay = delay;
                return this;
            }

            /**
             * description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * displayName.
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * id.
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * prompt.
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * runImmediately.
             */
            public Builder runImmediately(Boolean runImmediately) {
                this.runImmediately = runImmediately;
                return this;
            }

            /**
             * timeZone.
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * timeoutSeconds.
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * variables.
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
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * concurrencyPolicy.
             */
            public Builder concurrencyPolicy(String concurrencyPolicy) {
                this.concurrencyPolicy = concurrencyPolicy;
                return this;
            }

            /**
             * debounceSeconds.
             */
            public Builder debounceSeconds(Integer debounceSeconds) {
                this.debounceSeconds = debounceSeconds;
                return this;
            }

            /**
             * description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * displayName.
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * id.
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * logstore.
             */
            public Builder logstore(String logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * maxConcurrency.
             */
            public Builder maxConcurrency(Integer maxConcurrency) {
                this.maxConcurrency = maxConcurrency;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * project.
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * prompt.
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * spl.
             */
            public Builder spl(String spl) {
                this.spl = spl;
                return this;
            }

            /**
             * timeoutSeconds.
             */
            public Builder timeoutSeconds(Integer timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * variables.
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            /**
             * workspace.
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
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * calendar.
             */
            public Builder calendar(java.util.List<Calendar> calendar) {
                this.calendar = calendar;
                return this;
            }

            /**
             * cron.
             */
            public Builder cron(java.util.List<Cron> cron) {
                this.cron = cron;
                return this;
            }

            /**
             * event.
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
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * credits.
             */
            public Builder credits(Integer credits) {
                this.credits = credits;
                return this;
            }

            /**
             * customConfig.
             */
            public Builder customConfig(java.util.Map<String, ?> customConfig) {
                this.customConfig = customConfig;
                return this;
            }

            /**
             * enableShareToken.
             */
            public Builder enableShareToken(Boolean enableShareToken) {
                this.enableShareToken = enableShareToken;
                return this;
            }

            /**
             * modelConfig.
             */
            public Builder modelConfig(String modelConfig) {
                this.modelConfig = modelConfig;
                return this;
            }

            /**
             * plan.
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
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * call.
             */
            public Builder call(java.util.List<String> call) {
                this.call = call;
                return this;
            }

            /**
             * <p>按小写 provider 分组的 IM 接收目标；键为 provider（如 dingtalk、slack、wecom、msteams），不是 Connector 名称。配置目标本身不触发任务结束自动群发。</p>
             */
            public Builder connector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
                this.connector = connector;
                return this;
            }

            /**
             * contactGroup.
             */
            public Builder contactGroup(java.util.List<String> contactGroup) {
                this.contactGroup = contactGroup;
                return this;
            }

            /**
             * dingtalk.
             */
            public Builder dingtalk(java.util.List<String> dingtalk) {
                this.dingtalk = dingtalk;
                return this;
            }

            /**
             * email.
             */
            public Builder email(java.util.List<String> email) {
                this.email = email;
                return this;
            }

            /**
             * feishu.
             */
            public Builder feishu(java.util.List<String> feishu) {
                this.feishu = feishu;
                return this;
            }

            /**
             * slack.
             */
            public Builder slack(java.util.List<String> slack) {
                this.slack = slack;
                return this;
            }

            /**
             * sms.
             */
            public Builder sms(java.util.List<String> sms) {
                this.sms = sms;
                return this;
            }

            /**
             * webhook.
             */
            public Builder webhook(java.util.List<String> webhook) {
                this.webhook = webhook;
                return this;
            }

            /**
             * wechat.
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
     * {@link UpdateMissionRequest} extends {@link TeaModel}
     *
     * <p>UpdateMissionRequest</p>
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
             * <p>按小写 provider 分组的 HIL 卡片接收目标；键为 provider（如 dingtalk、slack、wecom、msteams），不是 Connector 名称。未配置时不转发 HIL 卡片。</p>
             */
            public Builder hilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
                this.hilChannels = hilChannels;
                return this;
            }

            /**
             * region.
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * workspace.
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
