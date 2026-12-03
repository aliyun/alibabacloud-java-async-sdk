// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415.models;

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
 * {@link ListVpcEndpointServiceUsersRequest} extends {@link RequestModel}
 *
 * <p>ListVpcEndpointServiceUsersRequest</p>
 */
public class ListVpcEndpointServiceUsersRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 1000)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserARN")
    private String userARN;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserId")
    @com.aliyun.core.annotation.Validation()
    private Long userId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserListType")
    private String userListType;

    private ListVpcEndpointServiceUsersRequest(Builder builder) {
        super(builder);
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.regionId = builder.regionId;
        this.serviceId = builder.serviceId;
        this.userARN = builder.userARN;
        this.userId = builder.userId;
        this.userListType = builder.userListType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcEndpointServiceUsersRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    /**
     * @return userARN
     */
    public String getUserARN() {
        return this.userARN;
    }

    /**
     * @return userId
     */
    public Long getUserId() {
        return this.userId;
    }

    /**
     * @return userListType
     */
    public String getUserListType() {
        return this.userListType;
    }

    public static final class Builder extends Request.Builder<ListVpcEndpointServiceUsersRequest, Builder> {
        private Integer maxResults; 
        private String nextToken; 
        private String regionId; 
        private String serviceId; 
        private String userARN; 
        private Long userId; 
        private String userListType; 

        private Builder() {
            super();
        } 

        private Builder(ListVpcEndpointServiceUsersRequest request) {
            super(request);
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.regionId = request.regionId;
            this.serviceId = request.serviceId;
            this.userARN = request.userARN;
            this.userId = request.userId;
            this.userListType = request.userListType;
        } 

        /**
         * <p>The number of entries per page. Valid values: <strong>1</strong> to <strong>1000</strong>. Default value: <strong>50</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If this is the first query or no next query is required, leave this parameter empty.</li>
         * <li>If a next query is required, set this parameter to the <strong>NextToken</strong> value returned by the previous API call.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The region ID of the endpoint service to query. You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to obtain the region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-huhehaote</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the endpoint service.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>epsrv-hp3vpx8yqxblby3i****</p>
         */
        public Builder serviceId(String serviceId) {
            this.putQueryParameter("ServiceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        /**
         * <p>Retrieves the service whitelist by Alibaba Cloud account ARN. This parameter takes effect only when UserListType is set to UserARNs. If you do not specify this parameter, all service whitelist entries in the UserARN format are returned. Valid values:</p>
         * <ul>
         * <li><ul>
         * <li></li>
         * </ul>
         * </li>
         * <li>acs:ram:<em>:<Alibaba Cloud account UID>:</em>
         * Note: If you enter an Alibaba Cloud account UID for UserARN, the system automatically converts it to the ARN format. For example, if you enter 1234567890, the system automatically converts it to acs:ram:<em>:1234567890:</em>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>acs:ram:<em>:1234567890:</em></p>
         */
        public Builder userARN(String userARN) {
            this.putQueryParameter("UserARN", userARN);
            this.userARN = userARN;
            return this;
        }

        /**
         * <p>Retrieves the service whitelist by Alibaba Cloud account UID. This parameter takes effect only when UserListType is set to Users. If you do not specify this parameter, all service whitelist entries in the UID format are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        public Builder userId(Long userId) {
            this.putQueryParameter("UserId", userId);
            this.userId = userId;
            return this;
        }

        /**
         * <p>The type of the service whitelist. We recommend that you use UserARNs. Valid values:</p>
         * <ul>
         * <li>Users: Filters by user ID and returns the Users list. This is the default value.</li>
         * <li>UserARNs: Filters by user ARN and returns the UserARNs list.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>UserARNs</p>
         */
        public Builder userListType(String userListType) {
            this.putQueryParameter("UserListType", userListType);
            this.userListType = userListType;
            return this;
        }

        @Override
        public ListVpcEndpointServiceUsersRequest build() {
            return new ListVpcEndpointServiceUsersRequest(this);
        } 

    } 

}
