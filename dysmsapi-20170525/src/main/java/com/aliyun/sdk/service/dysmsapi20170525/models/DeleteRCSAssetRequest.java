// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link DeleteRCSAssetRequest} extends {@link RequestModel}
 *
 * <p>DeleteRCSAssetRequest</p>
 */
public class DeleteRCSAssetRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String assetCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    private DeleteRCSAssetRequest(Builder builder) {
        super(builder);
        this.assetCode = builder.assetCode;
        this.signName = builder.signName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteRCSAssetRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetCode
     */
    public String getAssetCode() {
        return this.assetCode;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    public static final class Builder extends Request.Builder<DeleteRCSAssetRequest, Builder> {
        private String assetCode; 
        private String signName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteRCSAssetRequest request) {
            super(request);
            this.assetCode = request.assetCode;
            this.signName = request.signName;
        } 

        /**
         * <p>The asset code. This parameter is required and can be up to 64 characters in length. The asset code is returned when you call the CreateRCSAsset operation to create an asset.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ASSET_1721932656000a1b2c3</p>
         */
        public Builder assetCode(String assetCode) {
            this.putQueryParameter("AssetCode", assetCode);
            this.assetCode = assetCode;
            return this;
        }

        /**
         * <p>The signature name. This parameter is required and can be up to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        @Override
        public DeleteRCSAssetRequest build() {
            return new DeleteRCSAssetRequest(this);
        } 

    } 

}
