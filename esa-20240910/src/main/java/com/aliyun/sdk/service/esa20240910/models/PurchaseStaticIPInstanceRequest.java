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
 * {@link PurchaseStaticIPInstanceRequest} extends {@link RequestModel}
 *
 * <p>PurchaseStaticIPInstanceRequest</p>
 */
public class PurchaseStaticIPInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String siteInstanceId;

    private PurchaseStaticIPInstanceRequest(Builder builder) {
        super(builder);
        this.siteInstanceId = builder.siteInstanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PurchaseStaticIPInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return siteInstanceId
     */
    public String getSiteInstanceId() {
        return this.siteInstanceId;
    }

    public static final class Builder extends Request.Builder<PurchaseStaticIPInstanceRequest, Builder> {
        private String siteInstanceId; 

        private Builder() {
            super();
        } 

        private Builder(PurchaseStaticIPInstanceRequest request) {
            super(request);
            this.siteInstanceId = request.siteInstanceId;
        } 

        /**
         * <p>The site instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>esa-site-23kde*****</p>
         */
        public Builder siteInstanceId(String siteInstanceId) {
            this.putQueryParameter("SiteInstanceId", siteInstanceId);
            this.siteInstanceId = siteInstanceId;
            return this;
        }

        @Override
        public PurchaseStaticIPInstanceRequest build() {
            return new PurchaseStaticIPInstanceRequest(this);
        } 

    } 

}
