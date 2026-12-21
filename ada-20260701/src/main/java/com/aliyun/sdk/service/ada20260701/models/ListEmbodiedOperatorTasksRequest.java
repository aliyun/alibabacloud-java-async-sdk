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
 * {@link ListEmbodiedOperatorTasksRequest} extends {@link RequestModel}
 *
 * <p>ListEmbodiedOperatorTasksRequest</p>
 */
public class ListEmbodiedOperatorTasksRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keyword")
    @com.aliyun.core.annotation.Validation(maxLength = 255, minLength = 1)
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    @com.aliyun.core.annotation.Validation(maxLength = 4096)
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperatorId")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String operatorId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Statuses")
    @com.aliyun.core.annotation.Validation(maxLength = 512, minLength = 1)
    private String statuses;

    private ListEmbodiedOperatorTasksRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.keyword = builder.keyword;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.operatorId = builder.operatorId;
        this.statuses = builder.statuses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEmbodiedOperatorTasksRequest create() {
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

    /**
     * @return operatorId
     */
    public String getOperatorId() {
        return this.operatorId;
    }

    /**
     * @return statuses
     */
    public String getStatuses() {
        return this.statuses;
    }

    public static final class Builder extends Request.Builder<ListEmbodiedOperatorTasksRequest, Builder> {
        private String regionId; 
        private String keyword; 
        private Integer maxResults; 
        private String nextToken; 
        private String operatorId; 
        private String statuses; 

        private Builder() {
            super();
        } 

        private Builder(ListEmbodiedOperatorTasksRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.keyword = request.keyword;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.operatorId = request.operatorId;
            this.statuses = request.statuses;
        } 

        /**
         * <p>用于可信POP host路由和RAM ARN，不进入业务body/query，不作为客户账号归属来源。</p>
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Optional. Matches the prefix of the task name, task or operator ID, Chinese display name of the operator, or visible dataset name. The match is case-insensitive. The length is 1 to 255 characters. Omit this parameter if filtering is not required.</p>
         * 
         * <strong>example:</strong>
         * <p>qc-demo</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("Keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>Optional. The maximum number of entries to return per page. Default value: <code>20</code>. If you pass <code>0</code>, the default value is used. If the value is greater than <code>100</code>, it is processed as <code>100</code>.</p>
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
         * <p>Optional. The NextToken returned from the previous page. It is bound to the current filter conditions. You can adjust MaxResults for subsequent pages. If you change the filter conditions, you must omit this parameter to restart pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Optional. Filters tasks for a specified operator exactly. If not provided, tasks for all operators are returned. The filter is executed before pagination, and the same filter conditions must be maintained for subsequent pages.</p>
         * 
         * <strong>example:</strong>
         * <p>embodied_precheck_mc</p>
         */
        public Builder operatorId(String operatorId) {
            this.putQueryParameter("OperatorId", operatorId);
            this.operatorId = operatorId;
            return this;
        }

        /**
         * <p>Optional. A comma-separated list of lowercase status values. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>. Only matched records are returned. Omit this parameter if filtering is not required. Empty strings are not accepted. Invalid values return a <code>400 InvalidParameter</code> error.</p>
         * 
         * <strong>example:</strong>
         * <p>running,succeeded</p>
         */
        public Builder statuses(String statuses) {
            this.putQueryParameter("Statuses", statuses);
            this.statuses = statuses;
            return this;
        }

        @Override
        public ListEmbodiedOperatorTasksRequest build() {
            return new ListEmbodiedOperatorTasksRequest(this);
        } 

    } 

}
