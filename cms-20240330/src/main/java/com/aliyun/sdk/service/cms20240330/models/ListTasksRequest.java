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
 * {@link ListTasksRequest} extends {@link RequestModel}
 *
 * <p>ListTasksRequest</p>
 */
public class ListTasksRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("blueprintId")
    private String blueprintId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private ListTasksRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.blueprintId = builder.blueprintId;
        this.endTime = builder.endTime;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.startTime = builder.startTime;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTasksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return blueprintId
     */
    public String getBlueprintId() {
        return this.blueprintId;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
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
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<ListTasksRequest, Builder> {
        private String name; 
        private String blueprintId; 
        private Long endTime; 
        private Integer maxResults; 
        private String nextToken; 
        private Long startTime; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(ListTasksRequest request) {
            super(request);
            this.name = request.name;
            this.blueprintId = request.blueprintId;
            this.endTime = request.endTime;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.startTime = request.startTime;
            this.status = request.status;
        } 

        /**
         * <p>The name of the mission to query. The name must be 1 to 64 characters in length, start with a lowercase letter or a digit, and can contain lowercase letters, digits, underscores, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-mission</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the blueprint used to filter tasks. Specify the ID of a blueprint in the mission to query the execution tasks of the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>ca</p>
         */
        public Builder blueprintId(String blueprintId) {
            this.putQueryParameter("blueprintId", blueprintId);
            this.blueprintId = blueprintId;
            return this;
        }

        /**
         * <p>The upper limit of the task trigger time, inclusive. Use a UNIX timestamp in milliseconds. You can set the upper limit separately. When specified together with startTime, the value must be greater than or equal to startTime.</p>
         * 
         * <strong>example:</strong>
         * <p>1769904000000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The maximum number of tasks to return per page. Valid values: 1 to 100. Default value: 20.</p>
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
         * <p>The pagination token. You can leave this parameter empty when you query the first page. To query the next page, pass the nextToken value returned in the previous response as is.</p>
         * 
         * <strong>example:</strong>
         * <p>cmF3LW90cy1uZXh0LXRva2Vu</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The lower limit of the task trigger time, inclusive. Use a UNIX timestamp in milliseconds. When you set a positive lower limit, you must also specify an endTime that is greater than or equal to it.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The single status used to filter tasks. Common values include <code>ready</code> (pending), <code>running</code> (running), <code>completed</code> (completed), <code>failed</code> (failed), <code>cancelled</code> (cancelled), <code>timeout</code> (timed out), and <code>suspended</code> (suspended).</p>
         * 
         * <strong>example:</strong>
         * <p>failed</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        @Override
        public ListTasksRequest build() {
            return new ListTasksRequest(this);
        } 

    } 

}
