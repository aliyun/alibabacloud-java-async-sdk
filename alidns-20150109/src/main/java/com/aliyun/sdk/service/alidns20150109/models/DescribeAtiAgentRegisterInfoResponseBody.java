// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeAtiAgentRegisterInfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAtiAgentRegisterInfoResponseBody</p>
 */
public class DescribeAtiAgentRegisterInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private AccessDeniedDetail accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("AgentDescription")
    private String agentDescription;

    @com.aliyun.core.annotation.NameInMap("AgentDisplayName")
    private String agentDisplayName;

    @com.aliyun.core.annotation.NameInMap("AgentHost")
    private String agentHost;

    @com.aliyun.core.annotation.NameInMap("AgentId")
    private String agentId;

    @com.aliyun.core.annotation.NameInMap("AgentRegisterInfoId")
    private String agentRegisterInfoId;

    @com.aliyun.core.annotation.NameInMap("AgentSubHost")
    private String agentSubHost;

    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.NameInMap("AtiName")
    private String atiName;

    @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
    private Long createTimestamp;

    @com.aliyun.core.annotation.NameInMap("DomainMode")
    private String domainMode;

    @com.aliyun.core.annotation.NameInMap("Endpoints")
    private Endpoints endpoints;

    @com.aliyun.core.annotation.NameInMap("IdentityCertSerialNumber")
    private String identityCertSerialNumber;

    @com.aliyun.core.annotation.NameInMap("RegistrantId")
    private String registrantId;

    @com.aliyun.core.annotation.NameInMap("RegistrantName")
    private String registrantName;

    @com.aliyun.core.annotation.NameInMap("RejectReason")
    private RejectReason rejectReason;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ServerCertSerialNumber")
    private String serverCertSerialNumber;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TrustCard")
    private String trustCard;

    @com.aliyun.core.annotation.NameInMap("TrustCardUrl")
    private String trustCardUrl;

    @com.aliyun.core.annotation.NameInMap("TrustLevel")
    private String trustLevel;

    @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
    private Long updateTimestamp;

    private DescribeAtiAgentRegisterInfoResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.agentDescription = builder.agentDescription;
        this.agentDisplayName = builder.agentDisplayName;
        this.agentHost = builder.agentHost;
        this.agentId = builder.agentId;
        this.agentRegisterInfoId = builder.agentRegisterInfoId;
        this.agentSubHost = builder.agentSubHost;
        this.agentVersion = builder.agentVersion;
        this.atiName = builder.atiName;
        this.createTimestamp = builder.createTimestamp;
        this.domainMode = builder.domainMode;
        this.endpoints = builder.endpoints;
        this.identityCertSerialNumber = builder.identityCertSerialNumber;
        this.registrantId = builder.registrantId;
        this.registrantName = builder.registrantName;
        this.rejectReason = builder.rejectReason;
        this.requestId = builder.requestId;
        this.serverCertSerialNumber = builder.serverCertSerialNumber;
        this.status = builder.status;
        this.trustCard = builder.trustCard;
        this.trustCardUrl = builder.trustCardUrl;
        this.trustLevel = builder.trustLevel;
        this.updateTimestamp = builder.updateTimestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAtiAgentRegisterInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public AccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return agentDescription
     */
    public String getAgentDescription() {
        return this.agentDescription;
    }

    /**
     * @return agentDisplayName
     */
    public String getAgentDisplayName() {
        return this.agentDisplayName;
    }

    /**
     * @return agentHost
     */
    public String getAgentHost() {
        return this.agentHost;
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return agentRegisterInfoId
     */
    public String getAgentRegisterInfoId() {
        return this.agentRegisterInfoId;
    }

    /**
     * @return agentSubHost
     */
    public String getAgentSubHost() {
        return this.agentSubHost;
    }

    /**
     * @return agentVersion
     */
    public String getAgentVersion() {
        return this.agentVersion;
    }

    /**
     * @return atiName
     */
    public String getAtiName() {
        return this.atiName;
    }

    /**
     * @return createTimestamp
     */
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    /**
     * @return domainMode
     */
    public String getDomainMode() {
        return this.domainMode;
    }

    /**
     * @return endpoints
     */
    public Endpoints getEndpoints() {
        return this.endpoints;
    }

    /**
     * @return identityCertSerialNumber
     */
    public String getIdentityCertSerialNumber() {
        return this.identityCertSerialNumber;
    }

    /**
     * @return registrantId
     */
    public String getRegistrantId() {
        return this.registrantId;
    }

    /**
     * @return registrantName
     */
    public String getRegistrantName() {
        return this.registrantName;
    }

    /**
     * @return rejectReason
     */
    public RejectReason getRejectReason() {
        return this.rejectReason;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return serverCertSerialNumber
     */
    public String getServerCertSerialNumber() {
        return this.serverCertSerialNumber;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return trustCard
     */
    public String getTrustCard() {
        return this.trustCard;
    }

    /**
     * @return trustCardUrl
     */
    public String getTrustCardUrl() {
        return this.trustCardUrl;
    }

    /**
     * @return trustLevel
     */
    public String getTrustLevel() {
        return this.trustLevel;
    }

    /**
     * @return updateTimestamp
     */
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public static final class Builder {
        private AccessDeniedDetail accessDeniedDetail; 
        private String agentDescription; 
        private String agentDisplayName; 
        private String agentHost; 
        private String agentId; 
        private String agentRegisterInfoId; 
        private String agentSubHost; 
        private String agentVersion; 
        private String atiName; 
        private Long createTimestamp; 
        private String domainMode; 
        private Endpoints endpoints; 
        private String identityCertSerialNumber; 
        private String registrantId; 
        private String registrantName; 
        private RejectReason rejectReason; 
        private String requestId; 
        private String serverCertSerialNumber; 
        private String status; 
        private String trustCard; 
        private String trustCardUrl; 
        private String trustLevel; 
        private Long updateTimestamp; 

        private Builder() {
        } 

        private Builder(DescribeAtiAgentRegisterInfoResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.agentDescription = model.agentDescription;
            this.agentDisplayName = model.agentDisplayName;
            this.agentHost = model.agentHost;
            this.agentId = model.agentId;
            this.agentRegisterInfoId = model.agentRegisterInfoId;
            this.agentSubHost = model.agentSubHost;
            this.agentVersion = model.agentVersion;
            this.atiName = model.atiName;
            this.createTimestamp = model.createTimestamp;
            this.domainMode = model.domainMode;
            this.endpoints = model.endpoints;
            this.identityCertSerialNumber = model.identityCertSerialNumber;
            this.registrantId = model.registrantId;
            this.registrantName = model.registrantName;
            this.rejectReason = model.rejectReason;
            this.requestId = model.requestId;
            this.serverCertSerialNumber = model.serverCertSerialNumber;
            this.status = model.status;
            this.trustCard = model.trustCard;
            this.trustCardUrl = model.trustCardUrl;
            this.trustLevel = model.trustLevel;
            this.updateTimestamp = model.updateTimestamp;
        } 

        /**
         * <p>The detailed information about the access denial. This field is returned only when RAM authentication fails.</p>
         */
        public Builder accessDeniedDetail(AccessDeniedDetail accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The capability description of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment service</p>
         */
        public Builder agentDescription(String agentDescription) {
            this.agentDescription = agentDescription;
            return this;
        }

        /**
         * <p>The display name of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Test Agent</p>
         */
        public Builder agentDisplayName(String agentDisplayName) {
            this.agentDisplayName = agentDisplayName;
            return this;
        }

        /**
         * <p>The endpoint domain name that the agent uses to provide external services.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder agentHost(String agentHost) {
            this.agentHost = agentHost;
            return this;
        }

        /**
         * <p>The agent ID. This ID is uniformly allocated by CNNIC after real-name verification. The agent ID serves as the unique identifier that binds the agent to the real-name verified registrant.</p>
         * 
         * <strong>example:</strong>
         * <p>019f3672-9705-7a7a-88fd-9a6a211aa5f2</p>
         */
        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        /**
         * <p>The agent registration ID. This ID is automatically generated by the Alibaba Cloud ATS platform and is globally unique within the platform. It is generated during the agent registration process. In a multi-step registration process through the API, this ID must be included in all steps to ensure that all steps are associated with the same agent and to complete the registration loop.</p>
         * 
         * <strong>example:</strong>
         * <p>2074753647748672512</p>
         */
        public Builder agentRegisterInfoId(String agentRegisterInfoId) {
            this.agentRegisterInfoId = agentRegisterInfoId;
            return this;
        }

        /**
         * <p>The endpoint subdomain of the agent. In shared domain name mode, this subdomain is used to uniquely identify the agent under the shared parent domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>agent.example.com</p>
         */
        public Builder agentSubHost(String agentSubHost) {
            this.agentSubHost = agentSubHost;
            return this;
        }

        /**
         * <p>The agent version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.1</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>The ATI name, which is the globally unique identifier in the ATI trust system. Example analysis: ati://v1.0.0.<a href="http://www.example.com">www.example.com</a>.</p>
         * <ul>
         * <li>ati://: The protocol prefix, which identifies this as a resource in the ATI system.</li>
         * <li>v1.0.0: The agent version number.</li>
         * <li><a href="http://www.example.com">www.example.com</a>: The domain name (FQDN) bound to the agent.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ati://v1.0.0.<a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder atiName(String atiName) {
            this.atiName = atiName;
            return this;
        }

        /**
         * <p>The creation time. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The domain name mode of the agent, which describes the relationship between the access hostname and the identity hostname. In independent domain name mode, the two hostnames are the same. In shared domain name mode, the identity hostname uses an additional subdomain.</p>
         * 
         * <strong>example:</strong>
         * <p>INDEPENDENT</p>
         */
        public Builder domainMode(String domainMode) {
            this.domainMode = domainMode;
            return this;
        }

        /**
         * Endpoints.
         */
        public Builder endpoints(Endpoints endpoints) {
            this.endpoints = endpoints;
            return this;
        }

        /**
         * <p>Ignore this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Ignore</p>
         */
        public Builder identityCertSerialNumber(String identityCertSerialNumber) {
            this.identityCertSerialNumber = identityCertSerialNumber;
            return this;
        }

        /**
         * <p>The ID of the real-name verified registrant.</p>
         * 
         * <strong>example:</strong>
         * <p>2072277378616354816</p>
         */
        public Builder registrantId(String registrantId) {
            this.registrantId = registrantId;
            return this;
        }

        /**
         * <p>The name of the registrant.</p>
         * 
         * <strong>example:</strong>
         * <p>John Doe</p>
         */
        public Builder registrantName(String registrantName) {
            this.registrantName = registrantName;
            return this;
        }

        /**
         * <p>The reason why the agent registration review failed.</p>
         */
        public Builder rejectReason(RejectReason rejectReason) {
            this.rejectReason = rejectReason;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Ignore this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Ignore</p>
         */
        public Builder serverCertSerialNumber(String serverCertSerialNumber) {
            this.serverCertSerialNumber = serverCertSerialNumber;
            return this;
        }

        /**
         * <p>The agent status. Valid values:</p>
         * <ul>
         * <li>Draft: The agent registration form is being filled out and has not been officially submitted. In the draft status, only modification and detail viewing are supported. Other operations are not supported.</li>
         * <li>Private CA pending issuance: The agent registration has been officially submitted. Alibaba Cloud has completed the ACME DNS-01 pre-check and submitted the registration information and generated DNS records to CNNIC. The system is waiting for CNNIC to approve the application, issue the private CA, and complete the TL sealing.</li>
         * <li>DNS pending verification: CNNIC has approved the application, issued the private CA certificate, and completed the TL sealing, but the user&quot;s DNS records have not been verified. The system is waiting for the user to add the corresponding DNS records in domain name resolution and complete the verification.</li>
         * <li>Active: All processes are completed. The private CA certificate is issued, the TL is sealed, and the DNS records are verified. The agent is activated and can be discovered and trusted by the entire network.</li>
         * <li>Expired: The agent identity certificate has expired, and the user did not renew the certificate within the validity period.</li>
         * <li>Revoked: The agent certificate is revoked, the DNS records are cleared, and the agent cannot be discovered or trusted. The agent cannot be restored to the active status.</li>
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
         * <p>Ignore this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Ignore</p>
         */
        public Builder trustCard(String trustCard) {
            this.trustCard = trustCard;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder trustCardUrl(String trustCardUrl) {
            this.trustCardUrl = trustCardUrl;
            return this;
        }

        /**
         * <p>The trust authentication level of the agent. Valid values:</p>
         * <ul>
         * <li>BASIC: Basic authentication.</li>
         * <li>ENHANCED: Enhanced authentication.</li>
         * <li>HIGHEST: Highest authentication.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BASIC</p>
         */
        public Builder trustLevel(String trustLevel) {
            this.trustLevel = trustLevel;
            return this;
        }

        /**
         * <p>The update time. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        public DescribeAtiAgentRegisterInfoResponseBody build() {
            return new DescribeAtiAgentRegisterInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAtiAgentRegisterInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAtiAgentRegisterInfoResponseBody</p>
     */
    public static class AccessDeniedDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthAction")
        private String authAction;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalDisplayName")
        private String authPrincipalDisplayName;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalOwnerId")
        private String authPrincipalOwnerId;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalType")
        private String authPrincipalType;

        @com.aliyun.core.annotation.NameInMap("EncodedDiagnosticMessage")
        private String encodedDiagnosticMessage;

        @com.aliyun.core.annotation.NameInMap("NoPermissionType")
        private String noPermissionType;

        @com.aliyun.core.annotation.NameInMap("PolicyType")
        private String policyType;

        private AccessDeniedDetail(Builder builder) {
            this.authAction = builder.authAction;
            this.authPrincipalDisplayName = builder.authPrincipalDisplayName;
            this.authPrincipalOwnerId = builder.authPrincipalOwnerId;
            this.authPrincipalType = builder.authPrincipalType;
            this.encodedDiagnosticMessage = builder.encodedDiagnosticMessage;
            this.noPermissionType = builder.noPermissionType;
            this.policyType = builder.policyType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessDeniedDetail create() {
            return builder().build();
        }

        /**
         * @return authAction
         */
        public String getAuthAction() {
            return this.authAction;
        }

        /**
         * @return authPrincipalDisplayName
         */
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        /**
         * @return authPrincipalOwnerId
         */
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        /**
         * @return authPrincipalType
         */
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        /**
         * @return encodedDiagnosticMessage
         */
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        /**
         * @return noPermissionType
         */
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        /**
         * @return policyType
         */
        public String getPolicyType() {
            return this.policyType;
        }

        public static final class Builder {
            private String authAction; 
            private String authPrincipalDisplayName; 
            private String authPrincipalOwnerId; 
            private String authPrincipalType; 
            private String encodedDiagnosticMessage; 
            private String noPermissionType; 
            private String policyType; 

            private Builder() {
            } 

            private Builder(AccessDeniedDetail model) {
                this.authAction = model.authAction;
                this.authPrincipalDisplayName = model.authPrincipalDisplayName;
                this.authPrincipalOwnerId = model.authPrincipalOwnerId;
                this.authPrincipalType = model.authPrincipalType;
                this.encodedDiagnosticMessage = model.encodedDiagnosticMessage;
                this.noPermissionType = model.noPermissionType;
                this.policyType = model.policyType;
            } 

            /**
             * <p>The unauthorized operation that was attempted.</p>
             * 
             * <strong>example:</strong>
             * <p>RemoveRspDomainServerHoldStatusForGateway</p>
             */
            public Builder authAction(String authAction) {
                this.authAction = authAction;
                return this;
            }

            /**
             * <p>The display name of the authorized principal.</p>
             * 
             * <strong>example:</strong>
             * <p>2015555733387XXXX</p>
             */
            public Builder authPrincipalDisplayName(String authPrincipalDisplayName) {
                this.authPrincipalDisplayName = authPrincipalDisplayName;
                return this;
            }

            /**
             * <p>The ID of the owner of the authorized principal.</p>
             * 
             * <strong>example:</strong>
             * <p>1046973331XXXX</p>
             */
            public Builder authPrincipalOwnerId(String authPrincipalOwnerId) {
                this.authPrincipalOwnerId = authPrincipalOwnerId;
                return this;
            }

            /**
             * <p>The identity type.</p>
             * 
             * <strong>example:</strong>
             * <p>SubUser</p>
             */
            public Builder authPrincipalType(String authPrincipalType) {
                this.authPrincipalType = authPrincipalType;
                return this;
            }

            /**
             * <p>The encoded complete diagnostic message.</p>
             * 
             * <strong>example:</strong>
             * <p>AQFohtp4aIbaeEXXXXQxNjFDLUIzMzgtNTXXXX05NkFCLUI2RkY5XXXXzAzQQ==</p>
             */
            public Builder encodedDiagnosticMessage(String encodedDiagnosticMessage) {
                this.encodedDiagnosticMessage = encodedDiagnosticMessage;
                return this;
            }

            /**
             * <p>The cause of the authentication failure. Valid values:</p>
             * <ul>
             * <li>ExplicitDeny: Explicit deny.</li>
             * <li>ImplicitDeny: Implicit deny.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ImplicitDeny</p>
             */
            public Builder noPermissionType(String noPermissionType) {
                this.noPermissionType = noPermissionType;
                return this;
            }

            /**
             * <p>The policy type.</p>
             * 
             * <strong>example:</strong>
             * <p>DlpSend</p>
             */
            public Builder policyType(String policyType) {
                this.policyType = policyType;
                return this;
            }

            public AccessDeniedDetail build() {
                return new AccessDeniedDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAtiAgentRegisterInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAtiAgentRegisterInfoResponseBody</p>
     */
    public static class Transports extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Transport")
        private java.util.List<String> transport;

        private Transports(Builder builder) {
            this.transport = builder.transport;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Transports create() {
            return builder().build();
        }

        /**
         * @return transport
         */
        public java.util.List<String> getTransport() {
            return this.transport;
        }

        public static final class Builder {
            private java.util.List<String> transport; 

            private Builder() {
            } 

            private Builder(Transports model) {
                this.transport = model.transport;
            } 

            /**
             * Transport.
             */
            public Builder transport(java.util.List<String> transport) {
                this.transport = transport;
                return this;
            }

            public Transports build() {
                return new Transports(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAtiAgentRegisterInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAtiAgentRegisterInfoResponseBody</p>
     */
    public static class Endpoint extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentUrl")
        private String agentUrl;

        @com.aliyun.core.annotation.NameInMap("MetadataUrl")
        private String metadataUrl;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("Transports")
        private Transports transports;

        private Endpoint(Builder builder) {
            this.agentUrl = builder.agentUrl;
            this.metadataUrl = builder.metadataUrl;
            this.protocol = builder.protocol;
            this.transports = builder.transports;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoint create() {
            return builder().build();
        }

        /**
         * @return agentUrl
         */
        public String getAgentUrl() {
            return this.agentUrl;
        }

        /**
         * @return metadataUrl
         */
        public String getMetadataUrl() {
            return this.metadataUrl;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return transports
         */
        public Transports getTransports() {
            return this.transports;
        }

        public static final class Builder {
            private String agentUrl; 
            private String metadataUrl; 
            private String protocol; 
            private Transports transports; 

            private Builder() {
            } 

            private Builder(Endpoint model) {
                this.agentUrl = model.agentUrl;
                this.metadataUrl = model.metadataUrl;
                this.protocol = model.protocol;
                this.transports = model.transports;
            } 

            /**
             * AgentUrl.
             */
            public Builder agentUrl(String agentUrl) {
                this.agentUrl = agentUrl;
                return this;
            }

            /**
             * MetadataUrl.
             */
            public Builder metadataUrl(String metadataUrl) {
                this.metadataUrl = metadataUrl;
                return this;
            }

            /**
             * Protocol.
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * Transports.
             */
            public Builder transports(Transports transports) {
                this.transports = transports;
                return this;
            }

            public Endpoint build() {
                return new Endpoint(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAtiAgentRegisterInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAtiAgentRegisterInfoResponseBody</p>
     */
    public static class Endpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Endpoint")
        private java.util.List<Endpoint> endpoint;

        private Endpoints(Builder builder) {
            this.endpoint = builder.endpoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoints create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public java.util.List<Endpoint> getEndpoint() {
            return this.endpoint;
        }

        public static final class Builder {
            private java.util.List<Endpoint> endpoint; 

            private Builder() {
            } 

            private Builder(Endpoints model) {
                this.endpoint = model.endpoint;
            } 

            /**
             * Endpoint.
             */
            public Builder endpoint(java.util.List<Endpoint> endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            public Endpoints build() {
                return new Endpoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAtiAgentRegisterInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAtiAgentRegisterInfoResponseBody</p>
     */
    public static class RejectReason extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private RejectReason(Builder builder) {
            this.message = builder.message;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RejectReason create() {
            return builder().build();
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String message; 
            private String type; 

            private Builder() {
            } 

            private Builder(RejectReason model) {
                this.message = model.message;
                this.type = model.type;
            } 

            /**
             * <p>The detailed information about the agent registration failure.</p>
             * 
             * <strong>example:</strong>
             * <p>Invalid status</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The type of the review failure. Valid values:</p>
             * <ul>
             * <li>ACME_VERIFY_FAILED: ACME verification failed.  </li>
             * <li>INFO_AUDIT_FAILED: Agent information review failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ACME_VERIFY_FAILED</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public RejectReason build() {
                return new RejectReason(this);
            } 

        } 

    }
}
