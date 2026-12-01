// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeSitePairStatisticsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSitePairStatisticsRequest</p>
 */
public class DescribeSitePairStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    private DescribeSitePairStatisticsRequest(Builder builder) {
        super(builder);
        this.securityToken = builder.securityToken;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSitePairStatisticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<DescribeSitePairStatisticsRequest, Builder> {
        private String securityToken; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSitePairStatisticsRequest request) {
            super(request);
            this.securityToken = request.securityToken;
            this.sitePairId = request.sitePairId;
        } 

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>ID of the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0005qxusucbp8acutbrv</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putQueryParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        @Override
        public DescribeSitePairStatisticsRequest build() {
            return new DescribeSitePairStatisticsRequest(this);
        } 

    } 

}
