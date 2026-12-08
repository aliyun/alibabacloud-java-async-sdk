// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link GetSamlIdpMetadataRequest} extends {@link RequestModel}
 *
 * <p>GetSamlIdpMetadataRequest</p>
 */
public class GetSamlIdpMetadataRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DirectoryId")
    private String directoryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private GetSamlIdpMetadataRequest(Builder builder) {
        super(builder);
        this.directoryId = builder.directoryId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSamlIdpMetadataRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return directoryId
     */
    public String getDirectoryId() {
        return this.directoryId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<GetSamlIdpMetadataRequest, Builder> {
        private String directoryId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(GetSamlIdpMetadataRequest request) {
            super(request);
            this.directoryId = request.directoryId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The ID of the office network for which you want to query the SAML IdP metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-66xxxx</p>
         */
        public Builder directoryId(String directoryId) {
            this.putQueryParameter("DirectoryId", directoryId);
            this.directoryId = directoryId;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public GetSamlIdpMetadataRequest build() {
            return new GetSamlIdpMetadataRequest(this);
        } 

    } 

}
