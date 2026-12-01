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
 * {@link UpdateDrSitePairRequest} extends {@link RequestModel}
 *
 * <p>UpdateDrSitePairRequest</p>
 */
public class UpdateDrSitePairRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySiteName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primarySiteName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySiteName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String secondarySiteName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    private UpdateDrSitePairRequest(Builder builder) {
        super(builder);
        this.primarySiteName = builder.primarySiteName;
        this.secondarySiteName = builder.secondarySiteName;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDrSitePairRequest create() {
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
     * @return secondarySiteName
     */
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<UpdateDrSitePairRequest, Builder> {
        private String primarySiteName; 
        private String secondarySiteName; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDrSitePairRequest request) {
            super(request);
            this.primarySiteName = request.primarySiteName;
            this.secondarySiteName = request.secondarySiteName;
            this.sitePairId = request.sitePairId;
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
        public UpdateDrSitePairRequest build() {
            return new UpdateDrSitePairRequest(this);
        } 

    } 

}
