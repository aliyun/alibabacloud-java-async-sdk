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
 * {@link DeleteNetworkMappingRequest} extends {@link RequestModel}
 *
 * <p>DeleteNetworkMappingRequest</p>
 */
public class DeleteNetworkMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NetworkMappingId")
    private String networkMappingId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SiteScopeType")
    private String siteScopeType;

    private DeleteNetworkMappingRequest(Builder builder) {
        super(builder);
        this.networkMappingId = builder.networkMappingId;
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteNetworkMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return networkMappingId
     */
    public String getNetworkMappingId() {
        return this.networkMappingId;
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

    public static final class Builder extends Request.Builder<DeleteNetworkMappingRequest, Builder> {
        private String networkMappingId; 
        private String sitePairId; 
        private String siteScopeType; 

        private Builder() {
            super();
        } 

        private Builder(DeleteNetworkMappingRequest request) {
            super(request);
            this.networkMappingId = request.networkMappingId;
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
        } 

        /**
         * <p>The network mapping ID.</p>
         * 
         * <strong>example:</strong>
         * <p>nm-000lzfxh3rh93zxxz39h</p>
         */
        public Builder networkMappingId(String networkMappingId) {
            this.putBodyParameter("NetworkMappingId", networkMappingId);
            this.networkMappingId = networkMappingId;
            return this;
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

        /**
         * <p>The resource mapping type. Valid values:</p>
         * <ul>
         * <li>DR: Production to disaster recovery.</li>
         * <li>DRILL: Production to drill.</li>
         * <li>PRODUCT: Non-cloud to Alibaba Cloud.
         * Default value: DR.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        public Builder siteScopeType(String siteScopeType) {
            this.putBodyParameter("SiteScopeType", siteScopeType);
            this.siteScopeType = siteScopeType;
            return this;
        }

        @Override
        public DeleteNetworkMappingRequest build() {
            return new DeleteNetworkMappingRequest(this);
        } 

    } 

}
