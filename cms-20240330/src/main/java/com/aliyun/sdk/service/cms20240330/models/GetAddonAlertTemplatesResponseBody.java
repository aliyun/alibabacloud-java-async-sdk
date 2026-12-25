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
 * {@link GetAddonAlertTemplatesResponseBody} extends {@link TeaModel}
 *
 * <p>GetAddonAlertTemplatesResponseBody</p>
 */
public class GetAddonAlertTemplatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("rules")
    private java.util.List<Rules> rules;

    private GetAddonAlertTemplatesResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.rules = builder.rules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAddonAlertTemplatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rules
     */
    public java.util.List<Rules> getRules() {
        return this.rules;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Rules> rules; 

        private Builder() {
        } 

        private Builder(GetAddonAlertTemplatesResponseBody model) {
            this.requestId = model.requestId;
            this.rules = model.rules;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>7B8C9281-2EF4-4E5C-91A3-6CA31415A8F0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of add-on alert rule templates. Each element corresponds to an alert rule.</p>
         */
        public Builder rules(java.util.List<Rules> rules) {
            this.rules = rules;
            return this;
        }

        public GetAddonAlertTemplatesResponseBody build() {
            return new GetAddonAlertTemplatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAddonAlertTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>GetAddonAlertTemplatesResponseBody</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("annotations")
        private java.util.Map<String, String> annotations;

        @com.aliyun.core.annotation.NameInMap("duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("group")
        private String group;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("promQL")
        private String promQL;

        private Rules(Builder builder) {
            this.annotations = builder.annotations;
            this.duration = builder.duration;
            this.group = builder.group;
            this.labels = builder.labels;
            this.level = builder.level;
            this.message = builder.message;
            this.name = builder.name;
            this.promQL = builder.promQL;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rules create() {
            return builder().build();
        }

        /**
         * @return annotations
         */
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return group
         */
        public String getGroup() {
            return this.group;
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return promQL
         */
        public String getPromQL() {
            return this.promQL;
        }

        public static final class Builder {
            private java.util.Map<String, String> annotations; 
            private String duration; 
            private String group; 
            private java.util.Map<String, String> labels; 
            private String level; 
            private String message; 
            private String name; 
            private String promQL; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.annotations = model.annotations;
                this.duration = model.duration;
                this.group = model.group;
                this.labels = model.labels;
                this.level = model.level;
                this.message = model.message;
                this.name = model.name;
                this.promQL = model.promQL;
            } 

            /**
             * <p>The annotations of the alert rule. Both keys and values are strings, which are used to supplement information such as alert descriptions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;summary&quot;:&quot;Scrape target unreachable&quot;}</p>
             */
            public Builder annotations(java.util.Map<String, String> annotations) {
                this.annotations = annotations;
                return this;
            }

            /**
             * <p>The duration for which the alert condition must be continuously met.</p>
             * 
             * <strong>example:</strong>
             * <p>5m</p>
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The name of the group to which the alert rule belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>infra_targets</p>
             */
            public Builder group(String group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The labels of the alert rule. Both keys and values are strings, which can be used to filter rules.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;team&quot;:&quot;platform&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The severity level of the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>P4</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The message content in the alert rule template.</p>
             * 
             * <strong>example:</strong>
             * <p>Scrape target unreachable for 5 consecutive minutes</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The name of the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>InstanceDown</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The PromQL expression used to determine whether the alert condition is met.</p>
             * 
             * <strong>example:</strong>
             * <p>up == 0</p>
             */
            public Builder promQL(String promQL) {
                this.promQL = promQL;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
}
