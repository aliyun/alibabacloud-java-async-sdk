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
 * {@link CreateZoneMappingRequest} extends {@link RequestModel}
 *
 * <p>CreateZoneMappingRequest</p>
 */
public class CreateZoneMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimaryZoneId")
    private String primaryZoneId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String secondaryZoneId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    private CreateZoneMappingRequest(Builder builder) {
        super(builder);
        this.primaryZoneId = builder.primaryZoneId;
        this.secondaryZoneId = builder.secondaryZoneId;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateZoneMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return primaryZoneId
     */
    public String getPrimaryZoneId() {
        return this.primaryZoneId;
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

    public static final class Builder extends Request.Builder<CreateZoneMappingRequest, Builder> {
        private String primaryZoneId; 
        private String secondaryZoneId; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(CreateZoneMappingRequest request) {
            super(request);
            this.primaryZoneId = request.primaryZoneId;
            this.secondaryZoneId = request.secondaryZoneId;
            this.sitePairId = request.sitePairId;
        } 

        /**
         * <p>The zone ID of the production site. In non-cloud-to-Alibaba Cloud (onpremise2cloud) scenarios, the production site may not have a zone ID.</p>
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
        public CreateZoneMappingRequest build() {
            return new CreateZoneMappingRequest(this);
        } 

    } 

}
