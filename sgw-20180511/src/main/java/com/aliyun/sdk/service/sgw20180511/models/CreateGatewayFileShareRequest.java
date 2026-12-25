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
 * {@link CreateGatewayFileShareRequest} extends {@link RequestModel}
 *
 * <p>CreateGatewayFileShareRequest</p>
 */
public class CreateGatewayFileShareRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessBasedEnumeration")
    private Boolean accessBasedEnumeration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackendLimit")
    private Integer backendLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindIPAddr")
    private String bindIPAddr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Browsable")
    private Boolean browsable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketInfos")
    private java.util.List<BucketInfos> bucketInfos;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketStub")
    private Boolean bucketStub;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BypassCacheRead")
    private Boolean bypassCacheRead;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CacheMode")
    private String cacheMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientSideCmk")
    private String clientSideCmk;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientSideEncryption")
    private Boolean clientSideEncryption;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DirectIO")
    private Boolean directIO;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DownloadLimit")
    private Integer downloadLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FastReclaim")
    private Boolean fastReclaim;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FrontendLimit")
    private Integer frontendLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IgnoreDelete")
    private Boolean ignoreDelete;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InPlace")
    private Boolean inPlace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KmsRotatePeriod")
    private Long kmsRotatePeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LagPeriod")
    private Long lagPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LocalFilePath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String localFilePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NfsV4Optimization")
    private Boolean nfsV4Optimization;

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
    @com.aliyun.core.annotation.NameInMap("PartialSyncPaths")
    private String partialSyncPaths;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PathPrefix")
    private String pathPrefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PollingInterval")
    private Integer pollingInterval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadOnlyClientList")
    private String readOnlyClientList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadOnlyUserList")
    private String readOnlyUserList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadWriteClientList")
    private String readWriteClientList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadWriteUserList")
    private String readWriteUserList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemoteSync")
    private Boolean remoteSync;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemoteSyncDownload")
    private Boolean remoteSyncDownload;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerSideAlgorithm")
    private String serverSideAlgorithm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerSideCmk")
    private String serverSideCmk;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerSideEncryption")
    private Boolean serverSideEncryption;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShareProtocol")
    @com.aliyun.core.annotation.Validation(required = true)
    private String shareProtocol;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Squash")
    private String squash;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SupportArchive")
    private Boolean supportArchive;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TransferAcceleration")
    private Boolean transferAcceleration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WindowsAcl")
    private Boolean windowsAcl;

    private CreateGatewayFileShareRequest(Builder builder) {
        super(builder);
        this.accessBasedEnumeration = builder.accessBasedEnumeration;
        this.backendLimit = builder.backendLimit;
        this.bindIPAddr = builder.bindIPAddr;
        this.browsable = builder.browsable;
        this.bucketInfos = builder.bucketInfos;
        this.bucketStub = builder.bucketStub;
        this.bypassCacheRead = builder.bypassCacheRead;
        this.cacheMode = builder.cacheMode;
        this.clientSideCmk = builder.clientSideCmk;
        this.clientSideEncryption = builder.clientSideEncryption;
        this.directIO = builder.directIO;
        this.downloadLimit = builder.downloadLimit;
        this.fastReclaim = builder.fastReclaim;
        this.frontendLimit = builder.frontendLimit;
        this.gatewayId = builder.gatewayId;
        this.ignoreDelete = builder.ignoreDelete;
        this.inPlace = builder.inPlace;
        this.kmsRotatePeriod = builder.kmsRotatePeriod;
        this.lagPeriod = builder.lagPeriod;
        this.localFilePath = builder.localFilePath;
        this.name = builder.name;
        this.nfsV4Optimization = builder.nfsV4Optimization;
        this.ossBucketName = builder.ossBucketName;
        this.ossBucketRegionId = builder.ossBucketRegionId;
        this.ossBucketSsl = builder.ossBucketSsl;
        this.ossEndpoint = builder.ossEndpoint;
        this.partialSyncPaths = builder.partialSyncPaths;
        this.pathPrefix = builder.pathPrefix;
        this.pollingInterval = builder.pollingInterval;
        this.readOnlyClientList = builder.readOnlyClientList;
        this.readOnlyUserList = builder.readOnlyUserList;
        this.readWriteClientList = builder.readWriteClientList;
        this.readWriteUserList = builder.readWriteUserList;
        this.remoteSync = builder.remoteSync;
        this.remoteSyncDownload = builder.remoteSyncDownload;
        this.securityToken = builder.securityToken;
        this.serverSideAlgorithm = builder.serverSideAlgorithm;
        this.serverSideCmk = builder.serverSideCmk;
        this.serverSideEncryption = builder.serverSideEncryption;
        this.shareProtocol = builder.shareProtocol;
        this.squash = builder.squash;
        this.supportArchive = builder.supportArchive;
        this.transferAcceleration = builder.transferAcceleration;
        this.windowsAcl = builder.windowsAcl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateGatewayFileShareRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessBasedEnumeration
     */
    public Boolean getAccessBasedEnumeration() {
        return this.accessBasedEnumeration;
    }

    /**
     * @return backendLimit
     */
    public Integer getBackendLimit() {
        return this.backendLimit;
    }

    /**
     * @return bindIPAddr
     */
    public String getBindIPAddr() {
        return this.bindIPAddr;
    }

    /**
     * @return browsable
     */
    public Boolean getBrowsable() {
        return this.browsable;
    }

    /**
     * @return bucketInfos
     */
    public java.util.List<BucketInfos> getBucketInfos() {
        return this.bucketInfos;
    }

    /**
     * @return bucketStub
     */
    public Boolean getBucketStub() {
        return this.bucketStub;
    }

    /**
     * @return bypassCacheRead
     */
    public Boolean getBypassCacheRead() {
        return this.bypassCacheRead;
    }

    /**
     * @return cacheMode
     */
    public String getCacheMode() {
        return this.cacheMode;
    }

    /**
     * @return clientSideCmk
     */
    public String getClientSideCmk() {
        return this.clientSideCmk;
    }

    /**
     * @return clientSideEncryption
     */
    public Boolean getClientSideEncryption() {
        return this.clientSideEncryption;
    }

    /**
     * @return directIO
     */
    public Boolean getDirectIO() {
        return this.directIO;
    }

    /**
     * @return downloadLimit
     */
    public Integer getDownloadLimit() {
        return this.downloadLimit;
    }

    /**
     * @return fastReclaim
     */
    public Boolean getFastReclaim() {
        return this.fastReclaim;
    }

    /**
     * @return frontendLimit
     */
    public Integer getFrontendLimit() {
        return this.frontendLimit;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return ignoreDelete
     */
    public Boolean getIgnoreDelete() {
        return this.ignoreDelete;
    }

    /**
     * @return inPlace
     */
    public Boolean getInPlace() {
        return this.inPlace;
    }

    /**
     * @return kmsRotatePeriod
     */
    public Long getKmsRotatePeriod() {
        return this.kmsRotatePeriod;
    }

    /**
     * @return lagPeriod
     */
    public Long getLagPeriod() {
        return this.lagPeriod;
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
     * @return nfsV4Optimization
     */
    public Boolean getNfsV4Optimization() {
        return this.nfsV4Optimization;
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
     * @return partialSyncPaths
     */
    public String getPartialSyncPaths() {
        return this.partialSyncPaths;
    }

    /**
     * @return pathPrefix
     */
    public String getPathPrefix() {
        return this.pathPrefix;
    }

    /**
     * @return pollingInterval
     */
    public Integer getPollingInterval() {
        return this.pollingInterval;
    }

    /**
     * @return readOnlyClientList
     */
    public String getReadOnlyClientList() {
        return this.readOnlyClientList;
    }

    /**
     * @return readOnlyUserList
     */
    public String getReadOnlyUserList() {
        return this.readOnlyUserList;
    }

    /**
     * @return readWriteClientList
     */
    public String getReadWriteClientList() {
        return this.readWriteClientList;
    }

    /**
     * @return readWriteUserList
     */
    public String getReadWriteUserList() {
        return this.readWriteUserList;
    }

    /**
     * @return remoteSync
     */
    public Boolean getRemoteSync() {
        return this.remoteSync;
    }

    /**
     * @return remoteSyncDownload
     */
    public Boolean getRemoteSyncDownload() {
        return this.remoteSyncDownload;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return serverSideAlgorithm
     */
    public String getServerSideAlgorithm() {
        return this.serverSideAlgorithm;
    }

    /**
     * @return serverSideCmk
     */
    public String getServerSideCmk() {
        return this.serverSideCmk;
    }

    /**
     * @return serverSideEncryption
     */
    public Boolean getServerSideEncryption() {
        return this.serverSideEncryption;
    }

    /**
     * @return shareProtocol
     */
    public String getShareProtocol() {
        return this.shareProtocol;
    }

    /**
     * @return squash
     */
    public String getSquash() {
        return this.squash;
    }

    /**
     * @return supportArchive
     */
    public Boolean getSupportArchive() {
        return this.supportArchive;
    }

    /**
     * @return transferAcceleration
     */
    public Boolean getTransferAcceleration() {
        return this.transferAcceleration;
    }

    /**
     * @return windowsAcl
     */
    public Boolean getWindowsAcl() {
        return this.windowsAcl;
    }

    public static final class Builder extends Request.Builder<CreateGatewayFileShareRequest, Builder> {
        private Boolean accessBasedEnumeration; 
        private Integer backendLimit; 
        private String bindIPAddr; 
        private Boolean browsable; 
        private java.util.List<BucketInfos> bucketInfos; 
        private Boolean bucketStub; 
        private Boolean bypassCacheRead; 
        private String cacheMode; 
        private String clientSideCmk; 
        private Boolean clientSideEncryption; 
        private Boolean directIO; 
        private Integer downloadLimit; 
        private Boolean fastReclaim; 
        private Integer frontendLimit; 
        private String gatewayId; 
        private Boolean ignoreDelete; 
        private Boolean inPlace; 
        private Long kmsRotatePeriod; 
        private Long lagPeriod; 
        private String localFilePath; 
        private String name; 
        private Boolean nfsV4Optimization; 
        private String ossBucketName; 
        private String ossBucketRegionId; 
        private Boolean ossBucketSsl; 
        private String ossEndpoint; 
        private String partialSyncPaths; 
        private String pathPrefix; 
        private Integer pollingInterval; 
        private String readOnlyClientList; 
        private String readOnlyUserList; 
        private String readWriteClientList; 
        private String readWriteUserList; 
        private Boolean remoteSync; 
        private Boolean remoteSyncDownload; 
        private String securityToken; 
        private String serverSideAlgorithm; 
        private String serverSideCmk; 
        private Boolean serverSideEncryption; 
        private String shareProtocol; 
        private String squash; 
        private Boolean supportArchive; 
        private Boolean transferAcceleration; 
        private Boolean windowsAcl; 

        private Builder() {
            super();
        } 

        private Builder(CreateGatewayFileShareRequest request) {
            super(request);
            this.accessBasedEnumeration = request.accessBasedEnumeration;
            this.backendLimit = request.backendLimit;
            this.bindIPAddr = request.bindIPAddr;
            this.browsable = request.browsable;
            this.bucketInfos = request.bucketInfos;
            this.bucketStub = request.bucketStub;
            this.bypassCacheRead = request.bypassCacheRead;
            this.cacheMode = request.cacheMode;
            this.clientSideCmk = request.clientSideCmk;
            this.clientSideEncryption = request.clientSideEncryption;
            this.directIO = request.directIO;
            this.downloadLimit = request.downloadLimit;
            this.fastReclaim = request.fastReclaim;
            this.frontendLimit = request.frontendLimit;
            this.gatewayId = request.gatewayId;
            this.ignoreDelete = request.ignoreDelete;
            this.inPlace = request.inPlace;
            this.kmsRotatePeriod = request.kmsRotatePeriod;
            this.lagPeriod = request.lagPeriod;
            this.localFilePath = request.localFilePath;
            this.name = request.name;
            this.nfsV4Optimization = request.nfsV4Optimization;
            this.ossBucketName = request.ossBucketName;
            this.ossBucketRegionId = request.ossBucketRegionId;
            this.ossBucketSsl = request.ossBucketSsl;
            this.ossEndpoint = request.ossEndpoint;
            this.partialSyncPaths = request.partialSyncPaths;
            this.pathPrefix = request.pathPrefix;
            this.pollingInterval = request.pollingInterval;
            this.readOnlyClientList = request.readOnlyClientList;
            this.readOnlyUserList = request.readOnlyUserList;
            this.readWriteClientList = request.readWriteClientList;
            this.readWriteUserList = request.readWriteUserList;
            this.remoteSync = request.remoteSync;
            this.remoteSyncDownload = request.remoteSyncDownload;
            this.securityToken = request.securityToken;
            this.serverSideAlgorithm = request.serverSideAlgorithm;
            this.serverSideCmk = request.serverSideCmk;
            this.serverSideEncryption = request.serverSideEncryption;
            this.shareProtocol = request.shareProtocol;
            this.squash = request.squash;
            this.supportArchive = request.supportArchive;
            this.transferAcceleration = request.transferAcceleration;
            this.windowsAcl = request.windowsAcl;
        } 

        /**
         * <p>Specifies whether Windows access-based enumeration (ABE) is enabled for the file share over the SMB protocol. This feature takes effect only when the WindowsAcl parameter is set to true. Valid values:</p>
         * <ul>
         * <li>false (default): no</li>
         * <li>true: yes</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is supported by gateways of version 1.0.45 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder accessBasedEnumeration(Boolean accessBasedEnumeration) {
            this.putQueryParameter("AccessBasedEnumeration", accessBasedEnumeration);
            this.accessBasedEnumeration = accessBasedEnumeration;
            return this;
        }

        /**
         * <p>The maximum upload speed of the file share. Unit: MB/s. Valid values: 0 to 1280. Default value: 0, which indicates no limit.</p>
         * <blockquote>
         * <p>If the maximum write speed is limited, the maximum upload speed cannot be less than the maximum write speed.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder backendLimit(Integer backendLimit) {
            this.putQueryParameter("BackendLimit", backendLimit);
            this.backendLimit = backendLimit;
            return this;
        }

        /**
         * <p>The virtual mount IP address bound to the share. This parameter is used only for high-availability gateways.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.0.10</p>
         */
        public Builder bindIPAddr(String bindIPAddr) {
            this.putQueryParameter("BindIPAddr", bindIPAddr);
            this.bindIPAddr = bindIPAddr;
            return this;
        }

        /**
         * <p>Specifies whether the file share is browsable over the SMB protocol, which means whether it can be discovered in Network Neighborhood. Valid values:</p>
         * <ul>
         * <li><p>true (default): yes</p>
         * </li>
         * <li><p>false: no</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter is invalid for the NFS protocol.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder browsable(Boolean browsable) {
            this.putQueryParameter("Browsable", browsable);
            this.browsable = browsable;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         */
        public Builder bucketInfos(java.util.List<BucketInfos> bucketInfos) {
            String bucketInfosShrink = shrink(bucketInfos, "BucketInfos", "json");
            this.putQueryParameter("BucketInfos", bucketInfosShrink);
            this.bucketInfos = bucketInfos;
            return this;
        }

        /**
         * <p>Specifies whether to enable multi-bucket aggregation. A value of false indicates that multi-bucket aggregation is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder bucketStub(Boolean bucketStub) {
            this.putQueryParameter("BucketStub", bucketStub);
            this.bucketStub = bucketStub;
            return this;
        }

        /**
         * <p>Specifies whether to read data directly from OSS. Valid values:</p>
         * <ul>
         * <li><p>true: yes</p>
         * </li>
         * <li><p>false (default): no</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder bypassCacheRead(Boolean bypassCacheRead) {
            this.putQueryParameter("BypassCacheRead", bypassCacheRead);
            this.bypassCacheRead = bypassCacheRead;
            return this;
        }

        /**
         * <p>The cache mode of the file share. Valid values:</p>
         * <ul>
         * <li><p>Cache: cache mode</p>
         * </li>
         * <li><p>Sync: replication mode</p>
         * </li>
         * </ul>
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
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxxx</p>
         */
        public Builder clientSideCmk(String clientSideCmk) {
            this.putQueryParameter("ClientSideCmk", clientSideCmk);
            this.clientSideCmk = clientSideCmk;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder clientSideEncryption(Boolean clientSideEncryption) {
            this.putQueryParameter("ClientSideEncryption", clientSideEncryption);
            this.clientSideEncryption = clientSideEncryption;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder directIO(Boolean directIO) {
            this.putQueryParameter("DirectIO", directIO);
            this.directIO = directIO;
            return this;
        }

        /**
         * <p>The maximum download speed of the file share. Unit: MB/s. Valid values: 0 to 1280. A value of 0 indicates no limit.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter can be configured only in replication mode when file data download is enabled. - This parameter takes effect only when reverse synchronization is enabled for the file share or the file share is added to an express synchronization group. - This parameter is supported by gateways of version 1.3.0 or later.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder downloadLimit(Integer downloadLimit) {
            this.putQueryParameter("DownloadLimit", downloadLimit);
            this.downloadLimit = downloadLimit;
            return this;
        }

        /**
         * <p>Specifies whether upload optimization is enabled for the file share. This feature is suitable for scenarios where data is used for pure backup to the cloud. Valid values:</p>
         * <ul>
         * <li>false (default): no</li>
         * <li>true: yes</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is supported by gateways of version 1.0.39 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder fastReclaim(Boolean fastReclaim) {
            this.putQueryParameter("FastReclaim", fastReclaim);
            this.fastReclaim = fastReclaim;
            return this;
        }

        /**
         * <p>The maximum write speed of the file share. Unit: MB/s. Valid values: 0 to 1280. Default value: 0, which indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder frontendLimit(Integer frontendLimit) {
            this.putQueryParameter("FrontendLimit", frontendLimit);
            this.frontendLimit = frontendLimit;
            return this;
        }

        /**
         * <p>The gateway ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwbvq***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>Specifies whether delete operations are ignored for the file share. If this feature is enabled, deleting a file on the gateway does not delete the corresponding file in OSS. Valid values:</p>
         * <ul>
         * <li>false (default): no</li>
         * <li>true: yes</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is supported by gateways of version 1.0.40 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder ignoreDelete(Boolean ignoreDelete) {
            this.putQueryParameter("IgnoreDelete", ignoreDelete);
            this.ignoreDelete = ignoreDelete;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated. Do not set this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder inPlace(Boolean inPlace) {
            this.putQueryParameter("InPlace", inPlace);
            this.inPlace = inPlace;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder kmsRotatePeriod(Long kmsRotatePeriod) {
            this.putQueryParameter("KmsRotatePeriod", kmsRotatePeriod);
            this.kmsRotatePeriod = kmsRotatePeriod;
            return this;
        }

        /**
         * <p>The synchronization latency, which is the delay for synchronizing data from the local cache of the gateway to OSS. Unit: seconds. Valid values: 5 to 120. Default value: 5.</p>
         * <blockquote>
         * <p>This parameter is supported by gateways of version 1.0.40 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder lagPeriod(Long lagPeriod) {
            this.putQueryParameter("LagPeriod", lagPeriod);
            this.lagPeriod = lagPeriod;
            return this;
        }

        /**
         * <p>The internal device name of the cache disk used by the file share. You can call the DescribeGatewayCaches operation to obtain the device name.</p>
         * <p>This parameter is required.</p>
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
         * <p>The name of the file share. The name must be 1 to 255 characters in length and can contain uppercase and lowercase letters, digits, periods (.), underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alex***</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>Specifies whether NFS v4 optimization is enabled for the file share over the NFS protocol to improve the efficiency of mounting and uploading. Valid values:</p>
         * <ul>
         * <li><p>false (default): no</p>
         * </li>
         * <li><p>true: yes</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>After this feature is enabled, mounting over NFS v3 is not supported. This parameter is supported by gateways of version 1.2.0 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder nfsV4Optimization(Boolean nfsV4Optimization) {
            this.putQueryParameter("NfsV4Optimization", nfsV4Optimization);
            this.nfsV4Optimization = nfsV4Optimization;
            return this;
        }

        /**
         * <p>The name of the OSS bucket that corresponds to the file share.</p>
         * <blockquote>
         * <ul>
         * <li>File shares do not support OSS buckets of the Cold Archive storage class or OSS buckets that have the back-to-origin feature enabled.</li>
         * <li>If the multi-bucket aggregation feature is enabled, separate multiple bucket names with commas (,).</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testbucket</p>
         */
        public Builder ossBucketName(String ossBucketName) {
            this.putQueryParameter("OssBucketName", ossBucketName);
            this.ossBucketName = ossBucketName;
            return this;
        }

        /**
         * <p>The region where the OSS bucket that corresponds to the file share is located.</p>
         * <blockquote>
         * <ul>
         * <li>If the gateway version is 2.0.0 or later and this parameter is correctly specified, the gateway uses the OSS v4 signature algorithm to access data in the OSS bucket.</li>
         * <li>If the gateway version is earlier than 2.0.0 or this parameter is not correctly specified, the gateway uses the OSS v1 signature algorithm to access data in the OSS bucket.</li>
         * </ul>
         * </blockquote>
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
         * <p>Specifies whether SSL access to the OSS bucket is enabled for the file share. Valid values:</p>
         * <ul>
         * <li><p>true (default): yes</p>
         * </li>
         * <li><p>false: no</p>
         * </li>
         * </ul>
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
         * <p>The endpoint of the region where the OSS bucket that corresponds to the file share is located.</p>
         * <blockquote>
         * <p>You can use an internal network or public endpoint. If the OSS bucket and the gateway are in the same region, use an internal network endpoint, such as oss-cn-hangzhou-internal.aliyuncs.com.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
         */
        public Builder ossEndpoint(String ossEndpoint) {
            this.putQueryParameter("OssEndpoint", ossEndpoint);
            this.ossEndpoint = ossEndpoint;
            return this;
        }

        /**
         * <p>The collection of directory paths that use replication mode. Only the specified directories use replication mode.</p>
         * <blockquote>
         * <p>To configure this parameter, contact Alibaba Cloud to apply for whitelist access.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder partialSyncPaths(String partialSyncPaths) {
            this.putQueryParameter("PartialSyncPaths", partialSyncPaths);
            this.partialSyncPaths = partialSyncPaths;
            return this;
        }

        /**
         * <p>The subdirectory path in the OSS bucket that corresponds to the file share. If this parameter is left empty, the root directory of the bucket is used.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder pathPrefix(String pathPrefix) {
            this.putQueryParameter("PathPrefix", pathPrefix);
            this.pathPrefix = pathPrefix;
            return this;
        }

        /**
         * <p>The reverse synchronization interval for the file share. Valid values: 15 to 36000.</p>
         * <blockquote>
         * <p>If replication mode and reverse synchronization with file data download are enabled, the valid values are 3600 to 36000.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>4500</p>
         */
        public Builder pollingInterval(Integer pollingInterval) {
            this.putQueryParameter("PollingInterval", pollingInterval);
            this.pollingInterval = pollingInterval;
            return this;
        }

        /**
         * <p>The list of clients that have read-only permissions on the file share over the NFS protocol. You can specify IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>12.12.12.12</p>
         */
        public Builder readOnlyClientList(String readOnlyClientList) {
            this.putQueryParameter("ReadOnlyClientList", readOnlyClientList);
            this.readOnlyClientList = readOnlyClientList;
            return this;
        }

        /**
         * <p>The list of users who have read-only permissions on the file share over the SMB protocol. Separate multiple users with commas (,).</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is invalid for the NFS protocol.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>userA，userB</p>
         */
        public Builder readOnlyUserList(String readOnlyUserList) {
            this.putQueryParameter("ReadOnlyUserList", readOnlyUserList);
            this.readOnlyUserList = readOnlyUserList;
            return this;
        }

        /**
         * <p>The list of clients that have read and write permissions on the file share over the NFS protocol. You can specify IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>12.12.12.12</p>
         */
        public Builder readWriteClientList(String readWriteClientList) {
            this.putQueryParameter("ReadWriteClientList", readWriteClientList);
            this.readWriteClientList = readWriteClientList;
            return this;
        }

        /**
         * <p>The list of users who have read and write permissions on the file share over the SMB protocol. Separate multiple users with commas (,).</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is invalid for the NFS protocol.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>user1，user2</p>
         */
        public Builder readWriteUserList(String readWriteUserList) {
            this.putQueryParameter("ReadWriteUserList", readWriteUserList);
            this.readWriteUserList = readWriteUserList;
            return this;
        }

        /**
         * <p>Specifies whether reverse synchronization is enabled for the file share. Valid values:</p>
         * <ul>
         * <li><p>false (default): no</p>
         * </li>
         * <li><p>true: yes</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder remoteSync(Boolean remoteSync) {
            this.putQueryParameter("RemoteSync", remoteSync);
            this.remoteSync = remoteSync;
            return this;
        }

        /**
         * <p>Specifies whether to download file data in replication mode. Valid values:</p>
         * <ul>
         * <li>false (default): no</li>
         * <li>true: yes</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when reverse synchronization is enabled for the share or the share is added to an express synchronization group.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder remoteSyncDownload(Boolean remoteSyncDownload) {
            this.putQueryParameter("RemoteSyncDownload", remoteSyncDownload);
            this.remoteSyncDownload = remoteSyncDownload;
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
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>AES256</p>
         */
        public Builder serverSideAlgorithm(String serverSideAlgorithm) {
            this.putQueryParameter("ServerSideAlgorithm", serverSideAlgorithm);
            this.serverSideAlgorithm = serverSideAlgorithm;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxxx</p>
         */
        public Builder serverSideCmk(String serverSideCmk) {
            this.putQueryParameter("ServerSideCmk", serverSideCmk);
            this.serverSideCmk = serverSideCmk;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder serverSideEncryption(Boolean serverSideEncryption) {
            this.putQueryParameter("ServerSideEncryption", serverSideEncryption);
            this.serverSideEncryption = serverSideEncryption;
            return this;
        }

        /**
         * <p>The file share protocol. Valid values:</p>
         * <ul>
         * <li><p>NFS</p>
         * </li>
         * <li><p>SMB</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NFS</p>
         */
        public Builder shareProtocol(String shareProtocol) {
            this.putQueryParameter("ShareProtocol", shareProtocol);
            this.shareProtocol = shareProtocol;
            return this;
        }

        /**
         * <p>The user mapping for the file share over the NFS protocol. Valid values:</p>
         * <ul>
         * <li><p>none (default)</p>
         * </li>
         * <li><p>root_squash</p>
         * </li>
         * <li><p>all_squash</p>
         * </li>
         * <li><p>all_anonymous</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        public Builder squash(String squash) {
            this.putQueryParameter("Squash", squash);
            this.squash = squash;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated. Do not set this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder supportArchive(Boolean supportArchive) {
            this.putQueryParameter("SupportArchive", supportArchive);
            this.supportArchive = supportArchive;
            return this;
        }

        /**
         * <p>Specifies whether the transfer acceleration feature is enabled for the file share. This feature requires that transfer acceleration is enabled for the corresponding OSS bucket.</p>
         * <blockquote>
         * <p>This parameter is supported by gateways of version 1.3.0 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder transferAcceleration(Boolean transferAcceleration) {
            this.putQueryParameter("TransferAcceleration", transferAcceleration);
            this.transferAcceleration = transferAcceleration;
            return this;
        }

        /**
         * <p>Specifies whether permission control by using Windows access control lists (ACLs) is enabled for the file share over the SMB protocol. This feature requires an Active Directory (AD) domain. Valid values:</p>
         * <ul>
         * <li>false (default): no</li>
         * <li>true: yes</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is supported by gateways of version 1.0.45 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder windowsAcl(Boolean windowsAcl) {
            this.putQueryParameter("WindowsAcl", windowsAcl);
            this.windowsAcl = windowsAcl;
            return this;
        }

        @Override
        public CreateGatewayFileShareRequest build() {
            return new CreateGatewayFileShareRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateGatewayFileShareRequest} extends {@link TeaModel}
     *
     * <p>CreateGatewayFileShareRequest</p>
     */
    public static class BucketInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PathPrefix")
        private String pathPrefix;

        private BucketInfos(Builder builder) {
            this.endpoint = builder.endpoint;
            this.name = builder.name;
            this.pathPrefix = builder.pathPrefix;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BucketInfos create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return pathPrefix
         */
        public String getPathPrefix() {
            return this.pathPrefix;
        }

        public static final class Builder {
            private String endpoint; 
            private String name; 
            private String pathPrefix; 

            private Builder() {
            } 

            private Builder(BucketInfos model) {
                this.endpoint = model.endpoint;
                this.name = model.name;
                this.pathPrefix = model.pathPrefix;
            } 

            /**
             * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
             * 
             * <strong>example:</strong>
             * <p>oss-cn-hangzhou.aliyuncs.com</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
             * 
             * <strong>example:</strong>
             * <p>test-aliyun</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
             * 
             * <strong>example:</strong>
             * <p>test1</p>
             */
            public Builder pathPrefix(String pathPrefix) {
                this.pathPrefix = pathPrefix;
                return this;
            }

            public BucketInfos build() {
                return new BucketInfos(this);
            } 

        } 

    }
}
