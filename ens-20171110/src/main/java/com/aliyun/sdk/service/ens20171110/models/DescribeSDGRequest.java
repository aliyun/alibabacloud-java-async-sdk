// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ens20171110.models;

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
 * {@link DescribeSDGRequest} extends {@link RequestModel}
 *
 * <p>DescribeSDGRequest</p>
 */
public class DescribeSDGRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SDGIds")
    private java.util.List<String> SDGIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SameDiskId")
    private Boolean sameDiskId;

    private DescribeSDGRequest(Builder builder) {
        super(builder);
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.SDGIds = builder.SDGIds;
        this.sameDiskId = builder.sameDiskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSDGRequest create() {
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
     * @return SDGIds
     */
    public java.util.List<String> getSDGIds() {
        return this.SDGIds;
    }

    /**
     * @return sameDiskId
     */
    public Boolean getSameDiskId() {
        return this.sameDiskId;
    }

    public static final class Builder extends Request.Builder<DescribeSDGRequest, Builder> {
        private Integer pageNumber; 
        private Integer pageSize; 
        private java.util.List<String> SDGIds; 
        private Boolean sameDiskId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSDGRequest request) {
            super(request);
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.SDGIds = request.SDGIds;
            this.sameDiskId = request.sameDiskId;
        } 

        /**
         * <p>The page number of the paging query.</p>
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
         * <p>The number of entries per page for the paging query.</p>
         * <p>Default value: 10.</p>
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
         * <p>The IDs of the SDGs to query. By default, all SDGs are queried.</p>
         */
        public Builder SDGIds(java.util.List<String> SDGIds) {
            String SDGIdsShrink = shrink(SDGIds, "SDGIds", "json");
            this.putQueryParameter("SDGIds", SDGIdsShrink);
            this.SDGIds = SDGIds;
            return this;
        }

        /**
         * <p>Specifies whether to query SDGs that use the same base disk as the specified SDG.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Queries SDGs that use the same base disk. In this case, you must specify only one SDG ID in SDGIds.</li>
         * <li><strong>false</strong> (default): Does not filter by base disk and queries based on SDGIds.</li>
         * </ul>
         */
        public Builder sameDiskId(Boolean sameDiskId) {
            this.putQueryParameter("SameDiskId", sameDiskId);
            this.sameDiskId = sameDiskId;
            return this;
        }

        @Override
        public DescribeSDGRequest build() {
            return new DescribeSDGRequest(this);
        } 

    } 

}
