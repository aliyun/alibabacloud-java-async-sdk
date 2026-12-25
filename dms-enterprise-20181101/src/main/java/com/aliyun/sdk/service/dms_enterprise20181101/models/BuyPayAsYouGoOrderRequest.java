// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link BuyPayAsYouGoOrderRequest} extends {@link RequestModel}
 *
 * <p>BuyPayAsYouGoOrderRequest</p>
 */
public class BuyPayAsYouGoOrderRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CommodityType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String commodityType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InsNum")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer insNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    @com.aliyun.core.annotation.Validation(minimum = 1)
    private Long tid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VersionType")
    private String versionType;

    private BuyPayAsYouGoOrderRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.commodityType = builder.commodityType;
        this.insNum = builder.insNum;
        this.tid = builder.tid;
        this.versionType = builder.versionType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BuyPayAsYouGoOrderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return commodityType
     */
    public String getCommodityType() {
        return this.commodityType;
    }

    /**
     * @return insNum
     */
    public Integer getInsNum() {
        return this.insNum;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    /**
     * @return versionType
     */
    public String getVersionType() {
        return this.versionType;
    }

    public static final class Builder extends Request.Builder<BuyPayAsYouGoOrderRequest, Builder> {
        private String regionId; 
        private String commodityType; 
        private Integer insNum; 
        private Long tid; 
        private String versionType; 

        private Builder() {
            super();
        } 

        private Builder(BuyPayAsYouGoOrderRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.commodityType = request.commodityType;
            this.insNum = request.insNum;
            this.tid = request.tid;
            this.versionType = request.versionType;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The commodity type. Valid values:</p>
         * <ul>
         * <li><strong>versionType</strong>: control mode</li>
         * <li><strong>SensitiveDataProtection</strong>: sensitive data protection</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SensitiveDataProtection</p>
         */
        public Builder commodityType(String commodityType) {
            this.putQueryParameter("CommodityType", commodityType);
            this.commodityType = commodityType;
            return this;
        }

        /**
         * <p>The usage quota for the control mode or sensitive data protection.</p>
         * <blockquote>
         * <p>One quota can be used for only one database instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder insNum(Integer insNum) {
            this.putQueryParameter("InsNum", insNum);
            this.insNum = insNum;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <blockquote>
         * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        /**
         * <p>The type of the control mode. This parameter is required when the commodity type is set to control mode. Valid values:</p>
         * <ul>
         * <li><strong>stand</strong>: stable change</li>
         * <li><strong>safety</strong>: security collaboration</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>stand</p>
         */
        public Builder versionType(String versionType) {
            this.putQueryParameter("VersionType", versionType);
            this.versionType = versionType;
            return this;
        }

        @Override
        public BuyPayAsYouGoOrderRequest build() {
            return new BuyPayAsYouGoOrderRequest(this);
        } 

    } 

}
