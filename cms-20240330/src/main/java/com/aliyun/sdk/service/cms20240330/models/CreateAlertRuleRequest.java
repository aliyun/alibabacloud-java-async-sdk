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
 * {@link CreateAlertRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateAlertRuleRequest</p>
 */
public class CreateAlertRuleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("annotations")
    private java.util.Map<String, String> annotations;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("bizSource")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizSource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("condition")
    private AlertRuleCondition condition;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("datasource")
    @com.aliyun.core.annotation.Validation(required = true)
    private AlertRuleDataSource datasource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("interval")
    private Long interval;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("labels")
    private java.util.Map<String, String> labels;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("level")
    private String level;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("query")
    @com.aliyun.core.annotation.Validation(required = true)
    private AlertRuleQuery query;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("send")
    private AlertRuleSend send;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("observeResourceInstanceId")
    private String observeResourceInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("observeResourceType")
    private String observeResourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partitionKey")
    private String partitionKey;

    private CreateAlertRuleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.annotations = builder.annotations;
        this.bizSource = builder.bizSource;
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
        this.workspace = builder.workspace;
        this.observeResourceInstanceId = builder.observeResourceInstanceId;
        this.observeResourceType = builder.observeResourceType;
        this.partitionKey = builder.partitionKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAlertRuleRequest create() {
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
     * @return annotations
     */
    public java.util.Map<String, String> getAnnotations() {
        return this.annotations;
    }

    /**
     * @return bizSource
     */
    public String getBizSource() {
        return this.bizSource;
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

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return observeResourceInstanceId
     */
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    /**
     * @return observeResourceType
     */
    public String getObserveResourceType() {
        return this.observeResourceType;
    }

    /**
     * @return partitionKey
     */
    public String getPartitionKey() {
        return this.partitionKey;
    }

    public static final class Builder extends Request.Builder<CreateAlertRuleRequest, Builder> {
        private String regionId; 
        private java.util.Map<String, String> annotations; 
        private String bizSource; 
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
        private String workspace; 
        private String observeResourceInstanceId; 
        private String observeResourceType; 
        private String partitionKey; 

        private Builder() {
            super();
        } 

        private Builder(CreateAlertRuleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.annotations = request.annotations;
            this.bizSource = request.bizSource;
            this.condition = request.condition;
            this.datasource = request.datasource;
            this.displayName = request.displayName;
            this.enabled = request.enabled;
            this.interval = request.interval;
            this.labels = request.labels;
            this.level = request.level;
            this.message = request.message;
            this.query = request.query;
            this.send = request.send;
            this.workspace = request.workspace;
            this.observeResourceInstanceId = request.observeResourceInstanceId;
            this.observeResourceType = request.observeResourceType;
            this.partitionKey = request.partitionKey;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The annotations of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;description&quot;:&quot;High CPU usage&quot;}</p>
         */
        public Builder annotations(java.util.Map<String, String> annotations) {
            this.putBodyParameter("annotations", annotations);
            this.annotations = annotations;
            return this;
        }

        /**
         * <p>The business source (monitoring type) and the business source identifier of the rule.</p>
         * <p>This parameter is required.</p>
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
         * <p>The condition of the alert rule.</p>
         */
        public Builder condition(AlertRuleCondition condition) {
            this.putBodyParameter("condition", condition);
            this.condition = condition;
            return this;
        }

        /**
         * <p>The datasource config of the alert rule.</p>
         * <p>This parameter is required.</p>
         */
        public Builder datasource(AlertRuleDataSource datasource) {
            this.putBodyParameter("datasource", datasource);
            this.datasource = datasource;
            return this;
        }

        /**
         * <p>The display name of the alert rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Pod CrashLooping exception in the cluster</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>Specifies whether the alert rule is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putBodyParameter("enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The check interval of the alert rule. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder interval(Long interval) {
            this.putBodyParameter("interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The labels of the alert rule. Active labels can be used for filtered query of rules or alert events generated by the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;production&quot;}</p>
         */
        public Builder labels(java.util.Map<String, String> labels) {
            this.putBodyParameter("labels", labels);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The alert level.</p>
         * 
         * <strong>example:</strong>
         * <p>INFO</p>
         */
        public Builder level(String level) {
            this.putBodyParameter("level", level);
            this.level = level;
            return this;
        }

        /**
         * <p>The content of the notification message for the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>The number of zombie child processes of the process {{$tags.comm}} (username: {{$tags.user}}, PID: {{$tags.pid}}) running on the instance {{$tags.instanceId}} is greater than 128. Current value: {{ printf &quot;%.0f&quot; $value }}</p>
         */
        public Builder message(String message) {
            this.putBodyParameter("message", message);
            this.message = message;
            return this;
        }

        /**
         * <p>The query configuration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder query(AlertRuleQuery query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The send configuration for alerts. If this parameter is not specified, only alert events are generated.</p>
         */
        public Builder send(AlertRuleSend send) {
            this.putBodyParameter("send", send);
            this.send = send;
            return this;
        }

        /**
         * <p>The workspace. If this parameter is not provided, the default workspace is automatically used.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-<userId>_cn_hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putBodyParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The ID of the observation group used to associate the alert rule. The format is <code>og-</code> followed by 16 lowercase hexadecimal characters.</p>
         * 
         * <strong>example:</strong>
         * <p>og-1a2b3c4d5e6f7890</p>
         */
        public Builder observeResourceInstanceId(String observeResourceInstanceId) {
            this.putQueryParameter("observeResourceInstanceId", observeResourceInstanceId);
            this.observeResourceInstanceId = observeResourceInstanceId;
            return this;
        }

        /**
         * <p>The entity type identifier used to filter alert objects within the group when creating an alert rule by observation group.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ecs.instance</p>
         */
        public Builder observeResourceType(String observeResourceType) {
            this.putQueryParameter("observeResourceType", observeResourceType);
            this.observeResourceType = observeResourceType;
            return this;
        }

        /**
         * <p>The UID of the QwenCloud tenant, which is used to route the alert rule to the corresponding tenant partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder partitionKey(String partitionKey) {
            this.putQueryParameter("partitionKey", partitionKey);
            this.partitionKey = partitionKey;
            return this;
        }

        @Override
        public CreateAlertRuleRequest build() {
            return new CreateAlertRuleRequest(this);
        } 

    } 

}
