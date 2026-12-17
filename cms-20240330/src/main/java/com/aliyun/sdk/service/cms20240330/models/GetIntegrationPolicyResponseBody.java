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
 * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>GetIntegrationPolicyResponseBody</p>
 */
public class GetIntegrationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("policy")
    private Policy policy;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetIntegrationPolicyResponseBody(Builder builder) {
        this.policy = builder.policy;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetIntegrationPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return policy
     */
    public Policy getPolicy() {
        return this.policy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Policy policy; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetIntegrationPolicyResponseBody model) {
            this.policy = model.policy;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The access policy.</p>
         */
        public Builder policy(Policy policy) {
            this.policy = policy;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>0B9377D9-C56B-5C2E-A8A4-A01D6CC3F4B8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetIntegrationPolicyResponseBody build() {
            return new GetIntegrationPolicyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class ApiServerAccess extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("aclType")
        private String aclType;

        @com.aliyun.core.annotation.NameInMap("controlPlaneAccessible")
        private Boolean controlPlaneAccessible;

        @com.aliyun.core.annotation.NameInMap("dataPlaneAccessible")
        private Boolean dataPlaneAccessible;

        @com.aliyun.core.annotation.NameInMap("entries")
        private java.util.List<String> entries;

        @com.aliyun.core.annotation.NameInMap("loadBalancerId")
        private String loadBalancerId;

        private ApiServerAccess(Builder builder) {
            this.aclType = builder.aclType;
            this.controlPlaneAccessible = builder.controlPlaneAccessible;
            this.dataPlaneAccessible = builder.dataPlaneAccessible;
            this.entries = builder.entries;
            this.loadBalancerId = builder.loadBalancerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApiServerAccess create() {
            return builder().build();
        }

        /**
         * @return aclType
         */
        public String getAclType() {
            return this.aclType;
        }

        /**
         * @return controlPlaneAccessible
         */
        public Boolean getControlPlaneAccessible() {
            return this.controlPlaneAccessible;
        }

        /**
         * @return dataPlaneAccessible
         */
        public Boolean getDataPlaneAccessible() {
            return this.dataPlaneAccessible;
        }

        /**
         * @return entries
         */
        public java.util.List<String> getEntries() {
            return this.entries;
        }

        /**
         * @return loadBalancerId
         */
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

        public static final class Builder {
            private String aclType; 
            private Boolean controlPlaneAccessible; 
            private Boolean dataPlaneAccessible; 
            private java.util.List<String> entries; 
            private String loadBalancerId; 

            private Builder() {
            } 

            private Builder(ApiServerAccess model) {
                this.aclType = model.aclType;
                this.controlPlaneAccessible = model.controlPlaneAccessible;
                this.dataPlaneAccessible = model.dataPlaneAccessible;
                this.entries = model.entries;
                this.loadBalancerId = model.loadBalancerId;
            } 

            /**
             * <p>The access control type of the Classic Load Balancer (CLB) listener. Valid values:</p>
             * <ul>
             * <li>off: Disabled.</li>
             * <li>white: Whitelist.</li>
             * <li>black: Blacklist.
             * This field is omitted for Network Load Balancer (NLB) instances.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>white</p>
             */
            public Builder aclType(String aclType) {
                this.aclType = aclType;
                return this;
            }

            /**
             * <p>Indicates whether the control plane can access the internal API server. If this field is not returned, the accessibility cannot be determined in the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder controlPlaneAccessible(Boolean controlPlaneAccessible) {
                this.controlPlaneAccessible = controlPlaneAccessible;
                return this;
            }

            /**
             * <p>Indicates whether the data plane can access the internal API server. If this field is not returned, the accessibility cannot be determined in the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder dataPlaneAccessible(Boolean dataPlaneAccessible) {
                this.dataPlaneAccessible = dataPlaneAccessible;
                return this;
            }

            /**
             * <p>The access control entries for the internal API server port listener. Bare IP addresses are normalized to /32 or /128. This field is omitted for Network Load Balancer (NLB) instances.</p>
             */
            public Builder entries(java.util.List<String> entries) {
                this.entries = entries;
                return this;
            }

            /**
             * <p>The ID of the internal load balancer instance for the control plane. Both Classic Load Balancer (CLB) instances with the lb- prefix and Network Load Balancer (NLB) instances with the nlb- prefix are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>lb-bp1example123456789</p>
             */
            public Builder loadBalancerId(String loadBalancerId) {
                this.loadBalancerId = loadBalancerId;
                return this;
            }

            public ApiServerAccess build() {
                return new ApiServerAccess(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class BindResource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiServerAccess")
        private ApiServerAccess apiServerAccess;

        @com.aliyun.core.annotation.NameInMap("clusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("clusterType")
        private String clusterType;

        @com.aliyun.core.annotation.NameInMap("entityUserId")
        private String entityUserId;

        @com.aliyun.core.annotation.NameInMap("vpcCidr")
        private String vpcCidr;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        private BindResource(Builder builder) {
            this.apiServerAccess = builder.apiServerAccess;
            this.clusterId = builder.clusterId;
            this.clusterType = builder.clusterType;
            this.entityUserId = builder.entityUserId;
            this.vpcCidr = builder.vpcCidr;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindResource create() {
            return builder().build();
        }

        /**
         * @return apiServerAccess
         */
        public ApiServerAccess getApiServerAccess() {
            return this.apiServerAccess;
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return clusterType
         */
        public String getClusterType() {
            return this.clusterType;
        }

        /**
         * @return entityUserId
         */
        public String getEntityUserId() {
            return this.entityUserId;
        }

        /**
         * @return vpcCidr
         */
        public String getVpcCidr() {
            return this.vpcCidr;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private ApiServerAccess apiServerAccess; 
            private String clusterId; 
            private String clusterType; 
            private String entityUserId; 
            private String vpcCidr; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(BindResource model) {
                this.apiServerAccess = model.apiServerAccess;
                this.clusterId = model.clusterId;
                this.clusterType = model.clusterType;
                this.entityUserId = model.entityUserId;
                this.vpcCidr = model.vpcCidr;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The internal API server connectivity of the cluster attached to the access policy. This field is returned only when you query a single Container Service (CS) policy and obtain the internal load balancer information.</p>
             */
            public Builder apiServerAccess(ApiServerAccess apiServerAccess) {
                this.apiServerAccess = apiServerAccess;
                return this;
            }

            /**
             * <p>The cluster ID.</p>
             * 
             * <strong>example:</strong>
             * <p>00b1630f02814f95a9bce717d8d56bb2</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The cluster type.</p>
             * 
             * <strong>example:</strong>
             * <p>ManagedKubernetes</p>
             */
            public Builder clusterType(String clusterType) {
                this.clusterType = clusterType;
                return this;
            }

            /**
             * <p>The actual owner UID of the bound resource in cross-account scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>12xxxx</p>
             */
            public Builder entityUserId(String entityUserId) {
                this.entityUserId = entityUserId;
                return this;
            }

            /**
             * <p>The VPC CIDR block.</p>
             * 
             * <strong>example:</strong>
             * <p>10.12.0.1/16</p>
             */
            public Builder vpcCidr(String vpcCidr) {
                this.vpcCidr = vpcCidr;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-2zegqpeyxplhtmdg70xnr</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public BindResource build() {
                return new BindResource(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class Annotations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("op")
        private String op;

        @com.aliyun.core.annotation.NameInMap("tagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("tagValues")
        private java.util.List<String> tagValues;

        private Annotations(Builder builder) {
            this.op = builder.op;
            this.tagKey = builder.tagKey;
            this.tagValues = builder.tagValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Annotations create() {
            return builder().build();
        }

        /**
         * @return op
         */
        public String getOp() {
            return this.op;
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValues
         */
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

        public static final class Builder {
            private String op; 
            private String tagKey; 
            private java.util.List<String> tagValues; 

            private Builder() {
            } 

            private Builder(Annotations model) {
                this.op = model.op;
                this.tagKey = model.tagKey;
                this.tagValues = model.tagValues;
            } 

            /**
             * <p>The operation to perform.</p>
             * 
             * <strong>example:</strong>
             * <p>add</p>
             */
            public Builder op(String op) {
                this.op = op;
                return this;
            }

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>use</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The tag values.</p>
             */
            public Builder tagValues(java.util.List<String> tagValues) {
                this.tagValues = tagValues;
                return this;
            }

            public Annotations build() {
                return new Annotations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class FieldRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fieldKey")
        private String fieldKey;

        @com.aliyun.core.annotation.NameInMap("fieldValues")
        private java.util.List<String> fieldValues;

        @com.aliyun.core.annotation.NameInMap("op")
        private String op;

        private FieldRules(Builder builder) {
            this.fieldKey = builder.fieldKey;
            this.fieldValues = builder.fieldValues;
            this.op = builder.op;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FieldRules create() {
            return builder().build();
        }

        /**
         * @return fieldKey
         */
        public String getFieldKey() {
            return this.fieldKey;
        }

        /**
         * @return fieldValues
         */
        public java.util.List<String> getFieldValues() {
            return this.fieldValues;
        }

        /**
         * @return op
         */
        public String getOp() {
            return this.op;
        }

        public static final class Builder {
            private String fieldKey; 
            private java.util.List<String> fieldValues; 
            private String op; 

            private Builder() {
            } 

            private Builder(FieldRules model) {
                this.fieldKey = model.fieldKey;
                this.fieldValues = model.fieldValues;
                this.op = model.op;
            } 

            /**
             * <p>The unique identifier of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder fieldKey(String fieldKey) {
                this.fieldKey = fieldKey;
                return this;
            }

            /**
             * <p>The field values.</p>
             */
            public Builder fieldValues(java.util.List<String> fieldValues) {
                this.fieldValues = fieldValues;
                return this;
            }

            /**
             * <p>The operation to perform.</p>
             * 
             * <strong>example:</strong>
             * <p>add</p>
             */
            public Builder op(String op) {
                this.op = op;
                return this;
            }

            public FieldRules build() {
                return new FieldRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class IpMatchRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ipCidr")
        private String ipCidr;

        @com.aliyun.core.annotation.NameInMap("ipFieldKey")
        private String ipFieldKey;

        private IpMatchRule(Builder builder) {
            this.ipCidr = builder.ipCidr;
            this.ipFieldKey = builder.ipFieldKey;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpMatchRule create() {
            return builder().build();
        }

        /**
         * @return ipCidr
         */
        public String getIpCidr() {
            return this.ipCidr;
        }

        /**
         * @return ipFieldKey
         */
        public String getIpFieldKey() {
            return this.ipFieldKey;
        }

        public static final class Builder {
            private String ipCidr; 
            private String ipFieldKey; 

            private Builder() {
            } 

            private Builder(IpMatchRule model) {
                this.ipCidr = model.ipCidr;
                this.ipFieldKey = model.ipFieldKey;
            } 

            /**
             * <p>The IP CIDR block.</p>
             * 
             * <strong>example:</strong>
             * <p>10.10.0.1/16</p>
             */
            public Builder ipCidr(String ipCidr) {
                this.ipCidr = ipCidr;
                return this;
            }

            /**
             * <p>The key of the IP field.</p>
             * 
             * <strong>example:</strong>
             * <p>test-key</p>
             */
            public Builder ipFieldKey(String ipFieldKey) {
                this.ipFieldKey = ipFieldKey;
                return this;
            }

            public IpMatchRule build() {
                return new IpMatchRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("op")
        private String op;

        @com.aliyun.core.annotation.NameInMap("tagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("tagValues")
        private java.util.List<String> tagValues;

        private Labels(Builder builder) {
            this.op = builder.op;
            this.tagKey = builder.tagKey;
            this.tagValues = builder.tagValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return op
         */
        public String getOp() {
            return this.op;
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValues
         */
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

        public static final class Builder {
            private String op; 
            private String tagKey; 
            private java.util.List<String> tagValues; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.op = model.op;
                this.tagKey = model.tagKey;
                this.tagValues = model.tagValues;
            } 

            /**
             * <p>The operation to perform.</p>
             * 
             * <strong>example:</strong>
             * <p>add</p>
             */
            public Builder op(String op) {
                this.op = op;
                return this;
            }

            /**
             * <p>The tag key of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>key1</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The list of tag values.</p>
             */
            public Builder tagValues(java.util.List<String> tagValues) {
                this.tagValues = tagValues;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("op")
        private String op;

        @com.aliyun.core.annotation.NameInMap("tagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("tagValues")
        private java.util.List<String> tagValues;

        private Tags(Builder builder) {
            this.op = builder.op;
            this.tagKey = builder.tagKey;
            this.tagValues = builder.tagValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return op
         */
        public String getOp() {
            return this.op;
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValues
         */
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

        public static final class Builder {
            private String op; 
            private String tagKey; 
            private java.util.List<String> tagValues; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.op = model.op;
                this.tagKey = model.tagKey;
                this.tagValues = model.tagValues;
            } 

            /**
             * <p>The operation to perform.</p>
             * 
             * <strong>example:</strong>
             * <p>add</p>
             */
            public Builder op(String op) {
                this.op = op;
                return this;
            }

            /**
             * <p>The tag key of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>key2</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The list of tag values.</p>
             */
            public Builder tagValues(java.util.List<String> tagValues) {
                this.tagValues = tagValues;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class EntityRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("annotations")
        private java.util.List<Annotations> annotations;

        @com.aliyun.core.annotation.NameInMap("entityTypes")
        private java.util.List<String> entityTypes;

        @com.aliyun.core.annotation.NameInMap("fieldRules")
        private java.util.List<FieldRules> fieldRules;

        @com.aliyun.core.annotation.NameInMap("instanceIds")
        private java.util.List<String> instanceIds;

        @com.aliyun.core.annotation.NameInMap("ipMatchRule")
        private IpMatchRule ipMatchRule;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.List<Labels> labels;

        @com.aliyun.core.annotation.NameInMap("regionIds")
        private java.util.List<String> regionIds;

        @com.aliyun.core.annotation.NameInMap("resourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tags> tags;

        private EntityRules(Builder builder) {
            this.annotations = builder.annotations;
            this.entityTypes = builder.entityTypes;
            this.fieldRules = builder.fieldRules;
            this.instanceIds = builder.instanceIds;
            this.ipMatchRule = builder.ipMatchRule;
            this.labels = builder.labels;
            this.regionIds = builder.regionIds;
            this.resourceGroupId = builder.resourceGroupId;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EntityRules create() {
            return builder().build();
        }

        /**
         * @return annotations
         */
        public java.util.List<Annotations> getAnnotations() {
            return this.annotations;
        }

        /**
         * @return entityTypes
         */
        public java.util.List<String> getEntityTypes() {
            return this.entityTypes;
        }

        /**
         * @return fieldRules
         */
        public java.util.List<FieldRules> getFieldRules() {
            return this.fieldRules;
        }

        /**
         * @return instanceIds
         */
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        /**
         * @return ipMatchRule
         */
        public IpMatchRule getIpMatchRule() {
            return this.ipMatchRule;
        }

        /**
         * @return labels
         */
        public java.util.List<Labels> getLabels() {
            return this.labels;
        }

        /**
         * @return regionIds
         */
        public java.util.List<String> getRegionIds() {
            return this.regionIds;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        public static final class Builder {
            private java.util.List<Annotations> annotations; 
            private java.util.List<String> entityTypes; 
            private java.util.List<FieldRules> fieldRules; 
            private java.util.List<String> instanceIds; 
            private IpMatchRule ipMatchRule; 
            private java.util.List<Labels> labels; 
            private java.util.List<String> regionIds; 
            private String resourceGroupId; 
            private java.util.List<Tags> tags; 

            private Builder() {
            } 

            private Builder(EntityRules model) {
                this.annotations = model.annotations;
                this.entityTypes = model.entityTypes;
                this.fieldRules = model.fieldRules;
                this.instanceIds = model.instanceIds;
                this.ipMatchRule = model.ipMatchRule;
                this.labels = model.labels;
                this.regionIds = model.regionIds;
                this.resourceGroupId = model.resourceGroupId;
                this.tags = model.tags;
            } 

            /**
             * <p>The annotations.</p>
             */
            public Builder annotations(java.util.List<Annotations> annotations) {
                this.annotations = annotations;
                return this;
            }

            /**
             * <p>The list of entity types.</p>
             */
            public Builder entityTypes(java.util.List<String> entityTypes) {
                this.entityTypes = entityTypes;
                return this;
            }

            /**
             * <p>The list of field rules.</p>
             */
            public Builder fieldRules(java.util.List<FieldRules> fieldRules) {
                this.fieldRules = fieldRules;
                return this;
            }

            /**
             * <p>The instance IDs.</p>
             */
            public Builder instanceIds(java.util.List<String> instanceIds) {
                this.instanceIds = instanceIds;
                return this;
            }

            /**
             * <p>The IP match rule.</p>
             */
            public Builder ipMatchRule(IpMatchRule ipMatchRule) {
                this.ipMatchRule = ipMatchRule;
                return this;
            }

            /**
             * <p>The labels.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The list of region IDs.</p>
             */
            public Builder regionIds(java.util.List<String> regionIds) {
                this.regionIds = regionIds;
                return this;
            }

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-aek3aqsuvlv3yyq</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The tag values.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            public EntityRules build() {
                return new EntityRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class EntityGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("entityGroupId")
        private String entityGroupId;

        @com.aliyun.core.annotation.NameInMap("entityGroupName")
        private String entityGroupName;

        @com.aliyun.core.annotation.NameInMap("entityRules")
        private EntityRules entityRules;

        @com.aliyun.core.annotation.NameInMap("query")
        private String query;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private EntityGroup(Builder builder) {
            this.description = builder.description;
            this.entityGroupId = builder.entityGroupId;
            this.entityGroupName = builder.entityGroupName;
            this.entityRules = builder.entityRules;
            this.query = builder.query;
            this.regionId = builder.regionId;
            this.userId = builder.userId;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EntityGroup create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return entityGroupId
         */
        public String getEntityGroupId() {
            return this.entityGroupId;
        }

        /**
         * @return entityGroupName
         */
        public String getEntityGroupName() {
            return this.entityGroupName;
        }

        /**
         * @return entityRules
         */
        public EntityRules getEntityRules() {
            return this.entityRules;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String description; 
            private String entityGroupId; 
            private String entityGroupName; 
            private EntityRules entityRules; 
            private String query; 
            private String regionId; 
            private String userId; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(EntityGroup model) {
                this.description = model.description;
                this.entityGroupId = model.entityGroupId;
                this.entityGroupName = model.entityGroupName;
                this.entityRules = model.entityRules;
                this.query = model.query;
                this.regionId = model.regionId;
                this.userId = model.userId;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Access policy for production environment resources</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The entity group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>eg-b79f65d11fb94e779867cf937c3a3002</p>
             */
            public Builder entityGroupId(String entityGroupId) {
                this.entityGroupId = entityGroupId;
                return this;
            }

            /**
             * <p>The entity group name.</p>
             * 
             * <strong>example:</strong>
             * <p>prod-database</p>
             */
            public Builder entityGroupName(String entityGroupName) {
                this.entityGroupName = entityGroupName;
                return this;
            }

            /**
             * <p>The entity rules.</p>
             */
            public Builder entityRules(EntityRules entityRules) {
                this.entityRules = entityRules;
                return this;
            }

            /**
             * <p>Used for queries.</p>
             * 
             * <strong>example:</strong>
             * <p>status: 200 AND totalTime &gt; 0.5</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-heyuan</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>u123456</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>test-api</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public EntityGroup build() {
                return new EntityGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class ManagedInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("securityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("vswitchId")
        private String vswitchId;

        private ManagedInfo(Builder builder) {
            this.securityGroupId = builder.securityGroupId;
            this.vswitchId = builder.vswitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManagedInfo create() {
            return builder().build();
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return vswitchId
         */
        public String getVswitchId() {
            return this.vswitchId;
        }

        public static final class Builder {
            private String securityGroupId; 
            private String vswitchId; 

            private Builder() {
            } 

            private Builder(ManagedInfo model) {
                this.securityGroupId = model.securityGroupId;
                this.vswitchId = model.vswitchId;
            } 

            /**
             * <p>The security group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-xxxxxx</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-xxxxxxxxx</p>
             */
            public Builder vswitchId(String vswitchId) {
                this.vswitchId = vswitchId;
                return this;
            }

            public ManagedInfo build() {
                return new ManagedInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class PolicyTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private PolicyTags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PolicyTags create() {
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

            private Builder(PolicyTags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>use</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>db</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public PolicyTags build() {
                return new PolicyTags(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntegrationPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntegrationPolicyResponseBody</p>
     */
    public static class Policy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("addonNames")
        private java.util.List<String> addonNames;

        @com.aliyun.core.annotation.NameInMap("apiVersion")
        private String apiVersion;

        @com.aliyun.core.annotation.NameInMap("bindResource")
        private BindResource bindResource;

        @com.aliyun.core.annotation.NameInMap("csUmodelStatus")
        private Boolean csUmodelStatus;

        @com.aliyun.core.annotation.NameInMap("entityGroup")
        private EntityGroup entityGroup;

        @com.aliyun.core.annotation.NameInMap("managedInfo")
        private ManagedInfo managedInfo;

        @com.aliyun.core.annotation.NameInMap("policyId")
        private String policyId;

        @com.aliyun.core.annotation.NameInMap("policyName")
        private String policyName;

        @com.aliyun.core.annotation.NameInMap("policyType")
        private String policyType;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("resourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<PolicyTags> tags;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Policy(Builder builder) {
            this.addonNames = builder.addonNames;
            this.apiVersion = builder.apiVersion;
            this.bindResource = builder.bindResource;
            this.csUmodelStatus = builder.csUmodelStatus;
            this.entityGroup = builder.entityGroup;
            this.managedInfo = builder.managedInfo;
            this.policyId = builder.policyId;
            this.policyName = builder.policyName;
            this.policyType = builder.policyType;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.tags = builder.tags;
            this.userId = builder.userId;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Policy create() {
            return builder().build();
        }

        /**
         * @return addonNames
         */
        public java.util.List<String> getAddonNames() {
            return this.addonNames;
        }

        /**
         * @return apiVersion
         */
        public String getApiVersion() {
            return this.apiVersion;
        }

        /**
         * @return bindResource
         */
        public BindResource getBindResource() {
            return this.bindResource;
        }

        /**
         * @return csUmodelStatus
         */
        public Boolean getCsUmodelStatus() {
            return this.csUmodelStatus;
        }

        /**
         * @return entityGroup
         */
        public EntityGroup getEntityGroup() {
            return this.entityGroup;
        }

        /**
         * @return managedInfo
         */
        public ManagedInfo getManagedInfo() {
            return this.managedInfo;
        }

        /**
         * @return policyId
         */
        public String getPolicyId() {
            return this.policyId;
        }

        /**
         * @return policyName
         */
        public String getPolicyName() {
            return this.policyName;
        }

        /**
         * @return policyType
         */
        public String getPolicyType() {
            return this.policyType;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return tags
         */
        public java.util.List<PolicyTags> getTags() {
            return this.tags;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private java.util.List<String> addonNames; 
            private String apiVersion; 
            private BindResource bindResource; 
            private Boolean csUmodelStatus; 
            private EntityGroup entityGroup; 
            private ManagedInfo managedInfo; 
            private String policyId; 
            private String policyName; 
            private String policyType; 
            private String regionId; 
            private String resourceGroupId; 
            private java.util.List<PolicyTags> tags; 
            private String userId; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Policy model) {
                this.addonNames = model.addonNames;
                this.apiVersion = model.apiVersion;
                this.bindResource = model.bindResource;
                this.csUmodelStatus = model.csUmodelStatus;
                this.entityGroup = model.entityGroup;
                this.managedInfo = model.managedInfo;
                this.policyId = model.policyId;
                this.policyName = model.policyName;
                this.policyType = model.policyType;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.tags = model.tags;
                this.userId = model.userId;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The names of all components installed in this policy.</p>
             */
            public Builder addonNames(java.util.List<String> addonNames) {
                this.addonNames = addonNames;
                return this;
            }

            /**
             * <p>The policy version.</p>
             * 
             * <strong>example:</strong>
             * <p>v2</p>
             */
            public Builder apiVersion(String apiVersion) {
                this.apiVersion = apiVersion;
                return this;
            }

            /**
             * <p>The information about the bound resources.</p>
             */
            public Builder bindResource(BindResource bindResource) {
                this.bindResource = bindResource;
                return this;
            }

            /**
             * <p>The umodel installation status in the container environment.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder csUmodelStatus(Boolean csUmodelStatus) {
                this.csUmodelStatus = csUmodelStatus;
                return this;
            }

            /**
             * <p>The entity group.</p>
             */
            public Builder entityGroup(EntityGroup entityGroup) {
                this.entityGroup = entityGroup;
                return this;
            }

            /**
             * <p>The policy management information.</p>
             */
            public Builder managedInfo(ManagedInfo managedInfo) {
                this.managedInfo = managedInfo;
                return this;
            }

            /**
             * <p>The policy ID.</p>
             * 
             * <strong>example:</strong>
             * <p>policy-c9efed2b99c348d49e589c5f780fc074</p>
             */
            public Builder policyId(String policyId) {
                this.policyId = policyId;
                return this;
            }

            /**
             * <p>The policy name.</p>
             * 
             * <strong>example:</strong>
             * <p>ControlPolicy4DetailVportInfo</p>
             */
            public Builder policyName(String policyName) {
                this.policyName = policyName;
                return this;
            }

            /**
             * <p>The access policy type.</p>
             * 
             * <strong>example:</strong>
             * <p>CS</p>
             */
            public Builder policyType(String policyType) {
                this.policyType = policyType;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-heyuan</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-xxxxx</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The tag key.</p>
             */
            public Builder tags(java.util.List<PolicyTags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>u123456</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>prometheus</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Policy build() {
                return new Policy(this);
            } 

        } 

    }
}
