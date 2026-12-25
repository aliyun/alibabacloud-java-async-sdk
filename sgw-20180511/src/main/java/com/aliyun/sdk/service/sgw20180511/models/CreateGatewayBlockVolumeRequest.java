// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link CreateGatewayBlockVolumeRequest} extends {@link RequestModel}
 *
 * <p>CreateGatewayBlockVolumeRequest</p>
 */
public class CreateGatewayBlockVolumeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CacheMode")
    private String cacheMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChapEnabled")
    private Boolean chapEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChapInPassword")
    private String chapInPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChapInUser")
    private String chapInUser;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChunkSize")
    private Integer chunkSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LocalFilePath")
    private String localFilePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssBucketName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ossBucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssBucketRegionId")
    private String ossBucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssBucketSsl")
    private Boolean ossBucketSsl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssEndpoint")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ossEndpoint;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Recovery")
    private Boolean recovery;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Size")
    private Long size;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VolumeProtocol")
    @com.aliyun.core.annotation.Validation(required = true)
    private String volumeProtocol;

    private CreateGatewayBlockVolumeRequest(Builder builder) {
        super(builder);
        this.cacheMode = builder.cacheMode;
        this.chapEnabled = builder.chapEnabled;
        this.chapInPassword = builder.chapInPassword;
        this.chapInUser = builder.chapInUser;
        this.chunkSize = builder.chunkSize;
        this.gatewayId = builder.gatewayId;
        this.localFilePath = builder.localFilePath;
        this.name = builder.name;
        this.ossBucketName = builder.ossBucketName;
        this.ossBucketRegionId = builder.ossBucketRegionId;
        this.ossBucketSsl = builder.ossBucketSsl;
        this.ossEndpoint = builder.ossEndpoint;
        this.recovery = builder.recovery;
        this.securityToken = builder.securityToken;
        this.size = builder.size;
        this.volumeProtocol = builder.volumeProtocol;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateGatewayBlockVolumeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cacheMode
     */
    public String getCacheMode() {
        return this.cacheMode;
    }

    /**
     * @return chapEnabled
     */
    public Boolean getChapEnabled() {
        return this.chapEnabled;
    }

    /**
     * @return chapInPassword
     */
    public String getChapInPassword() {
        return this.chapInPassword;
    }

    /**
     * @return chapInUser
     */
    public String getChapInUser() {
        return this.chapInUser;
    }

    /**
     * @return chunkSize
     */
    public Integer getChunkSize() {
        return this.chunkSize;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return localFilePath
     */
    public String getLocalFilePath() {
        return this.localFilePath;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return ossBucketName
     */
    public String getOssBucketName() {
        return this.ossBucketName;
    }

    /**
     * @return ossBucketRegionId
     */
    public String getOssBucketRegionId() {
        return this.ossBucketRegionId;
    }

    /**
     * @return ossBucketSsl
     */
    public Boolean getOssBucketSsl() {
        return this.ossBucketSsl;
    }

    /**
     * @return ossEndpoint
     */
    public String getOssEndpoint() {
        return this.ossEndpoint;
    }

    /**
     * @return recovery
     */
    public Boolean getRecovery() {
        return this.recovery;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    /**
     * @return volumeProtocol
     */
    public String getVolumeProtocol() {
        return this.volumeProtocol;
    }

    public static final class Builder extends Request.Builder<CreateGatewayBlockVolumeRequest, Builder> {
        private String cacheMode; 
        private Boolean chapEnabled; 
        private String chapInPassword; 
        private String chapInUser; 
        private Integer chunkSize; 
        private String gatewayId; 
        private String localFilePath; 
        private String name; 
        private String ossBucketName; 
        private String ossBucketRegionId; 
        private Boolean ossBucketSsl; 
        private String ossEndpoint; 
        private Boolean recovery; 
        private String securityToken; 
        private Long size; 
        private String volumeProtocol; 

        private Builder() {
            super();
        } 

        private Builder(CreateGatewayBlockVolumeRequest request) {
            super(request);
            this.cacheMode = request.cacheMode;
            this.chapEnabled = request.chapEnabled;
            this.chapInPassword = request.chapInPassword;
            this.chapInUser = request.chapInUser;
            this.chunkSize = request.chunkSize;
            this.gatewayId = request.gatewayId;
            this.localFilePath = request.localFilePath;
            this.name = request.name;
            this.ossBucketName = request.ossBucketName;
            this.ossBucketRegionId = request.ossBucketRegionId;
            this.ossBucketSsl = request.ossBucketSsl;
            this.ossEndpoint = request.ossEndpoint;
            this.recovery = request.recovery;
            this.securityToken = request.securityToken;
            this.size = request.size;
            this.volumeProtocol = request.volumeProtocol;
        } 

        /**
         * <p>The cache mode of the block volume. Default value: Cache. Valid values:</p>
         * <ul>
         * <li><p>Cache: cache mode.</p>
         * </li>
         * <li><p>WriteThrough: write-through mode.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter is required.</li>
         * <li>In cache mode, read and write operations preferentially access the local cache of the gateway. In write-through mode, read and write operations directly access the OSS bucket in the cloud. In most cases, the cache mode provides better read and write performance.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Cache</p>
         */
        public Builder cacheMode(String cacheMode) {
            this.putQueryParameter("CacheMode", cacheMode);
            this.cacheMode = cacheMode;
            return this;
        }

        /**
         * <p>Specifies whether to enable Challenge-Handshake Authentication Protocol (CHAP) authentication for iSCSI access to the block volume. Currently, only CHAP inbound authentication is supported.</p>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder chapEnabled(Boolean chapEnabled) {
            this.putQueryParameter("ChapEnabled", chapEnabled);
            this.chapEnabled = chapEnabled;
            return this;
        }

        /**
         * <p>The password for inbound authentication when CHAP authentication is enabled for iSCSI access to the block volume. The password must be 12 to 16 characters in length, and can contain letters, digits, and the following special characters: !, @, #, $, %, ^, &amp;, and *.</p>
         * <blockquote>
         * <p>This parameter does not take effect if CHAP authentication is disabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>chapInPassword</p>
         */
        public Builder chapInPassword(String chapInPassword) {
            this.putQueryParameter("ChapInPassword", chapInPassword);
            this.chapInPassword = chapInPassword;
            return this;
        }

        /**
         * <p>The username for inbound authentication when CHAP authentication is enabled for iSCSI access to the block volume. The username must be 1 to 32 characters in length, and can contain letters and digits.</p>
         * <blockquote>
         * <p>This parameter does not take effect if CHAP authentication is disabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>chapInUser</p>
         */
        public Builder chapInUser(String chapInUser) {
            this.putQueryParameter("ChapInUser", chapInUser);
            this.chapInUser = chapInUser;
            return this;
        }

        /**
         * <p>The storage allocation unit of the block volume. This is the minimum allocation unit of the block volume. For optimal storage efficiency, we recommend that you set this parameter to the same value as the storage allocation unit of your application. Unit: bytes. Valid values:</p>
         * <ul>
         * <li><p>8192</p>
         * </li>
         * <li><p>16384</p>
         * </li>
         * <li><p>32768</p>
         * </li>
         * <li><p>65536</p>
         * </li>
         * <li><p>131072</p>
         * </li>
         * </ul>
         * <p>Default value: 32768.</p>
         * <blockquote>
         * <p>This parameter does not take effect if recovery is enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>32768</p>
         */
        public Builder chunkSize(Integer chunkSize) {
            this.putQueryParameter("ChunkSize", chunkSize);
            this.chunkSize = chunkSize;
            return this;
        }

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000dt67z4ijngqvh1***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The internal device name of the cache disk used by the block volume. You can obtain the name by calling the DescribeGatewayCaches operation.</p>
         * <blockquote>
         * <ul>
         * <li>If CacheMode is set to Cache, LocalFilePath is required.</li>
         * <li>If CacheMode is set to WriteThrough, this parameter does not take effect.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>/dev/vdb</p>
         */
        public Builder localFilePath(String localFilePath) {
            this.putQueryParameter("LocalFilePath", localFilePath);
            this.localFilePath = localFilePath;
            return this;
        }

        /**
         * <p>The name of the block volume. The name must be 1 to 32 characters in length, and can contain lowercase letters and digits. It must start with a lowercase letter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The name of the OSS bucket that corresponds to the block volume.</p>
         * <blockquote>
         * <p>Block volumes do not support OSS buckets with the back-to-origin feature.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bucketName</p>
         */
        public Builder ossBucketName(String ossBucketName) {
            this.putQueryParameter("OssBucketName", ossBucketName);
            this.ossBucketName = ossBucketName;
            return this;
        }

        /**
         * <p>The ID of the region where the OSS bucket that corresponds to the block volume is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder ossBucketRegionId(String ossBucketRegionId) {
            this.putQueryParameter("OssBucketRegionId", ossBucketRegionId);
            this.ossBucketRegionId = ossBucketRegionId;
            return this;
        }

        /**
         * <p>Specifies whether to enable SSL access to the OSS bucket for the block volume.</p>
         * <p>Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder ossBucketSsl(Boolean ossBucketSsl) {
            this.putQueryParameter("OssBucketSsl", ossBucketSsl);
            this.ossBucketSsl = ossBucketSsl;
            return this;
        }

        /**
         * <p>The endpoint of the region where the OSS bucket that corresponds to the block volume is located.</p>
         * <blockquote>
         * <p>Endpoints are classified into internal endpoints and public endpoints. If the OSS bucket and the gateway are in the same region, we recommend that you use an internal endpoint, such as oss-cn-shanghai-internal.aliyuncs.com.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-shanghai-internal.aliyuncs.com</p>
         */
        public Builder ossEndpoint(String ossEndpoint) {
            this.putQueryParameter("OssEndpoint", ossEndpoint);
            this.ossEndpoint = ossEndpoint;
            return this;
        }

        /**
         * <p>Specifies whether to enable recovery for the block volume. If recovery is enabled and the OSS bucket was previously used as cloud storage for a block volume, the gateway attempts to use the metadata set in the bucket to recover the block volume.</p>
         * <p>Default value: false. A new block volume is created by using the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recovery(Boolean recovery) {
            this.putQueryParameter("Recovery", recovery);
            this.recovery = recovery;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The capacity of the block volume. Unit: GB. Valid values:</p>
         * <p>1 to 262144.</p>
         * <p>Default value: 100.</p>
         * <blockquote>
         * <p>This parameter does not take effect if recovery is enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder size(Long size) {
            this.putQueryParameter("Size", size);
            this.size = size;
            return this;
        }

        /**
         * <p>The protocol of the block volume. Valid value: iSCSI.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>iSCSI</p>
         */
        public Builder volumeProtocol(String volumeProtocol) {
            this.putQueryParameter("VolumeProtocol", volumeProtocol);
            this.volumeProtocol = volumeProtocol;
            return this;
        }

        @Override
        public CreateGatewayBlockVolumeRequest build() {
            return new CreateGatewayBlockVolumeRequest(this);
        } 

    } 

}
