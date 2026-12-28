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
 * {@link UnapplyAlertRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>UnapplyAlertRuleTemplateRequest</p>
 */
public class UnapplyAlertRuleTemplateRequest extends Request {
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

    private UnapplyAlertRuleTemplateRequest(Builder builder) {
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

    public static UnapplyAlertRuleTemplateRequest create() {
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

    public static final class Builder extends Request.Builder<UnapplyAlertRuleTemplateRequest, Builder> {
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

        private Builder(UnapplyAlertRuleTemplateRequest request) {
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
         * <p>Specifies whether to execute the operation asynchronously. If you set this parameter to <code>true</code>, the initial result is returned immediately and the cancellation is executed in the background. If you set this parameter to <code>false</code>, the system waits for the processing to complete and returns the result.</p>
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
         * <p>The call source identifier. For the health service, pass <code>health</code>.</p>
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
         * <p>The parameters for canceling the application of a Runbook, passed as a JSON object string. runbookSetName is a required key that indicates the Runbook set name. You can use runbookDomain, runbookTemplateName, and runbookRuleName to limit the scope. When specifying multiple rules, omit runbookRuleName and pass a string array of rule names through runbookRuleNameList.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;runbookSetName&quot;:&quot;demo-runbook&quot;,&quot;runbookTemplateName&quot;:&quot;demo-template&quot;,&quot;runbookRuleName&quot;:&quot;demo-rule&quot;}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The request language identifier. <code>zh</code> indicates Chinese, and <code>en</code> indicates English.</p>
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
         * <p>The source type of the alert rule template. When canceling the application by Runbook, pass <code>Runbook</code> and leave uuid empty.</p>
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
         * <p>The historical identifier of the alert rule template. The method of directly canceling the application by identifier is deprecated. The field example is only used to identify the format of the historical identifier. For current requests, omit uuid, set sourceType to <code>Runbook</code>, and specify the scope of the cancellation through body.</p>
         * 
         * <strong>example:</strong>
         * <p>template-6f3a2d10-9c48-4b7e-8a63-5d2c0e71f924</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The name of the CloudMonitor workspace where the alert rules to be deleted are located.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UnapplyAlertRuleTemplateRequest build() {
            return new UnapplyAlertRuleTemplateRequest(this);
        } 

    } 

}
