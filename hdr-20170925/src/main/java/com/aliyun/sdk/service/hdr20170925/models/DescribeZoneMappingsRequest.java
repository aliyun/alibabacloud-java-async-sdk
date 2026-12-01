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
 * {@link DescribeZoneMappingsRequest} extends {@link RequestModel}
 *
 * <p>DescribeZoneMappingsRequest</p>
 */
public class DescribeZoneMappingsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    private DescribeZoneMappingsRequest(Builder builder) {
        super(builder);
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeZoneMappingsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<DescribeZoneMappingsRequest, Builder> {
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeZoneMappingsRequest request) {
            super(request);
            this.sitePairId = request.sitePairId;
        } 

        /**
         * <p>The site pair ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putBodyParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        @Override
        public DescribeZoneMappingsRequest build() {
            return new DescribeZoneMappingsRequest(this);
        } 

    } 

}
