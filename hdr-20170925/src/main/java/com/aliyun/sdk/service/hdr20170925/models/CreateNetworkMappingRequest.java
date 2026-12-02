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
 * {@link CreateNetworkMappingRequest} extends {@link RequestModel}
 *
 * <p>CreateNetworkMappingRequest</p>
 */
public class CreateNetworkMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimaryInfrastructureId")
    private String primaryInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimaryNetworkId")
    private String primaryNetworkId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryInfrastructureId")
    private String secondaryInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryNetworkId")
    private String secondaryNetworkId;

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

    private CreateNetworkMappingRequest(Builder builder) {
        super(builder);
        this.primaryInfrastructureId = builder.primaryInfrastructureId;
        this.primaryNetworkId = builder.primaryNetworkId;
        this.secondaryInfrastructureId = builder.secondaryInfrastructureId;
        this.secondaryNetworkId = builder.secondaryNetworkId;
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
        this.zoneMappingId = builder.zoneMappingId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNetworkMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return primaryInfrastructureId
     */
    public String getPrimaryInfrastructureId() {
        return this.primaryInfrastructureId;
    }

    /**
     * @return primaryNetworkId
     */
    public String getPrimaryNetworkId() {
        return this.primaryNetworkId;
    }

    /**
     * @return secondaryInfrastructureId
     */
    public String getSecondaryInfrastructureId() {
        return this.secondaryInfrastructureId;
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

    /**
     * @return zoneMappingId
     */
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

    public static final class Builder extends Request.Builder<CreateNetworkMappingRequest, Builder> {
        private String primaryInfrastructureId; 
        private String primaryNetworkId; 
        private String secondaryInfrastructureId; 
        private String secondaryNetworkId; 
        private String sitePairId; 
        private String siteScopeType; 
        private String zoneMappingId; 

        private Builder() {
            super();
        } 

        private Builder(CreateNetworkMappingRequest request) {
            super(request);
            this.primaryInfrastructureId = request.primaryInfrastructureId;
            this.primaryNetworkId = request.primaryNetworkId;
            this.secondaryInfrastructureId = request.secondaryInfrastructureId;
            this.secondaryNetworkId = request.secondaryNetworkId;
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
            this.zoneMappingId = request.zoneMappingId;
        } 

        /**
         * <p>The ID of the production site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        public Builder primaryInfrastructureId(String primaryInfrastructureId) {
            this.putBodyParameter("PrimaryInfrastructureId", primaryInfrastructureId);
            this.primaryInfrastructureId = primaryInfrastructureId;
            return this;
        }

        /**
         * <p>The ID of the production site vSwitch.</p>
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
         * <p>The ID of the disaster recovery site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        public Builder secondaryInfrastructureId(String secondaryInfrastructureId) {
            this.putBodyParameter("SecondaryInfrastructureId", secondaryInfrastructureId);
            this.secondaryInfrastructureId = secondaryInfrastructureId;
            return this;
        }

        /**
         * <p>The ID of the disaster recovery site vSwitch.</p>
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
         * <p>The resource mapping type. Valid values: DR: from production to disaster recovery; DRILL: from production to drill; PRODUCT: from non-cloud to Alibaba Cloud. Default value: DR.</p>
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
         * <p>The ID of the zone mapping to which the network mapping belongs. A vSwitch mapping must belong to an existing zone mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>zm-000zdtbvh5vnhdbbdhnv</p>
         */
        public Builder zoneMappingId(String zoneMappingId) {
            this.putBodyParameter("ZoneMappingId", zoneMappingId);
            this.zoneMappingId = zoneMappingId;
            return this;
        }

        @Override
        public CreateNetworkMappingRequest build() {
            return new CreateNetworkMappingRequest(this);
        } 

    } 

}
