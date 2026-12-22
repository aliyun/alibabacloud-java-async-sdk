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
 * {@link ListDoctorComputeSummaryRequest} extends {@link RequestModel}
 *
 * <p>ListDoctorComputeSummaryRequest</p>
 */
public class ListDoctorComputeSummaryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ComponentTypes")
    private java.util.List<String> componentTypes;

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

    private ListDoctorComputeSummaryRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.componentTypes = builder.componentTypes;
        this.dateTime = builder.dateTime;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.orderBy = builder.orderBy;
        this.orderType = builder.orderType;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDoctorComputeSummaryRequest create() {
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
     * @return componentTypes
     */
    public java.util.List<String> getComponentTypes() {
        return this.componentTypes;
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

    public static final class Builder extends Request.Builder<ListDoctorComputeSummaryRequest, Builder> {
        private String clusterId; 
        private java.util.List<String> componentTypes; 
        private String dateTime; 
        private Integer maxResults; 
        private String nextToken; 
        private String orderBy; 
        private String orderType; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ListDoctorComputeSummaryRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.componentTypes = request.componentTypes;
            this.dateTime = request.dateTime;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.orderBy = request.orderBy;
            this.orderType = request.orderType;
            this.regionId = request.regionId;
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
         * <p>The type of resource to filter. Valid values:</p>
         * <ul>
         * <li>engine: Filters results by engine type.</li>
         * <li>queue: Filters results by queue.</li>
         * <li>cluster: Displays results for the entire cluster.</li>
         * </ul>
         * <p>If you do not specify this parameter, the information about the entire cluster is displayed by default. Only a single resource type is supported. If you specify multiple resource types, only the first one takes effect.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;queue&quot;]</p>
         */
        public Builder componentTypes(java.util.List<String> componentTypes) {
            this.putQueryParameter("ComponentTypes", componentTypes);
            this.componentTypes = componentTypes;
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
         * <p>The token that indicates the position from which to start reading.</p>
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
         * <p>The sort field. Valid values:</p>
         * <ol>
         * <li>vcoreSeconds: The total CPU usage of the resource.</li>
         * <li>memSeconds: The total memory usage of the resource.</li>
         * <li>vcoreUtilization: The average CPU utilization of the resource. This is equivalent to %CPU in Linux Top.</li>
         * <li>memUtilization: The average memory utilization of the resource.</li>
         * <li>vcoreSecondsDayGrowthRatio: The day-over-day growth ratio of the total CPU usage of the resource.</li>
         * <li>memSecondsDayGrowthRatio: The day-over-day growth ratio of the total memory usage of the resource.</li>
         * <li>readSize: The total amount of data read from the file system by the resource.</li>
         * <li>writeSize: The total amount of data written to the file system by the resource.</li>
         * <li>healthyJobCount: The total number of healthy jobs.</li>
         * <li>subHealthyJobCount: The total number of sub-healthy jobs.</li>
         * <li>unhealthyJobCount: The total number of unhealthy jobs.</li>
         * <li>needAttentionJobCount: The total number of jobs that require attention.</li>
         * <li>score: The resource job score.</li>
         * <li>scoreDayGrowthRatio: The day-over-day growth ratio of the resource job score.</li>
         * </ol>
         * 
         * <strong>example:</strong>
         * <p>score</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The sort order. Valid values:</p>
         * <ul>
         * <li><p>ASC: ascending order</p>
         * </li>
         * <li><p>DESC: descending order</p>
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

        @Override
        public ListDoctorComputeSummaryRequest build() {
            return new ListDoctorComputeSummaryRequest(this);
        } 

    } 

}
