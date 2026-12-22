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
 * {@link ModifyDomainRequest} extends {@link RequestModel}
 *
 * <p>ModifyDomainRequest</p>
 */
public class ModifyDomainRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessHeaderMode")
    private Integer accessHeaderMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessHeaders")
    private String accessHeaders;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessType")
    private String accessType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudNativeInstances")
    private String cloudNativeInstances;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterType")
    private Integer clusterType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConnectionTime")
    private Integer connectionTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Http2Port")
    private String http2Port;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpPort")
    private String httpPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpToUserIp")
    private Integer httpToUserIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpsPort")
    private String httpsPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpsRedirect")
    private Integer httpsRedirect;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpFollowStatus")
    private Integer ipFollowStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsAccessProduct")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer isAccessProduct;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keepalive")
    private Boolean keepalive;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeepaliveRequests")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 60)
    private Integer keepaliveRequests;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeepaliveTimeout")
    @com.aliyun.core.annotation.Validation(maximum = 3600, minimum = 1)
    private Integer keepaliveTimeout;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoadBalancing")
    private Integer loadBalancing;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LogHeaders")
    private String logHeaders;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadTime")
    private Integer readTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Retry")
    private Boolean retry;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SniHost")
    private String sniHost;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SniStatus")
    private Integer sniStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIps")
    private String sourceIps;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WriteTime")
    private Integer writeTime;

    private ModifyDomainRequest(Builder builder) {
        super(builder);
        this.accessHeaderMode = builder.accessHeaderMode;
        this.accessHeaders = builder.accessHeaders;
        this.accessType = builder.accessType;
        this.cloudNativeInstances = builder.cloudNativeInstances;
        this.clusterType = builder.clusterType;
        this.connectionTime = builder.connectionTime;
        this.domain = builder.domain;
        this.http2Port = builder.http2Port;
        this.httpPort = builder.httpPort;
        this.httpToUserIp = builder.httpToUserIp;
        this.httpsPort = builder.httpsPort;
        this.httpsRedirect = builder.httpsRedirect;
        this.instanceId = builder.instanceId;
        this.ipFollowStatus = builder.ipFollowStatus;
        this.isAccessProduct = builder.isAccessProduct;
        this.keepalive = builder.keepalive;
        this.keepaliveRequests = builder.keepaliveRequests;
        this.keepaliveTimeout = builder.keepaliveTimeout;
        this.loadBalancing = builder.loadBalancing;
        this.logHeaders = builder.logHeaders;
        this.readTime = builder.readTime;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.retry = builder.retry;
        this.sniHost = builder.sniHost;
        this.sniStatus = builder.sniStatus;
        this.sourceIps = builder.sourceIps;
        this.writeTime = builder.writeTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDomainRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
    public String getAccessHeaders() {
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
    public String getCloudNativeInstances() {
        return this.cloudNativeInstances;
    }

    /**
     * @return clusterType
     */
    public Integer getClusterType() {
        return this.clusterType;
    }

    /**
     * @return connectionTime
     */
    public Integer getConnectionTime() {
        return this.connectionTime;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return http2Port
     */
    public String getHttp2Port() {
        return this.http2Port;
    }

    /**
     * @return httpPort
     */
    public String getHttpPort() {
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
    public String getHttpsPort() {
        return this.httpsPort;
    }

    /**
     * @return httpsRedirect
     */
    public Integer getHttpsRedirect() {
        return this.httpsRedirect;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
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
    public String getLogHeaders() {
        return this.logHeaders;
    }

    /**
     * @return readTime
     */
    public Integer getReadTime() {
        return this.readTime;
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
    public String getSourceIps() {
        return this.sourceIps;
    }

    /**
     * @return writeTime
     */
    public Integer getWriteTime() {
        return this.writeTime;
    }

    public static final class Builder extends Request.Builder<ModifyDomainRequest, Builder> {
        private Integer accessHeaderMode; 
        private String accessHeaders; 
        private String accessType; 
        private String cloudNativeInstances; 
        private Integer clusterType; 
        private Integer connectionTime; 
        private String domain; 
        private String http2Port; 
        private String httpPort; 
        private Integer httpToUserIp; 
        private String httpsPort; 
        private Integer httpsRedirect; 
        private String instanceId; 
        private Integer ipFollowStatus; 
        private Integer isAccessProduct; 
        private Boolean keepalive; 
        private Integer keepaliveRequests; 
        private Integer keepaliveTimeout; 
        private Integer loadBalancing; 
        private String logHeaders; 
        private Integer readTime; 
        private String regionId; 
        private String resourceGroupId; 
        private Boolean retry; 
        private String sniHost; 
        private Integer sniStatus; 
        private String sourceIps; 
        private Integer writeTime; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDomainRequest request) {
            super(request);
            this.accessHeaderMode = request.accessHeaderMode;
            this.accessHeaders = request.accessHeaders;
            this.accessType = request.accessType;
            this.cloudNativeInstances = request.cloudNativeInstances;
            this.clusterType = request.clusterType;
            this.connectionTime = request.connectionTime;
            this.domain = request.domain;
            this.http2Port = request.http2Port;
            this.httpPort = request.httpPort;
            this.httpToUserIp = request.httpToUserIp;
            this.httpsPort = request.httpsPort;
            this.httpsRedirect = request.httpsRedirect;
            this.instanceId = request.instanceId;
            this.ipFollowStatus = request.ipFollowStatus;
            this.isAccessProduct = request.isAccessProduct;
            this.keepalive = request.keepalive;
            this.keepaliveRequests = request.keepaliveRequests;
            this.keepaliveTimeout = request.keepaliveTimeout;
            this.loadBalancing = request.loadBalancing;
            this.logHeaders = request.logHeaders;
            this.readTime = request.readTime;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.retry = request.retry;
            this.sniHost = request.sniHost;
            this.sniStatus = request.sniStatus;
            this.sourceIps = request.sourceIps;
            this.writeTime = request.writeTime;
        } 

        /**
         * <p>The method that WAF uses to obtain the actual IP address of the client. Valid values:</p>
         * <ul>
         * <li><strong>0</strong> (default): WAF reads the first value of the X-Forwarded-For (XFF) header field as the client IP address.</li>
         * <li><strong>1</strong>: WAF reads the value of a custom header field that you specify as the client IP address.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>IsAccessProduct</strong> is set to <strong>1</strong>, which indicates that a Layer 7 proxy is configured in front of WAF.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder accessHeaderMode(Integer accessHeaderMode) {
            this.putQueryParameter("AccessHeaderMode", accessHeaderMode);
            this.accessHeaderMode = accessHeaderMode;
            return this;
        }

        /**
         * <p>The list of custom header fields used to obtain the client IP address. Specify the fields in the <code>[&quot;header1&quot;,&quot;header2&quot;,...]</code> format.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessHeaderMode</strong> is set to <strong>1</strong>, which indicates that WAF reads the value of a custom header field that you specify as the client IP address.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;X-Client-IP&quot;]</p>
         */
        public Builder accessHeaders(String accessHeaders) {
            this.putQueryParameter("AccessHeaders", accessHeaders);
            this.accessHeaders = accessHeaders;
            return this;
        }

        /**
         * <p>The access mode of the domain name. Valid values:</p>
         * <ul>
         * <li><p><strong>waf-cloud-dns</strong> (default): CNAME record mode.</p>
         * </li>
         * <li><p><strong>waf-cloud-native</strong>: transparent proxy mode.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>waf-cloud-dns</p>
         */
        public Builder accessType(String accessType) {
            this.putQueryParameter("AccessType", accessType);
            this.accessType = accessType;
            return this;
        }

        /**
         * <p>The list of server and port configurations for transparent proxy mode. The value is a string that represents a JSON array. Each element in the JSON array is a struct that contains the following fields:</p>
         * <ul>
         * <li><strong>ProtocolPortConfigs</strong>: JSON array | Required | The list of protocol and port configurations. Each element in the JSON array is a struct that contains the following fields:<ul>
         * <li><strong>Ports</strong>: Array | Required | The list of ports. Specify the ports in the <code>[port1,port2,...]</code> format.</li>
         * <li><strong>Protocol</strong>: String | Required | The protocol type. Valid values: <strong>http</strong> and <strong>https</strong>.</li>
         * </ul>
         * </li>
         * <li><strong>CloudNativeProductName</strong>: String | Required | The type of the cloud service instance. Valid values: <strong>ECS</strong>, <strong>SLB</strong>, and <strong>ALB</strong>.</li>
         * <li><strong>RedirectionTypeName</strong>: String | Required | The type of the traffic redirection port. Valid values: <strong>ECS</strong> (ECS port), <strong>SLB-L4</strong> (Layer 4 SLB port), <strong>SLB-L7</strong> (Layer 7 SLB port), and <strong>ALB</strong> (ALB port).</li>
         * <li><strong>InstanceId</strong>: String | Required | The ID of the cloud service instance.</li>
         * <li><strong>IPAddressList</strong>: Array | Required | The list of public IP addresses of the cloud service instance. Specify the IP addresses in the <code>[&quot;ip1&quot;,&quot;ip2&quot;,...]</code> format.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-native</strong>, which indicates that the domain name is added to WAF in transparent proxy mode.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ProtocolPortConfigs&quot;:[{&quot;Ports&quot;:[80],&quot;Protocol&quot;:&quot;http&quot;}],&quot;RedirectionTypeName&quot;:&quot;ALB&quot;,&quot;InstanceId&quot;:&quot;alb-s65nua68wdedsp****&quot;,&quot;IPAddressList&quot;:[&quot;182.XX.XX.113&quot;],&quot;CloudNativeProductName&quot;:&quot;ALB&quot;}]</p>
         */
        public Builder cloudNativeInstances(String cloudNativeInstances) {
            this.putQueryParameter("CloudNativeInstances", cloudNativeInstances);
            this.cloudNativeInstances = cloudNativeInstances;
            return this;
        }

        /**
         * <p>The type of the WAF protection cluster. Valid values:</p>
         * <ul>
         * <li><strong>0</strong> (default): physical cluster.</li>
         * <li><strong>1</strong>: virtual cluster, which is a WAF exclusive cluster.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder clusterType(Integer clusterType) {
            this.putQueryParameter("ClusterType", clusterType);
            this.clusterType = clusterType;
            return this;
        }

        /**
         * <p>The connection timeout period for the WAF exclusive cluster. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>ClusterType</strong> is set to <strong>1</strong>, which indicates that a WAF exclusive cluster is used.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder connectionTime(Integer connectionTime) {
            this.putQueryParameter("ConnectionTime", connectionTime);
            this.connectionTime = connectionTime;
            return this;
        }

        /**
         * <p>The domain name to be managed.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/86373.html">DescribeDomainNames</a> operation to query all domain names that are added to WAF for protection.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>The list of HTTP/2 ports. Specify the ports in the <code>[port1,port2,...]</code> format.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[443]</p>
         */
        public Builder http2Port(String http2Port) {
            this.putQueryParameter("Http2Port", http2Port);
            this.http2Port = http2Port;
            return this;
        }

        /**
         * <p>The list of HTTP ports. Specify the ports in the <code>[port1,port2,...]</code> format.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode. If you specify this parameter, the domain name uses the HTTP protocol. <strong>HttpPort</strong> and <strong>HttpsPort</strong> cannot be left empty at the same time.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[80]</p>
         */
        public Builder httpPort(String httpPort) {
            this.putQueryParameter("HttpPort", httpPort);
            this.httpPort = httpPort;
            return this;
        }

        /**
         * <p>Specifies whether to enable HTTP back-to-origin routing. After this feature is enabled, HTTPS requests are forwarded to the origin server over HTTP. The default back-to-origin port is 80. Valid values:</p>
         * <ul>
         * <li><strong>0</strong> (default): disables HTTP back-to-origin routing.</li>
         * <li><strong>1</strong>: enables HTTP back-to-origin routing.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder httpToUserIp(Integer httpToUserIp) {
            this.putQueryParameter("HttpToUserIp", httpToUserIp);
            this.httpToUserIp = httpToUserIp;
            return this;
        }

        /**
         * <p>The list of HTTPS ports. Specify the ports in the <code>[port1,port2,...]</code> format.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode. If you specify this parameter, the domain name uses the HTTPS protocol. <strong>HttpPort</strong> and <strong>HttpsPort</strong> cannot be left empty at the same time.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[443]</p>
         */
        public Builder httpsPort(String httpsPort) {
            this.putQueryParameter("HttpsPort", httpsPort);
            this.httpsPort = httpsPort;
            return this;
        }

        /**
         * <p>Specifies whether to enable forced HTTPS redirection. After this feature is enabled, HTTP requests from clients are forcibly redirected to HTTPS requests. The default redirection port is 443. Valid values:</p>
         * <ul>
         * <li><strong>0</strong> (default): disables forced HTTPS redirection.</li>
         * <li><strong>1</strong>: enables forced HTTPS redirection.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder httpsRedirect(Integer httpsRedirect) {
            this.putQueryParameter("HttpsRedirect", httpsRedirect);
            this.httpsRedirect = httpsRedirect;
            return this;
        }

        /**
         * <p>The ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query the ID of the current WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf-cn-7pp26f1****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the IPv4/IPv6 back-to-origin protocol follow feature when the origin server addresses include both IPv4 and IPv6 addresses. After this feature is enabled, WAF forwards requests from IPv4 addresses to IPv4 origin servers and requests from IPv6 addresses to IPv6 origin servers. Valid values:</p>
         * <ul>
         * <li><strong>0</strong> (default): disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder ipFollowStatus(Integer ipFollowStatus) {
            this.putQueryParameter("IpFollowStatus", ipFollowStatus);
            this.ipFollowStatus = ipFollowStatus;
            return this;
        }

        /**
         * <p>Specifies whether a Layer 7 proxy, such as Anti-DDoS Pro or CDN, is configured in front of WAF for the domain name. This indicates whether client traffic is forwarded by another Layer 7 proxy before it reaches WAF. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no.</li>
         * <li><strong>1</strong>: yes.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder isAccessProduct(Integer isAccessProduct) {
            this.putQueryParameter("IsAccessProduct", isAccessProduct);
            this.isAccessProduct = isAccessProduct;
            return this;
        }

        /**
         * <p>Specifies whether to keep persistent connections alive. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): keeps persistent connections alive.</p>
         * </li>
         * <li><p><strong>false</strong>: does not keep persistent connections alive.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder keepalive(Boolean keepalive) {
            this.putQueryParameter("Keepalive", keepalive);
            this.keepalive = keepalive;
            return this;
        }

        /**
         * <p>The number of requests that can be reused over a persistent connection. Valid values: 60 to 1000. Unit: requests.</p>
         * <blockquote>
         * <p>This parameter specifies the number of requests that can be reused over a persistent connection after persistent connections are enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder keepaliveRequests(Integer keepaliveRequests) {
            this.putQueryParameter("KeepaliveRequests", keepaliveRequests);
            this.keepaliveRequests = keepaliveRequests;
            return this;
        }

        /**
         * <p>The timeout period for idle persistent connections. Valid values: 1 to 60. Default value: 15. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter specifies the period of time after which an idle persistent connection is released.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder keepaliveTimeout(Integer keepaliveTimeout) {
            this.putQueryParameter("KeepaliveTimeout", keepaliveTimeout);
            this.keepaliveTimeout = keepaliveTimeout;
            return this;
        }

        /**
         * <p>The load balancing algorithm used for back-to-origin routing. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: IP hash.</li>
         * <li><strong>1</strong>: Round-robin.</li>
         * <li><strong>2</strong>: Least time.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder loadBalancing(Integer loadBalancing) {
            this.putQueryParameter("LoadBalancing", loadBalancing);
            this.loadBalancing = loadBalancing;
            return this;
        }

        /**
         * <p>The traffic marking field and value for the domain name, which are used to mark the traffic processed by WAF.</p>
         * <p>The value of this parameter is in the <code>[{&quot;k&quot;:&quot;_key_&quot;,&quot;v&quot;:&quot;_value_&quot;}]</code> format. <code>_key_</code> specifies the custom request header field, and <code>_value_</code> specifies the value of the field.</p>
         * <p>By specifying a custom request header field and its value, WAF automatically adds the specified custom field and value to the request header as a traffic mark when the access traffic of the domain name passes through WAF. This facilitates statistics collection by backend services.</p>
         * <blockquote>
         * <p>If the custom header field already exists in the request, the system overwrites the value of the custom field in the request with the specified traffic mark value.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;k&quot;:&quot;ALIWAF-TAG&quot;,&quot;v&quot;:&quot;Yes&quot;}]</p>
         */
        public Builder logHeaders(String logHeaders) {
            this.putQueryParameter("LogHeaders", logHeaders);
            this.logHeaders = logHeaders;
            return this;
        }

        /**
         * <p>The read connection timeout period for the WAF exclusive cluster. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>ClusterType</strong> is set to <strong>1</strong>, which indicates that a WAF exclusive cluster is used.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder readTime(Integer readTime) {
            this.putQueryParameter("ReadTime", readTime);
            this.readTime = readTime;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the WAF instance belongs in Resource Management.</p>
         * <p>If you do not specify this parameter, the default resource group is used.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-atstuj3rtop****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>Specifies whether to retry when WAF fails to forward requests to the origin server. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): retries.</p>
         * </li>
         * <li><p><strong>false</strong>: does not retry.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder retry(Boolean retry) {
            this.putQueryParameter("Retry", retry);
            this.retry = retry;
            return this;
        }

        /**
         * <p>The custom value of the SNI extension field. If you do not specify this parameter, the value of the <strong>Host</strong> field in the request header is used as the value of the SNI extension field by default.</p>
         * <p>In most cases, you do not need to customize the SNI value unless your business has special configuration requirements and you want WAF to use an SNI value that is different from the actual request host in back-to-origin requests. This parameter specifies the custom SNI value.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>SniStatus</strong> is set to <strong>1</strong>, which indicates that back-to-origin SNI is enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>waf.example.com</p>
         */
        public Builder sniHost(String sniHost) {
            this.putQueryParameter("SniHost", sniHost);
            this.sniHost = sniHost;
            return this;
        }

        /**
         * <p>Specifies whether to enable back-to-origin SNI. Back-to-origin SNI means that when WAF forwards client requests to the origin server and performs a TLS handshake with the origin server, WAF specifies the host to be accessed by using the Server Name Indication (SNI) extension field and establishes an HTTPS connection to the host. If your origin server has multiple virtual hosts that correspond to different domain names, you must enable back-to-origin SNI. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disables back-to-origin SNI.</li>
         * <li><strong>1</strong>: enables back-to-origin SNI.</li>
         * </ul>
         * <p>By default, back-to-origin SNI is disabled for WAF instances in the Chinese mainland and enabled for WAF instances outside the Chinese mainland.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sniStatus(Integer sniStatus) {
            this.putQueryParameter("SniStatus", sniStatus);
            this.sniStatus = sniStatus;
            return this;
        }

        /**
         * <p>The IP addresses of the origin server or the back-to-origin domain name for the domain name. You can specify only one of the following items:</p>
         * <ul>
         * <li>To specify the IP addresses of the origin server, use the <code>[&quot;ip1&quot;,&quot;ip2&quot;,...]</code> format. You can add up to 20 IP addresses.</li>
         * <li>To specify the back-to-origin domain name, use the <code>[&quot;domain&quot;]</code> format. You can specify only one domain name.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;39.XX.XX.197&quot;]</p>
         */
        public Builder sourceIps(String sourceIps) {
            this.putQueryParameter("SourceIps", sourceIps);
            this.sourceIps = sourceIps;
            return this;
        }

        /**
         * <p>The write connection timeout period for the WAF exclusive cluster. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>ClusterType</strong> is set to <strong>1</strong>, which indicates that a WAF exclusive cluster is used.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder writeTime(Integer writeTime) {
            this.putQueryParameter("WriteTime", writeTime);
            this.writeTime = writeTime;
            return this;
        }

        @Override
        public ModifyDomainRequest build() {
            return new ModifyDomainRequest(this);
        } 

    } 

}
