// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudauth20190307.models;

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
 * {@link DescribeMetaStatisticsPageListRequest} extends {@link RequestModel}
 *
 * <p>DescribeMetaStatisticsPageListRequest</p>
 */
public class DescribeMetaStatisticsPageListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Api")
    @com.aliyun.core.annotation.Validation(required = true)
    private String api;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startDate;

    private DescribeMetaStatisticsPageListRequest(Builder builder) {
        super(builder);
        this.api = builder.api;
        this.currentPage = builder.currentPage;
        this.endDate = builder.endDate;
        this.pageSize = builder.pageSize;
        this.startDate = builder.startDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMetaStatisticsPageListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return api
     */
    public String getApi() {
        return this.api;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return endDate
     */
    public Long getEndDate() {
        return this.endDate;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return startDate
     */
    public Long getStartDate() {
        return this.startDate;
    }

    public static final class Builder extends Request.Builder<DescribeMetaStatisticsPageListRequest, Builder> {
        private String api; 
        private Integer currentPage; 
        private Long endDate; 
        private Integer pageSize; 
        private Long startDate; 

        private Builder() {
            super();
        } 

        private Builder(DescribeMetaStatisticsPageListRequest request) {
            super(request);
            this.api = request.api;
            this.currentPage = request.currentPage;
            this.endDate = request.endDate;
            this.pageSize = request.pageSize;
            this.startDate = request.startDate;
        } 

        /**
         * <p>The product API. Valid values:</p>
         * <ul>
         * <li><strong>ID_CARD_2_META</strong>: Two-element verification for ID cards.</li>
         * <li><strong>ID_PERIOD</strong>: Validity period verification for ID cards.</li>
         * <li><strong>MOBILE_ONLINE_LENGTH</strong>: Mobile number in-network duration.</li>
         * <li><strong>MOBILE_ONLINE_STATUS</strong>: Mobile number in-network status.</li>
         * <li><strong>MOBILE_3_META_SIMPLE</strong>: Simplified three-element verification for mobile numbers.</li>
         * <li><strong>MOBILE_3_META</strong>: Detailed three-element verification for mobile numbers.</li>
         * <li><strong>MOBILE_2_META</strong>: Two-element verification for mobile numbers.</li>
         * <li><strong>BANK_CARD_N_META</strong>: Detailed verification for bank cards.</li>
         * <li><strong>MOBILE_DETECT</strong>: Mobile number detection. </li>
         * <li><strong>VEHICLE_N_META</strong>: Enhanced element verification for vehicles.</li>
         * <li><strong>VEHICLE_PENTA_INFO</strong>: Five-element information recognition for vehicles.</li>
         * <li><strong>VEHICLE_LICENSE_INFO</strong>: Vehicle information recognition.</li>
         * <li><strong>VEHICLE_INSURE_DATE</strong>: Vehicle insurance date query.</li>
         * <li><strong>VEHICLE_CHECK</strong>: Element verification for vehicles.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ID_PERIOD</p>
         */
        public Builder api(String api) {
            this.putQueryParameter("Api", api);
            this.api = api;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The end time of the query. The value is a UNIX timestamp.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1737561599999</p>
         */
        public Builder endDate(Long endDate) {
            this.putQueryParameter("EndDate", endDate);
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * <p>This parameter is required.</p>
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
         * <p>The start time of the query. The timestamp is in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1760112000000</p>
         */
        public Builder startDate(Long startDate) {
            this.putQueryParameter("StartDate", startDate);
            this.startDate = startDate;
            return this;
        }

        @Override
        public DescribeMetaStatisticsPageListRequest build() {
            return new DescribeMetaStatisticsPageListRequest(this);
        } 

    } 

}
