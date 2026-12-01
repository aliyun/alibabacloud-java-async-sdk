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
 * {@link DeleteZoneMappingRequest} extends {@link RequestModel}
 *
 * <p>DeleteZoneMappingRequest</p>
 */
public class DeleteZoneMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ZoneMappingId")
    private String zoneMappingId;

    private DeleteZoneMappingRequest(Builder builder) {
        super(builder);
        this.sitePairId = builder.sitePairId;
        this.zoneMappingId = builder.zoneMappingId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteZoneMappingRequest create() {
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
     * @return zoneMappingId
     */
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

    public static final class Builder extends Request.Builder<DeleteZoneMappingRequest, Builder> {
        private String sitePairId; 
        private String zoneMappingId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteZoneMappingRequest request) {
            super(request);
            this.sitePairId = request.sitePairId;
            this.zoneMappingId = request.zoneMappingId;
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
         * <p>The zone mapping ID.</p>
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
        public DeleteZoneMappingRequest build() {
            return new DeleteZoneMappingRequest(this);
        } 

    } 

}
