// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link CreateQuotaRoutingRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateQuotaRoutingRuleRequest</p>
 */
public class CreateQuotaRoutingRuleRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pathType")
    private String pathType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("quotaPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String quotaPath;

    private CreateQuotaRoutingRuleRequest(Builder builder) {
        super(builder);
        this.body = builder.body;
        this.pathType = builder.pathType;
        this.quotaPath = builder.quotaPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateQuotaRoutingRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    /**
     * @return pathType
     */
    public String getPathType() {
        return this.pathType;
    }

    /**
     * @return quotaPath
     */
    public String getQuotaPath() {
        return this.quotaPath;
    }

    public static final class Builder extends Request.Builder<CreateQuotaRoutingRuleRequest, Builder> {
        private String body; 
        private String pathType; 
        private String quotaPath; 

        private Builder() {
            super();
        } 

        private Builder(CreateQuotaRoutingRuleRequest request) {
            super(request);
            this.body = request.body;
            this.pathType = request.pathType;
            this.quotaPath = request.quotaPath;
        } 

        /**
         * <p>The JSON configuration of the routing rule. It includes the rule name and routing mode, and allows you to specify matching items or job types.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;example_route_rule&quot;,&quot;mode&quot;:&quot;EXCLUSIVE&quot;,&quot;projectList&quot;:[&quot;example_project&quot;],&quot;typeList&quot;:[&quot;SQL&quot;]}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The quota path type. Only nickname is supported. If omitted, the default value is nickname.</p>
         * 
         * <strong>example:</strong>
         * <p>nickname</p>
         */
        public Builder pathType(String pathType) {
            this.putQueryParameter("pathType", pathType);
            this.pathType = pathType;
            return this;
        }

        /**
         * <p>The name path of the sub-quota, which consists of the parent quota name and the sub-quota name joined by a hash.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota#example_subquota</p>
         */
        public Builder quotaPath(String quotaPath) {
            this.putQueryParameter("quotaPath", quotaPath);
            this.quotaPath = quotaPath;
            return this;
        }

        @Override
        public CreateQuotaRoutingRuleRequest build() {
            return new CreateQuotaRoutingRuleRequest(this);
        } 

    } 

}
