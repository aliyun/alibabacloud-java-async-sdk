// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListDiscoveryAssetsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDiscoveryAssetsResponseBody</p>
 */
public class ListDiscoveryAssetsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DiscoveryAssets")
    private java.util.List<DiscoveryAssets> discoveryAssets;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListDiscoveryAssetsResponseBody(Builder builder) {
        this.discoveryAssets = builder.discoveryAssets;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDiscoveryAssetsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return discoveryAssets
     */
    public java.util.List<DiscoveryAssets> getDiscoveryAssets() {
        return this.discoveryAssets;
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DiscoveryAssets> discoveryAssets; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListDiscoveryAssetsResponseBody model) {
            this.discoveryAssets = model.discoveryAssets;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The asset discovery list.</p>
         */
        public Builder discoveryAssets(java.util.List<DiscoveryAssets> discoveryAssets) {
            this.discoveryAssets = discoveryAssets;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListDiscoveryAssetsResponseBody build() {
            return new ListDiscoveryAssetsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDiscoveryAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDiscoveryAssetsResponseBody</p>
     */
    public static class AssetInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Vendor")
        private Integer vendor;

        private AssetInfo(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.regionId = builder.regionId;
            this.vendor = builder.vendor;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssetInfo create() {
            return builder().build();
        }

        /**
         * @return assetSubType
         */
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        /**
         * @return assetType
         */
        public Integer getAssetType() {
            return this.assetType;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return vendor
         */
        public Integer getVendor() {
            return this.vendor;
        }

        public static final class Builder {
            private Integer assetSubType; 
            private Integer assetType; 
            private String instanceId; 
            private String instanceName; 
            private String regionId; 
            private Integer vendor; 

            private Builder() {
            } 

            private Builder(AssetInfo model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.regionId = model.regionId;
                this.vendor = model.vendor;
            } 

            /**
             * <p>The subtype of the cloud asset.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The cloud asset type.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder assetType(Integer assetType) {
                this.assetType = assetType;
                return this;
            }

            /**
             * <p>The instance ID of the cloud asset.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp18ifsr1tu1dx39****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The name of the cloud asset instance. If the name is empty, the instance ID is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>db-server-01</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The region ID of the cloud asset.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The vendor of the cloud asset. A value of 0 indicates Alibaba Cloud.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vendor(Integer vendor) {
                this.vendor = vendor;
                return this;
            }

            public AssetInfo build() {
                return new AssetInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDiscoveryAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDiscoveryAssetsResponseBody</p>
     */
    public static class TagList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TagId")
        private Long tagId;

        private TagList(Builder builder) {
            this.tagId = builder.tagId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TagList create() {
            return builder().build();
        }

        /**
         * @return tagId
         */
        public Long getTagId() {
            return this.tagId;
        }

        public static final class Builder {
            private Long tagId; 

            private Builder() {
            } 

            private Builder(TagList model) {
                this.tagId = model.tagId;
            } 

            /**
             * <p>The tag ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder tagId(Long tagId) {
                this.tagId = tagId;
                return this;
            }

            public TagList build() {
                return new TagList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDiscoveryAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDiscoveryAssetsResponseBody</p>
     */
    public static class DiscoveryAssets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Algorithm")
        private String algorithm;

        @com.aliyun.core.annotation.NameInMap("ApplicationList")
        private java.util.List<String> applicationList;

        @com.aliyun.core.annotation.NameInMap("AssetCount")
        private Integer assetCount;

        @com.aliyun.core.annotation.NameInMap("AssetDetail")
        private String assetDetail;

        @com.aliyun.core.annotation.NameInMap("AssetInfo")
        private AssetInfo assetInfo;

        @com.aliyun.core.annotation.NameInMap("Brand")
        private String brand;

        @com.aliyun.core.annotation.NameInMap("CertType")
        private String certType;

        @com.aliyun.core.annotation.NameInMap("CertVersion")
        private String certVersion;

        @com.aliyun.core.annotation.NameInMap("Country")
        private String country;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("Dns")
        private String dns;

        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("DomainStatus")
        private String domainStatus;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private Long expireTime;

        @com.aliyun.core.annotation.NameInMap("ISP")
        private String ISP;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IpAddress")
        private String ipAddress;

        @com.aliyun.core.annotation.NameInMap("Issuer")
        private String issuer;

        @com.aliyun.core.annotation.NameInMap("LicenseStatus")
        private String licenseStatus;

        @com.aliyun.core.annotation.NameInMap("OwnerDepartment")
        private String ownerDepartment;

        @com.aliyun.core.annotation.NameInMap("Port")
        private String port;

        @com.aliyun.core.annotation.NameInMap("PortCount")
        private Integer portCount;

        @com.aliyun.core.annotation.NameInMap("Product")
        private String product;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("Reg")
        private String reg;

        @com.aliyun.core.annotation.NameInMap("RelatedDomain")
        private java.util.List<String> relatedDomain;

        @com.aliyun.core.annotation.NameInMap("RelatedIP")
        private java.util.List<String> relatedIP;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceName")
        private String resourceName;

        @com.aliyun.core.annotation.NameInMap("RootDomain")
        private String rootDomain;

        @com.aliyun.core.annotation.NameInMap("SerialNumber")
        private String serialNumber;

        @com.aliyun.core.annotation.NameInMap("Service")
        private String service;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubDomain")
        private String subDomain;

        @com.aliyun.core.annotation.NameInMap("TagList")
        private java.util.List<TagList> tagList;

        @com.aliyun.core.annotation.NameInMap("WebName")
        private String webName;

        @com.aliyun.core.annotation.NameInMap("WebUrl")
        private String webUrl;

        @com.aliyun.core.annotation.NameInMap("WebVersion")
        private String webVersion;

        private DiscoveryAssets(Builder builder) {
            this.algorithm = builder.algorithm;
            this.applicationList = builder.applicationList;
            this.assetCount = builder.assetCount;
            this.assetDetail = builder.assetDetail;
            this.assetInfo = builder.assetInfo;
            this.brand = builder.brand;
            this.certType = builder.certType;
            this.certVersion = builder.certVersion;
            this.country = builder.country;
            this.createTime = builder.createTime;
            this.dns = builder.dns;
            this.domain = builder.domain;
            this.domainStatus = builder.domainStatus;
            this.expireTime = builder.expireTime;
            this.ISP = builder.ISP;
            this.id = builder.id;
            this.ipAddress = builder.ipAddress;
            this.issuer = builder.issuer;
            this.licenseStatus = builder.licenseStatus;
            this.ownerDepartment = builder.ownerDepartment;
            this.port = builder.port;
            this.portCount = builder.portCount;
            this.product = builder.product;
            this.protocol = builder.protocol;
            this.reg = builder.reg;
            this.relatedDomain = builder.relatedDomain;
            this.relatedIP = builder.relatedIP;
            this.resourceId = builder.resourceId;
            this.resourceName = builder.resourceName;
            this.rootDomain = builder.rootDomain;
            this.serialNumber = builder.serialNumber;
            this.service = builder.service;
            this.source = builder.source;
            this.status = builder.status;
            this.subDomain = builder.subDomain;
            this.tagList = builder.tagList;
            this.webName = builder.webName;
            this.webUrl = builder.webUrl;
            this.webVersion = builder.webVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DiscoveryAssets create() {
            return builder().build();
        }

        /**
         * @return algorithm
         */
        public String getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return applicationList
         */
        public java.util.List<String> getApplicationList() {
            return this.applicationList;
        }

        /**
         * @return assetCount
         */
        public Integer getAssetCount() {
            return this.assetCount;
        }

        /**
         * @return assetDetail
         */
        public String getAssetDetail() {
            return this.assetDetail;
        }

        /**
         * @return assetInfo
         */
        public AssetInfo getAssetInfo() {
            return this.assetInfo;
        }

        /**
         * @return brand
         */
        public String getBrand() {
            return this.brand;
        }

        /**
         * @return certType
         */
        public String getCertType() {
            return this.certType;
        }

        /**
         * @return certVersion
         */
        public String getCertVersion() {
            return this.certVersion;
        }

        /**
         * @return country
         */
        public String getCountry() {
            return this.country;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return dns
         */
        public String getDns() {
            return this.dns;
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return domainStatus
         */
        public String getDomainStatus() {
            return this.domainStatus;
        }

        /**
         * @return expireTime
         */
        public Long getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return ISP
         */
        public String getISP() {
            return this.ISP;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return ipAddress
         */
        public String getIpAddress() {
            return this.ipAddress;
        }

        /**
         * @return issuer
         */
        public String getIssuer() {
            return this.issuer;
        }

        /**
         * @return licenseStatus
         */
        public String getLicenseStatus() {
            return this.licenseStatus;
        }

        /**
         * @return ownerDepartment
         */
        public String getOwnerDepartment() {
            return this.ownerDepartment;
        }

        /**
         * @return port
         */
        public String getPort() {
            return this.port;
        }

        /**
         * @return portCount
         */
        public Integer getPortCount() {
            return this.portCount;
        }

        /**
         * @return product
         */
        public String getProduct() {
            return this.product;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return reg
         */
        public String getReg() {
            return this.reg;
        }

        /**
         * @return relatedDomain
         */
        public java.util.List<String> getRelatedDomain() {
            return this.relatedDomain;
        }

        /**
         * @return relatedIP
         */
        public java.util.List<String> getRelatedIP() {
            return this.relatedIP;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceName
         */
        public String getResourceName() {
            return this.resourceName;
        }

        /**
         * @return rootDomain
         */
        public String getRootDomain() {
            return this.rootDomain;
        }

        /**
         * @return serialNumber
         */
        public String getSerialNumber() {
            return this.serialNumber;
        }

        /**
         * @return service
         */
        public String getService() {
            return this.service;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subDomain
         */
        public String getSubDomain() {
            return this.subDomain;
        }

        /**
         * @return tagList
         */
        public java.util.List<TagList> getTagList() {
            return this.tagList;
        }

        /**
         * @return webName
         */
        public String getWebName() {
            return this.webName;
        }

        /**
         * @return webUrl
         */
        public String getWebUrl() {
            return this.webUrl;
        }

        /**
         * @return webVersion
         */
        public String getWebVersion() {
            return this.webVersion;
        }

        public static final class Builder {
            private String algorithm; 
            private java.util.List<String> applicationList; 
            private Integer assetCount; 
            private String assetDetail; 
            private AssetInfo assetInfo; 
            private String brand; 
            private String certType; 
            private String certVersion; 
            private String country; 
            private Long createTime; 
            private String dns; 
            private String domain; 
            private String domainStatus; 
            private Long expireTime; 
            private String ISP; 
            private Long id; 
            private String ipAddress; 
            private String issuer; 
            private String licenseStatus; 
            private String ownerDepartment; 
            private String port; 
            private Integer portCount; 
            private String product; 
            private String protocol; 
            private String reg; 
            private java.util.List<String> relatedDomain; 
            private java.util.List<String> relatedIP; 
            private String resourceId; 
            private String resourceName; 
            private String rootDomain; 
            private String serialNumber; 
            private String service; 
            private String source; 
            private String status; 
            private String subDomain; 
            private java.util.List<TagList> tagList; 
            private String webName; 
            private String webUrl; 
            private String webVersion; 

            private Builder() {
            } 

            private Builder(DiscoveryAssets model) {
                this.algorithm = model.algorithm;
                this.applicationList = model.applicationList;
                this.assetCount = model.assetCount;
                this.assetDetail = model.assetDetail;
                this.assetInfo = model.assetInfo;
                this.brand = model.brand;
                this.certType = model.certType;
                this.certVersion = model.certVersion;
                this.country = model.country;
                this.createTime = model.createTime;
                this.dns = model.dns;
                this.domain = model.domain;
                this.domainStatus = model.domainStatus;
                this.expireTime = model.expireTime;
                this.ISP = model.ISP;
                this.id = model.id;
                this.ipAddress = model.ipAddress;
                this.issuer = model.issuer;
                this.licenseStatus = model.licenseStatus;
                this.ownerDepartment = model.ownerDepartment;
                this.port = model.port;
                this.portCount = model.portCount;
                this.product = model.product;
                this.protocol = model.protocol;
                this.reg = model.reg;
                this.relatedDomain = model.relatedDomain;
                this.relatedIP = model.relatedIP;
                this.resourceId = model.resourceId;
                this.resourceName = model.resourceName;
                this.rootDomain = model.rootDomain;
                this.serialNumber = model.serialNumber;
                this.service = model.service;
                this.source = model.source;
                this.status = model.status;
                this.subDomain = model.subDomain;
                this.tagList = model.tagList;
                this.webName = model.webName;
                this.webUrl = model.webUrl;
                this.webVersion = model.webVersion;
            } 

            /**
             * <p>The public key algorithm of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>RSA</p>
             */
            public Builder algorithm(String algorithm) {
                this.algorithm = algorithm;
                return this;
            }

            /**
             * <p>The list of application components.</p>
             */
            public Builder applicationList(java.util.List<String> applicationList) {
                this.applicationList = applicationList;
                return this;
            }

            /**
             * <p>The number of cloud assets associated with the IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder assetCount(Integer assetCount) {
                this.assetCount = assetCount;
                return this;
            }

            /**
             * <p>The asset details. The value is a JSON string and is returned only in the subdomain scenario. Keys include portPreview (port preview list), portTotalCount, urlCount, pageUrlCount, apiUrlCount, staticUrlCount, and apiCount.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;portPreview&quot;:[&quot;80&quot;,&quot;443&quot;],&quot;portTotalCount&quot;:2,&quot;urlCount&quot;:10,&quot;pageUrlCount&quot;:6,&quot;apiUrlCount&quot;:4,&quot;staticUrlCount&quot;:3,&quot;apiCount&quot;:2}</p>
             */
            public Builder assetDetail(String assetDetail) {
                this.assetDetail = assetDetail;
                return this;
            }

            /**
             * <p>The associated cloud asset information.</p>
             */
            public Builder assetInfo(AssetInfo assetInfo) {
                this.assetInfo = assetInfo;
                return this;
            }

            /**
             * <p>The organization of the certificate subject.</p>
             * 
             * <strong>example:</strong>
             * <p>Example Organization</p>
             */
            public Builder brand(String brand) {
                this.brand = brand;
                return this;
            }

            /**
             * <p>The certificate type.</p>
             * 
             * <strong>example:</strong>
             * <p>DV</p>
             */
            public Builder certType(String certType) {
                this.certType = certType;
                return this;
            }

            /**
             * <p>The certificate version.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder certVersion(String certVersion) {
                this.certVersion = certVersion;
                return this;
            }

            /**
             * <p>The country to which the IP address belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>CN</p>
             */
            public Builder country(String country) {
                this.country = country;
                return this;
            }

            /**
             * <p>The creation time. The value is a UNIX timestamp in milliseconds. In the subdomain scenario, this is the WHOIS registration time. In the certificate scenario, this is the effective period of the certificate. In the website scenario, this is the discovery time.</p>
             * 
             * <strong>example:</strong>
             * <p>1657244824669</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The WHOIS name server information. The value is a raw string and may be a JSON array string.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;ns1.example.test&quot;]</p>
             */
            public Builder dns(String dns) {
                this.dns = dns;
                return this;
            }

            /**
             * <p>The subdomain. In the domain name details scenario, this is a concatenation of the domain name and port. In the cloud resource scenario, this is the asset key.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.example.test">www.example.test</a></p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>The original WHOIS domain name status.</p>
             * 
             * <strong>example:</strong>
             * <p>ok</p>
             */
            public Builder domainStatus(String domainStatus) {
                this.domainStatus = domainStatus;
                return this;
            }

            /**
             * <p>The expiration time. The value is a UNIX timestamp in milliseconds. In the subdomain scenario, this is the WHOIS expiration time. In the certificate scenario, this is the expiration time of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>1688780824669</p>
             */
            public Builder expireTime(Long expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The ISP to which the IP address belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba</p>
             */
            public Builder ISP(String ISP) {
                this.ISP = ISP;
                return this;
            }

            /**
             * <p>The ID of the asset record.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>1.2.3.4</p>
             */
            public Builder ipAddress(String ipAddress) {
                this.ipAddress = ipAddress;
                return this;
            }

            /**
             * <p>The organization of the certificate issuer.</p>
             * 
             * <strong>example:</strong>
             * <p>Example CA</p>
             */
            public Builder issuer(String issuer) {
                this.issuer = issuer;
                return this;
            }

            /**
             * <p>The certificate status. Valid values:</p>
             * <ul>
             * <li><strong>ASSIGNED</strong>: Normal.</li>
             * <li><strong>EXPIRED</strong>: Expired.</li>
             * <li><strong>INVALID</strong>: Invalid.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ASSIGNED</p>
             */
            public Builder licenseStatus(String licenseStatus) {
                this.licenseStatus = licenseStatus;
                return this;
            }

            /**
             * <p>The owning department. This field is returned only in the subdomain scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>Security Department</p>
             */
            public Builder ownerDepartment(String ownerDepartment) {
                this.ownerDepartment = ownerDepartment;
                return this;
            }

            /**
             * <p>The port.</p>
             * 
             * <strong>example:</strong>
             * <p>8443</p>
             */
            public Builder port(String port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The number of open ports for the IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder portCount(Integer portCount) {
                this.portCount = portCount;
                return this;
            }

            /**
             * <p>The product fingerprint.</p>
             * 
             * <strong>example:</strong>
             * <p>nginx</p>
             */
            public Builder product(String product) {
                this.product = product;
                return this;
            }

            /**
             * <p>The protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>https</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The domain name registrar.</p>
             * 
             * <strong>example:</strong>
             * <p>DNSPod, Inc.</p>
             */
            public Builder reg(String reg) {
                this.reg = reg;
                return this;
            }

            /**
             * <p>The list of associated domain names.</p>
             */
            public Builder relatedDomain(java.util.List<String> relatedDomain) {
                this.relatedDomain = relatedDomain;
                return this;
            }

            /**
             * <p>The list of associated IP addresses.</p>
             */
            public Builder relatedIP(java.util.List<String> relatedIP) {
                this.relatedIP = relatedIP;
                return this;
            }

            /**
             * <p>The ID of the cloud resource associated with the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>cas-8vb3a9f2****</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The name of the cloud resource associated with the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>example-cert-resource</p>
             */
            public Builder resourceName(String resourceName) {
                this.resourceName = resourceName;
                return this;
            }

            /**
             * <p>The root domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>example.test</p>
             */
            public Builder rootDomain(String rootDomain) {
                this.rootDomain = rootDomain;
                return this;
            }

            /**
             * <p>The certificate serial number sequence.</p>
             * 
             * <strong>example:</strong>
             * <p>0A1B2C3D4E5F</p>
             */
            public Builder serialNumber(String serialNumber) {
                this.serialNumber = serialNumber;
                return this;
            }

            /**
             * <p>The service fingerprint.</p>
             * 
             * <strong>example:</strong>
             * <p>https</p>
             */
            public Builder service(String service) {
                this.service = service;
                return this;
            }

            /**
             * <p>The asset source. Valid values:</p>
             * <ul>
             * <li><strong>CLOUD_ASSET</strong>: Cloud asset.</li>
             * <li><strong>MULTI_CLOUD_ASSET</strong>: Multi-cloud asset.</li>
             * <li><strong>OUT_CLOUD</strong>: Asset outside the cloud.</li>
             * <li><strong>BLUE_TEAM_SCAN</strong>: Blue team scan.</li>
             * <li><strong>ALIYUN_OPENAPI</strong>: Alibaba Cloud OpenAPI.</li>
             * <li><strong>BLUE_TEAM_CUSTOM_FEATURE</strong>: Blue team custom feature.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CLOUD_ASSET</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The ownership status of the asset. Valid values:</p>
             * <ul>
             * <li><strong>ASSIGNED</strong>: Confirmed.</li>
             * <li><strong>UNCONFIRMED</strong>: Unconfirmed.</li>
             * <li><strong>UNDER_INVESTIGATION</strong>: Under investigation.</li>
             * <li><strong>IGNORED</strong>: Ignored.</li>
             * <li><strong>NOT_OWNED</strong>: Not owned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ASSIGNED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subdomain to which the website belongs.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.example.test">www.example.test</a></p>
             */
            public Builder subDomain(String subDomain) {
                this.subDomain = subDomain;
                return this;
            }

            /**
             * <p>The list of asset tags. The list returns only TagId.</p>
             */
            public Builder tagList(java.util.List<TagList> tagList) {
                this.tagList = tagList;
                return this;
            }

            /**
             * <p>The website name. This field is not returned in the current version.</p>
             * 
             * <strong>example:</strong>
             * <p>example-site</p>
             */
            public Builder webName(String webName) {
                this.webName = webName;
                return this;
            }

            /**
             * <p>The website URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.example.test/one">https://www.example.test/one</a></p>
             */
            public Builder webUrl(String webUrl) {
                this.webUrl = webUrl;
                return this;
            }

            /**
             * <p>The website version. This field is not returned in the current version.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder webVersion(String webVersion) {
                this.webVersion = webVersion;
                return this;
            }

            public DiscoveryAssets build() {
                return new DiscoveryAssets(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDiscoveryAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDiscoveryAssetsResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of entries on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
}
