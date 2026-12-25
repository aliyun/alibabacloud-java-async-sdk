// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link QueryConsumerAuthorizationRulesRequest} extends {@link RequestModel}
 *
 * <p>QueryConsumerAuthorizationRulesRequest</p>
 */
public class QueryConsumerAuthorizationRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("apiNameLike")
    private String apiNameLike;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("consumerGroupId")
    private String consumerGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("consumerGroupNameLike")
    private String consumerGroupNameLike;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("consumerId")
    private String consumerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("consumerNameLike")
    private String consumerNameLike;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("environmentId")
    @Deprecated
    private String environmentId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("groupByApi")
    private Boolean groupByApi;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("parentResourceId")
    private String parentResourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("principalType")
    private String principalType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceId")
    private String resourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceType")
    private String resourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceTypes")
    private String resourceTypes;

    private QueryConsumerAuthorizationRulesRequest(Builder builder) {
        super(builder);
        this.apiNameLike = builder.apiNameLike;
        this.consumerGroupId = builder.consumerGroupId;
        this.consumerGroupNameLike = builder.consumerGroupNameLike;
        this.consumerId = builder.consumerId;
        this.consumerNameLike = builder.consumerNameLike;
        this.environmentId = builder.environmentId;
        this.gatewayId = builder.gatewayId;
        this.groupByApi = builder.groupByApi;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.parentResourceId = builder.parentResourceId;
        this.principalType = builder.principalType;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.resourceTypes = builder.resourceTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryConsumerAuthorizationRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return apiNameLike
     */
    public String getApiNameLike() {
        return this.apiNameLike;
    }

    /**
     * @return consumerGroupId
     */
    public String getConsumerGroupId() {
        return this.consumerGroupId;
    }

    /**
     * @return consumerGroupNameLike
     */
    public String getConsumerGroupNameLike() {
        return this.consumerGroupNameLike;
    }

    /**
     * @return consumerId
     */
    public String getConsumerId() {
        return this.consumerId;
    }

    /**
     * @return consumerNameLike
     */
    public String getConsumerNameLike() {
        return this.consumerNameLike;
    }

    /**
     * @return environmentId
     */
    public String getEnvironmentId() {
        return this.environmentId;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return groupByApi
     */
    public Boolean getGroupByApi() {
        return this.groupByApi;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return parentResourceId
     */
    public String getParentResourceId() {
        return this.parentResourceId;
    }

    /**
     * @return principalType
     */
    public String getPrincipalType() {
        return this.principalType;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return resourceTypes
     */
    public String getResourceTypes() {
        return this.resourceTypes;
    }

    public static final class Builder extends Request.Builder<QueryConsumerAuthorizationRulesRequest, Builder> {
        private String apiNameLike; 
        private String consumerGroupId; 
        private String consumerGroupNameLike; 
        private String consumerId; 
        private String consumerNameLike; 
        private String environmentId; 
        private String gatewayId; 
        private Boolean groupByApi; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String parentResourceId; 
        private String principalType; 
        private String resourceId; 
        private String resourceType; 
        private String resourceTypes; 

        private Builder() {
            super();
        } 

        private Builder(QueryConsumerAuthorizationRulesRequest request) {
            super(request);
            this.apiNameLike = request.apiNameLike;
            this.consumerGroupId = request.consumerGroupId;
            this.consumerGroupNameLike = request.consumerGroupNameLike;
            this.consumerId = request.consumerId;
            this.consumerNameLike = request.consumerNameLike;
            this.environmentId = request.environmentId;
            this.gatewayId = request.gatewayId;
            this.groupByApi = request.groupByApi;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.parentResourceId = request.parentResourceId;
            this.principalType = request.principalType;
            this.resourceId = request.resourceId;
            this.resourceType = request.resourceType;
            this.resourceTypes = request.resourceTypes;
        } 

        /**
         * <p>The API name.</p>
         * 
         * <strong>example:</strong>
         * <p>api-xx</p>
         */
        public Builder apiNameLike(String apiNameLike) {
            this.putQueryParameter("apiNameLike", apiNameLike);
            this.apiNameLike = apiNameLike;
            return this;
        }

        /**
         * <p>The consumer group ID. If specified, the authorization rules of this consumer group are queried. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-8c13d2b4f8a1</p>
         */
        public Builder consumerGroupId(String consumerGroupId) {
            this.putQueryParameter("consumerGroupId", consumerGroupId);
            this.consumerGroupId = consumerGroupId;
            return this;
        }

        /**
         * <p>The consumer group name for fuzzy match.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        public Builder consumerGroupNameLike(String consumerGroupNameLike) {
            this.putQueryParameter("consumerGroupNameLike", consumerGroupNameLike);
            this.consumerGroupNameLike = consumerGroupNameLike;
            return this;
        }

        /**
         * <p>The consumer ID. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-ct21c16m1hkp64hk6qmg</p>
         */
        public Builder consumerId(String consumerId) {
            this.putQueryParameter("consumerId", consumerId);
            this.consumerId = consumerId;
            return this;
        }

        /**
         * <p>The consumer name.</p>
         * 
         * <strong>example:</strong>
         * <p>consumer-xxx</p>
         */
        public Builder consumerNameLike(String consumerNameLike) {
            this.putQueryParameter("consumerNameLike", consumerNameLike);
            this.consumerNameLike = consumerNameLike;
            return this;
        }

        /**
         * <p>The environment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>env-cpqnr6tlhtgubc***</p>
         */
        public Builder environmentId(String environmentId) {
            this.putQueryParameter("environmentId", environmentId);
            this.environmentId = environmentId;
            return this;
        }

        /**
         * <p>The gateway ID. When provided, the server validates ownership and filters by the unique active default environment of this gateway. When provided together with environmentId, both must belong to the same gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xxxxxxxx</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>Specifies whether to group by API.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder groupByApi(Boolean groupByApi) {
            this.putQueryParameter("groupByApi", groupByApi);
            this.groupByApi = groupByApi;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The parent resource ID. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
         * 
         * <strong>example:</strong>
         * <p>ha-cn-li942gy8p01</p>
         */
        public Builder parentResourceId(String parentResourceId) {
            this.putQueryParameter("parentResourceId", parentResourceId);
            this.parentResourceId = parentResourceId;
            return this;
        }

        /**
         * <p>The principal type. Valid values: Consumer and ConsumerGroup.</p>
         * 
         * <strong>example:</strong>
         * <p>ConsumerGroup</p>
         */
        public Builder principalType(String principalType) {
            this.putQueryParameter("principalType", principalType);
            this.principalType = principalType;
            return this;
        }

        /**
         * <p>The resource ID. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
         * 
         * <strong>example:</strong>
         * <p>ha-cn-li942gy8p03</p>
         */
        public Builder resourceId(String resourceId) {
            this.putQueryParameter("resourceId", resourceId);
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>HttpApiRoute</p>
         */
        public Builder resourceType(String resourceType) {
            this.putQueryParameter("resourceType", resourceType);
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The service source type.</p>
         * 
         * <strong>example:</strong>
         * <p>K8S</p>
         */
        public Builder resourceTypes(String resourceTypes) {
            this.putQueryParameter("resourceTypes", resourceTypes);
            this.resourceTypes = resourceTypes;
            return this;
        }

        @Override
        public QueryConsumerAuthorizationRulesRequest build() {
            return new QueryConsumerAuthorizationRulesRequest(this);
        } 

    } 

}
