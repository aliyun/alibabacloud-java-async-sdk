// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link TransportCertificateInfo} extends {@link TeaModel}
 *
 * <p>TransportCertificateInfo</p>
 */
public class TransportCertificateInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("algorithm")
    private String algorithm;

    @com.aliyun.core.annotation.NameInMap("certIdentifier")
    private String certIdentifier;

    @com.aliyun.core.annotation.NameInMap("certName")
    private String certName;

    @com.aliyun.core.annotation.NameInMap("certificateMatchStatus")
    private String certificateMatchStatus;

    @com.aliyun.core.annotation.NameInMap("commonName")
    private String commonName;

    @com.aliyun.core.annotation.NameInMap("coveredDomains")
    private java.util.List<String> coveredDomains;

    @com.aliyun.core.annotation.NameInMap("issuer")
    private String issuer;

    @com.aliyun.core.annotation.NameInMap("matchedDomains")
    private java.util.List<String> matchedDomains;

    @com.aliyun.core.annotation.NameInMap("notAfterTimestamp")
    private Long notAfterTimestamp;

    @com.aliyun.core.annotation.NameInMap("notBeforeTimestamp")
    private Long notBeforeTimestamp;

    @com.aliyun.core.annotation.NameInMap("sans")
    private String sans;

    private TransportCertificateInfo(Builder builder) {
        this.algorithm = builder.algorithm;
        this.certIdentifier = builder.certIdentifier;
        this.certName = builder.certName;
        this.certificateMatchStatus = builder.certificateMatchStatus;
        this.commonName = builder.commonName;
        this.coveredDomains = builder.coveredDomains;
        this.issuer = builder.issuer;
        this.matchedDomains = builder.matchedDomains;
        this.notAfterTimestamp = builder.notAfterTimestamp;
        this.notBeforeTimestamp = builder.notBeforeTimestamp;
        this.sans = builder.sans;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TransportCertificateInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return algorithm
     */
    public String getAlgorithm() {
        return this.algorithm;
    }

    /**
     * @return certIdentifier
     */
    public String getCertIdentifier() {
        return this.certIdentifier;
    }

    /**
     * @return certName
     */
    public String getCertName() {
        return this.certName;
    }

    /**
     * @return certificateMatchStatus
     */
    public String getCertificateMatchStatus() {
        return this.certificateMatchStatus;
    }

    /**
     * @return commonName
     */
    public String getCommonName() {
        return this.commonName;
    }

    /**
     * @return coveredDomains
     */
    public java.util.List<String> getCoveredDomains() {
        return this.coveredDomains;
    }

    /**
     * @return issuer
     */
    public String getIssuer() {
        return this.issuer;
    }

    /**
     * @return matchedDomains
     */
    public java.util.List<String> getMatchedDomains() {
        return this.matchedDomains;
    }

    /**
     * @return notAfterTimestamp
     */
    public Long getNotAfterTimestamp() {
        return this.notAfterTimestamp;
    }

    /**
     * @return notBeforeTimestamp
     */
    public Long getNotBeforeTimestamp() {
        return this.notBeforeTimestamp;
    }

    /**
     * @return sans
     */
    public String getSans() {
        return this.sans;
    }

    public static final class Builder {
        private String algorithm; 
        private String certIdentifier; 
        private String certName; 
        private String certificateMatchStatus; 
        private String commonName; 
        private java.util.List<String> coveredDomains; 
        private String issuer; 
        private java.util.List<String> matchedDomains; 
        private Long notAfterTimestamp; 
        private Long notBeforeTimestamp; 
        private String sans; 

        private Builder() {
        } 

        private Builder(TransportCertificateInfo model) {
            this.algorithm = model.algorithm;
            this.certIdentifier = model.certIdentifier;
            this.certName = model.certName;
            this.certificateMatchStatus = model.certificateMatchStatus;
            this.commonName = model.commonName;
            this.coveredDomains = model.coveredDomains;
            this.issuer = model.issuer;
            this.matchedDomains = model.matchedDomains;
            this.notAfterTimestamp = model.notAfterTimestamp;
            this.notBeforeTimestamp = model.notBeforeTimestamp;
            this.sans = model.sans;
        } 

        /**
         * <p>The signature or key algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>RSA_2048</p>
         */
        public Builder algorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }

        /**
         * <p>The certificate identifier, which is the certificate ID under the APIG cloud account.</p>
         * 
         * <strong>example:</strong>
         * <p>cert-1 (in the 1716***@cn-hangzhou format)</p>
         */
        public Builder certIdentifier(String certIdentifier) {
            this.certIdentifier = certIdentifier;
            return this;
        }

        /**
         * <p>The certificate name.</p>
         * 
         * <strong>example:</strong>
         * <p>cert-name</p>
         */
        public Builder certName(String certName) {
            this.certName = certName;
            return this;
        }

        /**
         * <p>The matching status between the certificate and the instance domain names.</p>
         * 
         * <strong>example:</strong>
         * <p>Matched</p>
         */
        public Builder certificateMatchStatus(String certificateMatchStatus) {
            this.certificateMatchStatus = certificateMatchStatus;
            return this;
        }

        /**
         * <p>The common name (CN) of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>api.example.com</p>
         */
        public Builder commonName(String commonName) {
            this.commonName = commonName;
            return this;
        }

        /**
         * <p>The set of covered domain names parsed from the CN and SAN. The domain names are in lowercase, deduplicated, and may include wildcards such as *.</p>
         */
        public Builder coveredDomains(java.util.List<String> coveredDomains) {
            this.coveredDomains = coveredDomains;
            return this;
        }

        /**
         * <p>The certificate issuer.</p>
         * 
         * <strong>example:</strong>
         * <p>DigiCert Secure Site CN CA G3</p>
         */
        public Builder issuer(String issuer) {
            this.issuer = issuer;
            return this;
        }

        /**
         * <p>The gateway instance domain names matched by the covered domain names. The order follows the instance domain names, and the results are deduplicated.</p>
         */
        public Builder matchedDomains(java.util.List<String> matchedDomains) {
            this.matchedDomains = matchedDomains;
            return this;
        }

        /**
         * <p>The expiration timestamp in UNIX milliseconds, which is obtained from the afterDate of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>1747958400000</p>
         */
        public Builder notAfterTimestamp(Long notAfterTimestamp) {
            this.notAfterTimestamp = notAfterTimestamp;
            return this;
        }

        /**
         * <p>The UNIX timestamp for the effective period in milliseconds, which is obtained from the beforeDate of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>1716336000000</p>
         */
        public Builder notBeforeTimestamp(Long notBeforeTimestamp) {
            this.notBeforeTimestamp = notBeforeTimestamp;
            return this;
        }

        /**
         * <p>The raw Subject Alternative Name (SAN) string separated by commas, semicolons, or spaces. Elements may include the DNS: prefix.</p>
         * 
         * <strong>example:</strong>
         * <p>DNS:*.example.org, DNS:foo.example.net</p>
         */
        public Builder sans(String sans) {
            this.sans = sans;
            return this;
        }

        public TransportCertificateInfo build() {
            return new TransportCertificateInfo(this);
        } 

    } 

}
