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
 * {@link QueryRCSAssetDetailRequest} extends {@link RequestModel}
 *
 * <p>QueryRCSAssetDetailRequest</p>
 */
public class QueryRCSAssetDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String assetCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    private QueryRCSAssetDetailRequest(Builder builder) {
        super(builder);
        this.assetCode = builder.assetCode;
        this.signName = builder.signName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryRCSAssetDetailRequest create() {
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

    public static final class Builder extends Request.Builder<QueryRCSAssetDetailRequest, Builder> {
        private String assetCode; 
        private String signName; 

        private Builder() {
            super();
        } 

        private Builder(QueryRCSAssetDetailRequest request) {
            super(request);
            this.assetCode = request.assetCode;
            this.signName = request.signName;
        } 

        /**
         * <p>The asset code. This parameter is required and can be up to 64 characters in length. This code is returned when you create an asset by calling the CreateRCSAsset operation.</p>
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
         * <p>Chinese name example</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        @Override
        public QueryRCSAssetDetailRequest build() {
            return new QueryRCSAssetDetailRequest(this);
        } 

    } 

}
