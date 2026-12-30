// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.modelstudio20260210.models;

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
 * {@link QueryPayAsYouGoQuotaRuleRequest} extends {@link RequestModel}
 *
 * <p>QueryPayAsYouGoQuotaRuleRequest</p>
 */
public class QueryPayAsYouGoQuotaRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accSubObjType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accSubObjType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accSubObjValues")
    private java.util.List<String> accSubObjValues;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("billTime")
    private String billTime;

    private QueryPayAsYouGoQuotaRuleRequest(Builder builder) {
        super(builder);
        this.accSubObjType = builder.accSubObjType;
        this.accSubObjValues = builder.accSubObjValues;
        this.billTime = builder.billTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryPayAsYouGoQuotaRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accSubObjType
     */
    public String getAccSubObjType() {
        return this.accSubObjType;
    }

    /**
     * @return accSubObjValues
     */
    public java.util.List<String> getAccSubObjValues() {
        return this.accSubObjValues;
    }

    /**
     * @return billTime
     */
    public String getBillTime() {
        return this.billTime;
    }

    public static final class Builder extends Request.Builder<QueryPayAsYouGoQuotaRuleRequest, Builder> {
        private String accSubObjType; 
        private java.util.List<String> accSubObjValues; 
        private String billTime; 

        private Builder() {
            super();
        } 

        private Builder(QueryPayAsYouGoQuotaRuleRequest request) {
            super(request);
            this.accSubObjType = request.accSubObjType;
            this.accSubObjValues = request.accSubObjValues;
            this.billTime = request.billTime;
        } 

        /**
         * <p>The budget object type. Valid values:</p>
         * <ul>
         * <li><p>uid</p>
         * </li>
         * <li><p>workSpaceId</p>
         * </li>
         * <li><p>apiKeyId</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>workSpaceId</p>
         */
        public Builder accSubObjType(String accSubObjType) {
            this.putQueryParameter("accSubObjType", accSubObjType);
            this.accSubObjType = accSubObjType;
            return this;
        }

        /**
         * <p>The list of budget objects.</p>
         * <ul>
         * <li><p>When accSubObjType is set to uid, specify the UID of the Alibaba Cloud account that initiates the request.</p>
         * </li>
         * <li><p>When accSubObjType is set to workSpaceId, specify the workspace ID.</p>
         * </li>
         * <li><p>When accSubObjType is set to apiKeyId, specify the API key ID.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ws-123abc&quot;]</p>
         */
        public Builder accSubObjValues(java.util.List<String> accSubObjValues) {
            String accSubObjValuesShrink = shrink(accSubObjValues, "accSubObjValues", "json");
            this.putQueryParameter("accSubObjValues", accSubObjValuesShrink);
            this.accSubObjValues = accSubObjValues;
            return this;
        }

        /**
         * <p>The billing cycle. Format: yyyy-MM-dd HH:mm:ss.</p>
         * <blockquote>
         * <ul>
         * <li>If this parameter is left empty, the current time is used by default to locate the billing cycle for rules and cumulative amounts.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01 00:00:00</p>
         */
        public Builder billTime(String billTime) {
            this.putQueryParameter("billTime", billTime);
            this.billTime = billTime;
            return this;
        }

        @Override
        public QueryPayAsYouGoQuotaRuleRequest build() {
            return new QueryPayAsYouGoQuotaRuleRequest(this);
        } 

    } 

}
