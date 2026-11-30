// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link ListVideoAutoFlipJobRequest} extends {@link RequestModel}
 *
 * <p>ListVideoAutoFlipJobRequest</p>
 */
public class ListVideoAutoFlipJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(maxLength = 32)
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("YikeLang")
    private String yikeLang;

    private ListVideoAutoFlipJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.status = builder.status;
        this.yikeLang = builder.yikeLang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVideoAutoFlipJobRequest create() {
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
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return yikeLang
     */
    public String getYikeLang() {
        return this.yikeLang;
    }

    public static final class Builder extends Request.Builder<ListVideoAutoFlipJobRequest, Builder> {
        private String regionId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String status; 
        private String yikeLang; 

        private Builder() {
            super();
        } 

        private Builder(ListVideoAutoFlipJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.status = request.status;
            this.yikeLang = request.yikeLang;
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
         * <p>页码，从 1 开始，省略默认 1，显式 null 不合法。偏移量 (PageNumber-1)*PageSize 不得超过 2147483647。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>每页数量，省略默认 20，显式 null 不合法。</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>按任务状态筛选：CREATED、EXECUTING、FINISHED、FAILED；不区分大小写，忽略首尾空白，不传或空白查询全部。不得含控制字符。为保留后端大小写兼容性，此处不配置平台严格枚举。</p>
         * 
         * <strong>example:</strong>
         * <p>FINISHED</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>可选的展示错误语言，例如 zh-CN、en-US；只影响展示文案，不改变错误码或任务状态。</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder yikeLang(String yikeLang) {
            this.putQueryParameter("YikeLang", yikeLang);
            this.yikeLang = yikeLang;
            return this;
        }

        @Override
        public ListVideoAutoFlipJobRequest build() {
            return new ListVideoAutoFlipJobRequest(this);
        } 

    } 

}
