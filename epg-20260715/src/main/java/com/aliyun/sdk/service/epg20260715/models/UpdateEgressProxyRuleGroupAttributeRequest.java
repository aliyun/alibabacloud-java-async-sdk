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
 * {@link UpdateEgressProxyRuleGroupAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateEgressProxyRuleGroupAttributeRequest</p>
 */
public class UpdateEgressProxyRuleGroupAttributeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolId")
    private String egressProxyIpPoolId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String egressProxyRuleGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupName")
    private String egressProxyRuleGroupName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ForwardPolicy")
    private ForwardPolicy forwardPolicy;

    private UpdateEgressProxyRuleGroupAttributeRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.description = builder.description;
        this.dryRun = builder.dryRun;
        this.egressProxyIpPoolId = builder.egressProxyIpPoolId;
        this.egressProxyRuleGroupId = builder.egressProxyRuleGroupId;
        this.egressProxyRuleGroupName = builder.egressProxyRuleGroupName;
        this.forwardPolicy = builder.forwardPolicy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEgressProxyRuleGroupAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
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

    public static final class Builder extends Request.Builder<UpdateEgressProxyRuleGroupAttributeRequest, Builder> {
        private String clientToken; 
        private String description; 
        private Boolean dryRun; 
        private String egressProxyIpPoolId; 
        private String egressProxyRuleGroupId; 
        private String egressProxyRuleGroupName; 
        private ForwardPolicy forwardPolicy; 

        private Builder() {
            super();
        } 

        private Builder(UpdateEgressProxyRuleGroupAttributeRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.description = request.description;
            this.dryRun = request.dryRun;
            this.egressProxyIpPoolId = request.egressProxyIpPoolId;
            this.egressProxyRuleGroupId = request.egressProxyRuleGroupId;
            this.egressProxyRuleGroupName = request.egressProxyRuleGroupName;
            this.forwardPolicy = request.forwardPolicy;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value. Make sure that the value is unique across different requests. The ClientToken parameter can contain only ASCII characters.</p>
         * <blockquote>
         * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request is different.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The description of the egress rule group. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: sends a check request and does not update the rule group. The system checks whether the required parameters are specified, the request format is valid, and the service limits are met. If the request fails the check, the system returns an error. If the request passes the check, the system returns the DryRunOperation error code.</p>
         * </li>
         * <li><p><strong>false</strong> (default): sends a regular request. If the request passes the check, the system returns an HTTP 2xx status code and performs the operation.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putBodyParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The ID of the egress IP pool associated with the egress rule group. After you specify this parameter, the egress IP pool is associated with the egress rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-gw80d96a96ca0b00****</p>
         */
        public Builder egressProxyIpPoolId(String egressProxyIpPoolId) {
            this.putBodyParameter("EgressProxyIpPoolId", egressProxyIpPoolId);
            this.egressProxyIpPoolId = egressProxyIpPoolId;
            return this;
        }

        /**
         * <p>The ID of the egress rule group to be updated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eprg-uf60966a9633667c****</p>
         */
        public Builder egressProxyRuleGroupId(String egressProxyRuleGroupId) {
            this.putBodyParameter("EgressProxyRuleGroupId", egressProxyRuleGroupId);
            this.egressProxyRuleGroupId = egressProxyRuleGroupId;
            return this;
        }

        /**
         * <p>The name of the egress proxy rule group. The name must be 2 to 128 characters in length and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder egressProxyRuleGroupName(String egressProxyRuleGroupName) {
            this.putBodyParameter("EgressProxyRuleGroupName", egressProxyRuleGroupName);
            this.egressProxyRuleGroupName = egressProxyRuleGroupName;
            return this;
        }

        /**
         * <p>The forwarding rule.</p>
         */
        public Builder forwardPolicy(ForwardPolicy forwardPolicy) {
            this.putBodyParameter("ForwardPolicy", forwardPolicy);
            this.forwardPolicy = forwardPolicy;
            return this;
        }

        @Override
        public UpdateEgressProxyRuleGroupAttributeRequest build() {
            return new UpdateEgressProxyRuleGroupAttributeRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateEgressProxyRuleGroupAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyRuleGroupAttributeRequest</p>
     */
    public static class AddUpstreamProxies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EgressProxyUpstreamId")
        private String egressProxyUpstreamId;

        private AddUpstreamProxies(Builder builder) {
            this.egressProxyUpstreamId = builder.egressProxyUpstreamId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddUpstreamProxies create() {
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

            private Builder(AddUpstreamProxies model) {
                this.egressProxyUpstreamId = model.egressProxyUpstreamId;
            } 

            /**
             * <p>The ID of the upstream proxy. This ID is required for each list item when AddUpstreamProxies is specified.</p>
             * 
             * <strong>example:</strong>
             * <p>epus-bp1ab2cd3ef4gh****</p>
             */
            public Builder egressProxyUpstreamId(String egressProxyUpstreamId) {
                this.egressProxyUpstreamId = egressProxyUpstreamId;
                return this;
            }

            public AddUpstreamProxies build() {
                return new AddUpstreamProxies(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyRuleGroupAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyRuleGroupAttributeRequest</p>
     */
    public static class RemoveUpstreamProxies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EgressProxyUpstreamId")
        private String egressProxyUpstreamId;

        private RemoveUpstreamProxies(Builder builder) {
            this.egressProxyUpstreamId = builder.egressProxyUpstreamId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RemoveUpstreamProxies create() {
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

            private Builder(RemoveUpstreamProxies model) {
                this.egressProxyUpstreamId = model.egressProxyUpstreamId;
            } 

            /**
             * <p>The ID of the upstream proxy. This ID is required for each list item when RemoveUpstreamProxies is specified.</p>
             * 
             * <strong>example:</strong>
             * <p>epus-bp1ab2cd3ef4gh****</p>
             */
            public Builder egressProxyUpstreamId(String egressProxyUpstreamId) {
                this.egressProxyUpstreamId = egressProxyUpstreamId;
                return this;
            }

            public RemoveUpstreamProxies build() {
                return new RemoveUpstreamProxies(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyRuleGroupAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyRuleGroupAttributeRequest</p>
     */
    public static class ForwardPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddUpstreamProxies")
        private java.util.List<AddUpstreamProxies> addUpstreamProxies;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("RemoveUpstreamProxies")
        private java.util.List<RemoveUpstreamProxies> removeUpstreamProxies;

        private ForwardPolicy(Builder builder) {
            this.addUpstreamProxies = builder.addUpstreamProxies;
            this.mode = builder.mode;
            this.removeUpstreamProxies = builder.removeUpstreamProxies;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ForwardPolicy create() {
            return builder().build();
        }

        /**
         * @return addUpstreamProxies
         */
        public java.util.List<AddUpstreamProxies> getAddUpstreamProxies() {
            return this.addUpstreamProxies;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return removeUpstreamProxies
         */
        public java.util.List<RemoveUpstreamProxies> getRemoveUpstreamProxies() {
            return this.removeUpstreamProxies;
        }

        public static final class Builder {
            private java.util.List<AddUpstreamProxies> addUpstreamProxies; 
            private String mode; 
            private java.util.List<RemoveUpstreamProxies> removeUpstreamProxies; 

            private Builder() {
            } 

            private Builder(ForwardPolicy model) {
                this.addUpstreamProxies = model.addUpstreamProxies;
                this.mode = model.mode;
                this.removeUpstreamProxies = model.removeUpstreamProxies;
            } 

            /**
             * <p>The list of upstream proxies to be added.</p>
             */
            public Builder addUpstreamProxies(java.util.List<AddUpstreamProxies> addUpstreamProxies) {
                this.addUpstreamProxies = addUpstreamProxies;
                return this;
            }

            /**
             * <p>Required when ForwardPolicy is specified. Direct indicates direct forwarding and clears all upstream proxy associations. UpstreamProxy indicates forwarding through an upstream proxy. You must specify AddUpstreamProxies or RemoveUpstreamProxies, and at least one upstream proxy must be retained after the update.</p>
             * 
             * <strong>example:</strong>
             * <p>Direct</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The list of upstream proxies to be disassociated.</p>
             */
            public Builder removeUpstreamProxies(java.util.List<RemoveUpstreamProxies> removeUpstreamProxies) {
                this.removeUpstreamProxies = removeUpstreamProxies;
                return this;
            }

            public ForwardPolicy build() {
                return new ForwardPolicy(this);
            } 

        } 

    }
}
