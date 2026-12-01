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
 * {@link DescribeRecoveryPlansRequest} extends {@link RequestModel}
 *
 * <p>DescribeRecoveryPlansRequest</p>
 */
public class DescribeRecoveryPlansRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    private DescribeRecoveryPlansRequest(Builder builder) {
        super(builder);
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRecoveryPlansRequest create() {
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
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<DescribeRecoveryPlansRequest, Builder> {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRecoveryPlansRequest request) {
            super(request);
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sitePairId = request.sitePairId;
        } 

        /**
         * <p>The page number settings for paging in a paged query. Default value: 1.</p>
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
         * <p>The number of entries per page settings for paging in a paged query. Default value: 10.</p>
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
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0005qxusucbii5ab6wuj</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putQueryParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        @Override
        public DescribeRecoveryPlansRequest build() {
            return new DescribeRecoveryPlansRequest(this);
        } 

    } 

}
