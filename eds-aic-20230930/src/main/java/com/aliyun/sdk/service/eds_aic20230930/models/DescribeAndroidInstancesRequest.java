// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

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
 * {@link DescribeAndroidInstancesRequest} extends {@link RequestModel}
 *
 * <p>DescribeAndroidInstancesRequest</p>
 */
public class DescribeAndroidInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AndroidInstanceIds")
    private java.util.List<String> androidInstanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AndroidInstanceName")
    private String androidInstanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppManagePolicyId")
    private String appManagePolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizedUserId")
    private String authorizedUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizRegionId")
    private String bizRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChargeType")
    private String chargeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceGroupId")
    private String instanceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceGroupIds")
    private java.util.List<String> instanceGroupIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceGroupName")
    private String instanceGroupName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceVersion")
    private String instanceVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeyPairId")
    private String keyPairId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeId")
    private String nodeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeName")
    private String nodeName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfficeSiteIds")
    private java.util.List<String> officeSiteIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrivateIpAddress")
    private String privateIpAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QosRuleIds")
    private java.util.List<String> qosRuleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SaleMode")
    private String saleMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortKey")
    private String sortKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortType")
    private String sortType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private DescribeAndroidInstancesRequest(Builder builder) {
        super(builder);
        this.androidInstanceIds = builder.androidInstanceIds;
        this.androidInstanceName = builder.androidInstanceName;
        this.appManagePolicyId = builder.appManagePolicyId;
        this.authorizedUserId = builder.authorizedUserId;
        this.bizRegionId = builder.bizRegionId;
        this.chargeType = builder.chargeType;
        this.instanceGroupId = builder.instanceGroupId;
        this.instanceGroupIds = builder.instanceGroupIds;
        this.instanceGroupName = builder.instanceGroupName;
        this.instanceVersion = builder.instanceVersion;
        this.keyPairId = builder.keyPairId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.nodeId = builder.nodeId;
        this.nodeName = builder.nodeName;
        this.officeSiteIds = builder.officeSiteIds;
        this.privateIpAddress = builder.privateIpAddress;
        this.qosRuleIds = builder.qosRuleIds;
        this.saleMode = builder.saleMode;
        this.sortKey = builder.sortKey;
        this.sortType = builder.sortType;
        this.status = builder.status;
        this.tag = builder.tag;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAndroidInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return androidInstanceIds
     */
    public java.util.List<String> getAndroidInstanceIds() {
        return this.androidInstanceIds;
    }

    /**
     * @return androidInstanceName
     */
    public String getAndroidInstanceName() {
        return this.androidInstanceName;
    }

    /**
     * @return appManagePolicyId
     */
    public String getAppManagePolicyId() {
        return this.appManagePolicyId;
    }

    /**
     * @return authorizedUserId
     */
    public String getAuthorizedUserId() {
        return this.authorizedUserId;
    }

    /**
     * @return bizRegionId
     */
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    /**
     * @return chargeType
     */
    public String getChargeType() {
        return this.chargeType;
    }

    /**
     * @return instanceGroupId
     */
    public String getInstanceGroupId() {
        return this.instanceGroupId;
    }

    /**
     * @return instanceGroupIds
     */
    public java.util.List<String> getInstanceGroupIds() {
        return this.instanceGroupIds;
    }

    /**
     * @return instanceGroupName
     */
    public String getInstanceGroupName() {
        return this.instanceGroupName;
    }

    /**
     * @return instanceVersion
     */
    public String getInstanceVersion() {
        return this.instanceVersion;
    }

    /**
     * @return keyPairId
     */
    public String getKeyPairId() {
        return this.keyPairId;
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
     * @return nodeId
     */
    public String getNodeId() {
        return this.nodeId;
    }

    /**
     * @return nodeName
     */
    public String getNodeName() {
        return this.nodeName;
    }

    /**
     * @return officeSiteIds
     */
    public java.util.List<String> getOfficeSiteIds() {
        return this.officeSiteIds;
    }

    /**
     * @return privateIpAddress
     */
    public String getPrivateIpAddress() {
        return this.privateIpAddress;
    }

    /**
     * @return qosRuleIds
     */
    public java.util.List<String> getQosRuleIds() {
        return this.qosRuleIds;
    }

    /**
     * @return saleMode
     */
    public String getSaleMode() {
        return this.saleMode;
    }

    /**
     * @return sortKey
     */
    public String getSortKey() {
        return this.sortKey;
    }

    /**
     * @return sortType
     */
    public String getSortType() {
        return this.sortType;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<DescribeAndroidInstancesRequest, Builder> {
        private java.util.List<String> androidInstanceIds; 
        private String androidInstanceName; 
        private String appManagePolicyId; 
        private String authorizedUserId; 
        private String bizRegionId; 
        private String chargeType; 
        private String instanceGroupId; 
        private java.util.List<String> instanceGroupIds; 
        private String instanceGroupName; 
        private String instanceVersion; 
        private String keyPairId; 
        private Integer maxResults; 
        private String nextToken; 
        private String nodeId; 
        private String nodeName; 
        private java.util.List<String> officeSiteIds; 
        private String privateIpAddress; 
        private java.util.List<String> qosRuleIds; 
        private String saleMode; 
        private String sortKey; 
        private String sortType; 
        private String status; 
        private java.util.List<Tag> tag; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAndroidInstancesRequest request) {
            super(request);
            this.androidInstanceIds = request.androidInstanceIds;
            this.androidInstanceName = request.androidInstanceName;
            this.appManagePolicyId = request.appManagePolicyId;
            this.authorizedUserId = request.authorizedUserId;
            this.bizRegionId = request.bizRegionId;
            this.chargeType = request.chargeType;
            this.instanceGroupId = request.instanceGroupId;
            this.instanceGroupIds = request.instanceGroupIds;
            this.instanceGroupName = request.instanceGroupName;
            this.instanceVersion = request.instanceVersion;
            this.keyPairId = request.keyPairId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.nodeId = request.nodeId;
            this.nodeName = request.nodeName;
            this.officeSiteIds = request.officeSiteIds;
            this.privateIpAddress = request.privateIpAddress;
            this.qosRuleIds = request.qosRuleIds;
            this.saleMode = request.saleMode;
            this.sortKey = request.sortKey;
            this.sortType = request.sortType;
            this.status = request.status;
            this.tag = request.tag;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The list of instance IDs.</p>
         */
        public Builder androidInstanceIds(java.util.List<String> androidInstanceIds) {
            this.putQueryParameter("AndroidInstanceIds", androidInstanceIds);
            this.androidInstanceIds = androidInstanceIds;
            return this;
        }

        /**
         * <p>The name of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        public Builder androidInstanceName(String androidInstanceName) {
            this.putQueryParameter("AndroidInstanceName", androidInstanceName);
            this.androidInstanceName = androidInstanceName;
            return this;
        }

        /**
         * <p>The ID of the application control rule.</p>
         * 
         * <strong>example:</strong>
         * <p>amp-shigvudbyeuib****</p>
         */
        public Builder appManagePolicyId(String appManagePolicyId) {
            this.putQueryParameter("AppManagePolicyId", appManagePolicyId);
            this.appManagePolicyId = appManagePolicyId;
            return this;
        }

        /**
         * <p>The ID of the user assigned to the instance, which is the Wuying convenience account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        public Builder authorizedUserId(String authorizedUserId) {
            this.putQueryParameter("AuthorizedUserId", authorizedUserId);
            this.authorizedUserId = authorizedUserId;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The region ID. You can call the <a href="https://help.aliyun.com/document_detail/2807298.html">DescribeRegions</a> operation to query the list of regions where different versions of cloud phones (Instance Edition and Matrix Edition) are available for purchase.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;The region ID. You can call the <a href="https://help.aliyun.com/document_detail/2807298.html">DescribeRegions</a> operation to query the list of regions where cloud phones are available for purchase.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder bizRegionId(String bizRegionId) {
            this.putQueryParameter("BizRegionId", bizRegionId);
            this.bizRegionId = bizRegionId;
            return this;
        }

        /**
         * <p>The billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>PostPaid</p>
         */
        public Builder chargeType(String chargeType) {
            this.putQueryParameter("ChargeType", chargeType);
            this.chargeType = chargeType;
            return this;
        }

        /**
         * <p>The ID of the instance group.</p>
         * 
         * <strong>example:</strong>
         * <p>ag-25nt4kk9whjh****</p>
         */
        public Builder instanceGroupId(String instanceGroupId) {
            this.putQueryParameter("InstanceGroupId", instanceGroupId);
            this.instanceGroupId = instanceGroupId;
            return this;
        }

        /**
         * <p>The list of instance group IDs.</p>
         */
        public Builder instanceGroupIds(java.util.List<String> instanceGroupIds) {
            this.putQueryParameter("InstanceGroupIds", instanceGroupIds);
            this.instanceGroupIds = instanceGroupIds;
            return this;
        }

        /**
         * <p>The name of the instance group.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder instanceGroupName(String instanceGroupName) {
            this.putQueryParameter("InstanceGroupName", instanceGroupName);
            this.instanceGroupName = instanceGroupName;
            return this;
        }

        /**
         * <p>The instance version. Default value: basic, which queries Wuying cloud phone instances.</p>
         * 
         * <strong>example:</strong>
         * <p>EnterpriseAi</p>
         */
        public Builder instanceVersion(String instanceVersion) {
            this.putQueryParameter("InstanceVersion", instanceVersion);
            this.instanceVersion = instanceVersion;
            return this;
        }

        /**
         * <p>The ID of the associated key pair.</p>
         * 
         * <strong>example:</strong>
         * <p>kp-5hh431emkpuoi****</p>
         */
        public Builder keyPairId(String keyPairId) {
            this.putQueryParameter("KeyPairId", keyPairId);
            this.keyPairId = keyPairId;
            return this;
        }

        /**
         * <p>The maximum number of entries per page for paging. Valid values: 1 to 100. Default value: 100.</p>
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
         * <p>The token that specifies the starting position of the query. If you leave this parameter empty, the query starts from the beginning.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6kw9dGL5jves2FS9RLq****</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The matrix ID.
         * &lt;props=&quot;intl&quot;&gt;This parameter is not publicly available.</p>
         * 
         * <strong>example:</strong>
         * <p>node_id</p>
         */
        public Builder nodeId(String nodeId) {
            this.putQueryParameter("NodeId", nodeId);
            this.nodeId = nodeId;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The name of the matrix.
         * &lt;props=&quot;intl&quot;&gt;This parameter is not publicly available.</p>
         * 
         * <strong>example:</strong>
         * <p>node_name</p>
         */
        public Builder nodeName(String nodeName) {
            this.putQueryParameter("NodeName", nodeName);
            this.nodeName = nodeName;
            return this;
        }

        /**
         * <p>The ID of the cloud phone network.</p>
         */
        public Builder officeSiteIds(java.util.List<String> officeSiteIds) {
            this.putQueryParameter("OfficeSiteIds", officeSiteIds);
            this.officeSiteIds = officeSiteIds;
            return this;
        }

        /**
         * <p>The private IP address of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.162.136</p>
         */
        public Builder privateIpAddress(String privateIpAddress) {
            this.putQueryParameter("PrivateIpAddress", privateIpAddress);
            this.privateIpAddress = privateIpAddress;
            return this;
        }

        /**
         * <p>The ID of the public network throttling rule group. This specifies the throttling rules for instances in the basic shared network.</p>
         */
        public Builder qosRuleIds(java.util.List<String> qosRuleIds) {
            this.putQueryParameter("QosRuleIds", qosRuleIds);
            this.qosRuleIds = qosRuleIds;
            return this;
        }

        /**
         * <p>The sales mode.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance</p>
         */
        public Builder saleMode(String saleMode) {
            this.putQueryParameter("SaleMode", saleMode);
            this.saleMode = saleMode;
            return this;
        }

        /**
         * <p>The sort key used when querying resources. This parameter must be used together with SortType. Valid values: CreationTime and ExpiredTime. A value of CreationTime sorts the results by creation time. A value of ExpiredTime sorts the results by expiration time. By default, the results are sorted in descending order of creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>CreationTime</p>
         */
        public Builder sortKey(String sortKey) {
            this.putQueryParameter("SortKey", sortKey);
            this.sortKey = sortKey;
            return this;
        }

        /**
         * <p>The sort order. Default value: DESC. Valid values:</p>
         * <ul>
         * <li>ASC: Ascending order.</li>
         * <li>DESC: Descending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASC</p>
         */
        public Builder sortType(String sortType) {
            this.putQueryParameter("SortType", sortType);
            this.sortType = sortType;
            return this;
        }

        /**
         * <p>The instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The tags of the resource.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The zone ID. This parameter is optional. If you specify this parameter, only instances in the specified zone are returned. If you leave this parameter empty, instances are not filtered by zone.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-b</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public DescribeAndroidInstancesRequest build() {
            return new DescribeAndroidInstancesRequest(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAndroidInstancesRequest} extends {@link TeaModel}
     *
     * <p>DescribeAndroidInstancesRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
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

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>key</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>value</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
}
