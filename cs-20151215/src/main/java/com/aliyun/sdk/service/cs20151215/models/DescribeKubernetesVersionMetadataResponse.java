// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link DescribeKubernetesVersionMetadataResponse} extends {@link TeaModel}
 *
 * <p>DescribeKubernetesVersionMetadataResponse</p>
 */
public class DescribeKubernetesVersionMetadataResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private java.util.List<DescribeKubernetesVersionMetadataResponseBody> body;

    private DescribeKubernetesVersionMetadataResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static DescribeKubernetesVersionMetadataResponse create() {
        return new BuilderImpl().build();
    }

@Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }

    /**
     * @return headers
     */
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    /**
     * @return statusCode
     */
    public Integer getStatusCode() {
        return this.statusCode;
    }

    /**
     * @return body
     */
    public java.util.List<DescribeKubernetesVersionMetadataResponseBody> getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<DescribeKubernetesVersionMetadataResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(java.util.List<DescribeKubernetesVersionMetadataResponseBody> body);

        @Override
        DescribeKubernetesVersionMetadataResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<DescribeKubernetesVersionMetadataResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private java.util.List<DescribeKubernetesVersionMetadataResponseBody> body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(DescribeKubernetesVersionMetadataResponse response) {
            super(response);
            this.headers = response.headers;
            this.statusCode = response.statusCode;
            this.body = response.body;
        } 

        /**
         * headers.
         */
        @Override
        public Builder headers(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        /**
         * statusCode.
         */
        @Override
        public Builder statusCode(Integer statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        /**
         * body.
         */
        @Override
        public Builder body(java.util.List<DescribeKubernetesVersionMetadataResponseBody> body) {
            this.body = body;
            return this;
        }

        @Override
        public DescribeKubernetesVersionMetadataResponse build() {
            return new DescribeKubernetesVersionMetadataResponse(this);
        } 

    } 

    /**
     * 
     * {@link DescribeKubernetesVersionMetadataResponse} extends {@link TeaModel}
     *
     * <p>DescribeKubernetesVersionMetadataResponse</p>
     */
    public static class Images extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("architecture")
        private String architecture;

        @com.aliyun.core.annotation.NameInMap("image_category")
        private String imageCategory;

        @com.aliyun.core.annotation.NameInMap("image_id")
        private String imageId;

        @com.aliyun.core.annotation.NameInMap("image_name")
        private String imageName;

        @com.aliyun.core.annotation.NameInMap("image_type")
        private String imageType;

        @com.aliyun.core.annotation.NameInMap("os_type")
        private String osType;

        @com.aliyun.core.annotation.NameInMap("os_version")
        private String osVersion;

        @com.aliyun.core.annotation.NameInMap("platform")
        private String platform;

        private Images(Builder builder) {
            this.architecture = builder.architecture;
            this.imageCategory = builder.imageCategory;
            this.imageId = builder.imageId;
            this.imageName = builder.imageName;
            this.imageType = builder.imageType;
            this.osType = builder.osType;
            this.osVersion = builder.osVersion;
            this.platform = builder.platform;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Images create() {
            return builder().build();
        }

        /**
         * @return architecture
         */
        public String getArchitecture() {
            return this.architecture;
        }

        /**
         * @return imageCategory
         */
        public String getImageCategory() {
            return this.imageCategory;
        }

        /**
         * @return imageId
         */
        public String getImageId() {
            return this.imageId;
        }

        /**
         * @return imageName
         */
        public String getImageName() {
            return this.imageName;
        }

        /**
         * @return imageType
         */
        public String getImageType() {
            return this.imageType;
        }

        /**
         * @return osType
         */
        public String getOsType() {
            return this.osType;
        }

        /**
         * @return osVersion
         */
        public String getOsVersion() {
            return this.osVersion;
        }

        /**
         * @return platform
         */
        public String getPlatform() {
            return this.platform;
        }

        public static final class Builder {
            private String architecture; 
            private String imageCategory; 
            private String imageId; 
            private String imageName; 
            private String imageType; 
            private String osType; 
            private String osVersion; 
            private String platform; 

            private Builder() {
            } 

            private Builder(Images model) {
                this.architecture = model.architecture;
                this.imageCategory = model.imageCategory;
                this.imageId = model.imageId;
                this.imageName = model.imageName;
                this.imageType = model.imageType;
                this.osType = model.osType;
                this.osVersion = model.osVersion;
                this.platform = model.platform;
            } 

            /**
             * <p>The image architecture.</p>
             * 
             * <strong>example:</strong>
             * <p>x86_64</p>
             */
            public Builder architecture(String architecture) {
                this.architecture = architecture;
                return this;
            }

            /**
             * <p>The image category. Valid values:</p>
             * <ul>
             * <li><code>system</code>: Public images.</li>
             * <li><code>self</code>: Custom images.</li>
             * <li><code>others</code>: Shared images.</li>
             * <li><code>marketplace</code>: Alibaba Cloud Marketplace images.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>system</p>
             */
            public Builder imageCategory(String imageCategory) {
                this.imageCategory = imageCategory;
                return this;
            }

            /**
             * <p>The image ID.</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun_3_x64_20G_alibase_20241218.vhd</p>
             */
            public Builder imageId(String imageId) {
                this.imageId = imageId;
                return this;
            }

            /**
             * <p>The image name.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Linux 3.2104</p>
             */
            public Builder imageName(String imageName) {
                this.imageName = imageName;
                return this;
            }

            /**
             * <p>The operating system distribution type. We recommend that you use this field to specify the node operating system. Valid values:</p>
             * <ul>
             * <li><code>CentOS</code></li>
             * <li><code>AliyunLinux</code></li>
             * <li><code>AliyunLinux Qboot</code></li>
             * <li><code>AliyunLinuxUEFI</code></li>
             * <li><code>AliyunLinux3</code></li>
             * <li><code>Windows</code></li>
             * <li><code>WindowsCore</code></li>
             * <li><code>AliyunLinux3Arm64</code></li>
             * <li><code>ContainerOS</code></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AliyunLinux3</p>
             */
            public Builder imageType(String imageType) {
                this.imageType = imageType;
                return this;
            }

            /**
             * <p>The operating system type. Valid values:</p>
             * <ul>
             * <li><code>Windows</code></li>
             * <li><code>Linux</code></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Linux</p>
             */
            public Builder osType(String osType) {
                this.osType = osType;
                return this;
            }

            /**
             * <p>The image version.</p>
             * 
             * <strong>example:</strong>
             * <p>3.2104</p>
             */
            public Builder osVersion(String osVersion) {
                this.osVersion = osVersion;
                return this;
            }

            /**
             * <p>The operating system platform. Valid values:</p>
             * <ul>
             * <li><code>AliyunLinux</code></li>
             * <li><code>CentOS</code></li>
             * <li><code>Windows</code></li>
             * <li><code>WindowsCore</code></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AliyunLinux</p>
             */
            public Builder platform(String platform) {
                this.platform = platform;
                return this;
            }

            public Images build() {
                return new Images(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKubernetesVersionMetadataResponse} extends {@link TeaModel}
     *
     * <p>DescribeKubernetesVersionMetadataResponse</p>
     */
    public static class DescribeKubernetesVersionMetadataResponseBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("capabilities")
        private java.util.Map<String, ?> capabilities;

        @com.aliyun.core.annotation.NameInMap("creatable")
        private Boolean creatable;

        @com.aliyun.core.annotation.NameInMap("expiration_date")
        private String expirationDate;

        @com.aliyun.core.annotation.NameInMap("extended_expiration_date")
        private String extendedExpirationDate;

        @com.aliyun.core.annotation.NameInMap("images")
        private java.util.List<Images> images;

        @com.aliyun.core.annotation.NameInMap("meta_data")
        private java.util.Map<String, ?> metaData;

        @com.aliyun.core.annotation.NameInMap("release_date")
        private String releaseDate;

        @com.aliyun.core.annotation.NameInMap("runtimes")
        private java.util.List<Runtime> runtimes;

        @com.aliyun.core.annotation.NameInMap("support_policy")
        private String supportPolicy;

        @com.aliyun.core.annotation.NameInMap("upgradable_versions")
        private java.util.List<String> upgradableVersions;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private DescribeKubernetesVersionMetadataResponseBody(Builder builder) {
            this.capabilities = builder.capabilities;
            this.creatable = builder.creatable;
            this.expirationDate = builder.expirationDate;
            this.extendedExpirationDate = builder.extendedExpirationDate;
            this.images = builder.images;
            this.metaData = builder.metaData;
            this.releaseDate = builder.releaseDate;
            this.runtimes = builder.runtimes;
            this.supportPolicy = builder.supportPolicy;
            this.upgradableVersions = builder.upgradableVersions;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DescribeKubernetesVersionMetadataResponseBody create() {
            return builder().build();
        }

        /**
         * @return capabilities
         */
        public java.util.Map<String, ?> getCapabilities() {
            return this.capabilities;
        }

        /**
         * @return creatable
         */
        public Boolean getCreatable() {
            return this.creatable;
        }

        /**
         * @return expirationDate
         */
        public String getExpirationDate() {
            return this.expirationDate;
        }

        /**
         * @return extendedExpirationDate
         */
        public String getExtendedExpirationDate() {
            return this.extendedExpirationDate;
        }

        /**
         * @return images
         */
        public java.util.List<Images> getImages() {
            return this.images;
        }

        /**
         * @return metaData
         */
        public java.util.Map<String, ?> getMetaData() {
            return this.metaData;
        }

        /**
         * @return releaseDate
         */
        public String getReleaseDate() {
            return this.releaseDate;
        }

        /**
         * @return runtimes
         */
        public java.util.List<Runtime> getRuntimes() {
            return this.runtimes;
        }

        /**
         * @return supportPolicy
         */
        public String getSupportPolicy() {
            return this.supportPolicy;
        }

        /**
         * @return upgradableVersions
         */
        public java.util.List<String> getUpgradableVersions() {
            return this.upgradableVersions;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private java.util.Map<String, ?> capabilities; 
            private Boolean creatable; 
            private String expirationDate; 
            private String extendedExpirationDate; 
            private java.util.List<Images> images; 
            private java.util.Map<String, ?> metaData; 
            private String releaseDate; 
            private java.util.List<Runtime> runtimes; 
            private String supportPolicy; 
            private java.util.List<String> upgradableVersions; 
            private String version; 

            private Builder() {
            } 

            private Builder(DescribeKubernetesVersionMetadataResponseBody model) {
                this.capabilities = model.capabilities;
                this.creatable = model.creatable;
                this.expirationDate = model.expirationDate;
                this.extendedExpirationDate = model.extendedExpirationDate;
                this.images = model.images;
                this.metaData = model.metaData;
                this.releaseDate = model.releaseDate;
                this.runtimes = model.runtimes;
                this.supportPolicy = model.supportPolicy;
                this.upgradableVersions = model.upgradableVersions;
                this.version = model.version;
            } 

            /**
             * <p>The features of the Kubernetes version.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *       &quot;AnyAZ&quot;: true,
             *       &quot;ChargeType&quot;: &quot;PostPaid&quot;
             * }</p>
             */
            public Builder capabilities(java.util.Map<String, ?> capabilities) {
                this.capabilities = capabilities;
                return this;
            }

            /**
             * <p>Indicates whether the Kubernetes version can be used to create clusters.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder creatable(Boolean creatable) {
                this.creatable = creatable;
                return this;
            }

            /**
             * <p>The expiration time of the Kubernetes version, in ISO 8601 format with time zone information.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-30T00:00:00Z</p>
             */
            public Builder expirationDate(String expirationDate) {
                this.expirationDate = expirationDate;
                return this;
            }

            /**
             * <p>The expiration time of the extended support for the Kubernetes version, in ISO 8601 UTC format, such as 2026-04-30T00:00:00Z. An empty value indicates that extended support is not provided for this version.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-30T00:00:00Z</p>
             */
            public Builder extendedExpirationDate(String extendedExpirationDate) {
                this.extendedExpirationDate = extendedExpirationDate;
                return this;
            }

            /**
             * <p>The list of system images.</p>
             */
            public Builder images(java.util.List<Images> images) {
                this.images = images;
                return this;
            }

            /**
             * <p>The metadata of the Kubernetes version.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *       &quot;KubernetesVersion&quot;: &quot;1.31.1-aliyun.1&quot;,
             *       &quot;SubClass&quot;: &quot;default&quot;,
             *       &quot;ServiceCIDR&quot;: &quot;&quot;
             * }</p>
             */
            public Builder metaData(java.util.Map<String, ?> metaData) {
                this.metaData = metaData;
                return this;
            }

            /**
             * <p>The release time of the Kubernetes version, in ISO 8601 format with time zone information.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-01-30T00:00:00Z</p>
             */
            public Builder releaseDate(String releaseDate) {
                this.releaseDate = releaseDate;
                return this;
            }

            /**
             * <p>The container runtime configurations.</p>
             */
            public Builder runtimes(java.util.List<Runtime> runtimes) {
                this.runtimes = runtimes;
                return this;
            }

            /**
             * <p>The support policy required to obtain this patch version. The value is case-sensitive. Valid values:</p>
             * <ul>
             * <li>Standard: Standard patch version.</li>
             * <li>Extended: Patch version exclusive to the extended support period, which includes backported CVE and critical bug fixes. Only clusters with extended support enabled can be upgraded to this version.</li>
             * </ul>
             * <p>This field always has a value. It shares the same name and value range as the support_policy of the cluster. You can directly compare the policy enabled for the cluster with the policy required for this version.</p>
             * 
             * <strong>example:</strong>
             * <p>Extended</p>
             */
            public Builder supportPolicy(String supportPolicy) {
                this.supportPolicy = supportPolicy;
                return this;
            }

            /**
             * <p>The list of upgradable versions.</p>
             */
            public Builder upgradableVersions(java.util.List<String> upgradableVersions) {
                this.upgradableVersions = upgradableVersions;
                return this;
            }

            /**
             * <p>The Kubernetes version released by ACK. For more information about versions, see <a href="https://help.aliyun.com/document_detail/185269.html">Kubernetes version release overview</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>1.31.1-aliyun.1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public DescribeKubernetesVersionMetadataResponseBody build() {
                return new DescribeKubernetesVersionMetadataResponseBody(this);
            } 

        } 

    }
}
