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
 * {@link ListEgressProxyRuleGroupsResponseBody} extends {@link TeaModel}
 *
 * <p>ListEgressProxyRuleGroupsResponseBody</p>
 */
public class ListEgressProxyRuleGroupsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroups")
    private java.util.List<EgressProxyRuleGroups> egressProxyRuleGroups;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListEgressProxyRuleGroupsResponseBody(Builder builder) {
        this.egressProxyRuleGroups = builder.egressProxyRuleGroups;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEgressProxyRuleGroupsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return egressProxyRuleGroups
     */
    public java.util.List<EgressProxyRuleGroups> getEgressProxyRuleGroups() {
        return this.egressProxyRuleGroups;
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
        private java.util.List<EgressProxyRuleGroups> egressProxyRuleGroups; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListEgressProxyRuleGroupsResponseBody model) {
            this.egressProxyRuleGroups = model.egressProxyRuleGroups;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of egress proxy rule groups.</p>
         */
        public Builder egressProxyRuleGroups(java.util.List<EgressProxyRuleGroups> egressProxyRuleGroups) {
            this.egressProxyRuleGroups = egressProxyRuleGroups;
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
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If NextToken is empty, no next query is required.</li>
         * <li>If NextToken has a value, the value is the token used to start the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>01A05AB5-5BED-56ED-8EE9-304FBC2F8537</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of egress proxy rule groups that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListEgressProxyRuleGroupsResponseBody build() {
            return new ListEgressProxyRuleGroupsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEgressProxyRuleGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyRuleGroupsResponseBody</p>
     */
    public static class UpstreamProxies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EgressProxyUpstreamId")
        private String egressProxyUpstreamId;

        private UpstreamProxies(Builder builder) {
            this.egressProxyUpstreamId = builder.egressProxyUpstreamId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpstreamProxies create() {
            return builder().build();
        }

        /**
         * @return egressProxyUpstreamId
         */
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

        public static final class Builder {
            private String egressProxyUpstreamId; 

            private Builder() {
            } 

            private Builder(UpstreamProxies model) {
                this.egressProxyUpstreamId = model.egressProxyUpstreamId;
            } 

            /**
             * <p>The ID of the upstream proxy.</p>
             * 
             * <strong>example:</strong>
             * <p>epus-bp1ab2cd3ef4gh****</p>
             */
            public Builder egressProxyUpstreamId(String egressProxyUpstreamId) {
                this.egressProxyUpstreamId = egressProxyUpstreamId;
                return this;
            }

            public UpstreamProxies build() {
                return new UpstreamProxies(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEgressProxyRuleGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyRuleGroupsResponseBody</p>
     */
    public static class ForwardPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("UpstreamProxies")
        private java.util.List<UpstreamProxies> upstreamProxies;

        private ForwardPolicy(Builder builder) {
            this.mode = builder.mode;
            this.upstreamProxies = builder.upstreamProxies;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ForwardPolicy create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return upstreamProxies
         */
        public java.util.List<UpstreamProxies> getUpstreamProxies() {
            return this.upstreamProxies;
        }

        public static final class Builder {
            private String mode; 
            private java.util.List<UpstreamProxies> upstreamProxies; 

            private Builder() {
            } 

            private Builder(ForwardPolicy model) {
                this.mode = model.mode;
                this.upstreamProxies = model.upstreamProxies;
            } 

            /**
             * <p>The forwarding mode. Valid values: Direct (direct forwarding) and UpstreamProxy (forwarding through an upstream proxy).</p>
             * 
             * <strong>example:</strong>
             * <p>Direct</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The list of associated upstream proxies.</p>
             */
            public Builder upstreamProxies(java.util.List<UpstreamProxies> upstreamProxies) {
                this.upstreamProxies = upstreamProxies;
                return this;
            }

            public ForwardPolicy build() {
                return new ForwardPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEgressProxyRuleGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyRuleGroupsResponseBody</p>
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
     * {@link ListEgressProxyRuleGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEgressProxyRuleGroupsResponseBody</p>
     */
    public static class EgressProxyRuleGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolId")
        private String egressProxyIpPoolId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupId")
        private String egressProxyRuleGroupId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupName")
        private String egressProxyRuleGroupName;

        @com.aliyun.core.annotation.NameInMap("ForwardPolicy")
        private ForwardPolicy forwardPolicy;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        private EgressProxyRuleGroups(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.egressProxyIpPoolId = builder.egressProxyIpPoolId;
            this.egressProxyRuleGroupId = builder.egressProxyRuleGroupId;
            this.egressProxyRuleGroupName = builder.egressProxyRuleGroupName;
            this.forwardPolicy = builder.forwardPolicy;
            this.resourceGroupId = builder.resourceGroupId;
            this.status = builder.status;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EgressProxyRuleGroups create() {
            return builder().build();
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
         * @return egressProxyIpPoolId
         */
        public String getEgressProxyIpPoolId() {
            return this.egressProxyIpPoolId;
        }

        /**
         * @return egressProxyRuleGroupId
         */
        public String getEgressProxyRuleGroupId() {
            return this.egressProxyRuleGroupId;
        }

        /**
         * @return egressProxyRuleGroupName
         */
        public String getEgressProxyRuleGroupName() {
            return this.egressProxyRuleGroupName;
        }

        /**
         * @return forwardPolicy
         */
        public ForwardPolicy getForwardPolicy() {
            return this.forwardPolicy;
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

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String egressProxyIpPoolId; 
            private String egressProxyRuleGroupId; 
            private String egressProxyRuleGroupName; 
            private ForwardPolicy forwardPolicy; 
            private String resourceGroupId; 
            private String status; 
            private java.util.List<Tags> tags; 

            private Builder() {
            } 

            private Builder(EgressProxyRuleGroups model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.egressProxyIpPoolId = model.egressProxyIpPoolId;
                this.egressProxyRuleGroupId = model.egressProxyRuleGroupId;
                this.egressProxyRuleGroupName = model.egressProxyRuleGroupName;
                this.forwardPolicy = model.forwardPolicy;
                this.resourceGroupId = model.resourceGroupId;
                this.status = model.status;
                this.tags = model.tags;
            } 

            /**
             * <p>The time when the egress proxy rule group was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-06T03:18:12Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the egress proxy rule group. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the egress IP pool associated with the egress proxy rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>eppool-2ze06f6a9a2067ae****</p>
             */
            public Builder egressProxyIpPoolId(String egressProxyIpPoolId) {
                this.egressProxyIpPoolId = egressProxyIpPoolId;
                return this;
            }

            /**
             * <p>The ID of the egress proxy rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>eprg-uf60966a9633667c****</p>
             */
            public Builder egressProxyRuleGroupId(String egressProxyRuleGroupId) {
                this.egressProxyRuleGroupId = egressProxyRuleGroupId;
                return this;
            }

            /**
             * <p>The name of the egress proxy rule group. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleGroupName(String egressProxyRuleGroupName) {
                this.egressProxyRuleGroupName = egressProxyRuleGroupName;
                return this;
            }

            /**
             * <p>The forwarding policy. This field is not returned when the forwarding mode is Direct and no upstream proxy is associated.</p>
             */
            public Builder forwardPolicy(ForwardPolicy forwardPolicy) {
                this.forwardPolicy = forwardPolicy;
                return this;
            }

            /**
             * <p>The ID of the resource group.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfmwj4y6s7***</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The status of the egress proxy rule group. Valid values:</p>
             * <ul>
             * <li><p><strong>Provisioning</strong>: being created</p>
             * </li>
             * <li><p><strong>Available</strong>: available</p>
             * </li>
             * <li><p><strong>Configuring</strong>: being modified</p>
             * </li>
             * <li><p><strong>Attaching</strong>: being associated</p>
             * </li>
             * <li><p><strong>Detaching</strong>: being disassociated</p>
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

            public EgressProxyRuleGroups build() {
                return new EgressProxyRuleGroups(this);
            } 

        } 

    }
}
