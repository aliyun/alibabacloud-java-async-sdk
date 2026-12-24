// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam20211201.models;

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
 * {@link ListCloudAccountRolesRequest} extends {@link RequestModel}
 *
 * <p>ListCloudAccountRolesRequest</p>
 */
public class ListCloudAccountRolesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cloudAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountRoleHealth")
    @com.aliyun.core.annotation.Validation(maxLength = 32)
    private String cloudAccountRoleHealth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountRoleNameStartsWith")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String cloudAccountRoleNameStartsWith;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private java.util.List<Filter> filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(maxLength = 32)
    private String status;

    private ListCloudAccountRolesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.cloudAccountId = builder.cloudAccountId;
        this.cloudAccountRoleHealth = builder.cloudAccountRoleHealth;
        this.cloudAccountRoleNameStartsWith = builder.cloudAccountRoleNameStartsWith;
        this.filter = builder.filter;
        this.instanceId = builder.instanceId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCloudAccountRolesRequest create() {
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
     * @return cloudAccountId
     */
    public String getCloudAccountId() {
        return this.cloudAccountId;
    }

    /**
     * @return cloudAccountRoleHealth
     */
    public String getCloudAccountRoleHealth() {
        return this.cloudAccountRoleHealth;
    }

    /**
     * @return cloudAccountRoleNameStartsWith
     */
    public String getCloudAccountRoleNameStartsWith() {
        return this.cloudAccountRoleNameStartsWith;
    }

    /**
     * @return filter
     */
    public java.util.List<Filter> getFilter() {
        return this.filter;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<ListCloudAccountRolesRequest, Builder> {
        private String regionId; 
        private String cloudAccountId; 
        private String cloudAccountRoleHealth; 
        private String cloudAccountRoleNameStartsWith; 
        private java.util.List<Filter> filter; 
        private String instanceId; 
        private Integer maxResults; 
        private String nextToken; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(ListCloudAccountRolesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.cloudAccountId = request.cloudAccountId;
            this.cloudAccountRoleHealth = request.cloudAccountRoleHealth;
            this.cloudAccountRoleNameStartsWith = request.cloudAccountRoleNameStartsWith;
            this.filter = request.filter;
            this.instanceId = request.instanceId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.status = request.status;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The cloud account ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ca_01kmegjc11qa1txxxxx</p>
         */
        public Builder cloudAccountId(String cloudAccountId) {
            this.putQueryParameter("CloudAccountId", cloudAccountId);
            this.cloudAccountId = cloudAccountId;
            return this;
        }

        /**
         * <p>The health status of the cloud role. Valid values: healthy, unhealthy, and unknown. If omitted, this condition is not applied and is intersected with other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>healthy</p>
         */
        public Builder cloudAccountRoleHealth(String cloudAccountRoleHealth) {
            this.putQueryParameter("CloudAccountRoleHealth", cloudAccountRoleHealth);
            this.cloudAccountRoleHealth = cloudAccountRoleHealth;
            return this;
        }

        /**
         * <p>The prefix of the cloud role name. Matches by name prefix. Wildcards are treated as literal characters. If omitted, this condition is not applied and is intersected with other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>prod</p>
         */
        public Builder cloudAccountRoleNameStartsWith(String cloudAccountRoleNameStartsWith) {
            this.putQueryParameter("CloudAccountRoleNameStartsWith", cloudAccountRoleNameStartsWith);
            this.cloudAccountRoleNameStartsWith = cloudAccountRoleNameStartsWith;
            return this;
        }

        /**
         * <p>The filter conditions.</p>
         */
        public Builder filter(java.util.List<Filter> filter) {
            this.putQueryParameter("Filter", filter);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page.</p>
         * <ul>
         * <li><p>If you do not specify this parameter, the default value is 20.</p>
         * </li>
         * <li><p>The maximum value is 100.</p>
         * </li>
         * </ul>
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
         * <p>The token that specifies the starting position of the next page.</p>
         * <ul>
         * <li>If you do not specify this parameter, the query starts from the first page by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NTxxxxxexample</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The status of the cloud role. Valid values: enabled and disabled. If omitted, this condition is not applied and is intersected with other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public ListCloudAccountRolesRequest build() {
            return new ListCloudAccountRolesRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListCloudAccountRolesRequest} extends {@link TeaModel}
     *
     * <p>ListCloudAccountRolesRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private java.util.List<String> value;

        private Filter(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public java.util.List<String> getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private java.util.List<String> value; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The name of the filter field. Valid values:</p>
             * <ul>
             * <li>CloudAccountRoleId: the cloud role ID.</li>
             * <li>CloudAccountRoleName: the cloud role name.</li>
             * <li>CloudAccountRoleExternalId: the business identifier of the cloud role.</li>
             * <li>CloudAccountRoleUsageType: the usage type of the cloud role.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CloudAccountRoleId</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of filter field values.</p>
             */
            public Builder value(java.util.List<String> value) {
                this.value = value;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
}
