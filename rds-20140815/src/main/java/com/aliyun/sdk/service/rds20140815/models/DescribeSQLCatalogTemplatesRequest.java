// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeSQLCatalogTemplatesRequest} extends {@link RequestModel}
 *
 * <p>DescribeSQLCatalogTemplatesRequest</p>
 */
public class DescribeSQLCatalogTemplatesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabaseName")
    private String databaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeSQL")
    private Boolean includeSQL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeTrend")
    private Boolean includeTrend;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SQLType")
    private String SQLType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortBy")
    private String sortBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortOrder")
    private String sortOrder;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TableKeyword")
    private String tableKeyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeBucketInterval")
    private String timeBucketInterval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WindowAnalysis")
    private Boolean windowAnalysis;

    private DescribeSQLCatalogTemplatesRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.databaseName = builder.databaseName;
        this.endTime = builder.endTime;
        this.includeSQL = builder.includeSQL;
        this.includeTrend = builder.includeTrend;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.regionId = builder.regionId;
        this.SQLType = builder.SQLType;
        this.sortBy = builder.sortBy;
        this.sortOrder = builder.sortOrder;
        this.startTime = builder.startTime;
        this.tableKeyword = builder.tableKeyword;
        this.timeBucketInterval = builder.timeBucketInterval;
        this.windowAnalysis = builder.windowAnalysis;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSQLCatalogTemplatesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return databaseName
     */
    public String getDatabaseName() {
        return this.databaseName;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return includeSQL
     */
    public Boolean getIncludeSQL() {
        return this.includeSQL;
    }

    /**
     * @return includeTrend
     */
    public Boolean getIncludeTrend() {
        return this.includeTrend;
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return SQLType
     */
    public String getSQLType() {
        return this.SQLType;
    }

    /**
     * @return sortBy
     */
    public String getSortBy() {
        return this.sortBy;
    }

    /**
     * @return sortOrder
     */
    public String getSortOrder() {
        return this.sortOrder;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return tableKeyword
     */
    public String getTableKeyword() {
        return this.tableKeyword;
    }

    /**
     * @return timeBucketInterval
     */
    public String getTimeBucketInterval() {
        return this.timeBucketInterval;
    }

    /**
     * @return windowAnalysis
     */
    public Boolean getWindowAnalysis() {
        return this.windowAnalysis;
    }

    public static final class Builder extends Request.Builder<DescribeSQLCatalogTemplatesRequest, Builder> {
        private String DBInstanceId; 
        private String databaseName; 
        private String endTime; 
        private Boolean includeSQL; 
        private Boolean includeTrend; 
        private Integer maxResults; 
        private String nextToken; 
        private String regionId; 
        private String SQLType; 
        private String sortBy; 
        private String sortOrder; 
        private String startTime; 
        private String tableKeyword; 
        private String timeBucketInterval; 
        private Boolean windowAnalysis; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSQLCatalogTemplatesRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.databaseName = request.databaseName;
            this.endTime = request.endTime;
            this.includeSQL = request.includeSQL;
            this.includeTrend = request.includeTrend;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.regionId = request.regionId;
            this.SQLType = request.SQLType;
            this.sortBy = request.sortBy;
            this.sortOrder = request.sortOrder;
            this.startTime = request.startTime;
            this.tableKeyword = request.tableKeyword;
            this.timeBucketInterval = request.timeBucketInterval;
            this.windowAnalysis = request.windowAnalysis;
        } 

        /**
         * <p>The ID of the ApsaraDB RDS instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The name of the primary database. This parameter supports single-value exact match filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>example_db</p>
         */
        public Builder databaseName(String databaseName) {
            this.putQueryParameter("DatabaseName", databaseName);
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>The end time of the window. The time must be in RFC 3339 format and include the time zone. The window is left-closed and right-open, with a maximum duration of 7 days.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>Specifies whether to return the parameterized SQL text in window mode. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeSQL(Boolean includeSQL) {
            this.putQueryParameter("IncludeSQL", includeSQL);
            this.includeSQL = includeSQL;
            return this;
        }

        /**
         * <p>Specifies whether to return the bucketed trend for the fixed top 5 members by total execution count in window mode.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeTrend(Boolean includeTrend) {
            this.putQueryParameter("IncludeTrend", includeTrend);
            this.includeTrend = includeTrend;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page. Default value: 100. Maximum value: 500.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The opaque cursor for the next page. If the cursor becomes invalid due to catalog changes, retry the query from the first page.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-from-previous-response</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the region where the instance resides. The request uses the ApsaraDB RDS endpoint of this region.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The SQL type. This parameter supports single-value exact match filtering, such as SELECT.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT</p>
         */
        public Builder SQLType(String SQLType) {
            this.putQueryParameter("SQLType", SQLType);
            this.SQLType = SQLType;
            return this;
        }

        /**
         * <p>The field by which to sort the normal list. Valid values: EXECUTION_COUNT_7D, ERROR_RATE_7D, AVG_LATENCY_US_7D, MAX_LATENCY_US_7D, ROWS_EXAMINED_7D, FIRST_SEEN_AT, and LAST_SEEN_AT. For window analysis, the original interval enumerations are used.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder sortBy(String sortBy) {
            this.putQueryParameter("SortBy", sortBy);
            this.sortBy = sortBy;
            return this;
        }

        /**
         * <p>The sort order for the normal template list. Valid values: ASC and DESC. Default value: DESC. This parameter is not supported for window analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder sortOrder(String sortOrder) {
            this.putQueryParameter("SortOrder", sortOrder);
            this.sortOrder = sortOrder;
            return this;
        }

        /**
         * <p>The start time of the window. The time must be in RFC 3339 format and include the time zone. This parameter is required when WindowAnalysis is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The text keyword of the tables involved in the normal template list. The match is case-sensitive and literal. This parameter does not indicate table member matching and is not supported for window analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder tableKeyword(String tableKeyword) {
            this.putQueryParameter("TableKeyword", tableKeyword);
            this.tableKeyword = tableKeyword;
            return this;
        }

        /**
         * <p>The bucket width for the window trend. Valid values: 1m, 5m, 15m, 1h, 6h, and 1d. By default, the bucket width is adaptive, and the total number of data points is up to 1,000.</p>
         * 
         * <strong>example:</strong>
         * <p>1h</p>
         */
        public Builder timeBucketInterval(String timeBucketInterval) {
            this.putQueryParameter("TimeBucketInterval", timeBucketInterval);
            this.timeBucketInterval = timeBucketInterval;
            return this;
        }

        /**
         * <p>Specifies whether to explicitly enable the selected window analysis. By default, the 7-day profile list is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder windowAnalysis(Boolean windowAnalysis) {
            this.putQueryParameter("WindowAnalysis", windowAnalysis);
            this.windowAnalysis = windowAnalysis;
            return this;
        }

        @Override
        public DescribeSQLCatalogTemplatesRequest build() {
            return new DescribeSQLCatalogTemplatesRequest(this);
        } 

    } 

}
