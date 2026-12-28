// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link ListDataPermissionGranularityRowsRequest} extends {@link RequestModel}
 *
 * <p>ListDataPermissionGranularityRowsRequest</p>
 */
public class ListDataPermissionGranularityRowsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerUserId")
    private String customerUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GranularityId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String granularityId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    private ListDataPermissionGranularityRowsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.customerUserId = builder.customerUserId;
        this.granularityId = builder.granularityId;
        this.keyword = builder.keyword;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDataPermissionGranularityRowsRequest create() {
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
     * @return customerUserId
     */
    public String getCustomerUserId() {
        return this.customerUserId;
    }

    /**
     * @return granularityId
     */
    public String getGranularityId() {
        return this.granularityId;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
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

    public static final class Builder extends Request.Builder<ListDataPermissionGranularityRowsRequest, Builder> {
        private String regionId; 
        private String customerUserId; 
        private String granularityId; 
        private String keyword; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListDataPermissionGranularityRowsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.customerUserId = request.customerUserId;
            this.granularityId = request.granularityId;
            this.keyword = request.keyword;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Optional. The business system user ID used to exactly filter authorization data.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        public Builder customerUserId(String customerUserId) {
            this.putQueryParameter("CustomerUserId", customerUserId);
            this.customerUserId = customerUserId;
            return this;
        }

        /**
         * <p>Required. The ID of the destination permission granularity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dpgran_01j8example001</p>
         */
        public Builder granularityId(String granularityId) {
            this.putQueryParameter("GranularityId", granularityId);
            this.granularityId = granularityId;
            return this;
        }

        /**
         * <p>Optional. The keyword used to perform a fuzzy search by business system user ID, permission dimension value, or remark.</p>
         * 
         * <strong>example:</strong>
         * <p>East China</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("Keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The minimum value is 1, and the default value is 100. If the value exceeds 100, it is processed as 100. Explicitly passing 0 returns a parameter error.</p>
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
         * <p>Do not pass this parameter for the first request. When paginating, pass the value returned from the previous page and keep the filter conditions consistent. An empty string indicates the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListDataPermissionGranularityRowsRequest build() {
            return new ListDataPermissionGranularityRowsRequest(this);
        } 

    } 

}
