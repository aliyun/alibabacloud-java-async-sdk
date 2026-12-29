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
 * {@link ListTlsInspectRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListTlsInspectRulesResponseBody</p>
 */
public class ListTlsInspectRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TlsInspectRules")
    private java.util.List<TlsInspectRules> tlsInspectRules;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListTlsInspectRulesResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.tlsInspectRules = builder.tlsInspectRules;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTlsInspectRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return tlsInspectRules
     */
    public java.util.List<TlsInspectRules> getTlsInspectRules() {
        return this.tlsInspectRules;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<TlsInspectRules> tlsInspectRules; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListTlsInspectRulesResponseBody model) {
            this.requestId = model.requestId;
            this.tlsInspectRules = model.tlsInspectRules;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>850A84D6-0DE4-4797-A1E8-******EEB1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of TLS inspection rules.</p>
         */
        public Builder tlsInspectRules(java.util.List<TlsInspectRules> tlsInspectRules) {
            this.tlsInspectRules = tlsInspectRules;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListTlsInspectRulesResponseBody build() {
            return new ListTlsInspectRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTlsInspectRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTlsInspectRulesResponseBody</p>
     */
    public static class AssociationFirewalls extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("FirewallType")
        private String firewallType;

        private AssociationFirewalls(Builder builder) {
            this.assetId = builder.assetId;
            this.firewallType = builder.firewallType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssociationFirewalls create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return firewallType
         */
        public String getFirewallType() {
            return this.firewallType;
        }

        public static final class Builder {
            private String assetId; 
            private String firewallType; 

            private Builder() {
            } 

            private Builder(AssociationFirewalls model) {
                this.assetId = model.assetId;
                this.firewallType = model.firewallType;
            } 

            /**
             * <p>The ID of the asset. The asset ID is empty for the Internet Border firewall.</p>
             * 
             * <strong>example:</strong>
             * <p>Empty</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The type of the Cloud Firewall. Valid values:</p>
             * <ul>
             * <li><strong>internet</strong>: the Internet Border firewall.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>internet</p>
             */
            public Builder firewallType(String firewallType) {
                this.firewallType = firewallType;
                return this;
            }

            public AssociationFirewalls build() {
                return new AssociationFirewalls(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTlsInspectRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTlsInspectRulesResponseBody</p>
     */
    public static class TlsInspectRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliUid")
        private Long aliUid;

        @com.aliyun.core.annotation.NameInMap("AssociationFirewalls")
        private java.util.List<AssociationFirewalls> associationFirewalls;

        @com.aliyun.core.annotation.NameInMap("CaCertId")
        private String caCertId;

        @com.aliyun.core.annotation.NameInMap("CertVerifyMode")
        private String certVerifyMode;

        @com.aliyun.core.annotation.NameInMap("DomainMatchMode")
        private String domainMatchMode;

        @com.aliyun.core.annotation.NameInMap("Domains")
        private java.util.List<String> domains;

        @com.aliyun.core.annotation.NameInMap("EchAction")
        private String echAction;

        @com.aliyun.core.annotation.NameInMap("ExcludeBuiltInDomains")
        private Boolean excludeBuiltInDomains;

        @com.aliyun.core.annotation.NameInMap("HandshakeFailBypassTtl")
        private Long handshakeFailBypassTtl;

        @com.aliyun.core.annotation.NameInMap("HandshakeFailPolicy")
        private String handshakeFailPolicy;

        @com.aliyun.core.annotation.NameInMap("InspectMode")
        private String inspectMode;

        @com.aliyun.core.annotation.NameInMap("ModifyTime")
        private Long modifyTime;

        @com.aliyun.core.annotation.NameInMap("Product")
        private String product;

        @com.aliyun.core.annotation.NameInMap("SniVerifyMode")
        private String sniVerifyMode;

        @com.aliyun.core.annotation.NameInMap("Source")
        private java.util.List<String> source;

        @com.aliyun.core.annotation.NameInMap("SpreadCnt")
        private Long spreadCnt;

        @com.aliyun.core.annotation.NameInMap("TlsInspectRuleDescription")
        private String tlsInspectRuleDescription;

        @com.aliyun.core.annotation.NameInMap("TlsInspectRuleId")
        private String tlsInspectRuleId;

        @com.aliyun.core.annotation.NameInMap("TlsInspectRuleName")
        private String tlsInspectRuleName;

        @com.aliyun.core.annotation.NameInMap("TlsInspectRuleStatus")
        private String tlsInspectRuleStatus;

        private TlsInspectRules(Builder builder) {
            this.aliUid = builder.aliUid;
            this.associationFirewalls = builder.associationFirewalls;
            this.caCertId = builder.caCertId;
            this.certVerifyMode = builder.certVerifyMode;
            this.domainMatchMode = builder.domainMatchMode;
            this.domains = builder.domains;
            this.echAction = builder.echAction;
            this.excludeBuiltInDomains = builder.excludeBuiltInDomains;
            this.handshakeFailBypassTtl = builder.handshakeFailBypassTtl;
            this.handshakeFailPolicy = builder.handshakeFailPolicy;
            this.inspectMode = builder.inspectMode;
            this.modifyTime = builder.modifyTime;
            this.product = builder.product;
            this.sniVerifyMode = builder.sniVerifyMode;
            this.source = builder.source;
            this.spreadCnt = builder.spreadCnt;
            this.tlsInspectRuleDescription = builder.tlsInspectRuleDescription;
            this.tlsInspectRuleId = builder.tlsInspectRuleId;
            this.tlsInspectRuleName = builder.tlsInspectRuleName;
            this.tlsInspectRuleStatus = builder.tlsInspectRuleStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsInspectRules create() {
            return builder().build();
        }

        /**
         * @return aliUid
         */
        public Long getAliUid() {
            return this.aliUid;
        }

        /**
         * @return associationFirewalls
         */
        public java.util.List<AssociationFirewalls> getAssociationFirewalls() {
            return this.associationFirewalls;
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
        public Long getHandshakeFailBypassTtl() {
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
         * @return modifyTime
         */
        public Long getModifyTime() {
            return this.modifyTime;
        }

        /**
         * @return product
         */
        public String getProduct() {
            return this.product;
        }

        /**
         * @return sniVerifyMode
         */
        public String getSniVerifyMode() {
            return this.sniVerifyMode;
        }

        /**
         * @return source
         */
        public java.util.List<String> getSource() {
            return this.source;
        }

        /**
         * @return spreadCnt
         */
        public Long getSpreadCnt() {
            return this.spreadCnt;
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

        public static final class Builder {
            private Long aliUid; 
            private java.util.List<AssociationFirewalls> associationFirewalls; 
            private String caCertId; 
            private String certVerifyMode; 
            private String domainMatchMode; 
            private java.util.List<String> domains; 
            private String echAction; 
            private Boolean excludeBuiltInDomains; 
            private Long handshakeFailBypassTtl; 
            private String handshakeFailPolicy; 
            private String inspectMode; 
            private Long modifyTime; 
            private String product; 
            private String sniVerifyMode; 
            private java.util.List<String> source; 
            private Long spreadCnt; 
            private String tlsInspectRuleDescription; 
            private String tlsInspectRuleId; 
            private String tlsInspectRuleName; 
            private String tlsInspectRuleStatus; 

            private Builder() {
            } 

            private Builder(TlsInspectRules model) {
                this.aliUid = model.aliUid;
                this.associationFirewalls = model.associationFirewalls;
                this.caCertId = model.caCertId;
                this.certVerifyMode = model.certVerifyMode;
                this.domainMatchMode = model.domainMatchMode;
                this.domains = model.domains;
                this.echAction = model.echAction;
                this.excludeBuiltInDomains = model.excludeBuiltInDomains;
                this.handshakeFailBypassTtl = model.handshakeFailBypassTtl;
                this.handshakeFailPolicy = model.handshakeFailPolicy;
                this.inspectMode = model.inspectMode;
                this.modifyTime = model.modifyTime;
                this.product = model.product;
                this.sniVerifyMode = model.sniVerifyMode;
                this.source = model.source;
                this.spreadCnt = model.spreadCnt;
                this.tlsInspectRuleDescription = model.tlsInspectRuleDescription;
                this.tlsInspectRuleId = model.tlsInspectRuleId;
                this.tlsInspectRuleName = model.tlsInspectRuleName;
                this.tlsInspectRuleStatus = model.tlsInspectRuleStatus;
            } 

            /**
             * <p>The AliUid of the Cloud Firewall account.</p>
             * 
             * <strong>example:</strong>
             * <p>1575311******</p>
             */
            public Builder aliUid(Long aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The list of firewall instances associated with the policy.</p>
             */
            public Builder associationFirewalls(java.util.List<AssociationFirewalls> associationFirewalls) {
                this.associationFirewalls = associationFirewalls;
                return this;
            }

            /**
             * <p>The ID of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>4734D988-2312-117D-8856-5*****CAB9</p>
             */
            public Builder caCertId(String caCertId) {
                this.caCertId = caCertId;
                return this;
            }

            /**
             * <p>The server certificate verification mode of the policy. Valid values: enable (enables verification) and disable (disables verification).</p>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder certVerifyMode(String certVerifyMode) {
                this.certVerifyMode = certVerifyMode;
                return this;
            }

            /**
             * <p>The matching mode for the custom domain name list. Valid values: exclusion (excludes the domain names in the list and performs TLS offloading only for the remaining domain names) and inclusion (performs TLS offloading only for the domain names in the list). An empty list does not exclude any custom domain names in exclusion mode, and does not offload any domain names in inclusion mode.</p>
             * 
             * <strong>example:</strong>
             * <p>exclusion</p>
             */
            public Builder domainMatchMode(String domainMatchMode) {
                this.domainMatchMode = domainMatchMode;
                return this;
            }

            /**
             * <p>The list of custom domain names configured for the policy. The domain names are included or excluded based on DomainMatchMode. A maximum of 1,000 domain names can be configured. An empty list indicates that no custom domain names are configured.</p>
             */
            public Builder domains(java.util.List<String> domains) {
                this.domains = domains;
                return this;
            }

            /**
             * <p>The handling method of the policy for TLS connections that use Encrypted Client Hello (ECH). Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Blocks the connection.</li>
             * <li><strong>bypass</strong>: Allows the connection and skips TLS inspection.
             * When InspectMode is set to offload, only block is supported.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>block</p>
             */
            public Builder echAction(String echAction) {
                this.echAction = echAction;
                return this;
            }

            /**
             * <p>Specifies whether to add built-in domain names to the TLS offloading exclusion list. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Excludes built-in domain names.</li>
             * <li><strong>false</strong>: Does not automatically exclude built-in domain names.
             * This parameter takes effect only when DomainMatchMode is set to exclusion.</li>
             * </ul>
             */
            public Builder excludeBuiltInDomains(Boolean excludeBuiltInDomains) {
                this.excludeBuiltInDomains = excludeBuiltInDomains;
                return this;
            }

            /**
             * <p>The bypass validity period after a TLS handshake failure, in seconds. Valid values: 0 to 3153600000. When HandshakeFailPolicy is set to businessFirst, this value must be greater than 0.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder handshakeFailBypassTtl(Long handshakeFailBypassTtl) {
                this.handshakeFailBypassTtl = handshakeFailBypassTtl;
                return this;
            }

            /**
             * <p>The handling method for TLS handshake failures of the policy. Valid values: securityFirst (prioritizes security and disconnects the session) and businessFirst (prioritizes business and skips TLS offloading for subsequent requests within the bypass validity period).</p>
             * 
             * <strong>example:</strong>
             * <p>businessFirst</p>
             */
            public Builder handshakeFailPolicy(String handshakeFailPolicy) {
                this.handshakeFailPolicy = handshakeFailPolicy;
                return this;
            }

            /**
             * <p>The TLS inspection mode. Valid values:</p>
             * <ul>
             * <li><strong>offload</strong>: TLS offload decryption inspection.</li>
             * <li><strong>certOnly</strong>: Certificate inspection only. Service traffic is not decrypted.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>offload</p>
             */
            public Builder inspectMode(String inspectMode) {
                this.inspectMode = inspectMode;
                return this;
            }

            /**
             * <p>The timestamp when the policy was modified.</p>
             * 
             * <strong>example:</strong>
             * <p>17550***59</p>
             */
            public Builder modifyTime(Long modifyTime) {
                this.modifyTime = modifyTime;
                return this;
            }

            /**
             * <p>The firewall product to which the TLS inspection policy belongs. Valid values: cfw (Cloud Firewall) and afw (Agent Firewall).</p>
             * 
             * <strong>example:</strong>
             * <p>cfw</p>
             */
            public Builder product(String product) {
                this.product = product;
                return this;
            }

            /**
             * <p>The verification mode for the consistency between the SNI and the server certificate of the policy. Valid values: disable (disables verification), enable (returns the SAN information in the certificate to the client when inconsistent), and strict (disconnects the session when inconsistent). The strict mode requires CertVerifyMode to be set to enable.</p>
             * 
             * <strong>example:</strong>
             * <p>strict</p>
             */
            public Builder sniVerifyMode(String sniVerifyMode) {
                this.sniVerifyMode = sniVerifyMode;
                return this;
            }

            /**
             * <p>The list of source IP addresses for all TLS inspection scopes under the current policy.</p>
             */
            public Builder source(java.util.List<String> source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The number of TLS inspection policy specifications consumed by the current policy. This value is the sum of the specifications consumed by each scope in the policy. The number of specifications consumed by a single scope = Number of source addresses (IP addresses) × Number of destination addresses (CIDR blocks) × Number of source port ranges × Number of destination port ranges.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder spreadCnt(Long spreadCnt) {
                this.spreadCnt = spreadCnt;
                return this;
            }

            /**
             * <p>The description of the TLS inspection policy.</p>
             * 
             * <strong>example:</strong>
             * <p>Description1</p>
             */
            public Builder tlsInspectRuleDescription(String tlsInspectRuleDescription) {
                this.tlsInspectRuleDescription = tlsInspectRuleDescription;
                return this;
            }

            /**
             * <p>The ID of the TLS inspection policy.</p>
             * 
             * <strong>example:</strong>
             * <p>tir-ed0db721f9******b262</p>
             */
            public Builder tlsInspectRuleId(String tlsInspectRuleId) {
                this.tlsInspectRuleId = tlsInspectRuleId;
                return this;
            }

            /**
             * <p>The Policy Name of the TLS inspection policy.</p>
             * 
             * <strong>example:</strong>
             * <p>Name1</p>
             */
            public Builder tlsInspectRuleName(String tlsInspectRuleName) {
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
                this.tlsInspectRuleStatus = tlsInspectRuleStatus;
                return this;
            }

            public TlsInspectRules build() {
                return new TlsInspectRules(this);
            } 

        } 

    }
}
