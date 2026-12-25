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
 * {@link SyncAlertRulesByGroupRequest} extends {@link RequestModel}
 *
 * <p>SyncAlertRulesByGroupRequest</p>
 */
public class SyncAlertRulesByGroupRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("bizSource")
    private String bizSource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("datasource")
    private AlertRuleDataSource datasource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("group")
    @com.aliyun.core.annotation.Validation(required = true)
    private String group;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("rules")
    private java.util.List<Rules> rules;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private SyncAlertRulesByGroupRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizSource = builder.bizSource;
        this.datasource = builder.datasource;
        this.group = builder.group;
        this.rules = builder.rules;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SyncAlertRulesByGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizSource
     */
    public String getBizSource() {
        return this.bizSource;
    }

    /**
     * @return datasource
     */
    public AlertRuleDataSource getDatasource() {
        return this.datasource;
    }

    /**
     * @return group
     */
    public String getGroup() {
        return this.group;
    }

    /**
     * @return rules
     */
    public java.util.List<Rules> getRules() {
        return this.rules;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<SyncAlertRulesByGroupRequest, Builder> {
        private String regionId; 
        private String bizSource; 
        private AlertRuleDataSource datasource; 
        private String group; 
        private java.util.List<Rules> rules; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(SyncAlertRulesByGroupRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizSource = request.bizSource;
            this.datasource = request.datasource;
            this.group = request.group;
            this.rules = request.rules;
            this.workspace = request.workspace;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The business source (monitoring type), which serves as the identifier for the business source of the rule. This value is consistent with the app code in CloudMonitor 2.0. If you do not specify this parameter, the system attempts to obtain the value from labels._cms_app_name.</p>
         * 
         * <strong>example:</strong>
         * <p>managed_service_for_prometheus</p>
         */
        public Builder bizSource(String bizSource) {
            this.putBodyParameter("bizSource", bizSource);
            this.bizSource = bizSource;
            return this;
        }

        /**
         * <p>The shared datasource config for the rules. Rules in the list often share the same data source. In this case, you can specify the datasource config in the top-level datasource field instead of specifying it in individual rules. This parameter is of the object type. For more information about each field, see the descriptions of the datasource.* fields.</p>
         */
        public Builder datasource(AlertRuleDataSource datasource) {
            this.putBodyParameter("datasource", datasource);
            this.datasource = datasource;
            return this;
        }

        /**
         * <p>The group to which the rules belong. A group is the minimum unit for batch rule synchronization. Within the same group under the same user ID, the display name of an alert rule must be unique. The API uses the combination of the user ID, group, and rule display name to determine whether each rule provided in the rules parameter should be created, updated, or deleted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-cpu</p>
         */
        public Builder group(String group) {
            this.putBodyParameter("group", group);
            this.group = group;
            return this;
        }

        /**
         * <p>The list of alert rule objects for the batch synchronization operation. These alert rules must belong to the same group. The API compares all existing rules in the group with the rules provided in the list to ensure that the rule configurations in the group under the user ID are synchronized with the provided rules after the API call:</p>
         * <ul>
         * <li>Create: If a rule exists in the provided list but not in the database, the rule is created.</li>
         * <li>Update: If a rule exists in both the provided list and the database, the rule is updated.</li>
         * <li>Delete: If a rule does not exist in the provided list but exists in the database, the rule is deleted.
         * The preceding operations use the combination of the user ID, group, and rule display name as the unique identifier of the rule.
         * The rules parameter is a list of objects. For more information about the detailed attributes of the rule objects, see the descriptions of the rule.* fields.
         * A single group can contain up to 50 rules.</li>
         * </ul>
         */
        public Builder rules(java.util.List<Rules> rules) {
            this.putBodyParameter("rules", rules);
            this.rules = rules;
            return this;
        }

        /**
         * <p>The ID of the workspace to which the rules belong. If you do not specify this parameter, the default workspace is used. The default workspace is named in the format of default-cms-userId-regionId.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-ap-southeast-1</p>
         */
        public Builder workspace(String workspace) {
            this.putBodyParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public SyncAlertRulesByGroupRequest build() {
            return new SyncAlertRulesByGroupRequest(this);
        } 

    } 

    /**
     * 
     * {@link SyncAlertRulesByGroupRequest} extends {@link TeaModel}
     *
     * <p>SyncAlertRulesByGroupRequest</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("annotations")
        private java.util.Map<String, String> annotations;

        @com.aliyun.core.annotation.NameInMap("condition")
        private AlertRuleCondition condition;

        @com.aliyun.core.annotation.NameInMap("datasource")
        private AlertRuleDataSource datasource;

        @com.aliyun.core.annotation.NameInMap("displayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Long interval;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("query")
        @com.aliyun.core.annotation.Validation(required = true)
        private AlertRuleQuery query;

        @com.aliyun.core.annotation.NameInMap("send")
        private AlertRuleSend send;

        private Rules(Builder builder) {
            this.annotations = builder.annotations;
            this.condition = builder.condition;
            this.datasource = builder.datasource;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.interval = builder.interval;
            this.labels = builder.labels;
            this.level = builder.level;
            this.message = builder.message;
            this.query = builder.query;
            this.send = builder.send;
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
         * @return condition
         */
        public AlertRuleCondition getCondition() {
            return this.condition;
        }

        /**
         * @return datasource
         */
        public AlertRuleDataSource getDatasource() {
            return this.datasource;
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
         * @return interval
         */
        public Long getInterval() {
            return this.interval;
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
         * @return query
         */
        public AlertRuleQuery getQuery() {
            return this.query;
        }

        /**
         * @return send
         */
        public AlertRuleSend getSend() {
            return this.send;
        }

        public static final class Builder {
            private java.util.Map<String, String> annotations; 
            private AlertRuleCondition condition; 
            private AlertRuleDataSource datasource; 
            private String displayName; 
            private Boolean enabled; 
            private Long interval; 
            private java.util.Map<String, String> labels; 
            private String level; 
            private String message; 
            private AlertRuleQuery query; 
            private AlertRuleSend send; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.annotations = model.annotations;
                this.condition = model.condition;
                this.datasource = model.datasource;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.interval = model.interval;
                this.labels = model.labels;
                this.level = model.level;
                this.message = model.message;
                this.query = model.query;
                this.send = model.send;
            } 

            /**
             * <p>The annotations of the rule. The key is the annotation key, and the value is the annotation value.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;description&quot;:&quot;CPU usage remains high&quot;}</p>
             */
            public Builder annotations(java.util.Map<String, String> annotations) {
                this.annotations = annotations;
                return this;
            }

            /**
             * <p>The alert trigger condition for the rule.</p>
             */
            public Builder condition(AlertRuleCondition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * <p>The datasource config for the rule. If no specific data source is configured for the rule, the shared data source provided in the request body is used.</p>
             */
            public Builder datasource(AlertRuleDataSource datasource) {
                this.datasource = datasource;
                return this;
            }

            /**
             * <p>The display name of the alert rule. This name is used to match existing rules in the same group during synchronization.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cpu-usage-high</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Specifies whether to enable the alert rule. A value of <code>true</code> indicates that the rule is enabled. A value of <code>false</code> indicates that the rule is disabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The alert check interval. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder interval(Long interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The labels of the rule. The key is the label key, and the value is the label value. You can use labels to filter the rule list when you query rules.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The severity level of the alert. Common values include <code>CRITICAL</code>, <code>ERROR</code>, <code>WARNING</code>, and <code>INFO</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>WARNING</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The alert message that is sent when the alert rule is triggered.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU usage remains high</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The query configuration for the rule. This configuration is used to obtain the data required to determine whether to trigger the alert.</p>
             * <p>This parameter is required.</p>
             */
            public Builder query(AlertRuleQuery query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The alert notification configuration for the rule.</p>
             */
            public Builder send(AlertRuleSend send) {
                this.send = send;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
}
