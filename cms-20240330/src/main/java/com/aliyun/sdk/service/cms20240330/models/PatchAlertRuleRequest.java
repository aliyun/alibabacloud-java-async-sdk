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
 * {@link PatchAlertRuleRequest} extends {@link RequestModel}
 *
 * <p>PatchAlertRuleRequest</p>
 */
public class PatchAlertRuleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("alertRuleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String alertRuleId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("annotations")
    private java.util.Map<String, String> annotations;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("condition")
    private AlertRuleCondition condition;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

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
    private AlertRuleQuery query;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("send")
    private AlertRuleSend send;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partitionKey")
    private String partitionKey;

    private PatchAlertRuleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleId = builder.alertRuleId;
        this.annotations = builder.annotations;
        this.condition = builder.condition;
        this.displayName = builder.displayName;
        this.interval = builder.interval;
        this.labels = builder.labels;
        this.level = builder.level;
        this.message = builder.message;
        this.query = builder.query;
        this.send = builder.send;
        this.partitionKey = builder.partitionKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PatchAlertRuleRequest create() {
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
     * @return alertRuleId
     */
    public String getAlertRuleId() {
        return this.alertRuleId;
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
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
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
     * @return partitionKey
     */
    public String getPartitionKey() {
        return this.partitionKey;
    }

    public static final class Builder extends Request.Builder<PatchAlertRuleRequest, Builder> {
        private String regionId; 
        private String alertRuleId; 
        private java.util.Map<String, String> annotations; 
        private AlertRuleCondition condition; 
        private String displayName; 
        private Long interval; 
        private java.util.Map<String, String> labels; 
        private String level; 
        private String message; 
        private AlertRuleQuery query; 
        private AlertRuleSend send; 
        private String partitionKey; 

        private Builder() {
            super();
        } 

        private Builder(PatchAlertRuleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleId = request.alertRuleId;
            this.annotations = request.annotations;
            this.condition = request.condition;
            this.displayName = request.displayName;
            this.interval = request.interval;
            this.labels = request.labels;
            this.level = request.level;
            this.message = request.message;
            this.query = request.query;
            this.send = request.send;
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
         * <p>The unique ID of the alert rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>043355ad-099b-40f4-b66e-defba324c028</p>
         */
        public Builder alertRuleId(String alertRuleId) {
            this.putPathParameter("alertRuleId", alertRuleId);
            this.alertRuleId = alertRuleId;
            return this;
        }

        /**
         * <p>The rule annotations.</p>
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
         * <p>The alert condition.</p>
         */
        public Builder condition(AlertRuleCondition condition) {
            this.putBodyParameter("condition", condition);
            this.condition = condition;
            return this;
        }

        /**
         * <p>The display name of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>CrashLooping exception in cluster pods</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The alert check interval. Unit: seconds.</p>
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
         * <p>The labels of the alert rule, which are active when you perform a filtered query on rules or alert events generated by the rule. After you specify this parameter, the labels field of the rule is updated as a whole.</p>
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
         * <p>The number of zombie child processes of the process {{$tags.comm}} [Username: {{$tags.user}}, PID: {{$tags.pid}}] running on the instance {{$tags.instanceId}} is greater than 128. Current value: {{ printf &quot;%.0f&quot; $value }}</p>
         */
        public Builder message(String message) {
            this.putBodyParameter("message", message);
            this.message = message;
            return this;
        }

        /**
         * <p>The query configuration.</p>
         */
        public Builder query(AlertRuleQuery query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The alert notification configuration. If this parameter is not specified, only alert events are generated.</p>
         */
        public Builder send(AlertRuleSend send) {
            this.putBodyParameter("send", send);
            this.send = send;
            return this;
        }

        /**
         * <p>The tenant partition key to which the alert rule belongs, which is used together with <code>alertRuleId</code> to locate the rule to be updated. In QwenCloud scenarios, specify the QwenCloud UID to which the rule belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>it-pk-20261201T090000</p>
         */
        public Builder partitionKey(String partitionKey) {
            this.putQueryParameter("partitionKey", partitionKey);
            this.partitionKey = partitionKey;
            return this;
        }

        @Override
        public PatchAlertRuleRequest build() {
            return new PatchAlertRuleRequest(this);
        } 

    } 

}
