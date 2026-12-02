// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link GetRealtimeDeliveryFieldRequest} extends {@link RequestModel}
 *
 * <p>GetRealtimeDeliveryFieldRequest</p>
 */
public class GetRealtimeDeliveryFieldRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String businessType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteId")
    private String siteId;

    private GetRealtimeDeliveryFieldRequest(Builder builder) {
        super(builder);
        this.businessType = builder.businessType;
        this.siteId = builder.siteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRealtimeDeliveryFieldRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessType
     */
    public String getBusinessType() {
        return this.businessType;
    }

    /**
     * @return siteId
     */
    public String getSiteId() {
        return this.siteId;
    }

    public static final class Builder extends Request.Builder<GetRealtimeDeliveryFieldRequest, Builder> {
        private String businessType; 
        private String siteId; 

        private Builder() {
            super();
        } 

        private Builder(GetRealtimeDeliveryFieldRequest request) {
            super(request);
            this.businessType = request.businessType;
            this.siteId = request.siteId;
        } 

        /**
         * <p>The business type. Valid values:</p>
         * <ul>
         * <li><strong>dcdn_log_access_l1</strong> (default): Access logs.</li>
         * <li><strong>dcdn_log_er</strong>: Edge Routine logs.</li>
         * <li><strong>dcdn_log_waf</strong>: security protection logs.</li>
         * <li><strong>dcdn_log_ipa</strong>: Layer 4 acceleration logs.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dcdn_log_er</p>
         */
        public Builder businessType(String businessType) {
            this.putQueryParameter("BusinessType", businessType);
            this.businessType = businessType;
            return this;
        }

        /**
         * <p>The site ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123</p>
         */
        public Builder siteId(String siteId) {
            this.putQueryParameter("SiteId", siteId);
            this.siteId = siteId;
            return this;
        }

        @Override
        public GetRealtimeDeliveryFieldRequest build() {
            return new GetRealtimeDeliveryFieldRequest(this);
        } 

    } 

}
