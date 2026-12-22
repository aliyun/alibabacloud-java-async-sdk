// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link ListDoctorHiveTablesRequest} extends {@link RequestModel}
 *
 * <p>ListDoctorHiveTablesRequest</p>
 */
public class ListDoctorHiveTablesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DateTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dateTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderType")
    private String orderType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TableNames")
    private java.util.List<String> tableNames;

    private ListDoctorHiveTablesRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.dateTime = builder.dateTime;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.orderBy = builder.orderBy;
        this.orderType = builder.orderType;
        this.regionId = builder.regionId;
        this.tableNames = builder.tableNames;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDoctorHiveTablesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return dateTime
     */
    public String getDateTime() {
        return this.dateTime;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return orderType
     */
    public String getOrderType() {
        return this.orderType;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tableNames
     */
    public java.util.List<String> getTableNames() {
        return this.tableNames;
    }

    public static final class Builder extends Request.Builder<ListDoctorHiveTablesRequest, Builder> {
        private String clusterId; 
        private String dateTime; 
        private Integer maxResults; 
        private String nextToken; 
        private String orderBy; 
        private String orderType; 
        private String regionId; 
        private java.util.List<String> tableNames; 

        private Builder() {
            super();
        } 

        private Builder(ListDoctorHiveTablesRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.dateTime = request.dateTime;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.orderBy = request.orderBy;
            this.orderType = request.orderType;
            this.regionId = request.regionId;
            this.tableNames = request.tableNames;
        } 

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-b933c5aac8fe****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The date and time in ISO 8601 format. Example: 2023-01-01 represents January 1, 2023.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-01-01</p>
         */
        public Builder dateTime(String dateTime) {
            this.putQueryParameter("DateTime", dateTime);
            this.dateTime = dateTime;
            return this;
        }

        /**
         * <p>The maximum number of records to return in a single request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token that specifies the starting position for the next query.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The sort criterion. Valid values:</p>
         * <ul>
         * <li>partitionNum: the number of partitions.</li>
         * <li>totalFileCount: the total number of files.</li>
         * <li>largeFileCount: the number of large files. A large file is larger than 1 GB in size.</li>
         * <li>mediumFileCount: the number of medium files. A medium file is 128 MB to 1 GB in size.</li>
         * <li>smallFileCount: the number of small files. A small file is 10 MB to 128 MB in size.</li>
         * <li>tinyFileCount: the number of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
         * <li>emptyFileCount: the number of empty files. An empty file is 0 MB in size.</li>
         * <li>largeFileRatio: the proportion of large files. A large file is larger than 1 GB in size.</li>
         * <li>mediumFileRatio: the proportion of medium files. A medium file is 128 MB to 1 GB in size.</li>
         * <li>smallFileRatio: the proportion of small files. A small file is 10 MB to 128 MB in size.</li>
         * <li>tinyFileRatio: the proportion of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
         * <li>emptyFileRatio: the proportion of empty files. An empty file is 0 MB in size.</li>
         * <li>hotDataSize: the size of hot data. Hot data refers to data accessed within the last 7 days.</li>
         * <li>warmDataSize: the size of warm data. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
         * <li>coldDataSize: the size of cold data. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
         * <li>freezeDataSize: the size of frozen data. Frozen data refers to data not accessed within the last 90 days.</li>
         * <li>totalDataSize: the total data size.</li>
         * <li>hotDataRatio: the proportion of hot data. Hot data refers to data accessed within the last 7 days.</li>
         * <li>warmDataRatio: the proportion of warm data. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
         * <li>coldDataRatio: the proportion of cold data. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
         * <li>freezeDataRatio: the proportion of frozen data. Frozen data refers to data not accessed within the last 90 days.</li>
         * <li>totalFileDayGrowthCount: the daily increment of the total number of files.</li>
         * <li>largeFileDayGrowthCount: the daily increment of the number of large files. A large file is larger than 1 GB in size.</li>
         * <li>mediumFileDayGrowthCount: the daily increment of the number of medium files. A medium file is 128 MB to 1 GB in size.</li>
         * <li>smallFileDayGrowthCount: the daily increment of the number of small files. A small file is 10 MB to 128 MB in size.</li>
         * <li>tinyFileDayGrowthCount: the daily increment of the number of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
         * <li>emptyFileDayGrowthCount: the daily increment of the number of empty files. An empty file is 0 MB in size.</li>
         * <li>hotDataDayGrowthSize: the daily increment of the hot data size. Hot data refers to data accessed within the last 7 days.</li>
         * <li>warmDataDayGrowthSize: the daily increment of the warm data size. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
         * <li>coldDataDayGrowthSize: the daily increment of the cold data size. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
         * <li>freezeDataDayGrowthSize: the daily increment of the frozen data size. Frozen data refers to data not accessed within the last 90 days.</li>
         * <li>totalDataDayGrowthSize: the daily increment of the total data size.</li>
         * <li>totalFileCountDayGrowthRatio: the day-over-day growth rate of the total number of files.</li>
         * <li>largeFileCountDayGrowthRatio: the day-over-day growth rate of the number of large files. A large file is larger than 1 GB in size.</li>
         * <li>mediumFileCountDayGrowthRatio: the day-over-day growth rate of the number of medium files. A medium file is 128 MB to 1 GB in size.</li>
         * <li>smallFileCountDayGrowthRatio: the day-over-day growth rate of the number of small files. A small file is 10 MB to 128 MB in size.</li>
         * <li>tinyFileCountDayGrowthRatio: the day-over-day growth rate of the number of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
         * <li>emptyFileCountDayGrowthRatio: the day-over-day growth rate of the number of empty files. An empty file is 0 MB in size.</li>
         * <li>hotDataSizeDayGrowthRatio: the day-over-day growth rate of the hot data size. Hot data refers to data accessed within the last 7 days.</li>
         * <li>warmDataSizeDayGrowthRatio: the day-over-day growth rate of the warm data size. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
         * <li>coldDataSizeDayGrowthRatio: the day-over-day growth rate of the cold data size. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
         * <li>freezeDataSizeDayGrowthRatio: the day-over-day growth rate of the frozen data size. Frozen data refers to data not accessed within the last 90 days.</li>
         * <li>totalDataSizeDayGrowthRatio: the day-over-day growth rate of the total data size.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>totalFileCount</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The sort order. Valid values:</p>
         * <ul>
         * <li><p>ASC: ascending order.</p>
         * </li>
         * <li><p>DESC: descending order.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASC</p>
         */
        public Builder orderType(String orderType) {
            this.putQueryParameter("OrderType", orderType);
            this.orderType = orderType;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The list of table names used to filter the results.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;dw.dwd_creta_service_order_long_renew_long_da&quot;]</p>
         */
        public Builder tableNames(java.util.List<String> tableNames) {
            this.putQueryParameter("TableNames", tableNames);
            this.tableNames = tableNames;
            return this;
        }

        @Override
        public ListDoctorHiveTablesRequest build() {
            return new ListDoctorHiveTablesRequest(this);
        } 

    } 

}
