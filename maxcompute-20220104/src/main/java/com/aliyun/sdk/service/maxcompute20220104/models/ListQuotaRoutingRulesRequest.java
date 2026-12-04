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
 * {@link ListQuotaRoutingRulesRequest} extends {@link RequestModel}
 *
 * <p>ListQuotaRoutingRulesRequest</p>
 */
public class ListQuotaRoutingRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pathType")
    private String pathType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("quotaPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String quotaPath;

    private ListQuotaRoutingRulesRequest(Builder builder) {
        super(builder);
        this.pathType = builder.pathType;
        this.quotaPath = builder.quotaPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListQuotaRoutingRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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

    public static final class Builder extends Request.Builder<ListQuotaRoutingRulesRequest, Builder> {
        private String pathType; 
        private String quotaPath; 

        private Builder() {
            super();
        } 

        private Builder(ListQuotaRoutingRulesRequest request) {
            super(request);
            this.pathType = request.pathType;
            this.quotaPath = request.quotaPath;
        } 

        /**
         * <p>The quota path type. Only nickname is supported. Default value: nickname.</p>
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
        public ListQuotaRoutingRulesRequest build() {
            return new ListQuotaRoutingRulesRequest(this);
        } 

    } 

}
