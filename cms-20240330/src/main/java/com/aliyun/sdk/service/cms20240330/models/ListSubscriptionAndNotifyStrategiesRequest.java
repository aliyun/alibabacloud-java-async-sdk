// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListSubscriptionAndNotifyStrategiesRequest} extends {@link RequestModel}
 *
 * <p>ListSubscriptionAndNotifyStrategiesRequest</p>
 */
public class ListSubscriptionAndNotifyStrategiesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("orderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("orderDesc")
    private String orderDesc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ListSubscriptionAndNotifyStrategiesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.maxResults = builder.maxResults;
        this.name = builder.name;
        this.nextToken = builder.nextToken;
        this.orderBy = builder.orderBy;
        this.orderDesc = builder.orderDesc;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSubscriptionAndNotifyStrategiesRequest create() {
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
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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
     * @return orderDesc
     */
    public String getOrderDesc() {
        return this.orderDesc;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListSubscriptionAndNotifyStrategiesRequest, Builder> {
        private String regionId; 
        private Integer maxResults; 
        private String name; 
        private String nextToken; 
        private String orderBy; 
        private String orderDesc; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListSubscriptionAndNotifyStrategiesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.maxResults = request.maxResults;
            this.name = request.name;
            this.nextToken = request.nextToken;
            this.orderBy = request.orderBy;
            this.orderDesc = request.orderDesc;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page. If you do not specify this parameter or specify a value less than or equal to 0, the default value 20 is used. If you specify a value greater than 100, the value 100 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The search keyword for the subscription and notification policy name. Fuzzy matching is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Core</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The pagination token. This parameter is optional when you query the first page. To query the next page, pass the <code>nextToken</code> value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwIjoyLCJzIjoyMH0</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The field used to sort the results. <code>createTime</code> sorts the results by creation time, and <code>updateTime</code> sorts the results by update time. If this parameter is not specified, the results are sorted by creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>updateTime</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("orderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The sort order. <code>asc</code> indicates ascending order, and <code>desc</code> indicates descending order. If this parameter is not specified, the results are sorted in descending order.</p>
         * 
         * <strong>example:</strong>
         * <p>asc</p>
         */
        public Builder orderDesc(String orderDesc) {
            this.putQueryParameter("orderDesc", orderDesc);
            this.orderDesc = orderDesc;
            return this;
        }

        /**
         * <p>The identifier of the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-test-001</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListSubscriptionAndNotifyStrategiesRequest build() {
            return new ListSubscriptionAndNotifyStrategiesRequest(this);
        } 

    } 

}
