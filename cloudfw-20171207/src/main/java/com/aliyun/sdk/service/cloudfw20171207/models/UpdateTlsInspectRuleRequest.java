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
 * {@link UpdateTlsInspectRuleRequest} extends {@link RequestModel}
 *
 * <p>UpdateTlsInspectRuleRequest</p>
 */
public class UpdateTlsInspectRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CaCertId")
    private String caCertId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertVerifyMode")
    private String certVerifyMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClearDomains")
    private Boolean clearDomains;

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
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tlsInspectRuleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleName")
    private String tlsInspectRuleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleStatus")
    private String tlsInspectRuleStatus;

    private UpdateTlsInspectRuleRequest(Builder builder) {
        super(builder);
        this.caCertId = builder.caCertId;
        this.certVerifyMode = builder.certVerifyMode;
        this.clearDomains = builder.clearDomains;
        this.domainMatchMode = builder.domainMatchMode;
        this.domains = builder.domains;
        this.echAction = builder.echAction;
        this.excludeBuiltInDomains = builder.excludeBuiltInDomains;
        this.handshakeFailBypassTtl = builder.handshakeFailBypassTtl;
        this.handshakeFailPolicy = builder.handshakeFailPolicy;
        this.inspectMode = builder.inspectMode;
        this.sniVerifyMode = builder.sniVerifyMode;
        this.tlsInspectRuleDescription = builder.tlsInspectRuleDescription;
        this.tlsInspectRuleId = builder.tlsInspectRuleId;
        this.tlsInspectRuleName = builder.tlsInspectRuleName;
        this.tlsInspectRuleStatus = builder.tlsInspectRuleStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTlsInspectRuleRequest create() {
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
     * @return clearDomains
     */
    public Boolean getClearDomains() {
        return this.clearDomains;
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
     * @return tlsInspectRuleId
     */
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

    /**
     * @return tlsInspectRuleName
     */
    public String getTlsInspectRuleName() {
        return this.tlsInspectRuleName;
    }

    /**
     * @return tlsInspectRuleStatus
     */
    public String getTlsInspectRuleStatus() {
        return this.tlsInspectRuleStatus;
    }

    public static final class Builder extends Request.Builder<UpdateTlsInspectRuleRequest, Builder> {
        private String caCertId; 
        private String certVerifyMode; 
        private Boolean clearDomains; 
        private String domainMatchMode; 
        private java.util.List<String> domains; 
        private String echAction; 
        private Boolean excludeBuiltInDomains; 
        private String handshakeFailBypassTtl; 
        private String handshakeFailPolicy; 
        private String inspectMode; 
        private String sniVerifyMode; 
        private String tlsInspectRuleDescription; 
        private String tlsInspectRuleId; 
        private String tlsInspectRuleName; 
        private String tlsInspectRuleStatus; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTlsInspectRuleRequest request) {
            super(request);
            this.caCertId = request.caCertId;
            this.certVerifyMode = request.certVerifyMode;
            this.clearDomains = request.clearDomains;
            this.domainMatchMode = request.domainMatchMode;
            this.domains = request.domains;
            this.echAction = request.echAction;
            this.excludeBuiltInDomains = request.excludeBuiltInDomains;
            this.handshakeFailBypassTtl = request.handshakeFailBypassTtl;
            this.handshakeFailPolicy = request.handshakeFailPolicy;
            this.inspectMode = request.inspectMode;
            this.sniVerifyMode = request.sniVerifyMode;
            this.tlsInspectRuleDescription = request.tlsInspectRuleDescription;
            this.tlsInspectRuleId = request.tlsInspectRuleId;
            this.tlsInspectRuleName = request.tlsInspectRuleName;
            this.tlsInspectRuleStatus = request.tlsInspectRuleStatus;
        } 

        /**
         * <p>The ID of the CA certificate.</p>
         * <blockquote>
         * <p>You can call the ListTlsInspectCACertificates operation to query existing CA certificates.</p>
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
         * <p>The server certificate verification mode. Valid values: enable (enables verification) and disable (disables verification). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to disable. If SniVerifyMode is set to strict, this parameter must be set to enable.</p>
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
         * <p>Specifies whether to clear the custom domain name list. Valid values: true (clears the list) and false (does not actively clear the list, and updates the list based on the Domains parameter). Default value: false. If this parameter is set to true, a non-empty Domains list must not be passed at the same time. This parameter does not modify DomainMatchMode or the built-in domain name exclusion settings.</p>
         */
        public Builder clearDomains(Boolean clearDomains) {
            this.putQueryParameter("ClearDomains", clearDomains);
            this.clearDomains = clearDomains;
            return this;
        }

        /**
         * <p>The matching mode for Domains. Valid values: exclusion (excludes the domain names in the list and performs TLS offloading only for the remaining domain names) and inclusion (performs TLS offloading only for the domain names in the list). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to exclusion. An empty list does not exclude any custom domain names in exclusion mode, and does not offload any domain names in inclusion mode.</p>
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
         * <p>The list of custom domain names for TLS inspection. The domain names are included or excluded based on DomainMatchMode. If this parameter is not specified, the original list is retained. If an empty list is passed, the list is cleared. A maximum of 1,000 domain names are supported, and exact duplicates are not allowed. If ClearDomains is set to true, a non-empty list must not be passed.</p>
         */
        public Builder domains(java.util.List<String> domains) {
            this.putQueryParameter("Domains", domains);
            this.domains = domains;
            return this;
        }

        /**
         * <p>The processing method of the policy for TLS connections that use Encrypted Client Hello (ECH). Valid values:</p>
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
         * <p>Specifies whether to add built-in domain names to the TLS offloading exclusion list. Valid values: true (excludes built-in domain names) and false (does not automatically exclude built-in domain names). If this parameter is not specified, the original value is retained. This parameter takes effect only when DomainMatchMode is set to exclusion.</p>
         */
        public Builder excludeBuiltInDomains(Boolean excludeBuiltInDomains) {
            this.putQueryParameter("ExcludeBuiltInDomains", excludeBuiltInDomains);
            this.excludeBuiltInDomains = excludeBuiltInDomains;
            return this;
        }

        /**
         * <p>The bypass validity period after a TLS handshake failure, in seconds. Valid values: 0 to 3153600000. If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is processed as 0. If HandshakeFailPolicy is set to businessFirst, this value must be greater than 0.</p>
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
         * <p>The processing policy after a TLS handshake failure. Valid values: securityFirst (prioritizes security and disconnects the session) and businessFirst (prioritizes business and does not perform TLS offloading for subsequent requests within the bypass validity period). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to securityFirst. If this parameter is set to businessFirst, HandshakeFailBypassTtl must be greater than 0.</p>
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
         * <li><strong>certOnly</strong>: Inspects only the certificate and does not decrypt service traffic.</li>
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
         * <p>The consistency verification mode between the Server Name Indication (SNI) and the server certificate. Valid values: disable (disables verification), enable (returns the Subject Alternative Name (SAN) information in the certificate to the client if they are inconsistent), and strict (disconnects the session if they are inconsistent). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to disable. If this parameter is set to strict, CertVerifyMode must be set to enable.</p>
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
         * <p>The description of the policy. The maximum length is 256 bytes.</p>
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
         * <p>The ID of the TLS inspection policy.</p>
         * <blockquote>
         * <p>You can call the ListTlsInspectRules operation to query TLS inspection policies.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>tir-ed0db721f*****ab262</p>
         */
        public Builder tlsInspectRuleId(String tlsInspectRuleId) {
            this.putQueryParameter("TlsInspectRuleId", tlsInspectRuleId);
            this.tlsInspectRuleId = tlsInspectRuleId;
            return this;
        }

        /**
         * <p>The Policy Name. The maximum length is 256 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>Name1</p>
         */
        public Builder tlsInspectRuleName(String tlsInspectRuleName) {
            this.putQueryParameter("TlsInspectRuleName", tlsInspectRuleName);
            this.tlsInspectRuleName = tlsInspectRuleName;
            return this;
        }

        /**
         * <p>The status of the policy. Valid values:</p>
         * <ul>
         * <li><strong>enabled</strong>: Enabled.</li>
         * <li><strong>disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder tlsInspectRuleStatus(String tlsInspectRuleStatus) {
            this.putQueryParameter("TlsInspectRuleStatus", tlsInspectRuleStatus);
            this.tlsInspectRuleStatus = tlsInspectRuleStatus;
            return this;
        }

        @Override
        public UpdateTlsInspectRuleRequest build() {
            return new UpdateTlsInspectRuleRequest(this);
        } 

    } 

}
