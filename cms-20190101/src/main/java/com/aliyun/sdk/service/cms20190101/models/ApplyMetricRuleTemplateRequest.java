// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link ApplyMetricRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>ApplyMetricRuleTemplateRequest</p>
 */
public class ApplyMetricRuleTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppendMode")
    private String appendMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplyMode")
    private String applyMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableEndTime")
    private Long enableEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableStartTime")
    private Long enableStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NotifyLevel")
    private Long notifyLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SilenceTime")
    private Long silenceTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Webhook")
    private String webhook;

    private ApplyMetricRuleTemplateRequest(Builder builder) {
        super(builder);
        this.appendMode = builder.appendMode;
        this.applyMode = builder.applyMode;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.enableEndTime = builder.enableEndTime;
        this.enableStartTime = builder.enableStartTime;
        this.groupId = builder.groupId;
        this.notifyLevel = builder.notifyLevel;
        this.silenceTime = builder.silenceTime;
        this.templateIds = builder.templateIds;
        this.webhook = builder.webhook;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ApplyMetricRuleTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appendMode
     */
    public String getAppendMode() {
        return this.appendMode;
    }

    /**
     * @return applyMode
     */
    public String getApplyMode() {
        return this.applyMode;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return enableEndTime
     */
    public Long getEnableEndTime() {
        return this.enableEndTime;
    }

    /**
     * @return enableStartTime
     */
    public Long getEnableStartTime() {
        return this.enableStartTime;
    }

    /**
     * @return groupId
     */
    public Long getGroupId() {
        return this.groupId;
    }

    /**
     * @return notifyLevel
     */
    public Long getNotifyLevel() {
        return this.notifyLevel;
    }

    /**
     * @return silenceTime
     */
    public Long getSilenceTime() {
        return this.silenceTime;
    }

    /**
     * @return templateIds
     */
    public String getTemplateIds() {
        return this.templateIds;
    }

    /**
     * @return webhook
     */
    public String getWebhook() {
        return this.webhook;
    }

    public static final class Builder extends Request.Builder<ApplyMetricRuleTemplateRequest, Builder> {
        private String appendMode; 
        private String applyMode; 
        private String clientToken; 
        private Boolean dryRun; 
        private Long enableEndTime; 
        private Long enableStartTime; 
        private Long groupId; 
        private Long notifyLevel; 
        private Long silenceTime; 
        private String templateIds; 
        private String webhook; 

        private Builder() {
            super();
        } 

        private Builder(ApplyMetricRuleTemplateRequest request) {
            super(request);
            this.appendMode = request.appendMode;
            this.applyMode = request.applyMode;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.enableEndTime = request.enableEndTime;
            this.enableStartTime = request.enableStartTime;
            this.groupId = request.groupId;
            this.notifyLevel = request.notifyLevel;
            this.silenceTime = request.silenceTime;
            this.templateIds = request.templateIds;
            this.webhook = request.webhook;
        } 

        /**
         * <p>The application policy of the template. Valid values:</p>
         * <ul>
         * <li><p>all: deletes all rules created by using alert templates on the selected application group, and then creates new alert rules based on the current template. This is the default value.</p>
         * </li>
         * <li><p>append: deletes the rules created by using the current alert template on the selected application group, and then creates new alert rules based on the current template.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        public Builder appendMode(String appendMode) {
            this.putQueryParameter("AppendMode", appendMode);
            this.appendMode = appendMode;
            return this;
        }

        /**
         * <p>The application mode of the template. Valid values:</p>
         * <ul>
         * <li><p>GROUP_INSTANCE_FIRST: The instances in the application group take precedence. When the alert template is applied, the instances in the application group take precedence. If an instance specified in the template does not exist in the application group, the rule for the instance in the template is ignored.</p>
         * </li>
         * <li><p>ALARM_TEMPLATE_FIRST: The instances in the alert template take precedence. When the alert template is applied, alert rules are created regardless of whether the instances exist in the application group.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>GROUP_INSTANCE_FIRST</p>
         */
        public Builder applyMode(String applyMode) {
            this.putQueryParameter("ApplyMode", applyMode);
            this.applyMode = applyMode;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must make sure that the token is unique among different requests. The token can be up to 64 characters in length, and can contain letters, digits, hyphens (-), and underscores (_). For more information, see How to ensure idempotence.</p>
         * 
         * <strong>example:</strong>
         * <p>6868E9A1-56E6-5FD7-9684-E2963BBAFB5F</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to only precheck the request. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The system only prechecks the request and does not perform the actual operation. The system checks items such as whether the required parameters are specified, the request format, and the service limits. If the request fails the precheck, the corresponding error is returned. If the request passes the precheck, the <code>DryRunOperation</code> error code is returned.</li>
         * <li><strong>false</strong> (default): The system sends a regular request. If the request passes the precheck, an HTTP 2xx status code is returned and the operation is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The end time of the effective period for the alert rule. The value is a two-digit string in hours, such as &quot;00&quot;, &quot;18&quot;, or &quot;23&quot;. Valid values: 00 to 23. The value specifies the hour of the end time, and the actual effective period ends at the 59th minute of the hour. For example, &quot;23&quot; indicates that the effective period ends at 23:59. The default time zone is UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>23</p>
         */
        public Builder enableEndTime(Long enableEndTime) {
            this.putQueryParameter("EnableEndTime", enableEndTime);
            this.enableEndTime = enableEndTime;
            return this;
        }

        /**
         * <p>The start time of the effective period for the alert rule. The value is a two-digit string in hours, such as &quot;00&quot;, &quot;09&quot;, or &quot;23&quot;. Valid values: 00 to 23, which represent 00:00 to 23:00. The default time zone is UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>00</p>
         */
        public Builder enableStartTime(Long enableStartTime) {
            this.putQueryParameter("EnableStartTime", enableStartTime);
            this.enableStartTime = enableStartTime;
            return this;
        }

        /**
         * <p>The ID of the application group.</p>
         * <p>For more information about how to obtain the ID of an application group, see <a href="https://help.aliyun.com/document_detail/115032.html">DescribeMonitorGroups</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder groupId(Long groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The alert notification method. Valid values:</p>
         * <p>&lt;props=&quot;china&quot;&gt;- 2: phone call, text message, mailbox, TradeManager, and DingTalk chatbot.</p>
         * <p>&lt;props=&quot;china&quot;&gt;- 3: text message, mailbox, TradeManager, and DingTalk chatbot.</p>
         * <p>&lt;props=&quot;china&quot;&gt;- 4: TradeManager and DingTalk chatbot.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;4: TradeManager and DingTalk chatbot.</p>
         * <p>&lt;props=&quot;partner&quot;&gt;4: TradeManager and DingTalk chatbot.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder notifyLevel(Long notifyLevel) {
            this.putQueryParameter("NotifyLevel", notifyLevel);
            this.notifyLevel = notifyLevel;
            return this;
        }

        /**
         * <p>The mute for. Unit: seconds. Default value: 86400.</p>
         * <blockquote>
         * <p>If the monitoring data continuously exceeds the threshold of the alert rule, the system will send only one alert notification within each epoch.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>86400</p>
         */
        public Builder silenceTime(Long silenceTime) {
            this.putQueryParameter("SilenceTime", silenceTime);
            this.silenceTime = silenceTime;
            return this;
        }

        /**
         * <p>The ID of the alert template.</p>
         * <p>For more information about how to obtain the ID of an alert template, see <a href="https://help.aliyun.com/document_detail/114982.html">DescribeMetricRuleTemplateList</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>700****</p>
         */
        public Builder templateIds(String templateIds) {
            this.putQueryParameter("TemplateIds", templateIds);
            this.templateIds = templateIds;
            return this;
        }

        /**
         * <p>The webhook URL to which a POST request is sent when an alert is triggered.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.aliyun.com">https://www.aliyun.com</a></p>
         */
        public Builder webhook(String webhook) {
            this.putQueryParameter("Webhook", webhook);
            this.webhook = webhook;
            return this;
        }

        @Override
        public ApplyMetricRuleTemplateRequest build() {
            return new ApplyMetricRuleTemplateRequest(this);
        } 

    } 

}
