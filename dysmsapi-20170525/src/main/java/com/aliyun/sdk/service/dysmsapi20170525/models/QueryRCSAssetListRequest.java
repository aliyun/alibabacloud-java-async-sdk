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
 * {@link QueryRCSAssetListRequest} extends {@link RequestModel}
 *
 * <p>QueryRCSAssetListRequest</p>
 */
public class QueryRCSAssetListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetCode")
    private String assetCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpireStatus")
    private Long expireStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    private QueryRCSAssetListRequest(Builder builder) {
        super(builder);
        this.assetCode = builder.assetCode;
        this.expireStatus = builder.expireStatus;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
        this.signName = builder.signName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryRCSAssetListRequest create() {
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
     * @return expireStatus
     */
    public Long getExpireStatus() {
        return this.expireStatus;
    }

    /**
     * @return pageNo
     */
    public Long getPageNo() {
        return this.pageNo;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    public static final class Builder extends Request.Builder<QueryRCSAssetListRequest, Builder> {
        private String assetCode; 
        private Long expireStatus; 
        private Long pageNo; 
        private Long pageSize; 
        private String signName; 

        private Builder() {
            super();
        } 

        private Builder(QueryRCSAssetListRequest request) {
            super(request);
            this.assetCode = request.assetCode;
            this.expireStatus = request.expireStatus;
            this.pageNo = request.pageNo;
            this.pageSize = request.pageSize;
            this.signName = request.signName;
        } 

        /**
         * <p>The asset code. This parameter is required and can be up to 64 characters in length. This code is returned when you create an asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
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
         * <p>The expiration status filter. If this parameter is not specified, all assets are returned. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: not expired.</li>
         * <li><strong>1</strong>: expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder expireStatus(Long expireStatus) {
            this.putQueryParameter("ExpireStatus", expireStatus);
            this.expireStatus = expireStatus;
            return this;
        }

        /**
         * <p>The current page number, starting from 1. The value must be greater than 0.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNo(Long pageNo) {
            this.putQueryParameter("PageNo", pageNo);
            this.pageNo = pageNo;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 50.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The signature name. This parameter is required and can be up to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Chinese_Signature</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        @Override
        public QueryRCSAssetListRequest build() {
            return new QueryRCSAssetListRequest(this);
        } 

    } 

}
