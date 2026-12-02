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
 * {@link CreateDrSitePairRequest} extends {@link RequestModel}
 *
 * <p>CreateDrSitePairRequest</p>
 */
public class CreateDrSitePairRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoCreateDrVpc")
    private Boolean autoCreateDrVpc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteCloudId")
    private String primarySiteCloudId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primarySiteName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteRegionId")
    private String primarySiteRegionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primarySiteType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteVpcId")
    private String primarySiteVpcId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteZoneId")
    private String primarySiteZoneId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReplicationType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String replicationType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteCloudId")
    private String secondarySiteCloudId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String secondarySiteName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String secondarySiteRegionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteType")
    private String secondarySiteType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteVpcId")
    private String secondarySiteVpcId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteZoneId")
    private String secondarySiteZoneId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairType;

    private CreateDrSitePairRequest(Builder builder) {
        super(builder);
        this.autoCreateDrVpc = builder.autoCreateDrVpc;
        this.primarySiteCloudId = builder.primarySiteCloudId;
        this.primarySiteName = builder.primarySiteName;
        this.primarySiteRegionId = builder.primarySiteRegionId;
        this.primarySiteType = builder.primarySiteType;
        this.primarySiteVpcId = builder.primarySiteVpcId;
        this.primarySiteZoneId = builder.primarySiteZoneId;
        this.replicationType = builder.replicationType;
        this.secondarySiteCloudId = builder.secondarySiteCloudId;
        this.secondarySiteName = builder.secondarySiteName;
        this.secondarySiteRegionId = builder.secondarySiteRegionId;
        this.secondarySiteType = builder.secondarySiteType;
        this.secondarySiteVpcId = builder.secondarySiteVpcId;
        this.secondarySiteZoneId = builder.secondarySiteZoneId;
        this.sitePairType = builder.sitePairType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDrSitePairRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoCreateDrVpc
     */
    public Boolean getAutoCreateDrVpc() {
        return this.autoCreateDrVpc;
    }

    /**
     * @return primarySiteCloudId
     */
    public String getPrimarySiteCloudId() {
        return this.primarySiteCloudId;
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
     * @return replicationType
     */
    public String getReplicationType() {
        return this.replicationType;
    }

    /**
     * @return secondarySiteCloudId
     */
    public String getSecondarySiteCloudId() {
        return this.secondarySiteCloudId;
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
     * @return sitePairType
     */
    public String getSitePairType() {
        return this.sitePairType;
    }

    public static final class Builder extends Request.Builder<CreateDrSitePairRequest, Builder> {
        private Boolean autoCreateDrVpc; 
        private String primarySiteCloudId; 
        private String primarySiteName; 
        private String primarySiteRegionId; 
        private String primarySiteType; 
        private String primarySiteVpcId; 
        private String primarySiteZoneId; 
        private String replicationType; 
        private String secondarySiteCloudId; 
        private String secondarySiteName; 
        private String secondarySiteRegionId; 
        private String secondarySiteType; 
        private String secondarySiteVpcId; 
        private String secondarySiteZoneId; 
        private String sitePairType; 

        private Builder() {
            super();
        } 

        private Builder(CreateDrSitePairRequest request) {
            super(request);
            this.autoCreateDrVpc = request.autoCreateDrVpc;
            this.primarySiteCloudId = request.primarySiteCloudId;
            this.primarySiteName = request.primarySiteName;
            this.primarySiteRegionId = request.primarySiteRegionId;
            this.primarySiteType = request.primarySiteType;
            this.primarySiteVpcId = request.primarySiteVpcId;
            this.primarySiteZoneId = request.primarySiteZoneId;
            this.replicationType = request.replicationType;
            this.secondarySiteCloudId = request.secondarySiteCloudId;
            this.secondarySiteName = request.secondarySiteName;
            this.secondarySiteRegionId = request.secondarySiteRegionId;
            this.secondarySiteType = request.secondarySiteType;
            this.secondarySiteVpcId = request.secondarySiteVpcId;
            this.secondarySiteZoneId = request.secondarySiteZoneId;
            this.sitePairType = request.sitePairType;
        } 

        /**
         * <p>Specifies whether to automatically create a VPC. This feature is not yet available.</p>
         */
        public Builder autoCreateDrVpc(Boolean autoCreateDrVpc) {
            this.putBodyParameter("AutoCreateDrVpc", autoCreateDrVpc);
            this.autoCreateDrVpc = autoCreateDrVpc;
            return this;
        }

        /**
         * <p>The ID of the primary cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>uniq</p>
         */
        public Builder primarySiteCloudId(String primarySiteCloudId) {
            this.putBodyParameter("PrimarySiteCloudId", primarySiteCloudId);
            this.primarySiteCloudId = primarySiteCloudId;
            return this;
        }

        /**
         * <p>The name of the primary site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Product</p>
         */
        public Builder primarySiteName(String primarySiteName) {
            this.putBodyParameter("PrimarySiteName", primarySiteName);
            this.primarySiteName = primarySiteName;
            return this;
        }

        /**
         * <p>The region of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder primarySiteRegionId(String primarySiteRegionId) {
            this.putBodyParameter("PrimarySiteRegionId", primarySiteRegionId);
            this.primarySiteRegionId = primarySiteRegionId;
            return this;
        }

        /**
         * <p>The type of the primary site. Valid values:</p>
         * <ul>
         * <li>cloud: Cloud.</li>
         * <li>on_premise: On-premises data center.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud</p>
         */
        public Builder primarySiteType(String primarySiteType) {
            this.putBodyParameter("PrimarySiteType", primarySiteType);
            this.primarySiteType = primarySiteType;
            return this;
        }

        /**
         * <p>The VPC ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1yi846esc2y08m6ws</p>
         */
        public Builder primarySiteVpcId(String primarySiteVpcId) {
            this.putBodyParameter("PrimarySiteVpcId", primarySiteVpcId);
            this.primarySiteVpcId = primarySiteVpcId;
            return this;
        }

        /**
         * <p>The zone ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        public Builder primarySiteZoneId(String primarySiteZoneId) {
            this.putBodyParameter("PrimarySiteZoneId", primarySiteZoneId);
            this.primarySiteZoneId = primarySiteZoneId;
            return this;
        }

        /**
         * <p>The replication technology type. Valid values:</p>
         * <ul>
         * <li>hdr_ebs: Cloud disk asynchronous replication disaster recovery.</li>
         * <li>hdr_cdp: Continuous replication disaster recovery.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr_ebs</p>
         */
        public Builder replicationType(String replicationType) {
            this.putBodyParameter("ReplicationType", replicationType);
            this.replicationType = replicationType;
            return this;
        }

        /**
         * <p>The ID of the secondary cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>uniq</p>
         */
        public Builder secondarySiteCloudId(String secondarySiteCloudId) {
            this.putBodyParameter("SecondarySiteCloudId", secondarySiteCloudId);
            this.secondarySiteCloudId = secondarySiteCloudId;
            return this;
        }

        /**
         * <p>The name of the secondary site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        public Builder secondarySiteName(String secondarySiteName) {
            this.putBodyParameter("SecondarySiteName", secondarySiteName);
            this.secondarySiteName = secondarySiteName;
            return this;
        }

        /**
         * <p>The region of the secondary site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder secondarySiteRegionId(String secondarySiteRegionId) {
            this.putBodyParameter("SecondarySiteRegionId", secondarySiteRegionId);
            this.secondarySiteRegionId = secondarySiteRegionId;
            return this;
        }

        /**
         * <p>The type of the secondary site. Valid values:</p>
         * <ul>
         * <li>cloud: Cloud.</li>
         * <li>on_premise: On-premises data center.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud</p>
         */
        public Builder secondarySiteType(String secondarySiteType) {
            this.putBodyParameter("SecondarySiteType", secondarySiteType);
            this.secondarySiteType = secondarySiteType;
            return this;
        }

        /**
         * <p>The VPC ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-j6c9tjfhp3nd9bjxh73</p>
         */
        public Builder secondarySiteVpcId(String secondarySiteVpcId) {
            this.putBodyParameter("SecondarySiteVpcId", secondarySiteVpcId);
            this.secondarySiteVpcId = secondarySiteVpcId;
            return this;
        }

        /**
         * <p>The zone ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai-b</p>
         */
        public Builder secondarySiteZoneId(String secondarySiteZoneId) {
            this.putBodyParameter("SecondarySiteZoneId", secondarySiteZoneId);
            this.secondarySiteZoneId = secondarySiteZoneId;
            return this;
        }

        /**
         * <p>The disaster recovery type. Valid values:</p>
         * <ul>
         * <li>zone2zone: Cross-zone disaster recovery.</li>
         * <li>cloud2cloud: Cross-region disaster recovery.</li>
         * <li>cross2cloud: Cross-cloud disaster recovery.</li>
         * <li>onpremise2cloud: On-premises to Alibaba Cloud disaster recovery.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>zone2zone</p>
         */
        public Builder sitePairType(String sitePairType) {
            this.putBodyParameter("SitePairType", sitePairType);
            this.sitePairType = sitePairType;
            return this;
        }

        @Override
        public CreateDrSitePairRequest build() {
            return new CreateDrSitePairRequest(this);
        } 

    } 

}
