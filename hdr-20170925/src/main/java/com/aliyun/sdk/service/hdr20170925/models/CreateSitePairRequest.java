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
 * {@link CreateSitePairRequest} extends {@link RequestModel}
 *
 * <p>CreateSitePairRequest</p>
 */
public class CreateSitePairRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrimarySiteName")
    private String primarySiteName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrimarySiteRegionId")
    private String primarySiteRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrimarySiteType")
    private String primarySiteType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrimarySiteVpcId")
    private String primarySiteVpcId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrimarySiteZoneId")
    private String primarySiteZoneId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondarySiteName")
    private String secondarySiteName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondarySiteRegionId")
    private String secondarySiteRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondarySiteType")
    private String secondarySiteType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondarySiteVpcId")
    private String secondarySiteVpcId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondarySiteZoneId")
    private String secondarySiteZoneId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SitePairType")
    private String sitePairType;

    private CreateSitePairRequest(Builder builder) {
        super(builder);
        this.primarySiteName = builder.primarySiteName;
        this.primarySiteRegionId = builder.primarySiteRegionId;
        this.primarySiteType = builder.primarySiteType;
        this.primarySiteVpcId = builder.primarySiteVpcId;
        this.primarySiteZoneId = builder.primarySiteZoneId;
        this.secondarySiteName = builder.secondarySiteName;
        this.secondarySiteRegionId = builder.secondarySiteRegionId;
        this.secondarySiteType = builder.secondarySiteType;
        this.secondarySiteVpcId = builder.secondarySiteVpcId;
        this.secondarySiteZoneId = builder.secondarySiteZoneId;
        this.securityToken = builder.securityToken;
        this.sitePairType = builder.sitePairType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSitePairRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return primarySiteName
     */
    public String getPrimarySiteName() {
        return this.primarySiteName;
    }

    /**
     * @return primarySiteRegionId
     */
    public String getPrimarySiteRegionId() {
        return this.primarySiteRegionId;
    }

    /**
     * @return primarySiteType
     */
    public String getPrimarySiteType() {
        return this.primarySiteType;
    }

    /**
     * @return primarySiteVpcId
     */
    public String getPrimarySiteVpcId() {
        return this.primarySiteVpcId;
    }

    /**
     * @return primarySiteZoneId
     */
    public String getPrimarySiteZoneId() {
        return this.primarySiteZoneId;
    }

    /**
     * @return secondarySiteName
     */
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    /**
     * @return secondarySiteRegionId
     */
    public String getSecondarySiteRegionId() {
        return this.secondarySiteRegionId;
    }

    /**
     * @return secondarySiteType
     */
    public String getSecondarySiteType() {
        return this.secondarySiteType;
    }

    /**
     * @return secondarySiteVpcId
     */
    public String getSecondarySiteVpcId() {
        return this.secondarySiteVpcId;
    }

    /**
     * @return secondarySiteZoneId
     */
    public String getSecondarySiteZoneId() {
        return this.secondarySiteZoneId;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return sitePairType
     */
    public String getSitePairType() {
        return this.sitePairType;
    }

    public static final class Builder extends Request.Builder<CreateSitePairRequest, Builder> {
        private String primarySiteName; 
        private String primarySiteRegionId; 
        private String primarySiteType; 
        private String primarySiteVpcId; 
        private String primarySiteZoneId; 
        private String secondarySiteName; 
        private String secondarySiteRegionId; 
        private String secondarySiteType; 
        private String secondarySiteVpcId; 
        private String secondarySiteZoneId; 
        private String securityToken; 
        private String sitePairType; 

        private Builder() {
            super();
        } 

        private Builder(CreateSitePairRequest request) {
            super(request);
            this.primarySiteName = request.primarySiteName;
            this.primarySiteRegionId = request.primarySiteRegionId;
            this.primarySiteType = request.primarySiteType;
            this.primarySiteVpcId = request.primarySiteVpcId;
            this.primarySiteZoneId = request.primarySiteZoneId;
            this.secondarySiteName = request.secondarySiteName;
            this.secondarySiteRegionId = request.secondarySiteRegionId;
            this.secondarySiteType = request.secondarySiteType;
            this.secondarySiteVpcId = request.secondarySiteVpcId;
            this.secondarySiteZoneId = request.secondarySiteZoneId;
            this.securityToken = request.securityToken;
            this.sitePairType = request.sitePairType;
        } 

        /**
         * <p>The name of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou Zone G</p>
         */
        public Builder primarySiteName(String primarySiteName) {
            this.putQueryParameter("PrimarySiteName", primarySiteName);
            this.primarySiteName = primarySiteName;
            return this;
        }

        /**
         * <p>The region ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder primarySiteRegionId(String primarySiteRegionId) {
            this.putQueryParameter("PrimarySiteRegionId", primarySiteRegionId);
            this.primarySiteRegionId = primarySiteRegionId;
            return this;
        }

        /**
         * <p>The type of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud</p>
         */
        public Builder primarySiteType(String primarySiteType) {
            this.putQueryParameter("PrimarySiteType", primarySiteType);
            this.primarySiteType = primarySiteType;
            return this;
        }

        /**
         * <p>The VPC ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6j3rao8wkr7hb4uopv2</p>
         */
        public Builder primarySiteVpcId(String primarySiteVpcId) {
            this.putQueryParameter("PrimarySiteVpcId", primarySiteVpcId);
            this.primarySiteVpcId = primarySiteVpcId;
            return this;
        }

        /**
         * <p>The zone ID of the primary site. This parameter is valid only when the site pair type is cross-zone disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-g</p>
         */
        public Builder primarySiteZoneId(String primarySiteZoneId) {
            this.putQueryParameter("PrimarySiteZoneId", primarySiteZoneId);
            this.primarySiteZoneId = primarySiteZoneId;
            return this;
        }

        /**
         * <p>The name of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou Zone F</p>
         */
        public Builder secondarySiteName(String secondarySiteName) {
            this.putQueryParameter("SecondarySiteName", secondarySiteName);
            this.secondarySiteName = secondarySiteName;
            return this;
        }

        /**
         * <p>The region ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder secondarySiteRegionId(String secondarySiteRegionId) {
            this.putQueryParameter("SecondarySiteRegionId", secondarySiteRegionId);
            this.secondarySiteRegionId = secondarySiteRegionId;
            return this;
        }

        /**
         * <p>The type of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud</p>
         */
        public Builder secondarySiteType(String secondarySiteType) {
            this.putQueryParameter("SecondarySiteType", secondarySiteType);
            this.secondarySiteType = secondarySiteType;
            return this;
        }

        /**
         * <p>The VPC ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1wu55gbyqd7gh3yu3ey</p>
         */
        public Builder secondarySiteVpcId(String secondarySiteVpcId) {
            this.putQueryParameter("SecondarySiteVpcId", secondarySiteVpcId);
            this.secondarySiteVpcId = secondarySiteVpcId;
            return this;
        }

        /**
         * <p>The zone ID of the secondary site. This parameter is valid only when the site pair type is cross-zone disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        public Builder secondarySiteZoneId(String secondarySiteZoneId) {
            this.putQueryParameter("SecondarySiteZoneId", secondarySiteZoneId);
            this.secondarySiteZoneId = secondarySiteZoneId;
            return this;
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
         * <p>The site pair type.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud2cloud</p>
         */
        public Builder sitePairType(String sitePairType) {
            this.putQueryParameter("SitePairType", sitePairType);
            this.sitePairType = sitePairType;
            return this;
        }

        @Override
        public CreateSitePairRequest build() {
            return new CreateSitePairRequest(this);
        } 

    } 

}
