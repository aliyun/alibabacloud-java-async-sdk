// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.das20200116.models;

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
 * {@link GetInstanceInspectionsRequest} extends {@link RequestModel}
 *
 * <p>GetInstanceInspectionsRequest</p>
 */
public class GetInstanceInspectionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Engine")
    @com.aliyun.core.annotation.Validation(required = true)
    private String engine;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceArea")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceArea;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String pageNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private String pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchMap")
    private String searchMap;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String startTime;

    private GetInstanceInspectionsRequest(Builder builder) {
        super(builder);
        this.endTime = builder.endTime;
        this.engine = builder.engine;
        this.instanceArea = builder.instanceArea;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
        this.resourceGroupId = builder.resourceGroupId;
        this.searchMap = builder.searchMap;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInstanceInspectionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return engine
     */
    public String getEngine() {
        return this.engine;
    }

    /**
     * @return instanceArea
     */
    public String getInstanceArea() {
        return this.instanceArea;
    }

    /**
     * @return pageNo
     */
    public String getPageNo() {
        return this.pageNo;
    }

    /**
     * @return pageSize
     */
    public String getPageSize() {
        return this.pageSize;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return searchMap
     */
    public String getSearchMap() {
        return this.searchMap;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<GetInstanceInspectionsRequest, Builder> {
        private String endTime; 
        private String engine; 
        private String instanceArea; 
        private String pageNo; 
        private String pageSize; 
        private String resourceGroupId; 
        private String searchMap; 
        private String startTime; 

        private Builder() {
            super();
        } 

        private Builder(GetInstanceInspectionsRequest request) {
            super(request);
            this.endTime = request.endTime;
            this.engine = request.engine;
            this.instanceArea = request.instanceArea;
            this.pageNo = request.pageNo;
            this.pageSize = request.pageSize;
            this.resourceGroupId = request.resourceGroupId;
            this.searchMap = request.searchMap;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The end time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * <blockquote>
         * <p>The end time must be later than the start time.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1655427625000</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The database engine. Valid values:</p>
         * <ul>
         * <li><strong>MySQL</strong></li>
         * <li><strong>Redis</strong></li>
         * <li><strong>PolarDB MySQL</strong></li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        public Builder engine(String engine) {
            this.putQueryParameter("Engine", engine);
            this.engine = engine;
            return this;
        }

        /**
         * <p>The database service to which the instance belongs. Valid values:</p>
         * <ul>
         * <li><strong>RDS</strong>: cloud instances.</li>
         * <li><strong>ECS</strong>: self-managed instances on ECS instances.</li>
         * <li><strong>IDC</strong>: self-managed instances in data centers.</li>
         * </ul>
         * <blockquote>
         * <p>IDC refers to a user data center.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        public Builder instanceArea(String instanceArea) {
            this.putQueryParameter("InstanceArea", instanceArea);
            this.instanceArea = instanceArea;
            return this;
        }

        /**
         * <p>The page number. The value must be an integer greater than 0 and less than or equal to the maximum value of the Integer data type. Default value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNo(String pageNo) {
            this.putQueryParameter("PageNo", pageNo);
            this.pageNo = pageNo;
            return this;
        }

        /**
         * <p>The maximum number of entries per page. Default value: 10.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(String pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek2eil6npi****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The filter conditions. You can filter data based on the following conditions:</p>
         * <ul>
         * <li>To filter by a single instance ID, use the following format: {&quot;InstanceId&quot;:&quot;Instance ID&quot;}.</li>
         * <li>To filter by multiple instance IDs, use the following format: {&quot;InstanceIds&quot;:[&quot;Instance ID 1&quot;,&quot;Instance ID 2&quot;]}. Separate multiple instance IDs with commas (,).</li>
         * <li>To filter by the region where the instance is located, use the following format: {&quot;region&quot;:&quot;Region ID&quot;}.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;InstanceId&quot;:&quot;rm-bp10usoc1erj7****&quot;}</p>
         */
        public Builder searchMap(String searchMap) {
            this.putQueryParameter("SearchMap", searchMap);
            this.searchMap = searchMap;
            return this;
        }

        /**
         * <p>The start time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1655416825000</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public GetInstanceInspectionsRequest build() {
            return new GetInstanceInspectionsRequest(this);
        } 

    } 

}
