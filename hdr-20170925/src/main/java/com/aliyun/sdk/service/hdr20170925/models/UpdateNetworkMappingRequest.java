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
 * {@link UpdateNetworkMappingRequest} extends {@link RequestModel}
 *
 * <p>UpdateNetworkMappingRequest</p>
 */
public class UpdateNetworkMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DrInfrastructureId")
    private String drInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NetworkMappingId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String networkMappingId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimaryNetworkId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primaryNetworkId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductInfrastructureId")
    private String productInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryNetworkId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String secondaryNetworkId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SiteScopeType")
    private String siteScopeType;

    private UpdateNetworkMappingRequest(Builder builder) {
        super(builder);
        this.drInfrastructureId = builder.drInfrastructureId;
        this.networkMappingId = builder.networkMappingId;
        this.primaryNetworkId = builder.primaryNetworkId;
        this.productInfrastructureId = builder.productInfrastructureId;
        this.secondaryNetworkId = builder.secondaryNetworkId;
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateNetworkMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return drInfrastructureId
     */
    public String getDrInfrastructureId() {
        return this.drInfrastructureId;
    }

    /**
     * @return networkMappingId
     */
    public String getNetworkMappingId() {
        return this.networkMappingId;
    }

    /**
     * @return primaryNetworkId
     */
    public String getPrimaryNetworkId() {
        return this.primaryNetworkId;
    }

    /**
     * @return productInfrastructureId
     */
    public String getProductInfrastructureId() {
        return this.productInfrastructureId;
    }

    /**
     * @return secondaryNetworkId
     */
    public String getSecondaryNetworkId() {
        return this.secondaryNetworkId;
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

    public static final class Builder extends Request.Builder<UpdateNetworkMappingRequest, Builder> {
        private String drInfrastructureId; 
        private String networkMappingId; 
        private String primaryNetworkId; 
        private String productInfrastructureId; 
        private String secondaryNetworkId; 
        private String sitePairId; 
        private String siteScopeType; 

        private Builder() {
            super();
        } 

        private Builder(UpdateNetworkMappingRequest request) {
            super(request);
            this.drInfrastructureId = request.drInfrastructureId;
            this.networkMappingId = request.networkMappingId;
            this.primaryNetworkId = request.primaryNetworkId;
            this.productInfrastructureId = request.productInfrastructureId;
            this.secondaryNetworkId = request.secondaryNetworkId;
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
        } 

        /**
         * <p>The ID of the disaster recovery site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        public Builder drInfrastructureId(String drInfrastructureId) {
            this.putBodyParameter("DrInfrastructureId", drInfrastructureId);
            this.drInfrastructureId = drInfrastructureId;
            return this;
        }

        /**
         * <p>The network mapping ID.</p>
         * <p>This parameter is required.</p>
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
         * <p>The vSwitch ID of the production site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1fzplnv9tjfhp3nd9</p>
         */
        public Builder primaryNetworkId(String primaryNetworkId) {
            this.putBodyParameter("PrimaryNetworkId", primaryNetworkId);
            this.primaryNetworkId = primaryNetworkId;
            return this;
        }

        /**
         * <p>The ID of the production site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        public Builder productInfrastructureId(String productInfrastructureId) {
            this.putBodyParameter("ProductInfrastructureId", productInfrastructureId);
            this.productInfrastructureId = productInfrastructureId;
            return this;
        }

        /**
         * <p>The vSwitch ID of the disaster recovery site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-j6cqa0wy6k4uqs0eyok</p>
         */
        public Builder secondaryNetworkId(String secondaryNetworkId) {
            this.putBodyParameter("SecondaryNetworkId", secondaryNetworkId);
            this.secondaryNetworkId = secondaryNetworkId;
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
         * <li>DR: production to disaster recovery</li>
         * <li>DRILL: production to drill</li>
         * <li>PRODUCT: non-cloud to Alibaba Cloud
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
        public UpdateNetworkMappingRequest build() {
            return new UpdateNetworkMappingRequest(this);
        } 

    } 

}
