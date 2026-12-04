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
 * {@link RemoveQuotaRoutingRuleRequest} extends {@link RequestModel}
 *
 * <p>RemoveQuotaRoutingRuleRequest</p>
 */
public class RemoveQuotaRoutingRuleRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("ruleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pathType")
    private String pathType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("quotaPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String quotaPath;

    private RemoveQuotaRoutingRuleRequest(Builder builder) {
        super(builder);
        this.ruleName = builder.ruleName;
        this.pathType = builder.pathType;
        this.quotaPath = builder.quotaPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveQuotaRoutingRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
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

    public static final class Builder extends Request.Builder<RemoveQuotaRoutingRuleRequest, Builder> {
        private String ruleName; 
        private String pathType; 
        private String quotaPath; 

        private Builder() {
            super();
        } 

        private Builder(RemoveQuotaRoutingRuleRequest request) {
            super(request);
            this.ruleName = request.ruleName;
            this.pathType = request.pathType;
            this.quotaPath = request.quotaPath;
        } 

        /**
         * <p>The name of the existing routing rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_route_rule</p>
         */
        public Builder ruleName(String ruleName) {
            this.putPathParameter("ruleName", ruleName);
            this.ruleName = ruleName;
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
         * <p>The name path of the sub-quota, which consists of the parent quota name and the sub-quota name connected by a number sign.</p>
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
        public RemoveQuotaRoutingRuleRequest build() {
            return new RemoveQuotaRoutingRuleRequest(this);
        } 

    } 

}
