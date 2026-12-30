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
 * {@link GetAddonMetricsResponseBody} extends {@link TeaModel}
 *
 * <p>GetAddonMetricsResponseBody</p>
 */
public class GetAddonMetricsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("groups")
    private java.util.List<Groups> groups;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetAddonMetricsResponseBody(Builder builder) {
        this.groups = builder.groups;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAddonMetricsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groups
     */
    public java.util.List<Groups> getGroups() {
        return this.groups;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Groups> groups; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAddonMetricsResponseBody model) {
            this.groups = model.groups;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of metric groups for the add-on.</p>
         */
        public Builder groups(java.util.List<Groups> groups) {
            this.groups = groups;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAddonMetricsResponseBody build() {
            return new GetAddonMetricsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAddonMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>GetAddonMetricsResponseBody</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        private Labels(Builder builder) {
            this.description = builder.description;
            this.key = builder.key;
            this.source = builder.source;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        public static final class Builder {
            private String description; 
            private String key; 
            private String source; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.description = model.description;
                this.key = model.key;
                this.source = model.source;
            } 

            /**
             * <p>The description of the group label.</p>
             * 
             * <strong>example:</strong>
             * <p>Application ID</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The key of the group label.</p>
             * 
             * <strong>example:</strong>
             * <p>appId</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The source identifier of the group label. This field is returned when the source value is not empty and is omitted when the value is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>console</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAddonMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>GetAddonMetricsResponseBody</p>
     */
    public static class MetricsLabels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        private MetricsLabels(Builder builder) {
            this.description = builder.description;
            this.key = builder.key;
            this.source = builder.source;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetricsLabels create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        public static final class Builder {
            private String description; 
            private String key; 
            private String source; 

            private Builder() {
            } 

            private Builder(MetricsLabels model) {
                this.description = model.description;
                this.key = model.key;
                this.source = model.source;
            } 

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Application ID</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The key of the metric label.</p>
             * 
             * <strong>example:</strong>
             * <p>appId</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The business source.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            public MetricsLabels build() {
                return new MetricsLabels(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAddonMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>GetAddonMetricsResponseBody</p>
     */
    public static class Metrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.List<MetricsLabels> labels;

        @com.aliyun.core.annotation.NameInMap("metric")
        private String metric;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        private Metrics(Builder builder) {
            this.description = builder.description;
            this.labels = builder.labels;
            this.metric = builder.metric;
            this.type = builder.type;
            this.unit = builder.unit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metrics create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return labels
         */
        public java.util.List<MetricsLabels> getLabels() {
            return this.labels;
        }

        /**
         * @return metric
         */
        public String getMetric() {
            return this.metric;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        public static final class Builder {
            private String description; 
            private java.util.List<MetricsLabels> labels; 
            private String metric; 
            private String type; 
            private String unit; 

            private Builder() {
            } 

            private Builder(Metrics model) {
                this.description = model.description;
                this.labels = model.labels;
                this.metric = model.metric;
                this.type = model.type;
                this.unit = model.unit;
            } 

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Task execution duration</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of label definitions for the metric.</p>
             */
            public Builder labels(java.util.List<MetricsLabels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>job_cost_time</p>
             */
            public Builder metric(String metric) {
                this.metric = metric;
                return this;
            }

            /**
             * <p>The metric type, such as <code>Counter</code> or <code>Gauge</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>Gauge</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The unit.</p>
             * 
             * <strong>example:</strong>
             * <p>s</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            public Metrics build() {
                return new Metrics(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAddonMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>GetAddonMetricsResponseBody</p>
     */
    public static class Groups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("group")
        private String group;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.List<Labels> labels;

        @com.aliyun.core.annotation.NameInMap("metrics")
        private java.util.List<Metrics> metrics;

        private Groups(Builder builder) {
            this.group = builder.group;
            this.labels = builder.labels;
            this.metrics = builder.metrics;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Groups create() {
            return builder().build();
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
        public java.util.List<Labels> getLabels() {
            return this.labels;
        }

        /**
         * @return metrics
         */
        public java.util.List<Metrics> getMetrics() {
            return this.metrics;
        }

        public static final class Builder {
            private String group; 
            private java.util.List<Labels> labels; 
            private java.util.List<Metrics> metrics; 

            private Builder() {
            } 

            private Builder(Groups model) {
                this.group = model.group;
                this.labels = model.labels;
                this.metrics = model.metrics;
            } 

            /**
             * <p>The name of the metric group.</p>
             * 
             * <strong>example:</strong>
             * <p>app_overview</p>
             */
            public Builder group(String group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The list of label definitions for the metric group.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The list of metrics in the group.</p>
             */
            public Builder metrics(java.util.List<Metrics> metrics) {
                this.metrics = metrics;
                return this;
            }

            public Groups build() {
                return new Groups(this);
            } 

        } 

    }
}
