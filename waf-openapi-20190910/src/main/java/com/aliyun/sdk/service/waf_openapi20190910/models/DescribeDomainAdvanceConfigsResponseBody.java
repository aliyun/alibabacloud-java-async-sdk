// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeDomainAdvanceConfigsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDomainAdvanceConfigsResponseBody</p>
 */
public class DescribeDomainAdvanceConfigsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DomainConfigs")
    private java.util.List<DomainConfigs> domainConfigs;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDomainAdvanceConfigsResponseBody(Builder builder) {
        this.domainConfigs = builder.domainConfigs;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainAdvanceConfigsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domainConfigs
     */
    public java.util.List<DomainConfigs> getDomainConfigs() {
        return this.domainConfigs;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DomainConfigs> domainConfigs; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDomainAdvanceConfigsResponseBody model) {
            this.domainConfigs = model.domainConfigs;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The detailed configuration information of the domain names.</p>
         */
        public Builder domainConfigs(java.util.List<DomainConfigs> domainConfigs) {
            this.domainConfigs = domainConfigs;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDomainAdvanceConfigsResponseBody build() {
            return new DescribeDomainAdvanceConfigsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDomainAdvanceConfigsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainAdvanceConfigsResponseBody</p>
     */
    public static class Profile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CertStatus")
        private Integer certStatus;

        @com.aliyun.core.annotation.NameInMap("ClusterType")
        private Integer clusterType;

        @com.aliyun.core.annotation.NameInMap("Cname")
        private String cname;

        @com.aliyun.core.annotation.NameInMap("ExclusiveVipStatus")
        private Integer exclusiveVipStatus;

        @com.aliyun.core.annotation.NameInMap("GSLBStatus")
        private String GSLBStatus;

        @com.aliyun.core.annotation.NameInMap("Http2Port")
        private java.util.List<Integer> http2Port;

        @com.aliyun.core.annotation.NameInMap("HttpPort")
        private java.util.List<Integer> httpPort;

        @com.aliyun.core.annotation.NameInMap("HttpsPort")
        private java.util.List<Integer> httpsPort;

        @com.aliyun.core.annotation.NameInMap("Ipv6Status")
        private Integer ipv6Status;

        @com.aliyun.core.annotation.NameInMap("ResolvedType")
        private Integer resolvedType;

        @com.aliyun.core.annotation.NameInMap("Rs")
        private java.util.List<String> rs;

        @com.aliyun.core.annotation.NameInMap("VipServiceStatus")
        private Integer vipServiceStatus;

        private Profile(Builder builder) {
            this.certStatus = builder.certStatus;
            this.clusterType = builder.clusterType;
            this.cname = builder.cname;
            this.exclusiveVipStatus = builder.exclusiveVipStatus;
            this.GSLBStatus = builder.GSLBStatus;
            this.http2Port = builder.http2Port;
            this.httpPort = builder.httpPort;
            this.httpsPort = builder.httpsPort;
            this.ipv6Status = builder.ipv6Status;
            this.resolvedType = builder.resolvedType;
            this.rs = builder.rs;
            this.vipServiceStatus = builder.vipServiceStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Profile create() {
            return builder().build();
        }

        /**
         * @return certStatus
         */
        public Integer getCertStatus() {
            return this.certStatus;
        }

        /**
         * @return clusterType
         */
        public Integer getClusterType() {
            return this.clusterType;
        }

        /**
         * @return cname
         */
        public String getCname() {
            return this.cname;
        }

        /**
         * @return exclusiveVipStatus
         */
        public Integer getExclusiveVipStatus() {
            return this.exclusiveVipStatus;
        }

        /**
         * @return GSLBStatus
         */
        public String getGSLBStatus() {
            return this.GSLBStatus;
        }

        /**
         * @return http2Port
         */
        public java.util.List<Integer> getHttp2Port() {
            return this.http2Port;
        }

        /**
         * @return httpPort
         */
        public java.util.List<Integer> getHttpPort() {
            return this.httpPort;
        }

        /**
         * @return httpsPort
         */
        public java.util.List<Integer> getHttpsPort() {
            return this.httpsPort;
        }

        /**
         * @return ipv6Status
         */
        public Integer getIpv6Status() {
            return this.ipv6Status;
        }

        /**
         * @return resolvedType
         */
        public Integer getResolvedType() {
            return this.resolvedType;
        }

        /**
         * @return rs
         */
        public java.util.List<String> getRs() {
            return this.rs;
        }

        /**
         * @return vipServiceStatus
         */
        public Integer getVipServiceStatus() {
            return this.vipServiceStatus;
        }

        public static final class Builder {
            private Integer certStatus; 
            private Integer clusterType; 
            private String cname; 
            private Integer exclusiveVipStatus; 
            private String GSLBStatus; 
            private java.util.List<Integer> http2Port; 
            private java.util.List<Integer> httpPort; 
            private java.util.List<Integer> httpsPort; 
            private Integer ipv6Status; 
            private Integer resolvedType; 
            private java.util.List<String> rs; 
            private Integer vipServiceStatus; 

            private Builder() {
            } 

            private Builder(Profile model) {
                this.certStatus = model.certStatus;
                this.clusterType = model.clusterType;
                this.cname = model.cname;
                this.exclusiveVipStatus = model.exclusiveVipStatus;
                this.GSLBStatus = model.GSLBStatus;
                this.http2Port = model.http2Port;
                this.httpPort = model.httpPort;
                this.httpsPort = model.httpsPort;
                this.ipv6Status = model.ipv6Status;
                this.resolvedType = model.resolvedType;
                this.rs = model.rs;
                this.vipServiceStatus = model.vipServiceStatus;
            } 

            /**
             * <p>The certificate status, which indicates the HTTPS protocol status. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: abnormal, such as no certificate uploaded or the uploaded certificate is invalid</p>
             * </li>
             * <li><p><strong>1</strong>: normal, which indicates that a valid certificate is uploaded</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder certStatus(Integer certStatus) {
                this.certStatus = certStatus;
                return this;
            }

            /**
             * <p>The cluster type of the WAF instance. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong> (default): physical cluster</p>
             * </li>
             * <li><p><strong>1</strong>: virtual cluster, which refers to a WAF exclusive cluster</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder clusterType(Integer clusterType) {
                this.clusterType = clusterType;
                return this;
            }

            /**
             * <p>The CNAME address assigned by the WAF instance for the domain name configuration.</p>
             * 
             * <strong>example:</strong>
             * <p><strong><strong>dsbpkt75zeiok5mta2j5l7hggcrm.</strong></strong>.com</p>
             */
            public Builder cname(String cname) {
                this.cname = cname;
                return this;
            }

            /**
             * <p>Specifies whether an exclusive IP address is used. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: no</p>
             * </li>
             * <li><p><strong>1</strong>: yes</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder exclusiveVipStatus(Integer exclusiveVipStatus) {
                this.exclusiveVipStatus = exclusiveVipStatus;
                return this;
            }

            /**
             * <p>Specifies whether intelligent load balancing is enabled. Valid values:</p>
             * <ul>
             * <li><p><strong>off</strong>: no</p>
             * </li>
             * <li><p><strong>on</strong>: yes</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>on</p>
             */
            public Builder GSLBStatus(String GSLBStatus) {
                this.GSLBStatus = GSLBStatus;
                return this;
            }

            /**
             * <p>The list of HTTP 2.0 ports.</p>
             */
            public Builder http2Port(java.util.List<Integer> http2Port) {
                this.http2Port = http2Port;
                return this;
            }

            /**
             * <p>The list of HTTP ports.</p>
             */
            public Builder httpPort(java.util.List<Integer> httpPort) {
                this.httpPort = httpPort;
                return this;
            }

            /**
             * <p>The list of HTTPS ports.</p>
             */
            public Builder httpsPort(java.util.List<Integer> httpsPort) {
                this.httpsPort = httpsPort;
                return this;
            }

            /**
             * <p>Specifies whether IPv6 security protection is started. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: shutdown</p>
             * </li>
             * <li><p><strong>1</strong>: started</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ipv6Status(Integer ipv6Status) {
                this.ipv6Status = ipv6Status;
                return this;
            }

            /**
             * <p>The type of the CNAME parse record. Valid values:</p>
             * <ul>
             * <li><p><strong>-1</strong>: points to the origin server</p>
             * </li>
             * <li><p><strong>0</strong>: points to the IP address of the WAF instance</p>
             * </li>
             * <li><p><strong>1</strong>: points to the virtual cluster IP address of WAF</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder resolvedType(Integer resolvedType) {
                this.resolvedType = resolvedType;
                return this;
            }

            /**
             * <p>The list of origin server addresses.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;39.XX.XX.197&quot;]</p>
             */
            public Builder rs(java.util.List<String> rs) {
                this.rs = rs;
                return this;
            }

            /**
             * <p>The service status of the IP address of the WAF instance or the virtual cluster IP address of WAF that is currently in use. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: normal</p>
             * </li>
             * <li><p><strong>1</strong>: scrubs traffic</p>
             * </li>
             * <li><p><strong>2</strong>: blackhole filtering status</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vipServiceStatus(Integer vipServiceStatus) {
                this.vipServiceStatus = vipServiceStatus;
                return this;
            }

            public Profile build() {
                return new Profile(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainAdvanceConfigsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainAdvanceConfigsResponseBody</p>
     */
    public static class DomainConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("Profile")
        private Profile profile;

        private DomainConfigs(Builder builder) {
            this.domain = builder.domain;
            this.profile = builder.profile;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DomainConfigs create() {
            return builder().build();
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return profile
         */
        public Profile getProfile() {
            return this.profile;
        }

        public static final class Builder {
            private String domain; 
            private Profile profile; 

            private Builder() {
            } 

            private Builder(DomainConfigs model) {
                this.domain = model.domain;
                this.profile = model.profile;
            } 

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>The domain configuration.</p>
             */
            public Builder profile(Profile profile) {
                this.profile = profile;
                return this;
            }

            public DomainConfigs build() {
                return new DomainConfigs(this);
            } 

        } 

    }
}
