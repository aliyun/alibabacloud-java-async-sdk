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
 * {@link CreateAlertRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>CreateAlertRuleTemplateRequest</p>
 */
public class CreateAlertRuleTemplateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("templateBody")
    private AlertRuleTemplateBody templateBody;

    private CreateAlertRuleTemplateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.body = builder.body;
        this.lang = builder.lang;
        this.templateBody = builder.templateBody;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAlertRuleTemplateRequest create() {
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
     * @return templateBody
     */
    public AlertRuleTemplateBody getTemplateBody() {
        return this.templateBody;
    }

    public static final class Builder extends Request.Builder<CreateAlertRuleTemplateRequest, Builder> {
        private String regionId; 
        private String body; 
        private String lang; 
        private AlertRuleTemplateBody templateBody; 

        private Builder() {
            super();
        } 

        private Builder(CreateAlertRuleTemplateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.body = request.body;
            this.lang = request.lang;
            this.templateBody = request.templateBody;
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
         * <p>The flat request body.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;templateName&quot;:&quot;prometheus-target-down&quot;,&quot;schemaVersion&quot;:&quot;v2&quot;,&quot;ruleConfigs&quot;:&quot;{&quot;datasourceConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;queryConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS_SINGLE_QUERY&quot;,&quot;expr&quot;:&quot;up == 0&quot;}}&quot;}</p>
         */
        public Builder body(String body) {
            this.putQueryParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The business source (monitoring type). Valid values:</p>
         * <ul>
         * <li>CI: CloudInsight.</li>
         * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CMS_ENT</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The structured request body.</p>
         */
        public Builder templateBody(AlertRuleTemplateBody templateBody) {
            this.putBodyParameter("templateBody", templateBody);
            this.templateBody = templateBody;
            return this;
        }

        @Override
        public CreateAlertRuleTemplateRequest build() {
            return new CreateAlertRuleTemplateRequest(this);
        } 

    } 

}
