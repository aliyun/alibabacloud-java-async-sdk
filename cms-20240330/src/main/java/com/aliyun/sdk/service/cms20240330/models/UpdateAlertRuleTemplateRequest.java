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
 * {@link UpdateAlertRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>UpdateAlertRuleTemplateRequest</p>
 */
public class UpdateAlertRuleTemplateRequest extends Request {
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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private UpdateAlertRuleTemplateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.body = builder.body;
        this.lang = builder.lang;
        this.templateBody = builder.templateBody;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertRuleTemplateRequest create() {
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

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<UpdateAlertRuleTemplateRequest, Builder> {
        private String regionId; 
        private String body; 
        private String lang; 
        private AlertRuleTemplateBody templateBody; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAlertRuleTemplateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.body = request.body;
            this.lang = request.lang;
            this.templateBody = request.templateBody;
            this.uuid = request.uuid;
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
         * <p>{&quot;uuid&quot;:&quot;template-fe802a16-663a-4d63-bade-2b2a9908f2f7&quot;,&quot;description&quot;:&quot;CPU usage alert template description&quot;}</p>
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

        /**
         * <p>The unique identifier of the custom alert rule template to update. If uuid is also provided in the request body, the value of this query parameter takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>template-fe802a16-663a-4d63-bade-2b2a9908f2f7</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public UpdateAlertRuleTemplateRequest build() {
            return new UpdateAlertRuleTemplateRequest(this);
        } 

    } 

}
