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
 * {@link ListDataPermissionCustomerIdentitiesRequest} extends {@link RequestModel}
 *
 * <p>ListDataPermissionCustomerIdentitiesRequest</p>
 */
public class ListDataPermissionCustomerIdentitiesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConnectorId")
    private String connectorId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private String groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IntegrationId")
    private String integrationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingStatus")
    private String mappingStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserSourceId")
    private String userSourceId;

    private ListDataPermissionCustomerIdentitiesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.connectorId = builder.connectorId;
        this.groupId = builder.groupId;
        this.integrationId = builder.integrationId;
        this.keyword = builder.keyword;
        this.mappingStatus = builder.mappingStatus;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.userSourceId = builder.userSourceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDataPermissionCustomerIdentitiesRequest create() {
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
     * @return connectorId
     */
    public String getConnectorId() {
        return this.connectorId;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return integrationId
     */
    public String getIntegrationId() {
        return this.integrationId;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return mappingStatus
     */
    public String getMappingStatus() {
        return this.mappingStatus;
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
     * @return userSourceId
     */
    public String getUserSourceId() {
        return this.userSourceId;
    }

    public static final class Builder extends Request.Builder<ListDataPermissionCustomerIdentitiesRequest, Builder> {
        private String regionId; 
        private String connectorId; 
        private String groupId; 
        private String integrationId; 
        private String keyword; 
        private String mappingStatus; 
        private Integer maxResults; 
        private String nextToken; 
        private String userSourceId; 

        private Builder() {
            super();
        } 

        private Builder(ListDataPermissionCustomerIdentitiesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.connectorId = request.connectorId;
            this.groupId = request.groupId;
            this.integrationId = request.integrationId;
            this.keyword = request.keyword;
            this.mappingStatus = request.mappingStatus;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.userSourceId = request.userSourceId;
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
         * <p>Specify either this parameter or IntegrationId.</p>
         * 
         * <strong>example:</strong>
         * <p>conn_01j8example001</p>
         */
        public Builder connectorId(String connectorId) {
            this.putQueryParameter("ConnectorId", connectorId);
            this.connectorId = connectorId;
            return this;
        }

        /**
         * <p>Optional. Filters by department or custom group. A value of <strong>ungrouped</strong> indicates ungrouped.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4</p>
         */
        public Builder groupId(String groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>Specify either this parameter or ConnectorId.</p>
         * 
         * <strong>example:</strong>
         * <p>dpint_01j8example001</p>
         */
        public Builder integrationId(String integrationId) {
            this.putQueryParameter("IntegrationId", integrationId);
            this.integrationId = integrationId;
            return this;
        }

        /**
         * <p>Optional. Performs a full text search by ADA ID, member name, DPI engine account, or business system user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>084102</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("Keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>Optional. Valid values: all (all members), mapped (bound members), and unmapped (unbound members).</p>
         * 
         * <strong>example:</strong>
         * <p>mapped</p>
         */
        public Builder mappingStatus(String mappingStatus) {
            this.putQueryParameter("MappingStatus", mappingStatus);
            this.mappingStatus = mappingStatus;
            return this;
        }

        /**
         * <p>Minimum value: 1. Default value: 100. If the value exceeds 100, it is processed as 100. Explicitly passing 0 results in a parameter error.</p>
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
         * <p>Do not pass this parameter for the first request. For subsequent requests, pass the value returned from the previous page and keep the filter conditions consistent. An empty string indicates the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Optional. Specifies the business user table used to view the binding status.</p>
         * 
         * <strong>example:</strong>
         * <p>dpus_01j8example001</p>
         */
        public Builder userSourceId(String userSourceId) {
            this.putQueryParameter("UserSourceId", userSourceId);
            this.userSourceId = userSourceId;
            return this;
        }

        @Override
        public ListDataPermissionCustomerIdentitiesRequest build() {
            return new ListDataPermissionCustomerIdentitiesRequest(this);
        } 

    } 

}
