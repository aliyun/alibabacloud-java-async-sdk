// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeAutoFixVulListRequest} extends {@link RequestModel}
 *
 * <p>DescribeAutoFixVulListRequest</p>
 */
public class DescribeAutoFixVulListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private DescribeAutoFixVulListRequest(Builder builder) {
        super(builder);
        this.currentPage = builder.currentPage;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageSize = builder.pageSize;
        this.taskId = builder.taskId;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAutoFixVulListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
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
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<DescribeAutoFixVulListRequest, Builder> {
        private Integer currentPage; 
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageSize; 
        private String taskId; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAutoFixVulListRequest request) {
            super(request);
            this.currentPage = request.currentPage;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.pageSize = request.pageSize;
            this.taskId = request.taskId;
            this.uuid = request.uuid;
        } 

        /**
         * <p>For a paging query, the page number of the current page. Pages start from page 1. Default value: 1. If you do not specify this parameter or set it to a value less than or equal to 0, the default value 1 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>Reserved parameter. The server does not use this parameter, and its value does not affect the query results. Pagination is controlled by the PageSize and CurrentPage parameters.</p>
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
         * <p>Reserved parameter. The server does not use this parameter, and its value does not affect the query results. Pagination is controlled by the CurrentPage and PageSize parameters. The PageInfo.NextToken response parameter is an encrypted token for the ID of the last record on the current page. However, this API does not use the NextToken request parameter for pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>E17B501887A2D3AA5E8360A6EFA3B***</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>For a paging query, the number of vulnerability entries to display on each page. Default value: 20. Maximum value: 1000. If you do not specify this parameter, set it to 0, or set it to a value greater than 1000, the default value 20 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the automatic fix task, which is the leaf task ID. The value is a 32-character hexadecimal string generated by using the MD5 algorithm on the account ID, task name, and a random UUID. The server filters the vulnerabilities covered by the task by using the condition bundle=TaskId. If you do not specify this parameter, the system queries all automatic fix batches for the server. You can obtain the task ID by calling the DescribeOnceTask or DescribeOnceTaskLeafRecordPage operation.</p>
         * 
         * <strong>example:</strong>
         * <p>9fb50f2af8bb67c9fdb684194c83****</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The UUID of the server to query. If this parameter is left empty, an empty list is returned. This parameter is effectively required.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain the value of this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1587bedb-fdb4-48c4-9330-****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public DescribeAutoFixVulListRequest build() {
            return new DescribeAutoFixVulListRequest(this);
        } 

    } 

}
