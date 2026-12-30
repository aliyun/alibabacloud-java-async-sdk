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
 * {@link ListEgressProxyIpPoolsResponseBody} extends {@link TeaModel}
 *
 * <p>ListEgressProxyIpPoolsResponseBody</p>
 */
public class ListEgressProxyIpPoolsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EgressProxyIpPools")
    private java.util.List<EgressProxyIpPools> egressProxyIpPools;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListEgressProxyIpPoolsResponseBody(Builder builder) {
        this.egressProxyIpPools = builder.egressProxyIpPools;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEgressProxyIpPoolsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return egressProxyIpPools
     */
    public java.util.List<EgressProxyIpPools> getEgressProxyIpPools() {
        return this.egressProxyIpPools;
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
        private java.util.List<EgressProxyIpPools> egressProxyIpPools; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListEgressProxyIpPoolsResponseBody model) {
            this.egressProxyIpPools = model.egressProxyIpPools;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of egress proxy IP pools.</p>
         */
        public Builder egressProxyIpPools(java.util.List<EgressProxyIpPools> egressProxyIpPools) {
            this.egressProxyIpPools = egressProxyIpPools;
            return this;
        }

        /**
         * <p>The maximum number of entries returned per page in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If NextToken is empty, no next query is required.</li>
         * <li>If NextToken has a value, the value is the token for the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f8****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C79118A9-CA6D-5359-B53E-111BE8A03DCF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of egress proxy IP pools that meet the conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListEgressProxyIpPoolsResponseBody build() {
            return new ListEgressProxyIpPoolsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEgressProxyIpPoolsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyIpPoolsResponseBody</p>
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
             * <p>The tag key. The key can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. The value can be up to 256 characters in length, and cannot contain <code>http://</code> or <code>https://</code>.</p>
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
     * {@link ListEgressProxyIpPoolsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyIpPoolsResponseBody</p>
     */
    public static class EgressProxyIpPools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddressType")
        private String addressType;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyGatewayId")
        private String egressProxyGatewayId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolId")
        private String egressProxyIpPoolId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolName")
        private String egressProxyIpPoolName;

        @com.aliyun.core.annotation.NameInMap("HashFactor")
        private String hashFactor;

        @com.aliyun.core.annotation.NameInMap("HashHeaderName")
        private String hashHeaderName;

        @com.aliyun.core.annotation.NameInMap("Scheduler")
        private String scheduler;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        private EgressProxyIpPools(Builder builder) {
            this.addressType = builder.addressType;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.egressProxyGatewayId = builder.egressProxyGatewayId;
            this.egressProxyIpPoolId = builder.egressProxyIpPoolId;
            this.egressProxyIpPoolName = builder.egressProxyIpPoolName;
            this.hashFactor = builder.hashFactor;
            this.hashHeaderName = builder.hashHeaderName;
            this.scheduler = builder.scheduler;
            this.status = builder.status;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EgressProxyIpPools create() {
            return builder().build();
        }

        /**
         * @return addressType
         */
        public String getAddressType() {
            return this.addressType;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return egressProxyGatewayId
         */
        public String getEgressProxyGatewayId() {
            return this.egressProxyGatewayId;
        }

        /**
         * @return egressProxyIpPoolId
         */
        public String getEgressProxyIpPoolId() {
            return this.egressProxyIpPoolId;
        }

        /**
         * @return egressProxyIpPoolName
         */
        public String getEgressProxyIpPoolName() {
            return this.egressProxyIpPoolName;
        }

        /**
         * @return hashFactor
         */
        public String getHashFactor() {
            return this.hashFactor;
        }

        /**
         * @return hashHeaderName
         */
        public String getHashHeaderName() {
            return this.hashHeaderName;
        }

        /**
         * @return scheduler
         */
        public String getScheduler() {
            return this.scheduler;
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

        public static final class Builder {
            private String addressType; 
            private String createTime; 
            private String description; 
            private String egressProxyGatewayId; 
            private String egressProxyIpPoolId; 
            private String egressProxyIpPoolName; 
            private String hashFactor; 
            private String hashHeaderName; 
            private String scheduler; 
            private String status; 
            private java.util.List<Tags> tags; 

            private Builder() {
            } 

            private Builder(EgressProxyIpPools model) {
                this.addressType = model.addressType;
                this.createTime = model.createTime;
                this.description = model.description;
                this.egressProxyGatewayId = model.egressProxyGatewayId;
                this.egressProxyIpPoolId = model.egressProxyIpPoolId;
                this.egressProxyIpPoolName = model.egressProxyIpPoolName;
                this.hashFactor = model.hashFactor;
                this.hashHeaderName = model.hashHeaderName;
                this.scheduler = model.scheduler;
                this.status = model.status;
                this.tags = model.tags;
            } 

            /**
             * <p>The address type of the egress proxy IP pool. Valid values:</p>
             * <ul>
             * <li><p><strong>Intranet</strong>: Private network address. Only private network IPv4 addresses (PrivateIpv4Address) in a vSwitch can be added.</p>
             * </li>
             * <li><p><strong>Internet</strong>: Public IP address. Only elastic IP addresses (EipAllocationId) can be added.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Intranet</p>
             */
            public Builder addressType(String addressType) {
                this.addressType = addressType;
                return this;
            }

            /**
             * <p>The time when the egress proxy IP pool was created. The time is displayed in UTC in the <code>YYYY-MM-DDThh:mm:ssZ</code> format.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-07-02T02:49:05Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the egress proxy IP pool. The description must be 2 to 256 characters in length and can contain letters and Chinese characters. It can also contain digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the egress proxy gateway to which the egress proxy IP pool belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>epg-gw80bb6a94f835db****</p>
             */
            public Builder egressProxyGatewayId(String egressProxyGatewayId) {
                this.egressProxyGatewayId = egressProxyGatewayId;
                return this;
            }

            /**
             * <p>The ID of the egress proxy IP pool.</p>
             * 
             * <strong>example:</strong>
             * <p>eppool-gw80d96a96ca0b00****</p>
             */
            public Builder egressProxyIpPoolId(String egressProxyIpPoolId) {
                this.egressProxyIpPoolId = egressProxyIpPoolId;
                return this;
            }

            /**
             * <p>The name of the egress proxy IP pool. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyIpPoolName(String egressProxyIpPoolName) {
                this.egressProxyIpPoolName = egressProxyIpPoolName;
                return this;
            }

            /**
             * <p>The hash factor used for consistent hashing scheduling. This parameter is returned only when the Scheduler parameter is set to ConsistentHash. Valid values:</p>
             * <ul>
             * <li><p><strong>SourceIP</strong>: Source IP address.</p>
             * </li>
             * <li><p><strong>FiveTuple</strong>: 5-tuple.</p>
             * </li>
             * <li><p><strong>HttpHeader</strong>: HTTP request header.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SourceIP</p>
             */
            public Builder hashFactor(String hashFactor) {
                this.hashFactor = hashFactor;
                return this;
            }

            /**
             * <p>The name of the custom hash request header. This parameter is returned only when the HashFactor parameter is set to HttpHeader.</p>
             * 
             * <strong>example:</strong>
             * <p>X-Forwarded-For</p>
             */
            public Builder hashHeaderName(String hashHeaderName) {
                this.hashHeaderName = hashHeaderName;
                return this;
            }

            /**
             * <p>The scheduling algorithm for egress IP addresses, which determines how an egress IP address is selected from the IP pool. Valid values:</p>
             * <ul>
             * <li><p><strong>Random</strong>: Random scheduling.</p>
             * </li>
             * <li><p><strong>ConsistentHash</strong>: Consistent hashing. If this value is used, the HashFactor parameter is also returned.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Random</p>
             */
            public Builder scheduler(String scheduler) {
                this.scheduler = scheduler;
                return this;
            }

            /**
             * <p>The status of the egress proxy IP pool. Valid values:</p>
             * <ul>
             * <li><p><strong>Provisioning</strong>: The IP pool is being created.</p>
             * </li>
             * <li><p><strong>Available</strong>: The IP pool is available.</p>
             * </li>
             * <li><p><strong>Configuring</strong>: The IP pool is being modified.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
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

            public EgressProxyIpPools build() {
                return new EgressProxyIpPools(this);
            } 

        } 

    }
}
