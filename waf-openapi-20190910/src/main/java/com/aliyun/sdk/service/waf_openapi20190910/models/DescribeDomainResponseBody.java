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
 * {@link DescribeDomainResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDomainResponseBody</p>
 */
public class DescribeDomainResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Domain")
    private Domain domain;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDomainResponseBody(Builder builder) {
        this.domain = builder.domain;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domain
     */
    public Domain getDomain() {
        return this.domain;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Domain domain; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDomainResponseBody model) {
            this.domain = model.domain;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The configuration information of the domain name.</p>
         */
        public Builder domain(Domain domain) {
            this.domain = domain;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D827FCFE-90A7-4330-9326-D33C8B4C7726</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDomainResponseBody build() {
            return new DescribeDomainResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDomainResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainResponseBody</p>
     */
    public static class ProtocolPortConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Ports")
        private java.util.List<Integer> ports;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        private ProtocolPortConfigs(Builder builder) {
            this.ports = builder.ports;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtocolPortConfigs create() {
            return builder().build();
        }

        /**
         * @return ports
         */
        public java.util.List<Integer> getPorts() {
            return this.ports;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private java.util.List<Integer> ports; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(ProtocolPortConfigs model) {
                this.ports = model.ports;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The list of ports.</p>
             * 
             * <strong>example:</strong>
             * <p>[80]</p>
             */
            public Builder ports(java.util.List<Integer> ports) {
                this.ports = ports;
                return this;
            }

            /**
             * <p>The protocol type. Valid values:</p>
             * <ul>
             * <li><strong>http</strong>: HTTP.</li>
             * <li><strong>https</strong>: HTTPS.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>http</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public ProtocolPortConfigs build() {
                return new ProtocolPortConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainResponseBody</p>
     */
    public static class CloudNativeInstances extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CloudNativeProductName")
        private String cloudNativeProductName;

        @com.aliyun.core.annotation.NameInMap("IPAddressList")
        private java.util.List<String> IPAddressList;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("ProtocolPortConfigs")
        private java.util.List<ProtocolPortConfigs> protocolPortConfigs;

        @com.aliyun.core.annotation.NameInMap("RedirectionTypeName")
        private String redirectionTypeName;

        private CloudNativeInstances(Builder builder) {
            this.cloudNativeProductName = builder.cloudNativeProductName;
            this.IPAddressList = builder.IPAddressList;
            this.instanceId = builder.instanceId;
            this.protocolPortConfigs = builder.protocolPortConfigs;
            this.redirectionTypeName = builder.redirectionTypeName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudNativeInstances create() {
            return builder().build();
        }

        /**
         * @return cloudNativeProductName
         */
        public String getCloudNativeProductName() {
            return this.cloudNativeProductName;
        }

        /**
         * @return IPAddressList
         */
        public java.util.List<String> getIPAddressList() {
            return this.IPAddressList;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return protocolPortConfigs
         */
        public java.util.List<ProtocolPortConfigs> getProtocolPortConfigs() {
            return this.protocolPortConfigs;
        }

        /**
         * @return redirectionTypeName
         */
        public String getRedirectionTypeName() {
            return this.redirectionTypeName;
        }

        public static final class Builder {
            private String cloudNativeProductName; 
            private java.util.List<String> IPAddressList; 
            private String instanceId; 
            private java.util.List<ProtocolPortConfigs> protocolPortConfigs; 
            private String redirectionTypeName; 

            private Builder() {
            } 

            private Builder(CloudNativeInstances model) {
                this.cloudNativeProductName = model.cloudNativeProductName;
                this.IPAddressList = model.IPAddressList;
                this.instanceId = model.instanceId;
                this.protocolPortConfigs = model.protocolPortConfigs;
                this.redirectionTypeName = model.redirectionTypeName;
            } 

            /**
             * <p>The type of the cloud service instance. Valid values:</p>
             * <ul>
             * <li><strong>SLB</strong>: Classic Load Balancing (CLB) instance.</li>
             * <li><strong>ECS</strong>: cloud server ECS instance.</li>
             * <li><strong>ALB</strong>: Application Load Balancing (ALB) instance.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ALB</p>
             */
            public Builder cloudNativeProductName(String cloudNativeProductName) {
                this.cloudNativeProductName = cloudNativeProductName;
                return this;
            }

            /**
             * <p>The list of public IP addresses of the cloud service instance.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;39.XX.XX.197&quot;]</p>
             */
            public Builder IPAddressList(java.util.List<String> IPAddressList) {
                this.IPAddressList = IPAddressList;
                return this;
            }

            /**
             * <p>The ID of the cloud service instance.</p>
             * 
             * <strong>example:</strong>
             * <p>alb-s65nua68wdedsp****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The list of protocol and port configurations.</p>
             */
            public Builder protocolPortConfigs(java.util.List<ProtocolPortConfigs> protocolPortConfigs) {
                this.protocolPortConfigs = protocolPortConfigs;
                return this;
            }

            /**
             * <p>The type of the traffic redirection port. Valid values:</p>
             * <ul>
             * <li><strong>SLB-L4</strong>: traffic is redirected from a Layer 4 listening port of a Classic Load Balancing (CLB) instance to WAF for protection.</li>
             * <li><strong>SLB-L7</strong>: traffic is redirected from a Layer 7 listening port of a CLB instance to WAF for protection.</li>
             * <li><strong>ECS</strong>: traffic is redirected from a listening port of a cloud server ECS instance to WAF for protection.</li>
             * <li><strong>ALB</strong>: traffic is redirected from an HTTP or HTTPS listening port of an Application Load Balancing (ALB) instance to WAF for protection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ALB</p>
             */
            public Builder redirectionTypeName(String redirectionTypeName) {
                this.redirectionTypeName = redirectionTypeName;
                return this;
            }

            public CloudNativeInstances build() {
                return new CloudNativeInstances(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainResponseBody</p>
     */
    public static class LogHeaders extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("k")
        private String k;

        @com.aliyun.core.annotation.NameInMap("v")
        private String v;

        private LogHeaders(Builder builder) {
            this.k = builder.k;
            this.v = builder.v;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LogHeaders create() {
            return builder().build();
        }

        /**
         * @return k
         */
        public String getK() {
            return this.k;
        }

        /**
         * @return v
         */
        public String getV() {
            return this.v;
        }

        public static final class Builder {
            private String k; 
            private String v; 

            private Builder() {
            } 

            private Builder(LogHeaders model) {
                this.k = model.k;
                this.v = model.v;
            } 

            /**
             * <p>The name of the traffic marking field.</p>
             * 
             * <strong>example:</strong>
             * <p>ALIWAF-TAG</p>
             */
            public Builder k(String k) {
                this.k = k;
                return this;
            }

            /**
             * <p>The value of the traffic marking field.</p>
             * 
             * <strong>example:</strong>
             * <p>Yes</p>
             */
            public Builder v(String v) {
                this.v = v;
                return this;
            }

            public LogHeaders build() {
                return new LogHeaders(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainResponseBody</p>
     */
    public static class Domain extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessHeaderMode")
        private Integer accessHeaderMode;

        @com.aliyun.core.annotation.NameInMap("AccessHeaders")
        private java.util.List<String> accessHeaders;

        @com.aliyun.core.annotation.NameInMap("AccessType")
        private String accessType;

        @com.aliyun.core.annotation.NameInMap("CloudNativeInstances")
        private java.util.List<CloudNativeInstances> cloudNativeInstances;

        @com.aliyun.core.annotation.NameInMap("ClusterType")
        private Integer clusterType;

        @com.aliyun.core.annotation.NameInMap("Cname")
        private String cname;

        @com.aliyun.core.annotation.NameInMap("ConnectionTime")
        private Integer connectionTime;

        @com.aliyun.core.annotation.NameInMap("Http2Port")
        private java.util.List<Integer> http2Port;

        @com.aliyun.core.annotation.NameInMap("HttpPort")
        private java.util.List<Integer> httpPort;

        @com.aliyun.core.annotation.NameInMap("HttpToUserIp")
        private Integer httpToUserIp;

        @com.aliyun.core.annotation.NameInMap("HttpsPort")
        private java.util.List<Integer> httpsPort;

        @com.aliyun.core.annotation.NameInMap("HttpsRedirect")
        private Integer httpsRedirect;

        @com.aliyun.core.annotation.NameInMap("IpFollowStatus")
        private Integer ipFollowStatus;

        @com.aliyun.core.annotation.NameInMap("IsAccessProduct")
        private Integer isAccessProduct;

        @com.aliyun.core.annotation.NameInMap("Keepalive")
        private Boolean keepalive;

        @com.aliyun.core.annotation.NameInMap("KeepaliveRequests")
        private Integer keepaliveRequests;

        @com.aliyun.core.annotation.NameInMap("KeepaliveTimeout")
        private Integer keepaliveTimeout;

        @com.aliyun.core.annotation.NameInMap("LoadBalancing")
        private Integer loadBalancing;

        @com.aliyun.core.annotation.NameInMap("LogHeaders")
        private java.util.List<LogHeaders> logHeaders;

        @com.aliyun.core.annotation.NameInMap("ReadTime")
        private Integer readTime;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Retry")
        private Boolean retry;

        @com.aliyun.core.annotation.NameInMap("SniHost")
        private String sniHost;

        @com.aliyun.core.annotation.NameInMap("SniStatus")
        private Integer sniStatus;

        @com.aliyun.core.annotation.NameInMap("SourceIps")
        private java.util.List<String> sourceIps;

        @com.aliyun.core.annotation.NameInMap("Version")
        private Long version;

        @com.aliyun.core.annotation.NameInMap("WriteTime")
        private Integer writeTime;

        private Domain(Builder builder) {
            this.accessHeaderMode = builder.accessHeaderMode;
            this.accessHeaders = builder.accessHeaders;
            this.accessType = builder.accessType;
            this.cloudNativeInstances = builder.cloudNativeInstances;
            this.clusterType = builder.clusterType;
            this.cname = builder.cname;
            this.connectionTime = builder.connectionTime;
            this.http2Port = builder.http2Port;
            this.httpPort = builder.httpPort;
            this.httpToUserIp = builder.httpToUserIp;
            this.httpsPort = builder.httpsPort;
            this.httpsRedirect = builder.httpsRedirect;
            this.ipFollowStatus = builder.ipFollowStatus;
            this.isAccessProduct = builder.isAccessProduct;
            this.keepalive = builder.keepalive;
            this.keepaliveRequests = builder.keepaliveRequests;
            this.keepaliveTimeout = builder.keepaliveTimeout;
            this.loadBalancing = builder.loadBalancing;
            this.logHeaders = builder.logHeaders;
            this.readTime = builder.readTime;
            this.resourceGroupId = builder.resourceGroupId;
            this.retry = builder.retry;
            this.sniHost = builder.sniHost;
            this.sniStatus = builder.sniStatus;
            this.sourceIps = builder.sourceIps;
            this.version = builder.version;
            this.writeTime = builder.writeTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Domain create() {
            return builder().build();
        }

        /**
         * @return accessHeaderMode
         */
        public Integer getAccessHeaderMode() {
            return this.accessHeaderMode;
        }

        /**
         * @return accessHeaders
         */
        public java.util.List<String> getAccessHeaders() {
            return this.accessHeaders;
        }

        /**
         * @return accessType
         */
        public String getAccessType() {
            return this.accessType;
        }

        /**
         * @return cloudNativeInstances
         */
        public java.util.List<CloudNativeInstances> getCloudNativeInstances() {
            return this.cloudNativeInstances;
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
         * @return connectionTime
         */
        public Integer getConnectionTime() {
            return this.connectionTime;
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
         * @return httpToUserIp
         */
        public Integer getHttpToUserIp() {
            return this.httpToUserIp;
        }

        /**
         * @return httpsPort
         */
        public java.util.List<Integer> getHttpsPort() {
            return this.httpsPort;
        }

        /**
         * @return httpsRedirect
         */
        public Integer getHttpsRedirect() {
            return this.httpsRedirect;
        }

        /**
         * @return ipFollowStatus
         */
        public Integer getIpFollowStatus() {
            return this.ipFollowStatus;
        }

        /**
         * @return isAccessProduct
         */
        public Integer getIsAccessProduct() {
            return this.isAccessProduct;
        }

        /**
         * @return keepalive
         */
        public Boolean getKeepalive() {
            return this.keepalive;
        }

        /**
         * @return keepaliveRequests
         */
        public Integer getKeepaliveRequests() {
            return this.keepaliveRequests;
        }

        /**
         * @return keepaliveTimeout
         */
        public Integer getKeepaliveTimeout() {
            return this.keepaliveTimeout;
        }

        /**
         * @return loadBalancing
         */
        public Integer getLoadBalancing() {
            return this.loadBalancing;
        }

        /**
         * @return logHeaders
         */
        public java.util.List<LogHeaders> getLogHeaders() {
            return this.logHeaders;
        }

        /**
         * @return readTime
         */
        public Integer getReadTime() {
            return this.readTime;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return retry
         */
        public Boolean getRetry() {
            return this.retry;
        }

        /**
         * @return sniHost
         */
        public String getSniHost() {
            return this.sniHost;
        }

        /**
         * @return sniStatus
         */
        public Integer getSniStatus() {
            return this.sniStatus;
        }

        /**
         * @return sourceIps
         */
        public java.util.List<String> getSourceIps() {
            return this.sourceIps;
        }

        /**
         * @return version
         */
        public Long getVersion() {
            return this.version;
        }

        /**
         * @return writeTime
         */
        public Integer getWriteTime() {
            return this.writeTime;
        }

        public static final class Builder {
            private Integer accessHeaderMode; 
            private java.util.List<String> accessHeaders; 
            private String accessType; 
            private java.util.List<CloudNativeInstances> cloudNativeInstances; 
            private Integer clusterType; 
            private String cname; 
            private Integer connectionTime; 
            private java.util.List<Integer> http2Port; 
            private java.util.List<Integer> httpPort; 
            private Integer httpToUserIp; 
            private java.util.List<Integer> httpsPort; 
            private Integer httpsRedirect; 
            private Integer ipFollowStatus; 
            private Integer isAccessProduct; 
            private Boolean keepalive; 
            private Integer keepaliveRequests; 
            private Integer keepaliveTimeout; 
            private Integer loadBalancing; 
            private java.util.List<LogHeaders> logHeaders; 
            private Integer readTime; 
            private String resourceGroupId; 
            private Boolean retry; 
            private String sniHost; 
            private Integer sniStatus; 
            private java.util.List<String> sourceIps; 
            private Long version; 
            private Integer writeTime; 

            private Builder() {
            } 

            private Builder(Domain model) {
                this.accessHeaderMode = model.accessHeaderMode;
                this.accessHeaders = model.accessHeaders;
                this.accessType = model.accessType;
                this.cloudNativeInstances = model.cloudNativeInstances;
                this.clusterType = model.clusterType;
                this.cname = model.cname;
                this.connectionTime = model.connectionTime;
                this.http2Port = model.http2Port;
                this.httpPort = model.httpPort;
                this.httpToUserIp = model.httpToUserIp;
                this.httpsPort = model.httpsPort;
                this.httpsRedirect = model.httpsRedirect;
                this.ipFollowStatus = model.ipFollowStatus;
                this.isAccessProduct = model.isAccessProduct;
                this.keepalive = model.keepalive;
                this.keepaliveRequests = model.keepaliveRequests;
                this.keepaliveTimeout = model.keepaliveTimeout;
                this.loadBalancing = model.loadBalancing;
                this.logHeaders = model.logHeaders;
                this.readTime = model.readTime;
                this.resourceGroupId = model.resourceGroupId;
                this.retry = model.retry;
                this.sniHost = model.sniHost;
                this.sniStatus = model.sniStatus;
                this.sourceIps = model.sourceIps;
                this.version = model.version;
                this.writeTime = model.writeTime;
            } 

            /**
             * <p>The method that WAF uses to obtain the actual IP address of the client. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: WAF reads the first value of the X-Forwarded-For (XFF) field in the request header as the client IP address.</li>
             * <li><strong>1</strong>: WAF reads the value of a custom field that you specified in the request header as the client IP address.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>IsAccessProduct</strong> is set to <strong>1</strong> (which indicates that another Layer 7 proxy service is configured in front of WAF).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder accessHeaderMode(Integer accessHeaderMode) {
                this.accessHeaderMode = accessHeaderMode;
                return this;
            }

            /**
             * <p>The list of custom fields used to obtain the client IP address.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessHeaderMode</strong> is set to <strong>1</strong> (which indicates that WAF reads the value of a custom field that you specified in the request header as the client IP address).</p>
             * </blockquote>
             */
            public Builder accessHeaders(java.util.List<String> accessHeaders) {
                this.accessHeaders = accessHeaders;
                return this;
            }

            /**
             * <p>The Website Config method. Valid values:</p>
             * <ul>
             * <li><strong>waf-cloud-dns</strong>: CNAME record.</li>
             * <li><strong>waf-cloud-native</strong>: transparent proxy mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>waf-cloud-dns</p>
             */
            public Builder accessType(String accessType) {
                this.accessType = accessType;
                return this;
            }

            /**
             * <p>The list of configurations for transparent proxy mode.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-native</strong> (which indicates that the domain name is added to WAF in transparent proxy mode).</p>
             * </blockquote>
             */
            public Builder cloudNativeInstances(java.util.List<CloudNativeInstances> cloudNativeInstances) {
                this.cloudNativeInstances = cloudNativeInstances;
                return this;
            }

            /**
             * <p>The type of the cluster that corresponds to the WAF instance. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: physical cluster.</li>
             * <li><strong>1</strong>: virtual cluster, which is a WAF exclusive cluster.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder clusterType(Integer clusterType) {
                this.clusterType = clusterType;
                return this;
            }

            /**
             * <p>The CNAME address assigned by WAF to the domain name.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>kdmqyi3ck7xogegxpiyfpb0fj21mgkxn.****.com</p>
             */
            public Builder cname(String cname) {
                this.cname = cname;
                return this;
            }

            /**
             * <p>The connection timeout period of the WAF cluster. Unit: seconds.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder connectionTime(Integer connectionTime) {
                this.connectionTime = connectionTime;
                return this;
            }

            /**
             * <p>The list of HTTP/2 ports.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
             * </blockquote>
             */
            public Builder http2Port(java.util.List<Integer> http2Port) {
                this.http2Port = http2Port;
                return this;
            }

            /**
             * <p>The list of HTTP ports.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             */
            public Builder httpPort(java.util.List<Integer> httpPort) {
                this.httpPort = httpPort;
                return this;
            }

            /**
             * <p>Specifies whether the HTTP back-to-origin feature is enabled. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder httpToUserIp(Integer httpToUserIp) {
                this.httpToUserIp = httpToUserIp;
                return this;
            }

            /**
             * <p>The list of HTTPS ports.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             */
            public Builder httpsPort(java.util.List<Integer> httpsPort) {
                this.httpsPort = httpsPort;
                return this;
            }

            /**
             * <p>Specifies whether HTTPS force redirect is enabled. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder httpsRedirect(Integer httpsRedirect) {
                this.httpsRedirect = httpsRedirect;
                return this;
            }

            /**
             * <p>Specifies whether protocol follow for IPv4 back-to-origin and origin fetch over IPv6 is enabled. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ipFollowStatus(Integer ipFollowStatus) {
                this.ipFollowStatus = ipFollowStatus;
                return this;
            }

            /**
             * <p>Specifies whether another Layer 7 proxy, such as Anti-DDoS Pro or CDN, is configured in front of WAF for the domain name. This indicates whether client access traffic is forwarded by another Layer 7 proxy before it reaches WAF. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: no.</li>
             * <li><strong>1</strong>: yes.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder isAccessProduct(Integer isAccessProduct) {
                this.isAccessProduct = isAccessProduct;
                return this;
            }

            /**
             * <p>Specifies whether to maintain persistent connections. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: yes.</p>
             * </li>
             * <li><p><strong>false</strong>: no.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder keepalive(Boolean keepalive) {
                this.keepalive = keepalive;
                return this;
            }

            /**
             * <p>The number of requests that reuse a persistent connection. Valid values: 60 to 1000. Unit: requests.</p>
             * <blockquote>
             * <p>This parameter specifies the number of requests that can reuse a persistent connection after persistent connections are enabled.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder keepaliveRequests(Integer keepaliveRequests) {
                this.keepaliveRequests = keepaliveRequests;
                return this;
            }

            /**
             * <p>The timeout period for idle persistent connections. Valid values: 1 to 60. Default value: 15. Unit: seconds.</p>
             * <blockquote>
             * <p>This parameter specifies the idle time after which a reused persistent connection is released.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>15</p>
             */
            public Builder keepaliveTimeout(Integer keepaliveTimeout) {
                this.keepaliveTimeout = keepaliveTimeout;
                return this;
            }

            /**
             * <p>The load balancing algorithm used for back-to-origin routing. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: IP hash algorithm.</li>
             * <li><strong>1</strong>: round-robin algorithm.</li>
             * <li><strong>2</strong>: least time algorithm.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder loadBalancing(Integer loadBalancing) {
                this.loadBalancing = loadBalancing;
                return this;
            }

            /**
             * <p>The traffic marking field and value of the domain name, which are used to mark the traffic processed by WAF.</p>
             * <blockquote>
             * <p>This parameter is returned only when the traffic marking feature is enabled for the domain name.</p>
             * </blockquote>
             */
            public Builder logHeaders(java.util.List<LogHeaders> logHeaders) {
                this.logHeaders = logHeaders;
                return this;
            }

            /**
             * <p>The read connection timeout period of the WAF cluster. Unit: seconds.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder readTime(Integer readTime) {
                this.readTime = readTime;
                return this;
            }

            /**
             * <p>The ID of the resource group to which the WAF instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfm2mkrunv****</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>Specifies whether to retry when WAF fails to forward requests to the origin server. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: yes.</p>
             * </li>
             * <li><p><strong>false</strong>: no.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder retry(Boolean retry) {
                this.retry = retry;
                return this;
            }

            /**
             * <p>The custom value of the SNI extension field. An empty value indicates that no custom SNI value is specified, and the value of the <strong>Host</strong> field in the request header is used as the value of the SNI extension field by default.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>SniStatus</strong> is set to <strong>1</strong> (which indicates that back-to-origin SNI is enabled).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>waf.example.com</p>
             */
            public Builder sniHost(String sniHost) {
                this.sniHost = sniHost;
                return this;
            }

            /**
             * <p>Specifies whether back-to-origin SNI is enabled. Back-to-origin SNI indicates that when WAF forwards client requests to the origin server and performs a TLS handshake with the origin server, WAF specifies the host to be accessed by using the Server Name Indication (SNI) extension field and establishes an HTTPS connection to the host. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sniStatus(Integer sniStatus) {
                this.sniStatus = sniStatus;
                return this;
            }

            /**
             * <p>The address of the origin server.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             */
            public Builder sourceIps(java.util.List<String> sourceIps) {
                this.sourceIps = sourceIps;
                return this;
            }

            /**
             * <p>The version of the current domain name configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder version(Long version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The write connection timeout period of the WAF cluster. Unit: seconds.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder writeTime(Integer writeTime) {
                this.writeTime = writeTime;
                return this;
            }

            public Domain build() {
                return new Domain(this);
            } 

        } 

    }
}
