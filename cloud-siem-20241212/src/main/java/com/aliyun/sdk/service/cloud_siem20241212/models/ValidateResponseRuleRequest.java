// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link ValidateResponseRuleRequest} extends {@link RequestModel}
 *
 * <p>ValidateResponseRuleRequest</p>
 */
public class ValidateResponseRuleRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InputMode")
    private String inputMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResponseActionConfig")
    private String responseActionConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResponseActionType")
    private String responseActionType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResponseExecutionCondition")
    private String responseExecutionCondition;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResponseExecutionMode")
    private String responseExecutionMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResponseRuleId")
    private Long responseRuleId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResponseTriggerType")
    private String responseTriggerType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReturnSamples")
    private Boolean returnSamples;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleType")
    private Integer roleType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SamplesJson")
    private String samplesJson;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourceIdsJson")
    private String sourceIdsJson;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    private ValidateResponseRuleRequest(Builder builder) {
        super(builder);
        this.inputMode = builder.inputMode;
        this.lang = builder.lang;
        this.regionId = builder.regionId;
        this.responseActionConfig = builder.responseActionConfig;
        this.responseActionType = builder.responseActionType;
        this.responseExecutionCondition = builder.responseExecutionCondition;
        this.responseExecutionMode = builder.responseExecutionMode;
        this.responseRuleId = builder.responseRuleId;
        this.responseTriggerType = builder.responseTriggerType;
        this.returnSamples = builder.returnSamples;
        this.roleFor = builder.roleFor;
        this.roleType = builder.roleType;
        this.samplesJson = builder.samplesJson;
        this.sourceIdsJson = builder.sourceIdsJson;
        this.sourceType = builder.sourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidateResponseRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inputMode
     */
    public String getInputMode() {
        return this.inputMode;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return responseActionConfig
     */
    public String getResponseActionConfig() {
        return this.responseActionConfig;
    }

    /**
     * @return responseActionType
     */
    public String getResponseActionType() {
        return this.responseActionType;
    }

    /**
     * @return responseExecutionCondition
     */
    public String getResponseExecutionCondition() {
        return this.responseExecutionCondition;
    }

    /**
     * @return responseExecutionMode
     */
    public String getResponseExecutionMode() {
        return this.responseExecutionMode;
    }

    /**
     * @return responseRuleId
     */
    public Long getResponseRuleId() {
        return this.responseRuleId;
    }

    /**
     * @return responseTriggerType
     */
    public String getResponseTriggerType() {
        return this.responseTriggerType;
    }

    /**
     * @return returnSamples
     */
    public Boolean getReturnSamples() {
        return this.returnSamples;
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
     * @return samplesJson
     */
    public String getSamplesJson() {
        return this.samplesJson;
    }

    /**
     * @return sourceIdsJson
     */
    public String getSourceIdsJson() {
        return this.sourceIdsJson;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    public static final class Builder extends Request.Builder<ValidateResponseRuleRequest, Builder> {
        private String inputMode; 
        private String lang; 
        private String regionId; 
        private String responseActionConfig; 
        private String responseActionType; 
        private String responseExecutionCondition; 
        private String responseExecutionMode; 
        private Long responseRuleId; 
        private String responseTriggerType; 
        private Boolean returnSamples; 
        private Long roleFor; 
        private Integer roleType; 
        private String samplesJson; 
        private String sourceIdsJson; 
        private String sourceType; 

        private Builder() {
            super();
        } 

        private Builder(ValidateResponseRuleRequest request) {
            super(request);
            this.inputMode = request.inputMode;
            this.lang = request.lang;
            this.regionId = request.regionId;
            this.responseActionConfig = request.responseActionConfig;
            this.responseActionType = request.responseActionType;
            this.responseExecutionCondition = request.responseExecutionCondition;
            this.responseExecutionMode = request.responseExecutionMode;
            this.responseRuleId = request.responseRuleId;
            this.responseTriggerType = request.responseTriggerType;
            this.returnSamples = request.returnSamples;
            this.roleFor = request.roleFor;
            this.roleType = request.roleType;
            this.samplesJson = request.samplesJson;
            this.sourceIdsJson = request.sourceIdsJson;
            this.sourceType = request.sourceType;
        } 

        /**
         * <p>The sample input mode. You cannot use both modes at the same time.</p>
         * <ul>
         * <li><strong>NORMALIZED</strong>: Use the normalized samples in SamplesJson (default).</li>
         * <li><strong>SOURCE_IDS</strong>: Read the current snapshot based on SourceType and SourceIdsJson to retrieve up to 100 samples.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NORMALIZED</p>
         */
        public Builder inputMode(String inputMode) {
            this.putBodyParameter("InputMode", inputMode);
            this.inputMode = inputMode;
            return this;
        }

        /**
         * <p>The language of the response message.</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese (default).</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The region where the data management center is located.</p>
         * <ul>
         * <li><strong>cn-hangzhou</strong>: Assets in the Chinese mainland and Hong Kong (China).</li>
         * <li><strong>ap-southeast-1</strong>: Assets outside the Chinese mainland.</li>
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
         * <p>The JSON array string of the action configuration. When you add an alert tag, the value of eventTag is a JSON string of the tag array.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;actionType&quot;:&quot;addAlertTag&quot;,&quot;eventTag&quot;:&quot;[&quot;needs-review&quot;]&quot;}]</p>
         */
        public Builder responseActionConfig(String responseActionConfig) {
            this.putBodyParameter("ResponseActionConfig", responseActionConfig);
            this.responseActionConfig = responseActionConfig;
            return this;
        }

        /**
         * <p>The action type. Separate multiple values with commas. If no action type is specified, the simulation result is UNKNOWN.</p>
         * <ul>
         * <li><strong>doPlaybook</strong>: Run a playbook.</li>
         * <li><strong>changeEventStatus</strong>: Change the event status.</li>
         * <li><strong>changeThreatLevel</strong>: Change the event threat level.</li>
         * <li><strong>addEventTag</strong>: Add an event tag.</li>
         * <li><strong>deleteEventTag</strong>: Delete an event tag.</li>
         * <li><strong>alertWhitelist</strong>: Add an alert to the whitelist.</li>
         * <li><strong>changeAlertStatus</strong>: Change the alert status.</li>
         * <li><strong>addAlertTag</strong>: Add an alert tag.</li>
         * <li><strong>deleteAlertTag</strong>: Delete an alert tag.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>addAlertTag</p>
         */
        public Builder responseActionType(String responseActionType) {
            this.putBodyParameter("ResponseActionType", responseActionType);
            this.responseActionType = responseActionType;
            return this;
        }

        /**
         * <p>The JSON string of the matching condition. This parameter is required when you simulate a new rule. The maximum size is 64 KiB. The expression can contain up to 100 nodes. The depth of the root node is 0, and the maximum depth is 12.</p>
         * <p>The logic parameter specifies how subconditions are combined.</p>
         * <ul>
         * <li><strong>&amp;</strong>: All conditions are met.</li>
         * <li><strong>|</strong>: At least one condition is met.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;logic&quot;:&quot;&amp;&quot;,&quot;conditions&quot;:[{&quot;left&quot;:{&quot;value&quot;:&quot;alert_type&quot;},&quot;operator&quot;:&quot;equals&quot;,&quot;right&quot;:{&quot;value&quot;:&quot;malware&quot;}}]}</p>
         */
        public Builder responseExecutionCondition(String responseExecutionCondition) {
            this.putBodyParameter("ResponseExecutionCondition", responseExecutionCondition);
            this.responseExecutionCondition = responseExecutionCondition;
            return this;
        }

        /**
         * <p>The rule execution mode. In simulation, neither mode executes actions.</p>
         * <ul>
         * <li><strong>EXECUTE</strong>: Formal execution.</li>
         * <li><strong>WATCH</strong>: Records only the evaluation results and does not execute actions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EXECUTE</p>
         */
        public Builder responseExecutionMode(String responseExecutionMode) {
            this.putBodyParameter("ResponseExecutionMode", responseExecutionMode);
            this.responseExecutionMode = responseExecutionMode;
            return this;
        }

        /**
         * <p>The ID of the saved rule. This parameter is not required when you simulate a new rule.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        public Builder responseRuleId(Long responseRuleId) {
            this.putBodyParameter("ResponseRuleId", responseRuleId);
            this.responseRuleId = responseRuleId;
            return this;
        }

        /**
         * <p>The trigger type. This parameter is required when you simulate a new rule.</p>
         * <ul>
         * <li><strong>alert</strong>: Alert generated.</li>
         * <li><strong>event</strong>: Event generated.</li>
         * <li><strong>event_update</strong>: Event updated.</li>
         * <li><strong>event_modify</strong>: Compatible value for event update.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alert</p>
         */
        public Builder responseTriggerType(String responseTriggerType) {
            this.putBodyParameter("ResponseTriggerType", responseTriggerType);
            this.responseTriggerType = responseTriggerType;
            return this;
        }

        /**
         * <p>Specifies whether to return the simulated samples.</p>
         * <ul>
         * <li><strong>true</strong>: Returns the samples. The total size of the samples and source information does not exceed 50 KiB.</li>
         * <li><strong>false</strong>: Does not return the samples (default).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder returnSamples(Boolean returnSamples) {
            this.putBodyParameter("ReturnSamples", returnSamples);
            this.returnSamples = returnSamples;
            return this;
        }

        /**
         * <p>The ID of the member accounts specified when an administrator views member data.</p>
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
         * <p>The view type.</p>
         * <ul>
         * <li><strong>0</strong>: Current Alibaba Cloud account.</li>
         * <li><strong>1</strong>: All accounts in the enterprise.</li>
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
         * <p>The JSON array string of normalized samples. This parameter is required in NORMALIZED mode. The array must contain 1 to 100 objects, and the maximum size is 256 KiB. Samples must contain the fields referenced in the condition. For the event type, the data_type field must also be provided.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;alert_type&quot;:&quot;malware&quot;},{&quot;alert_type&quot;:&quot;other&quot;}]</p>
         */
        public Builder samplesJson(String samplesJson) {
            this.putBodyParameter("SamplesJson", samplesJson);
            this.samplesJson = samplesJson;
            return this;
        }

        /**
         * <p>The JSON array string of source IDs. This parameter is required in SOURCE_IDS mode. The array must contain 1 to 20 IDs, and the maximum size is 4,096 bytes. Each ID must be 1 to 128 characters in length, start with a letter or a digit, and can contain letters, digits, underscores (_), periods (.), colons (:), and hyphens (-). If duplicate IDs exist, only the first occurrence is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;siem_0123456789abcdef0123456789abcdef&quot;]</p>
         */
        public Builder sourceIdsJson(String sourceIdsJson) {
            this.putBodyParameter("SourceIdsJson", sourceIdsJson);
            this.sourceIdsJson = sourceIdsJson;
            return this;
        }

        /**
         * <p>The source type. This parameter is required in SOURCE_IDS mode.</p>
         * <ul>
         * <li><strong>alert</strong>: Alert.</li>
         * <li><strong>incident</strong>: Event.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alert</p>
         */
        public Builder sourceType(String sourceType) {
            this.putBodyParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        @Override
        public ValidateResponseRuleRequest build() {
            return new ValidateResponseRuleRequest(this);
        } 

    } 

}
