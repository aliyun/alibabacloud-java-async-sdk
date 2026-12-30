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
 * {@link UpdateEgressProxyConfigurationAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateEgressProxyConfigurationAttributeRequest</p>
 */
public class UpdateEgressProxyConfigurationAttributeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DefaultRulePhaseActions")
    private DefaultRulePhaseActions defaultRulePhaseActions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyConfigurationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String egressProxyConfigurationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyConfigurationName")
    private String egressProxyConfigurationName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroups")
    private java.util.List<EgressProxyRuleGroups> egressProxyRuleGroups;

    private UpdateEgressProxyConfigurationAttributeRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.defaultRulePhaseActions = builder.defaultRulePhaseActions;
        this.description = builder.description;
        this.dryRun = builder.dryRun;
        this.egressProxyConfigurationId = builder.egressProxyConfigurationId;
        this.egressProxyConfigurationName = builder.egressProxyConfigurationName;
        this.egressProxyRuleGroups = builder.egressProxyRuleGroups;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEgressProxyConfigurationAttributeRequest create() {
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
     * @return defaultRulePhaseActions
     */
    public DefaultRulePhaseActions getDefaultRulePhaseActions() {
        return this.defaultRulePhaseActions;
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
     * @return egressProxyConfigurationId
     */
    public String getEgressProxyConfigurationId() {
        return this.egressProxyConfigurationId;
    }

    /**
     * @return egressProxyConfigurationName
     */
    public String getEgressProxyConfigurationName() {
        return this.egressProxyConfigurationName;
    }

    /**
     * @return egressProxyRuleGroups
     */
    public java.util.List<EgressProxyRuleGroups> getEgressProxyRuleGroups() {
        return this.egressProxyRuleGroups;
    }

    public static final class Builder extends Request.Builder<UpdateEgressProxyConfigurationAttributeRequest, Builder> {
        private String clientToken; 
        private DefaultRulePhaseActions defaultRulePhaseActions; 
        private String description; 
        private Boolean dryRun; 
        private String egressProxyConfigurationId; 
        private String egressProxyConfigurationName; 
        private java.util.List<EgressProxyRuleGroups> egressProxyRuleGroups; 

        private Builder() {
            super();
        } 

        private Builder(UpdateEgressProxyConfigurationAttributeRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.defaultRulePhaseActions = request.defaultRulePhaseActions;
            this.description = request.description;
            this.dryRun = request.dryRun;
            this.egressProxyConfigurationId = request.egressProxyConfigurationId;
            this.egressProxyConfigurationName = request.egressProxyConfigurationName;
            this.egressProxyRuleGroups = request.egressProxyRuleGroups;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
         * <blockquote>
         * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request is different.</p>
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
         * <p>The default actions to be executed in each effective phase (PreDns, PreRequest, and PostResponse) when traffic does not hit any rules.</p>
         */
        public Builder defaultRulePhaseActions(DefaultRulePhaseActions defaultRulePhaseActions) {
            this.putBodyParameter("DefaultRulePhaseActions", defaultRulePhaseActions);
            this.defaultRulePhaseActions = defaultRulePhaseActions;
            return this;
        }

        /**
         * <p>The description of the egress proxy configuration. The description must be 2 to 256 characters in length, and can contain letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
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
         * <p>Specifies whether to perform only a dry run. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: performs a dry run and does not update the configuration. The system checks whether required parameters are specified, the request format, and service limits. If the request fails the dry run, an error is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
         * </li>
         * <li><p><strong>false</strong> (default): performs a dry run and sends the request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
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
         * <p>The ID of the egress proxy configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>epc-gw80d16a969933e7****</p>
         */
        public Builder egressProxyConfigurationId(String egressProxyConfigurationId) {
            this.putBodyParameter("EgressProxyConfigurationId", egressProxyConfigurationId);
            this.egressProxyConfigurationId = egressProxyConfigurationId;
            return this;
        }

        /**
         * <p>The name of the egress proxy configuration. The name must be 2 to 128 characters in length, start with a letter or a Chinese character, and can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder egressProxyConfigurationName(String egressProxyConfigurationName) {
            this.putBodyParameter("EgressProxyConfigurationName", egressProxyConfigurationName);
            this.egressProxyConfigurationName = egressProxyConfigurationName;
            return this;
        }

        /**
         * <p>The list of referenced egress proxy rule groups.</p>
         */
        public Builder egressProxyRuleGroups(java.util.List<EgressProxyRuleGroups> egressProxyRuleGroups) {
            this.putBodyParameter("EgressProxyRuleGroups", egressProxyRuleGroups);
            this.egressProxyRuleGroups = egressProxyRuleGroups;
            return this;
        }

        @Override
        public UpdateEgressProxyConfigurationAttributeRequest build() {
            return new UpdateEgressProxyConfigurationAttributeRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateEgressProxyConfigurationAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyConfigurationAttributeRequest</p>
     */
    public static class DefaultRulePhaseActions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PostResponse")
        @com.aliyun.core.annotation.Validation(required = true)
        private String postResponse;

        @com.aliyun.core.annotation.NameInMap("PreDns")
        @com.aliyun.core.annotation.Validation(required = true)
        private String preDns;

        @com.aliyun.core.annotation.NameInMap("PreRequest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String preRequest;

        private DefaultRulePhaseActions(Builder builder) {
            this.postResponse = builder.postResponse;
            this.preDns = builder.preDns;
            this.preRequest = builder.preRequest;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DefaultRulePhaseActions create() {
            return builder().build();
        }

        /**
         * @return postResponse
         */
        public String getPostResponse() {
            return this.postResponse;
        }

        /**
         * @return preDns
         */
        public String getPreDns() {
            return this.preDns;
        }

        /**
         * @return preRequest
         */
        public String getPreRequest() {
            return this.preRequest;
        }

        public static final class Builder {
            private String postResponse; 
            private String preDns; 
            private String preRequest; 

            private Builder() {
            } 

            private Builder(DefaultRulePhaseActions model) {
                this.postResponse = model.postResponse;
                this.preDns = model.preDns;
                this.preRequest = model.preRequest;
            } 

            /**
             * <p>The default action to be executed in the PostResponse phase (after the response is returned) when traffic does not hit any rules. This phase supports only the Allow value (default), which allows the traffic.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder postResponse(String postResponse) {
                this.postResponse = postResponse;
                return this;
            }

            /**
             * <p>The default action to be executed in the PreDns phase (before DNS resolution) when traffic does not hit any rules. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: allows the traffic.</p>
             * </li>
             * <li><p><strong>Deny</strong>: denies the traffic.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder preDns(String preDns) {
                this.preDns = preDns;
                return this;
            }

            /**
             * <p>The default action to be executed in the PreRequest phase (before request forwarding) when traffic does not hit any rules. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: allows the traffic.</p>
             * </li>
             * <li><p><strong>Deny</strong>: denies the traffic.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder preRequest(String preRequest) {
                this.preRequest = preRequest;
                return this;
            }

            public DefaultRulePhaseActions build() {
                return new DefaultRulePhaseActions(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyConfigurationAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyConfigurationAttributeRequest</p>
     */
    public static class EgressProxyRuleGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String egressProxyRuleGroupId;

        @com.aliyun.core.annotation.NameInMap("Priority")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer priority;

        private EgressProxyRuleGroups(Builder builder) {
            this.egressProxyRuleGroupId = builder.egressProxyRuleGroupId;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EgressProxyRuleGroups create() {
            return builder().build();
        }

        /**
         * @return egressProxyRuleGroupId
         */
        public String getEgressProxyRuleGroupId() {
            return this.egressProxyRuleGroupId;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private String egressProxyRuleGroupId; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(EgressProxyRuleGroups model) {
                this.egressProxyRuleGroupId = model.egressProxyRuleGroupId;
                this.priority = model.priority;
            } 

            /**
             * <p>The ID of the egress proxy rule group.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>eprg-gw80bb6a95380edb****</p>
             */
            public Builder egressProxyRuleGroupId(String egressProxyRuleGroupId) {
                this.egressProxyRuleGroupId = egressProxyRuleGroupId;
                return this;
            }

            /**
             * <p>The priority of the egress proxy rule group in the egress proxy configuration. Valid values: 1 to 1000. A smaller value indicates a higher priority.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public EgressProxyRuleGroups build() {
                return new EgressProxyRuleGroups(this);
            } 

        } 

    }
}
