// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudfw20171207.models;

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
 * {@link CreateTlsInspectRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateTlsInspectRuleRequest</p>
 */
public class CreateTlsInspectRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CaCertId")
    private String caCertId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertVerifyMode")
    private String certVerifyMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainMatchMode")
    private String domainMatchMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domains")
    private java.util.List<String> domains;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EchAction")
    private String echAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExcludeBuiltInDomains")
    private Boolean excludeBuiltInDomains;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandshakeFailBypassTtl")
    private String handshakeFailBypassTtl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandshakeFailPolicy")
    private String handshakeFailPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectMode")
    private String inspectMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SniVerifyMode")
    private String sniVerifyMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleDescription")
    private String tlsInspectRuleDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tlsInspectRuleName;

    private CreateTlsInspectRuleRequest(Builder builder) {
        super(builder);
        this.caCertId = builder.caCertId;
        this.certVerifyMode = builder.certVerifyMode;
        this.domainMatchMode = builder.domainMatchMode;
        this.domains = builder.domains;
        this.echAction = builder.echAction;
        this.excludeBuiltInDomains = builder.excludeBuiltInDomains;
        this.handshakeFailBypassTtl = builder.handshakeFailBypassTtl;
        this.handshakeFailPolicy = builder.handshakeFailPolicy;
        this.inspectMode = builder.inspectMode;
        this.sniVerifyMode = builder.sniVerifyMode;
        this.tlsInspectRuleDescription = builder.tlsInspectRuleDescription;
        this.tlsInspectRuleName = builder.tlsInspectRuleName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateTlsInspectRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return caCertId
     */
    public String getCaCertId() {
        return this.caCertId;
    }

    /**
     * @return certVerifyMode
     */
    public String getCertVerifyMode() {
        return this.certVerifyMode;
    }

    /**
     * @return domainMatchMode
     */
    public String getDomainMatchMode() {
        return this.domainMatchMode;
    }

    /**
     * @return domains
     */
    public java.util.List<String> getDomains() {
        return this.domains;
    }

    /**
     * @return echAction
     */
    public String getEchAction() {
        return this.echAction;
    }

    /**
     * @return excludeBuiltInDomains
     */
    public Boolean getExcludeBuiltInDomains() {
        return this.excludeBuiltInDomains;
    }

    /**
     * @return handshakeFailBypassTtl
     */
    public String getHandshakeFailBypassTtl() {
        return this.handshakeFailBypassTtl;
    }

    /**
     * @return handshakeFailPolicy
     */
    public String getHandshakeFailPolicy() {
        return this.handshakeFailPolicy;
    }

    /**
     * @return inspectMode
     */
    public String getInspectMode() {
        return this.inspectMode;
    }

    /**
     * @return sniVerifyMode
     */
    public String getSniVerifyMode() {
        return this.sniVerifyMode;
    }

    /**
     * @return tlsInspectRuleDescription
     */
    public String getTlsInspectRuleDescription() {
        return this.tlsInspectRuleDescription;
    }

    /**
     * @return tlsInspectRuleName
     */
    public String getTlsInspectRuleName() {
        return this.tlsInspectRuleName;
    }

    public static final class Builder extends Request.Builder<CreateTlsInspectRuleRequest, Builder> {
        private String caCertId; 
        private String certVerifyMode; 
        private String domainMatchMode; 
        private java.util.List<String> domains; 
        private String echAction; 
        private Boolean excludeBuiltInDomains; 
        private String handshakeFailBypassTtl; 
        private String handshakeFailPolicy; 
        private String inspectMode; 
        private String sniVerifyMode; 
        private String tlsInspectRuleDescription; 
        private String tlsInspectRuleName; 

        private Builder() {
            super();
        } 

        private Builder(CreateTlsInspectRuleRequest request) {
            super(request);
            this.caCertId = request.caCertId;
            this.certVerifyMode = request.certVerifyMode;
            this.domainMatchMode = request.domainMatchMode;
            this.domains = request.domains;
            this.echAction = request.echAction;
            this.excludeBuiltInDomains = request.excludeBuiltInDomains;
            this.handshakeFailBypassTtl = request.handshakeFailBypassTtl;
            this.handshakeFailPolicy = request.handshakeFailPolicy;
            this.inspectMode = request.inspectMode;
            this.sniVerifyMode = request.sniVerifyMode;
            this.tlsInspectRuleDescription = request.tlsInspectRuleDescription;
            this.tlsInspectRuleName = request.tlsInspectRuleName;
        } 

        /**
         * <p>The ID of the CA certificate.</p>
         * <blockquote>
         * <p>You can call the ListTlsInspectCACertificates operation to query existing PCA certificates. If you do not have a PCA certificate, you can purchase one from Certificate Management Service.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>C3E91391-16CD-1BFC-A133-******D429</p>
         */
        public Builder caCertId(String caCertId) {
            this.putQueryParameter("CaCertId", caCertId);
            this.caCertId = caCertId;
            return this;
        }

        /**
         * <p>The verification mode for the server certificate. Valid values: enable (enables verification) and disable (disables verification). Default value: disable. If SniVerifyMode is set to strict, this parameter must be set to enable.</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder certVerifyMode(String certVerifyMode) {
            this.putQueryParameter("CertVerifyMode", certVerifyMode);
            this.certVerifyMode = certVerifyMode;
            return this;
        }

        /**
         * <p>The matching mode for Domains. Valid values: exclusion (excludes the domain names in the list and performs TLS offloading only for the remaining domain names) and inclusion (performs TLS offloading only for the domain names in the list). Default value: exclusion. An empty list does not exclude any custom domain names in exclusion mode and does not offload any domain names in inclusion mode. Built-in excluded domain names are controlled by ExcludeBuiltInDomains.</p>
         * 
         * <strong>example:</strong>
         * <p>exclusion</p>
         */
        public Builder domainMatchMode(String domainMatchMode) {
            this.putQueryParameter("DomainMatchMode", domainMatchMode);
            this.domainMatchMode = domainMatchMode;
            return this;
        }

        /**
         * <p>The list of custom domain names for TLS inspection. The domain names are included or excluded based on DomainMatchMode. Default value: an empty list. You can specify up to 1,000 domain names. Exact duplicates are not allowed. Regular domain names, wildcard domain names prefixed with *., and a single * to match all domain names are supported.</p>
         */
        public Builder domains(java.util.List<String> domains) {
            this.putQueryParameter("Domains", domains);
            this.domains = domains;
            return this;
        }

        /**
         * <p>The action that the policy takes on TLS connections that use Encrypted Client Hello (ECH). Valid values:</p>
         * <ul>
         * <li><strong>block</strong>: Blocks the connection (default).</li>
         * <li><strong>bypass</strong>: Allows the connection and skips TLS inspection.</li>
         * </ul>
         * <p>When InspectMode is set to offload, the only valid value is block.</p>
         * 
         * <strong>example:</strong>
         * <p>block</p>
         */
        public Builder echAction(String echAction) {
            this.putQueryParameter("EchAction", echAction);
            this.echAction = echAction;
            return this;
        }

        /**
         * <p>Specifies whether to add built-in domain names to the TLS offloading exclusion list. Valid values: true (excludes built-in domain names) and false (does not automatically exclude built-in domain names). Default value: true. This parameter takes effect only when DomainMatchMode is set to exclusion.</p>
         */
        public Builder excludeBuiltInDomains(Boolean excludeBuiltInDomains) {
            this.putQueryParameter("ExcludeBuiltInDomains", excludeBuiltInDomains);
            this.excludeBuiltInDomains = excludeBuiltInDomains;
            return this;
        }

        /**
         * <p>The bypass validity period after a TLS handshake failure. Unit: seconds. Valid values: 0 to 3153600000. Default value: 0. If HandshakeFailPolicy is set to businessFirst, this value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        public Builder handshakeFailBypassTtl(String handshakeFailBypassTtl) {
            this.putQueryParameter("HandshakeFailBypassTtl", handshakeFailBypassTtl);
            this.handshakeFailBypassTtl = handshakeFailBypassTtl;
            return this;
        }

        /**
         * <p>The processing policy after a TLS handshake failure. Valid values: securityFirst (prioritizes security and disconnects the session) and businessFirst (prioritizes business and does not perform TLS offloading for subsequent requests within the bypass validity period). Default value: securityFirst. If this parameter is set to businessFirst, HandshakeFailBypassTtl must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>businessFirst</p>
         */
        public Builder handshakeFailPolicy(String handshakeFailPolicy) {
            this.putQueryParameter("HandshakeFailPolicy", handshakeFailPolicy);
            this.handshakeFailPolicy = handshakeFailPolicy;
            return this;
        }

        /**
         * <p>The TLS inspection pattern. Valid values: </p>
         * <ul>
         * <li><strong>offload</strong>: TLS uninstall and decryption inspection (default).</li>
         * <li><strong>certOnly</strong>: Inspects only certificates without decrypting service traffic.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>offload</p>
         */
        public Builder inspectMode(String inspectMode) {
            this.putQueryParameter("InspectMode", inspectMode);
            this.inspectMode = inspectMode;
            return this;
        }

        /**
         * <p>The consistency verification mode between the SNI and the server certificate. Valid values: disable (disables verification), enable (returns the SAN information in the certificate to the client when they are inconsistent), and strict (disconnects the session when they are inconsistent). Default value: disable. If this parameter is set to strict, CertVerifyMode must be set to enable.</p>
         * 
         * <strong>example:</strong>
         * <p>strict</p>
         */
        public Builder sniVerifyMode(String sniVerifyMode) {
            this.putQueryParameter("SniVerifyMode", sniVerifyMode);
            this.sniVerifyMode = sniVerifyMode;
            return this;
        }

        /**
         * <p>The description of the policy. The description can be up to 256 bytes in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Description1</p>
         */
        public Builder tlsInspectRuleDescription(String tlsInspectRuleDescription) {
            this.putQueryParameter("TlsInspectRuleDescription", tlsInspectRuleDescription);
            this.tlsInspectRuleDescription = tlsInspectRuleDescription;
            return this;
        }

        /**
         * <p>Policy Name of the policy. Policy Name can be up to 256 bytes in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Policy1</p>
         */
        public Builder tlsInspectRuleName(String tlsInspectRuleName) {
            this.putQueryParameter("TlsInspectRuleName", tlsInspectRuleName);
            this.tlsInspectRuleName = tlsInspectRuleName;
            return this;
        }

        @Override
        public CreateTlsInspectRuleRequest build() {
            return new CreateTlsInspectRuleRequest(this);
        } 

    } 

}
