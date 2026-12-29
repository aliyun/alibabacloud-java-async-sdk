// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20220616.models;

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
 * {@link PostCustomizeRuleRequest} extends {@link RequestModel}
 *
 * <p>PostCustomizeRuleRequest</p>
 */
public class PostCustomizeRuleRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AlertType")
    private String alertType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AlertTypeMds")
    private String alertTypeMds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AttCk")
    private String attCk;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EventTransferExt")
    private String eventTransferExt;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EventTransferSwitch")
    private Integer eventTransferSwitch;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EventTransferType")
    private String eventTransferType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Id")
    private Long id;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogSource")
    private String logSource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogSourceMds")
    private String logSourceMds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogType")
    private String logType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LogTypeMds")
    private String logTypeMds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("QueryCycle")
    private String queryCycle;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleType")
    private Integer roleType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleCondition")
    private String ruleCondition;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleDesc")
    private String ruleDesc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleGroup")
    private String ruleGroup;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleName")
    private String ruleName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleThreshold")
    private String ruleThreshold;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ThreatLevel")
    private String threatLevel;

    private PostCustomizeRuleRequest(Builder builder) {
        super(builder);
        this.alertType = builder.alertType;
        this.alertTypeMds = builder.alertTypeMds;
        this.attCk = builder.attCk;
        this.eventTransferExt = builder.eventTransferExt;
        this.eventTransferSwitch = builder.eventTransferSwitch;
        this.eventTransferType = builder.eventTransferType;
        this.id = builder.id;
        this.logSource = builder.logSource;
        this.logSourceMds = builder.logSourceMds;
        this.logType = builder.logType;
        this.logTypeMds = builder.logTypeMds;
        this.queryCycle = builder.queryCycle;
        this.regionId = builder.regionId;
        this.roleFor = builder.roleFor;
        this.roleType = builder.roleType;
        this.ruleCondition = builder.ruleCondition;
        this.ruleDesc = builder.ruleDesc;
        this.ruleGroup = builder.ruleGroup;
        this.ruleName = builder.ruleName;
        this.ruleThreshold = builder.ruleThreshold;
        this.threatLevel = builder.threatLevel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PostCustomizeRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertType
     */
    public String getAlertType() {
        return this.alertType;
    }

    /**
     * @return alertTypeMds
     */
    public String getAlertTypeMds() {
        return this.alertTypeMds;
    }

    /**
     * @return attCk
     */
    public String getAttCk() {
        return this.attCk;
    }

    /**
     * @return eventTransferExt
     */
    public String getEventTransferExt() {
        return this.eventTransferExt;
    }

    /**
     * @return eventTransferSwitch
     */
    public Integer getEventTransferSwitch() {
        return this.eventTransferSwitch;
    }

    /**
     * @return eventTransferType
     */
    public String getEventTransferType() {
        return this.eventTransferType;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return logSource
     */
    public String getLogSource() {
        return this.logSource;
    }

    /**
     * @return logSourceMds
     */
    public String getLogSourceMds() {
        return this.logSourceMds;
    }

    /**
     * @return logType
     */
    public String getLogType() {
        return this.logType;
    }

    /**
     * @return logTypeMds
     */
    public String getLogTypeMds() {
        return this.logTypeMds;
    }

    /**
     * @return queryCycle
     */
    public String getQueryCycle() {
        return this.queryCycle;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return roleFor
     */
    public Long getRoleFor() {
        return this.roleFor;
    }

    /**
     * @return roleType
     */
    public Integer getRoleType() {
        return this.roleType;
    }

    /**
     * @return ruleCondition
     */
    public String getRuleCondition() {
        return this.ruleCondition;
    }

    /**
     * @return ruleDesc
     */
    public String getRuleDesc() {
        return this.ruleDesc;
    }

    /**
     * @return ruleGroup
     */
    public String getRuleGroup() {
        return this.ruleGroup;
    }

    /**
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
    }

    /**
     * @return ruleThreshold
     */
    public String getRuleThreshold() {
        return this.ruleThreshold;
    }

    /**
     * @return threatLevel
     */
    public String getThreatLevel() {
        return this.threatLevel;
    }

    public static final class Builder extends Request.Builder<PostCustomizeRuleRequest, Builder> {
        private String alertType; 
        private String alertTypeMds; 
        private String attCk; 
        private String eventTransferExt; 
        private Integer eventTransferSwitch; 
        private String eventTransferType; 
        private Long id; 
        private String logSource; 
        private String logSourceMds; 
        private String logType; 
        private String logTypeMds; 
        private String queryCycle; 
        private String regionId; 
        private Long roleFor; 
        private Integer roleType; 
        private String ruleCondition; 
        private String ruleDesc; 
        private String ruleGroup; 
        private String ruleName; 
        private String ruleThreshold; 
        private String threatLevel; 

        private Builder() {
            super();
        } 

        private Builder(PostCustomizeRuleRequest request) {
            super(request);
            this.alertType = request.alertType;
            this.alertTypeMds = request.alertTypeMds;
            this.attCk = request.attCk;
            this.eventTransferExt = request.eventTransferExt;
            this.eventTransferSwitch = request.eventTransferSwitch;
            this.eventTransferType = request.eventTransferType;
            this.id = request.id;
            this.logSource = request.logSource;
            this.logSourceMds = request.logSourceMds;
            this.logType = request.logType;
            this.logTypeMds = request.logTypeMds;
            this.queryCycle = request.queryCycle;
            this.regionId = request.regionId;
            this.roleFor = request.roleFor;
            this.roleType = request.roleType;
            this.ruleCondition = request.ruleCondition;
            this.ruleDesc = request.ruleDesc;
            this.ruleGroup = request.ruleGroup;
            this.ruleName = request.ruleName;
            this.ruleThreshold = request.ruleThreshold;
            this.threatLevel = request.threatLevel;
        } 

        /**
         * <p>The type of the threat.</p>
         * 
         * <strong>example:</strong>
         * <p>WEBSHELL</p>
         */
        public Builder alertType(String alertType) {
            this.putBodyParameter("AlertType", alertType);
            this.alertType = alertType;
            return this;
        }

        /**
         * <p>The Medusa code for the threat type.</p>
         * 
         * <strong>example:</strong>
         * <p>${siem_rule_type_process_abnormal_command}</p>
         */
        public Builder alertTypeMds(String alertTypeMds) {
            this.putBodyParameter("AlertTypeMds", alertTypeMds);
            this.alertTypeMds = alertTypeMds;
            return this;
        }

        /**
         * <p>The MITRE ATT&amp;CK attack techniques associated with the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>T1595.002 Vulnerability Scanning</p>
         */
        public Builder attCk(String attCk) {
            this.putBodyParameter("AttCk", attCk);
            this.attCk = attCk;
            return this;
        }

        /**
         * <p>The extended information for event generation. This field has a value only when EventTransferType is set to allToSingle. It specifies the cycle length and cycle unit of the alert aggregation window.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;time&quot;:&quot;1&quot;,&quot;unit&quot;:&quot;MINUTE&quot;}</p>
         */
        public Builder eventTransferExt(String eventTransferExt) {
            this.putBodyParameter("EventTransferExt", eventTransferExt);
            this.eventTransferExt = eventTransferExt;
            return this;
        }

        /**
         * <p>Specifies whether to convert alerts into events. Valid values:</p>
         * <ul>
         * <li>0: Do not convert.</li>
         * <li>1: Convert.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder eventTransferSwitch(Integer eventTransferSwitch) {
            this.putBodyParameter("EventTransferSwitch", eventTransferSwitch);
            this.eventTransferSwitch = eventTransferSwitch;
            return this;
        }

        /**
         * <p>The method used to generate events. Valid values:</p>
         * <ul>
         * <li>default: Default built-in method.</li>
         * <li>singleToSingle: Generate one event for each alert.</li>
         * <li>allToSingle: Generate one event for all alerts within a cycle.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>allToSingle</p>
         */
        public Builder eventTransferType(String eventTransferType) {
            this.putBodyParameter("EventTransferType", eventTransferType);
            this.eventTransferType = eventTransferType;
            return this;
        }

        /**
         * <p>The ID of the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        public Builder id(Long id) {
            this.putBodyParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The log source corresponding to the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_siem_aegis_sas_alert</p>
         */
        public Builder logSource(String logSource) {
            this.putBodyParameter("LogSource", logSource);
            this.logSource = logSource;
            return this;
        }

        /**
         * <p>The Medusa code for the log source corresponding to the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>${sas.cloudsiem.prod.cloud_siem_aegis_sas_alert}</p>
         */
        public Builder logSourceMds(String logSourceMds) {
            this.putBodyParameter("LogSourceMds", logSourceMds);
            this.logSourceMds = logSourceMds;
            return this;
        }

        /**
         * <p>The log type corresponding to the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>ALERT_ACTIVITY</p>
         */
        public Builder logType(String logType) {
            this.putBodyParameter("LogType", logType);
            this.logType = logType;
            return this;
        }

        /**
         * <p>The Medusa code for the log type corresponding to the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>${security_event_config.event_name.webshellName_clientav}</p>
         */
        public Builder logTypeMds(String logTypeMds) {
            this.putBodyParameter("LogTypeMds", logTypeMds);
            this.logTypeMds = logTypeMds;
            return this;
        }

        /**
         * <p>The length of the rule window.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;time&quot;:&quot;1&quot;,&quot;unit&quot;:&quot;HOUR&quot;}</p>
         */
        public Builder queryCycle(String queryCycle) {
            this.putBodyParameter("QueryCycle", queryCycle);
            this.queryCycle = queryCycle;
            return this;
        }

        /**
         * <p>The region of the data management center for Threat Analysis. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
         * <ul>
         * <li>cn-hangzhou: Assets are located in the Chinese mainland and Hong Kong (China).</li>
         * <li>ap-southeast-1: Assets are located outside China.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the user whose perspective the administrator switches to.</p>
         * 
         * <strong>example:</strong>
         * <p>113091674488****</p>
         */
        public Builder roleFor(Long roleFor) {
            this.putBodyParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        /**
         * <p>The view type. Valid values:</p>
         * <ul>
         * <li>0: Current Alibaba Cloud account view.</li>
         * <li>1: View of all accounts under the enterprise.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder roleType(Integer roleType) {
            this.putBodyParameter("RoleType", roleType);
            this.roleType = roleType;
            return this;
        }

        /**
         * <p>The JSON string of the query conditions for the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>[[{&quot;not&quot;:false,&quot;left&quot;:&quot;alert_name&quot;,&quot;operator&quot;:&quot;=&quot;,&quot;right&quot;:&quot;WEBSHELL&quot;}]]</p>
         */
        public Builder ruleCondition(String ruleCondition) {
            this.putBodyParameter("RuleCondition", ruleCondition);
            this.ruleCondition = ruleCondition;
            return this;
        }

        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>this rule is for waf scan</p>
         */
        public Builder ruleDesc(String ruleDesc) {
            this.putBodyParameter("RuleDesc", ruleDesc);
            this.ruleDesc = ruleDesc;
            return this;
        }

        /**
         * <p>The log aggregation fields in JSON array format.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;asset_id&quot;]</p>
         */
        public Builder ruleGroup(String ruleGroup) {
            this.putBodyParameter("RuleGroup", ruleGroup);
            this.ruleGroup = ruleGroup;
            return this;
        }

        /**
         * <p>The name of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>waf_scan</p>
         */
        public Builder ruleName(String ruleName) {
            this.putBodyParameter("RuleName", ruleName);
            this.ruleName = ruleName;
            return this;
        }

        /**
         * <p>The JSON string of the threshold configuration for the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;aggregateFunction&quot;:&quot;count&quot;,&quot;aggregateFunctionName&quot;:&quot;count&quot;,&quot;field&quot;:&quot;activity_name&quot;,&quot;operator&quot;:&quot;&lt;=&quot;,&quot;value&quot;:1}</p>
         */
        public Builder ruleThreshold(String ruleThreshold) {
            this.putBodyParameter("RuleThreshold", ruleThreshold);
            this.ruleThreshold = ruleThreshold;
            return this;
        }

        /**
         * <p>The threat level. Valid values:</p>
         * <ul>
         * <li>serious: High-risk.</li>
         * <li>suspicious: Medium-risk.</li>
         * <li>remind: Low-risk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>remind</p>
         */
        public Builder threatLevel(String threatLevel) {
            this.putBodyParameter("ThreatLevel", threatLevel);
            this.threatLevel = threatLevel;
            return this;
        }

        @Override
        public PostCustomizeRuleRequest build() {
            return new PostCustomizeRuleRequest(this);
        } 

    } 

}
