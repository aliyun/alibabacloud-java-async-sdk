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
 * {@link CreateProtectionGroupRequest} extends {@link RequestModel}
 *
 * <p>CreateProtectionGroupRequest</p>
 */
public class CreateProtectionGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DrStorageSetId")
    private String drStorageSetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimaryInfrastructureId")
    private String primaryInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimaryZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primaryZoneId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductStorageSetId")
    private String productStorageSetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReplicaBandwidth")
    private Long replicaBandwidth;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Rpo")
    private Long rpo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryInfrastructureId")
    private String secondaryInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String secondaryZoneId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    private CreateProtectionGroupRequest(Builder builder) {
        super(builder);
        this.drStorageSetId = builder.drStorageSetId;
        this.name = builder.name;
        this.primaryInfrastructureId = builder.primaryInfrastructureId;
        this.primaryZoneId = builder.primaryZoneId;
        this.productStorageSetId = builder.productStorageSetId;
        this.replicaBandwidth = builder.replicaBandwidth;
        this.rpo = builder.rpo;
        this.secondaryInfrastructureId = builder.secondaryInfrastructureId;
        this.secondaryZoneId = builder.secondaryZoneId;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateProtectionGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return drStorageSetId
     */
    public String getDrStorageSetId() {
        return this.drStorageSetId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return primaryInfrastructureId
     */
    public String getPrimaryInfrastructureId() {
        return this.primaryInfrastructureId;
    }

    /**
     * @return primaryZoneId
     */
    public String getPrimaryZoneId() {
        return this.primaryZoneId;
    }

    /**
     * @return productStorageSetId
     */
    public String getProductStorageSetId() {
        return this.productStorageSetId;
    }

    /**
     * @return replicaBandwidth
     */
    public Long getReplicaBandwidth() {
        return this.replicaBandwidth;
    }

    /**
     * @return rpo
     */
    public Long getRpo() {
        return this.rpo;
    }

    /**
     * @return secondaryInfrastructureId
     */
    public String getSecondaryInfrastructureId() {
        return this.secondaryInfrastructureId;
    }

    /**
     * @return secondaryZoneId
     */
    public String getSecondaryZoneId() {
        return this.secondaryZoneId;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<CreateProtectionGroupRequest, Builder> {
        private String drStorageSetId; 
        private String name; 
        private String primaryInfrastructureId; 
        private String primaryZoneId; 
        private String productStorageSetId; 
        private Long replicaBandwidth; 
        private Long rpo; 
        private String secondaryInfrastructureId; 
        private String secondaryZoneId; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(CreateProtectionGroupRequest request) {
            super(request);
            this.drStorageSetId = request.drStorageSetId;
            this.name = request.name;
            this.primaryInfrastructureId = request.primaryInfrastructureId;
            this.primaryZoneId = request.primaryZoneId;
            this.productStorageSetId = request.productStorageSetId;
            this.replicaBandwidth = request.replicaBandwidth;
            this.rpo = request.rpo;
            this.secondaryInfrastructureId = request.secondaryInfrastructureId;
            this.secondaryZoneId = request.secondaryZoneId;
            this.sitePairId = request.sitePairId;
        } 

        /**
         * <p>The storage set ID of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-000000000002</p>
         */
        public Builder drStorageSetId(String drStorageSetId) {
            this.putBodyParameter("DrStorageSetId", drStorageSetId);
            this.drStorageSetId = drStorageSetId;
            return this;
        }

        /**
         * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PG-hkg-example</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The infrastructure ID of the production site. This parameter is used for non-cloud disaster recovery.</p>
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
         * <p>The zone ID of the production site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-d</p>
         */
        public Builder primaryZoneId(String primaryZoneId) {
            this.putBodyParameter("PrimaryZoneId", primaryZoneId);
            this.primaryZoneId = primaryZoneId;
            return this;
        }

        /**
         * <p>The storage set ID of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-000000000001</p>
         */
        public Builder productStorageSetId(String productStorageSetId) {
            this.putBodyParameter("ProductStorageSetId", productStorageSetId);
            this.productStorageSetId = productStorageSetId;
            return this;
        }

        /**
         * <p>The maximum replication bandwidth, in Mbit/s. Valid values: 80 to 640. The value must be a multiple of 8. Default value: 640.</p>
         * 
         * <strong>example:</strong>
         * <p>640</p>
         */
        public Builder replicaBandwidth(Long replicaBandwidth) {
            this.putBodyParameter("ReplicaBandwidth", replicaBandwidth);
            this.replicaBandwidth = replicaBandwidth;
            return this;
        }

        /**
         * <p>The expected recovery point objective (RPO) of the protection group, in seconds. Valid values: 120 to 604800. Default value: 900.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        public Builder rpo(Long rpo) {
            this.putBodyParameter("Rpo", rpo);
            this.rpo = rpo;
            return this;
        }

        /**
         * <p>The infrastructure ID of the disaster recovery site. This parameter is used for non-cloud disaster recovery.</p>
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
         * <p>The zone ID of the disaster recovery site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-c</p>
         */
        public Builder secondaryZoneId(String secondaryZoneId) {
            this.putBodyParameter("SecondaryZoneId", secondaryZoneId);
            this.secondaryZoneId = secondaryZoneId;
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

        @Override
        public CreateProtectionGroupRequest build() {
            return new CreateProtectionGroupRequest(this);
        } 

    } 

}
