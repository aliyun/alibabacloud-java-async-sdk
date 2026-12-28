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
 * {@link ListEscalationPoliciesRequest} extends {@link RequestModel}
 *
 * <p>ListEscalationPoliciesRequest</p>
 */
public class ListEscalationPoliciesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("direction")
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("enable")
    private Boolean enable;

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
    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ListEscalationPoliciesRequest(Builder builder) {
        super(builder);
        this.direction = builder.direction;
        this.enable = builder.enable;
        this.maxResults = builder.maxResults;
        this.name = builder.name;
        this.nextToken = builder.nextToken;
        this.orderBy = builder.orderBy;
        this.uuid = builder.uuid;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEscalationPoliciesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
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
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListEscalationPoliciesRequest, Builder> {
        private String direction; 
        private Boolean enable; 
        private Integer maxResults; 
        private String name; 
        private String nextToken; 
        private String orderBy; 
        private String uuid; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListEscalationPoliciesRequest request) {
            super(request);
            this.direction = request.direction;
            this.enable = request.enable;
            this.maxResults = request.maxResults;
            this.name = request.name;
            this.nextToken = request.nextToken;
            this.orderBy = request.orderBy;
            this.uuid = request.uuid;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The sort order. Valid values: asc for ascending order and desc for descending order. If this parameter is not specified, the results are sorted in descending order.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>Filters the results by the enabling status of the policy. A value of true indicates that the policy is enabled, and a value of false indicates that the policy is disabled. If this parameter is not specified, the policies are not filtered by enabling status.</p>
         */
        public Builder enable(Boolean enable) {
            this.putQueryParameter("enable", enable);
            this.enable = enable;
            return this;
        }

        /**
         * <p>The maximum number of policies to return per request. Default value: 20. If you specify a non-positive number, the value 20 is used. If you specify a number greater than 100, the value 100 is used.</p>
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
         * <p>Filters the alert escalation policies by name using fuzzy match.</p>
         * 
         * <strong>example:</strong>
         * <p>Production alert</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The pagination token. You can leave this parameter empty for the first query. To query the next page, pass the nextToken value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>ZXhhbXBsZS1jdXJzb3ItMQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The field by which to sort the results. Valid values: createTime for creation time, updateTime for update time, and enable for enabling status. If this parameter is not specified, the results are sorted by creation time.</p>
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
         * <p>The ID of the alert escalation policy. Filters the alert escalation policies by ID using exact match.</p>
         * 
         * <strong>example:</strong>
         * <p>8592ef6129ce4fd7acb03584b51c726e</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The name of the workspace to query.</p>
         * 
         * <strong>example:</strong>
         * <p>my-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListEscalationPoliciesRequest build() {
            return new ListEscalationPoliciesRequest(this);
        } 

    } 

}
