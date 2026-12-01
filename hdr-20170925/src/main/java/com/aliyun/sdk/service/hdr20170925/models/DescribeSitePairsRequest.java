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
 * {@link DescribeSitePairsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSitePairsRequest</p>
 */
public class DescribeSitePairsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SitePairType")
    private String sitePairType;

    private DescribeSitePairsRequest(Builder builder) {
        super(builder);
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sitePairType = builder.sitePairType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSitePairsRequest create() {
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
     * @return sitePairType
     */
    public String getSitePairType() {
        return this.sitePairType;
    }

    public static final class Builder extends Request.Builder<DescribeSitePairsRequest, Builder> {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String sitePairType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSitePairsRequest request) {
            super(request);
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sitePairType = request.sitePairType;
        } 

        /**
         * <p>Current page number.</p>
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
         * <p>Number of entries per page for paged query. Default value is 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Site pair type</p>
         * 
         * <strong>example:</strong>
         * <p>cloud2cloud</p>
         */
        public Builder sitePairType(String sitePairType) {
            this.putQueryParameter("SitePairType", sitePairType);
            this.sitePairType = sitePairType;
            return this;
        }

        @Override
        public DescribeSitePairsRequest build() {
            return new DescribeSitePairsRequest(this);
        } 

    } 

}
