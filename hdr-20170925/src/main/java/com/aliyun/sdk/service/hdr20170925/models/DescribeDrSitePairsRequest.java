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
 * {@link DescribeDrSitePairsRequest} extends {@link RequestModel}
 *
 * <p>DescribeDrSitePairsRequest</p>
 */
public class DescribeDrSitePairsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairIds")
    private String sitePairIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairType")
    private String sitePairType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Statistics")
    private Boolean statistics;

    private DescribeDrSitePairsRequest(Builder builder) {
        super(builder);
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sitePairIds = builder.sitePairIds;
        this.sitePairType = builder.sitePairType;
        this.statistics = builder.statistics;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDrSitePairsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return sitePairIds
     */
    public String getSitePairIds() {
        return this.sitePairIds;
    }

    /**
     * @return sitePairType
     */
    public String getSitePairType() {
        return this.sitePairType;
    }

    /**
     * @return statistics
     */
    public Boolean getStatistics() {
        return this.statistics;
    }

    public static final class Builder extends Request.Builder<DescribeDrSitePairsRequest, Builder> {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String sitePairIds; 
        private String sitePairType; 
        private Boolean statistics; 

        private Builder() {
            super();
        } 

        private Builder(DescribeDrSitePairsRequest request) {
            super(request);
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sitePairIds = request.sitePairIds;
            this.sitePairType = request.sitePairType;
            this.statistics = request.statistics;
        } 

        /**
         * <p>The page number of the current page in a paged query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putBodyParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in a paged query. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putBodyParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>format is JSON list String</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3,s-000es8qawka2wsqqsw2a</p>
         */
        public Builder sitePairIds(String sitePairIds) {
            this.putBodyParameter("SitePairIds", sitePairIds);
            this.sitePairIds = sitePairIds;
            return this;
        }

        /**
         * <p>filter by site pair type, split with ,</p>
         * 
         * <strong>example:</strong>
         * <p>zone2zone</p>
         */
        public Builder sitePairType(String sitePairType) {
            this.putBodyParameter("SitePairType", sitePairType);
            this.sitePairType = sitePairType;
            return this;
        }

        /**
         * <p>query statistics</p>
         */
        public Builder statistics(Boolean statistics) {
            this.putBodyParameter("Statistics", statistics);
            this.statistics = statistics;
            return this;
        }

        @Override
        public DescribeDrSitePairsRequest build() {
            return new DescribeDrSitePairsRequest(this);
        } 

    } 

}
