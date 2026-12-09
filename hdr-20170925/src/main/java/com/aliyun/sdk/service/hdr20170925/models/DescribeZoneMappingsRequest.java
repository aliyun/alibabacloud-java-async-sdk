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

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SiteScopeType")
    private String siteScopeType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ZoneMappingId")
    private String zoneMappingId;

    private DescribeZoneMappingsRequest(Builder builder) {
        super(builder);
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
        this.zoneMappingId = builder.zoneMappingId;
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

    /**
     * @return siteScopeType
     */
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

    /**
     * @return zoneMappingId
     */
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

    public static final class Builder extends Request.Builder<DescribeZoneMappingsRequest, Builder> {
        private String sitePairId; 
        private String siteScopeType; 
        private String zoneMappingId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeZoneMappingsRequest request) {
            super(request);
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
            this.zoneMappingId = request.zoneMappingId;
        } 

        /**
         * <p>The ID of the site pair.</p>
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

        /**
         * <p>The resource mapping type. Valid values: DR: production to disaster recovery. DRILL: production to drill. PRODUCT: non-cloud to Alibaba Cloud. Default value: DR.</p>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        public Builder siteScopeType(String siteScopeType) {
            this.putBodyParameter("SiteScopeType", siteScopeType);
            this.siteScopeType = siteScopeType;
            return this;
        }

        /**
         * <p>The ID of the zone mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>zm-00000000001</p>
         */
        public Builder zoneMappingId(String zoneMappingId) {
            this.putBodyParameter("ZoneMappingId", zoneMappingId);
            this.zoneMappingId = zoneMappingId;
            return this;
        }

        @Override
        public DescribeZoneMappingsRequest build() {
            return new DescribeZoneMappingsRequest(this);
        } 

    } 

}
