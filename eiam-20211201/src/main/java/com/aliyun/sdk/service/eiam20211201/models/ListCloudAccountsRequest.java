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
 * {@link ListCloudAccountsRequest} extends {@link RequestModel}
 *
 * <p>ListCloudAccountsRequest</p>
 */
public class ListCloudAccountsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountHealth")
    @com.aliyun.core.annotation.Validation(maxLength = 32)
    private String cloudAccountHealth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountNameStartsWith")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String cloudAccountNameStartsWith;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private java.util.List<Filter> filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrivilegeStatus")
    @com.aliyun.core.annotation.Validation(maxLength = 32)
    private String privilegeStatus;

    private ListCloudAccountsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.cloudAccountHealth = builder.cloudAccountHealth;
        this.cloudAccountNameStartsWith = builder.cloudAccountNameStartsWith;
        this.filter = builder.filter;
        this.instanceId = builder.instanceId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.privilegeStatus = builder.privilegeStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCloudAccountsRequest create() {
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
     * @return cloudAccountHealth
     */
    public String getCloudAccountHealth() {
        return this.cloudAccountHealth;
    }

    /**
     * @return cloudAccountNameStartsWith
     */
    public String getCloudAccountNameStartsWith() {
        return this.cloudAccountNameStartsWith;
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
     * @return privilegeStatus
     */
    public String getPrivilegeStatus() {
        return this.privilegeStatus;
    }

    public static final class Builder extends Request.Builder<ListCloudAccountsRequest, Builder> {
        private String regionId; 
        private String cloudAccountHealth; 
        private String cloudAccountNameStartsWith; 
        private java.util.List<Filter> filter; 
        private String instanceId; 
        private Integer maxResults; 
        private String nextToken; 
        private String privilegeStatus; 

        private Builder() {
            super();
        } 

        private Builder(ListCloudAccountsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.cloudAccountHealth = request.cloudAccountHealth;
            this.cloudAccountNameStartsWith = request.cloudAccountNameStartsWith;
            this.filter = request.filter;
            this.instanceId = request.instanceId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.privilegeStatus = request.privilegeStatus;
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
         * <p>The health status of the cloud account. Valid values: healthy, unhealthy, and unknown. If omitted, this condition is not applied and is intersected with other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>healthy</p>
         */
        public Builder cloudAccountHealth(String cloudAccountHealth) {
            this.putQueryParameter("CloudAccountHealth", cloudAccountHealth);
            this.cloudAccountHealth = cloudAccountHealth;
            return this;
        }

        /**
         * <p>The prefix of the cloud account name. Matches by name prefix. Wildcards are treated as literal characters. If omitted, this condition is not applied and is intersected with other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>prod</p>
         */
        public Builder cloudAccountNameStartsWith(String cloudAccountNameStartsWith) {
            this.putQueryParameter("CloudAccountNameStartsWith", cloudAccountNameStartsWith);
            this.cloudAccountNameStartsWith = cloudAccountNameStartsWith;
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
         * <p>The maximum number of entries per page.</p>
         * <ul>
         * <li>If this parameter is not specified, the default value is 20.</li>
         * <li>The maximum value is 100.</li>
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
         * <li>If this parameter is not specified, the query starts from the first page by default.</li>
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
         * <p>The privilege status. Valid values: enabled and disabled. If omitted, this condition is not applied and is intersected with other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder privilegeStatus(String privilegeStatus) {
            this.putQueryParameter("PrivilegeStatus", privilegeStatus);
            this.privilegeStatus = privilegeStatus;
            return this;
        }

        @Override
        public ListCloudAccountsRequest build() {
            return new ListCloudAccountsRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListCloudAccountsRequest} extends {@link TeaModel}
     *
     * <p>ListCloudAccountsRequest</p>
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
             * <li>CloudAccountId: the ID of the cloud account.</li>
             * <li>CloudAccountExternalId: the external unique identifier of the cloud account.</li>
             * <li>CloudAccountVendorType: the type of the cloud account.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CloudAccountId</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of values for the filter field.</p>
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
