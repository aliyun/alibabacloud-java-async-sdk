// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
 *
 * <p>GetOriginPoolResponseBody</p>
 */
public class GetOriginPoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("Id")
    private Long id;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("Origins")
    private java.util.List<Origins> origins;

    @com.aliyun.core.annotation.NameInMap("RecordName")
    private String recordName;

    @com.aliyun.core.annotation.NameInMap("ReferenceLBCount")
    private Integer referenceLBCount;

    @com.aliyun.core.annotation.NameInMap("References")
    private References references;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SiteId")
    private Long siteId;

    private GetOriginPoolResponseBody(Builder builder) {
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.name = builder.name;
        this.origins = builder.origins;
        this.recordName = builder.recordName;
        this.referenceLBCount = builder.referenceLBCount;
        this.references = builder.references;
        this.requestId = builder.requestId;
        this.siteId = builder.siteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetOriginPoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return origins
     */
    public java.util.List<Origins> getOrigins() {
        return this.origins;
    }

    /**
     * @return recordName
     */
    public String getRecordName() {
        return this.recordName;
    }

    /**
     * @return referenceLBCount
     */
    public Integer getReferenceLBCount() {
        return this.referenceLBCount;
    }

    /**
     * @return references
     */
    public References getReferences() {
        return this.references;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return siteId
     */
    public Long getSiteId() {
        return this.siteId;
    }

    public static final class Builder {
        private Boolean enabled; 
        private Long id; 
        private String name; 
        private java.util.List<Origins> origins; 
        private String recordName; 
        private Integer referenceLBCount; 
        private References references; 
        private String requestId; 
        private Long siteId; 

        private Builder() {
        } 

        private Builder(GetOriginPoolResponseBody model) {
            this.enabled = model.enabled;
            this.id = model.id;
            this.name = model.name;
            this.origins = model.origins;
            this.recordName = model.recordName;
            this.referenceLBCount = model.referenceLBCount;
            this.references = model.references;
            this.requestId = model.requestId;
            this.siteId = model.siteId;
        } 

        /**
         * <p>Indicates whether the origin address pool is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The origin address pool ID.</p>
         * 
         * <strong>example:</strong>
         * <p>103852052519****</p>
         */
        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The name of the origin address pool. The name must be unique within a site.</p>
         * 
         * <strong>example:</strong>
         * <p>pool1</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The information about the origin servers added to the origin address pool.</p>
         */
        public Builder origins(java.util.List<Origins> origins) {
            this.origins = origins;
            return this;
        }

        /**
         * <p>The domain name allocated to the origin IPAM pool, which can be used as the addresses of the origin server for records under the site.</p>
         * 
         * <strong>example:</strong>
         * <p>pool1.example.com</p>
         */
        public Builder recordName(String recordName) {
            this.recordName = recordName;
            return this;
        }

        /**
         * <p>The number of load balancing that reference this origin IPAM pool.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder referenceLBCount(Integer referenceLBCount) {
            this.referenceLBCount = referenceLBCount;
            return this;
        }

        /**
         * <p>The reference information of the origin IPAM pool. An origin IPAM pool is considered referenced when it is configured in load balancing or configured as an origin server in a record.</p>
         */
        public Builder references(References references) {
            this.references = references;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>04F0F334-1335-436C-A1D7-6C044FE73368</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the site to which the origin address pool belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>21655860979****</p>
         */
        public Builder siteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }

        public GetOriginPoolResponseBody build() {
            return new GetOriginPoolResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class AuthConf extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessKey")
        private String accessKey;

        @com.aliyun.core.annotation.NameInMap("AuthType")
        private String authType;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("SecretKey")
        private String secretKey;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private AuthConf(Builder builder) {
            this.accessKey = builder.accessKey;
            this.authType = builder.authType;
            this.region = builder.region;
            this.secretKey = builder.secretKey;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuthConf create() {
            return builder().build();
        }

        /**
         * @return accessKey
         */
        public String getAccessKey() {
            return this.accessKey;
        }

        /**
         * @return authType
         */
        public String getAuthType() {
            return this.authType;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return secretKey
         */
        public String getSecretKey() {
            return this.secretKey;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String accessKey; 
            private String authType; 
            private String region; 
            private String secretKey; 
            private String version; 

            private Builder() {
            } 

            private Builder(AuthConf model) {
                this.accessKey = model.accessKey;
                this.authType = model.authType;
                this.region = model.region;
                this.secretKey = model.secretKey;
                this.version = model.version;
            } 

            /**
             * <p>The AccessKey required when AuthType is set to private_cross_account or private.</p>
             * 
             * <strong>example:</strong>
             * <p>yourAccessKeyID</p>
             */
            public Builder accessKey(String accessKey) {
                this.accessKey = accessKey;
                return this;
            }

            /**
             * <p>The authentication type. Valid values:</p>
             * <ul>
             * <li>public: Public read/write. Used when the origin server is OSS or S3 and has public read/write permissions.</li>
             * <li>private_same_account: Private same-account. Used when the origin server is OSS and the authentication type is same-account private authentication.</li>
             * <li>private_cross_account: Private cross-account. Used when the origin server is OSS and the authentication type is cross-account private authentication.</li>
             * <li>private: Private. Used when the origin server is S3 and the authentication type is private.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder authType(String authType) {
                this.authType = authType;
                return this;
            }

            /**
             * <p>The region of the origin server required when the origin server is AWS S3.</p>
             * 
             * <strong>example:</strong>
             * <p>us-east-1</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The SecretKey required when AuthType is set to private_cross_account or private.</p>
             * 
             * <strong>example:</strong>
             * <p>yourAccessKeySecret</p>
             */
            public Builder secretKey(String secretKey) {
                this.secretKey = secretKey;
                return this;
            }

            /**
             * <p>The signature version required when the origin server is AWS S3.</p>
             * 
             * <strong>example:</strong>
             * <p>v4</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public AuthConf build() {
                return new AuthConf(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class SourceInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
        private Long tunnelRouteId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("VSwitchIds")
        private java.util.List<String> vSwitchIds;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
        private Long vpcTunnelId;

        private SourceInfo(Builder builder) {
            this.endpoint = builder.endpoint;
            this.region = builder.region;
            this.tunnelRouteId = builder.tunnelRouteId;
            this.type = builder.type;
            this.vSwitchIds = builder.vSwitchIds;
            this.vpcId = builder.vpcId;
            this.vpcTunnelId = builder.vpcTunnelId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SourceInfo create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return tunnelRouteId
         */
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return vSwitchIds
         */
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vpcTunnelId
         */
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        public static final class Builder {
            private String endpoint; 
            private String region; 
            private Long tunnelRouteId; 
            private String type; 
            private java.util.List<String> vSwitchIds; 
            private String vpcId; 
            private Long vpcTunnelId; 

            private Builder() {
            } 

            private Builder(SourceInfo model) {
                this.endpoint = model.endpoint;
                this.region = model.region;
                this.tunnelRouteId = model.tunnelRouteId;
                this.type = model.type;
                this.vSwitchIds = model.vSwitchIds;
                this.vpcId = model.vpcId;
                this.vpcTunnelId = model.vpcTunnelId;
            } 

            /**
             * <p>The identifier of the cloud resource of the tunnel route, such as the instance ID, bucket name, IP address, or domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp1xxxxxxxx</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The region where the cloud resource of the tunnel route is located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The ID of the referenced tunnel route.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567891</p>
             */
            public Builder tunnelRouteId(Long tunnelRouteId) {
                this.tunnelRouteId = tunnelRouteId;
                return this;
            }

            /**
             * <p>The cloud resource type of the tunnel route, such as ECS or NLB. This is different from the tunnel_route value of the origin server Type.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The list of vSwitch IDs specified for the tunnel route. This parameter is empty if not specified.</p>
             */
            public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
                this.vSwitchIds = vSwitchIds;
                return this;
            }

            /**
             * <p>The instance ID of the VPC-connected instance specified for the tunnel routing. This parameter is empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1xxxxxxxx</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The ID of the VPC tunnel to which the tunnel route belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder vpcTunnelId(Long vpcTunnelId) {
                this.vpcTunnelId = vpcTunnelId;
                return this;
            }

            public SourceInfo build() {
                return new SourceInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class Origins extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("AuthConf")
        private AuthConf authConf;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("Header")
        private Object header;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("InnerType")
        private String innerType;

        @com.aliyun.core.annotation.NameInMap("IpVersionPolicy")
        private String ipVersionPolicy;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("SourceInfo")
        private SourceInfo sourceInfo;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Weight")
        private Integer weight;

        private Origins(Builder builder) {
            this.address = builder.address;
            this.authConf = builder.authConf;
            this.enabled = builder.enabled;
            this.header = builder.header;
            this.id = builder.id;
            this.innerType = builder.innerType;
            this.ipVersionPolicy = builder.ipVersionPolicy;
            this.name = builder.name;
            this.sourceInfo = builder.sourceInfo;
            this.type = builder.type;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Origins create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return authConf
         */
        public AuthConf getAuthConf() {
            return this.authConf;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return header
         */
        public Object getHeader() {
            return this.header;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return innerType
         */
        public String getInnerType() {
            return this.innerType;
        }

        /**
         * @return ipVersionPolicy
         */
        public String getIpVersionPolicy() {
            return this.ipVersionPolicy;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceInfo
         */
        public SourceInfo getSourceInfo() {
            return this.sourceInfo;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private String address; 
            private AuthConf authConf; 
            private Boolean enabled; 
            private Object header; 
            private Long id; 
            private String innerType; 
            private String ipVersionPolicy; 
            private String name; 
            private SourceInfo sourceInfo; 
            private String type; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(Origins model) {
                this.address = model.address;
                this.authConf = model.authConf;
                this.enabled = model.enabled;
                this.header = model.header;
                this.id = model.id;
                this.innerType = model.innerType;
                this.ipVersionPolicy = model.ipVersionPolicy;
                this.name = model.name;
                this.sourceInfo = model.sourceInfo;
                this.type = model.type;
                this.weight = model.weight;
            } 

            /**
             * <p>The addresses of the origin server, such as <a href="http://www.example.com">www.example.com</a>. If Type is set to tunnel_route, this parameter indicates the ID of the referenced tunnel routing.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.example.com">www.example.com</a></p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The authentication information. If the origin server is OSS or S3 and requires authentication, you must pass the authentication configuration information.</p>
             */
            public Builder authConf(AuthConf authConf) {
                this.authConf = authConf;
                return this;
            }

            /**
             * <p>Indicates whether the origin server is enabled. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The request header included in back-to-origin requests. Only Host is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *         &quot;Host&quot;: [
             *           &quot;example.com&quot;
             *         ]
             *       }</p>
             */
            public Builder header(Object header) {
                this.header = header;
                return this;
            }

            /**
             * <p>The ID of the origin server.</p>
             * 
             * <strong>example:</strong>
             * <p>99750209487****</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The internal type of the origin server. This parameter is read-only and generated by the server. If Type is set to tunnel_route, tunnel_route is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>tunnel_route</p>
             */
            public Builder innerType(String innerType) {
                this.innerType = innerType;
                return this;
            }

            /**
             * <p>The IP protocol version used for back-to-origin requests. Valid values:</p>
             * <ul>
             * <li>round_robin: Default policy. Randomly polls IPv4 or IPv6 origin servers.</li>
             * <li>ipv4_first: Prioritizes IPv4 origin servers.</li>
             * <li>ipv6_first: Prioritizes IPv6 origin servers.</li>
             * <li>follow: Prioritizes the IP version used by the client.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>round_robin</p>
             */
            public Builder ipVersionPolicy(String ipVersionPolicy) {
                this.ipVersionPolicy = ipVersionPolicy;
                return this;
            }

            /**
             * <p>The name of the origin server.</p>
             * 
             * <strong>example:</strong>
             * <p>origin1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source information of the origin server. This parameter is read-only. If Type is set to tunnel_route, the server queries and populates this parameter based on the tunnel route ID in Address. You do not need to specify this parameter when creating or updating an origin server.</p>
             */
            public Builder sourceInfo(SourceInfo sourceInfo) {
                this.sourceInfo = sourceInfo;
                return this;
            }

            /**
             * <p>The type of the origin server. Valid values:</p>
             * <ul>
             * <li>ip_domain: IP address or domain name origin server.</li>
             * <li>OSS: OSS address origin server.</li>
             * <li>S3: AWS S3 origin server.</li>
             * <li>tunnel_route: Tunnel route origin server. For the actual cloud resource type, see SourceInfo.Type.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ip_domain</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The weight. Valid values: integers from 0 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public Origins build() {
                return new Origins(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class DnsRecords extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private DnsRecords(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DnsRecords create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(DnsRecords model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the record.</p>
             * 
             * <strong>example:</strong>
             * <p>104285288635****</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the record.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.example.com">www.example.com</a></p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public DnsRecords build() {
                return new DnsRecords(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class IPARecords extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private IPARecords(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IPARecords create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(IPARecords model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the record.</p>
             * 
             * <strong>example:</strong>
             * <p>104285288635****</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the record.</p>
             * 
             * <strong>example:</strong>
             * <p>ipa.example.com</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public IPARecords build() {
                return new IPARecords(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class LoadBalancers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private LoadBalancers(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LoadBalancers create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(LoadBalancers model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The load balancing ID.</p>
             * 
             * <strong>example:</strong>
             * <p>99874066052****</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The load balancing name.</p>
             * 
             * <strong>example:</strong>
             * <p>lb1.example.com</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public LoadBalancers build() {
                return new LoadBalancers(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetOriginPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetOriginPoolResponseBody</p>
     */
    public static class References extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DnsRecords")
        private java.util.List<DnsRecords> dnsRecords;

        @com.aliyun.core.annotation.NameInMap("IPARecords")
        private java.util.List<IPARecords> IPARecords;

        @com.aliyun.core.annotation.NameInMap("LoadBalancers")
        private java.util.List<LoadBalancers> loadBalancers;

        private References(Builder builder) {
            this.dnsRecords = builder.dnsRecords;
            this.IPARecords = builder.IPARecords;
            this.loadBalancers = builder.loadBalancers;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static References create() {
            return builder().build();
        }

        /**
         * @return dnsRecords
         */
        public java.util.List<DnsRecords> getDnsRecords() {
            return this.dnsRecords;
        }

        /**
         * @return IPARecords
         */
        public java.util.List<IPARecords> getIPARecords() {
            return this.IPARecords;
        }

        /**
         * @return loadBalancers
         */
        public java.util.List<LoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

        public static final class Builder {
            private java.util.List<DnsRecords> dnsRecords; 
            private java.util.List<IPARecords> IPARecords; 
            private java.util.List<LoadBalancers> loadBalancers; 

            private Builder() {
            } 

            private Builder(References model) {
                this.dnsRecords = model.dnsRecords;
                this.IPARecords = model.IPARecords;
                this.loadBalancers = model.loadBalancers;
            } 

            /**
             * <p>The list of Layer 7 records that use this origin address pool as the origin server.</p>
             */
            public Builder dnsRecords(java.util.List<DnsRecords> dnsRecords) {
                this.dnsRecords = dnsRecords;
                return this;
            }

            /**
             * <p>The list of Layer 4 records that use this origin address pool as the origin server.</p>
             */
            public Builder IPARecords(java.util.List<IPARecords> IPARecords) {
                this.IPARecords = IPARecords;
                return this;
            }

            /**
             * <p>The list of load balancing that use this origin IPAM pool.</p>
             */
            public Builder loadBalancers(java.util.List<LoadBalancers> loadBalancers) {
                this.loadBalancers = loadBalancers;
                return this;
            }

            public References build() {
                return new References(this);
            } 

        } 

    }
}
