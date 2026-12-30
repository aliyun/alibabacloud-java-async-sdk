// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.epg20260715.models;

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
 * {@link ListEgressProxyGatewaysResponseBody} extends {@link TeaModel}
 *
 * <p>ListEgressProxyGatewaysResponseBody</p>
 */
public class ListEgressProxyGatewaysResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EgressProxyGateways")
    private java.util.List<EgressProxyGateways> egressProxyGateways;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListEgressProxyGatewaysResponseBody(Builder builder) {
        this.egressProxyGateways = builder.egressProxyGateways;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEgressProxyGatewaysResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return egressProxyGateways
     */
    public java.util.List<EgressProxyGateways> getEgressProxyGateways() {
        return this.egressProxyGateways;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<EgressProxyGateways> egressProxyGateways; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListEgressProxyGatewaysResponseBody model) {
            this.egressProxyGateways = model.egressProxyGateways;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of egress proxy gateway instances.</p>
         */
        public Builder egressProxyGateways(java.util.List<EgressProxyGateways> egressProxyGateways) {
            this.egressProxyGateways = egressProxyGateways;
            return this;
        }

        /**
         * <p>The maximum number of entries returned for this request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token used to retrieve the next page of results. Valid values:</p>
         * <ul>
         * <li>If NextToken is empty, no subsequent query is required.</li>
         * <li>If NextToken is returned, the value indicates the token used to start the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FFmyTO70tTpLG6I4FmYAXGKPd****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A05AB6-3B8A-561C-8CC6-D061498BDEBC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of egress proxy gateway instances that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListEgressProxyGatewaysResponseBody build() {
            return new ListEgressProxyGatewaysResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEgressProxyGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyGatewaysResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key. The key can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. The value can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEgressProxyGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyGatewaysResponseBody</p>
     */
    public static class EgressProxyGateways extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DefaultEgressProxyIpPoolId")
        private String defaultEgressProxyIpPoolId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyConfigurationId")
        private String egressProxyConfigurationId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyGatewayId")
        private String egressProxyGatewayId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyGatewayName")
        private String egressProxyGatewayName;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private EgressProxyGateways(Builder builder) {
            this.createTime = builder.createTime;
            this.defaultEgressProxyIpPoolId = builder.defaultEgressProxyIpPoolId;
            this.description = builder.description;
            this.egressProxyConfigurationId = builder.egressProxyConfigurationId;
            this.egressProxyGatewayId = builder.egressProxyGatewayId;
            this.egressProxyGatewayName = builder.egressProxyGatewayName;
            this.resourceGroupId = builder.resourceGroupId;
            this.status = builder.status;
            this.tags = builder.tags;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EgressProxyGateways create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return defaultEgressProxyIpPoolId
         */
        public String getDefaultEgressProxyIpPoolId() {
            return this.defaultEgressProxyIpPoolId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return egressProxyConfigurationId
         */
        public String getEgressProxyConfigurationId() {
            return this.egressProxyConfigurationId;
        }

        /**
         * @return egressProxyGatewayId
         */
        public String getEgressProxyGatewayId() {
            return this.egressProxyGatewayId;
        }

        /**
         * @return egressProxyGatewayName
         */
        public String getEgressProxyGatewayName() {
            return this.egressProxyGatewayName;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String createTime; 
            private String defaultEgressProxyIpPoolId; 
            private String description; 
            private String egressProxyConfigurationId; 
            private String egressProxyGatewayId; 
            private String egressProxyGatewayName; 
            private String resourceGroupId; 
            private String status; 
            private java.util.List<Tags> tags; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(EgressProxyGateways model) {
                this.createTime = model.createTime;
                this.defaultEgressProxyIpPoolId = model.defaultEgressProxyIpPoolId;
                this.description = model.description;
                this.egressProxyConfigurationId = model.egressProxyConfigurationId;
                this.egressProxyGatewayId = model.egressProxyGatewayId;
                this.egressProxyGatewayName = model.egressProxyGatewayName;
                this.resourceGroupId = model.resourceGroupId;
                this.status = model.status;
                this.tags = model.tags;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The time when the egress proxy gateway instance was created. The time is displayed in UTC in the <code>YYYY-MM-DDThh:mm:ssZ</code> format.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-07-02T02:49:05Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The ID of the default egress IP pool for the egress proxy gateway instance. Traffic that does not match any egress rules uses the default egress IP pool.</p>
             * 
             * <strong>example:</strong>
             * <p>eppool-gw80d96a96ca0b00****</p>
             */
            public Builder defaultEgressProxyIpPoolId(String defaultEgressProxyIpPoolId) {
                this.defaultEgressProxyIpPoolId = defaultEgressProxyIpPoolId;
                return this;
            }

            /**
             * <p>The description of the egress proxy gateway instance. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the egress proxy configuration associated with the egress proxy gateway instance.</p>
             * 
             * <strong>example:</strong>
             * <p>epc-uf609a6a8fdf9f4****</p>
             */
            public Builder egressProxyConfigurationId(String egressProxyConfigurationId) {
                this.egressProxyConfigurationId = egressProxyConfigurationId;
                return this;
            }

            /**
             * <p>The ID of the egress proxy gateway instance.</p>
             * 
             * <strong>example:</strong>
             * <p>epg-gw80bb6a94f835db****</p>
             */
            public Builder egressProxyGatewayId(String egressProxyGatewayId) {
                this.egressProxyGatewayId = egressProxyGatewayId;
                return this;
            }

            /**
             * <p>The name of the egress proxy gateway instance. The name must be 2 to 128 characters in length and must start with a letter or a Chinese character. It can contain Chinese characters, letters, digits, periods (.), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyGatewayName(String egressProxyGatewayName) {
                this.egressProxyGatewayName = egressProxyGatewayName;
                return this;
            }

            /**
             * <p>The ID of the resource group.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfmypqurk****</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The status of the egress proxy gateway instance. Valid values:</p>
             * <ul>
             * <li><p><strong>Provisioning</strong>: The instance is being created.</p>
             * </li>
             * <li><p><strong>Active</strong>: The instance is running.</p>
             * </li>
             * <li><p><strong>Configuring</strong>: The instance is being reconfigured.</p>
             * </li>
             * <li><p><strong>Inactive</strong>: The instance is stopped.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of tags.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The ID of the VPC to which the egress proxy gateway instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-m5e03az9xwn6siqft****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public EgressProxyGateways build() {
                return new EgressProxyGateways(this);
            } 

        } 

    }
}
