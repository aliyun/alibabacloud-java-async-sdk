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
 * {@link ApplyAlertRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>ApplyAlertRuleTemplateRequest</p>
 */
public class ApplyAlertRuleTemplateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("async")
    private String async;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("bizType")
    private String bizType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sourceType")
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ApplyAlertRuleTemplateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.async = builder.async;
        this.bizType = builder.bizType;
        this.body = builder.body;
        this.lang = builder.lang;
        this.sourceType = builder.sourceType;
        this.uuid = builder.uuid;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ApplyAlertRuleTemplateRequest create() {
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
     * @return async
     */
    public String getAsync() {
        return this.async;
    }

    /**
     * @return bizType
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ApplyAlertRuleTemplateRequest, Builder> {
        private String regionId; 
        private String async; 
        private String bizType; 
        private String body; 
        private String lang; 
        private String sourceType; 
        private String uuid; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ApplyAlertRuleTemplateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.async = request.async;
            this.bizType = request.bizType;
            this.body = request.body;
            this.lang = request.lang;
            this.sourceType = request.sourceType;
            this.uuid = request.uuid;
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
         * <p>Specifies whether to execute the operation in the background. A value of <code>true</code> indicates that the operation is submitted for background execution and the initial processing result is immediately returned. A value of <code>false</code> indicates synchronous execution and returns the processing result of the current operation. Default value: <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder async(String async) {
            this.putQueryParameter("async", async);
            this.async = async;
            return this;
        }

        /**
         * <p>The call source for delivering the alert rule. For example, <code>health</code> indicates the health business.</p>
         * 
         * <strong>example:</strong>
         * <p>health</p>
         */
        public Builder bizType(String bizType) {
            this.putQueryParameter("bizType", bizType);
            this.bizType = bizType;
            return this;
        }

        /**
         * <p>The positioning and filtering conditions for the Runbook template, specified as a JSON string. <code>runbookSetName</code> is the required name of the rule set, and <code>runbookDomain</code> is the domain to which the rule set belongs. You can use <code>runbookTemplateName</code> and <code>runbookRuleName</code> to filter templates or rules. When specifying multiple rules, you can use <code>runbookRuleNameList</code>, but a single rule name takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;runbookDomain&quot;:&quot;acs&quot;,&quot;runbookSetName&quot;:&quot;acs.cms.demo.health&quot;}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>Specifies the language for the display name, summary, and description of the alert rule. A value of <code>zh</code> indicates Chinese, and a value of <code>en</code> indicates English. Default value: <code>zh</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The source type of the alert rule template. Set this parameter to <code>Runbook</code> when applying a Runbook template.</p>
         * 
         * <strong>example:</strong>
         * <p>Runbook</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("sourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The UUID of the alert rule template. Omit this parameter when applying a template through Runbook.</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The target workspace to which the alert rule template is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>example-cms-0000000000000000-cn-shanghai</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ApplyAlertRuleTemplateRequest build() {
            return new ApplyAlertRuleTemplateRequest(this);
        } 

    } 

}
