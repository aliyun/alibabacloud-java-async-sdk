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
 * {@link UpdateGatewayFileShareRequest} extends {@link RequestModel}
 *
 * <p>UpdateGatewayFileShareRequest</p>
 */
public class UpdateGatewayFileShareRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessBasedEnumeration")
    private Boolean accessBasedEnumeration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackendLimit")
    private Integer backendLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Browsable")
    private Boolean browsable;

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
    @com.aliyun.core.annotation.NameInMap("IndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String indexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KmsRotatePeriod")
    private Long kmsRotatePeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LagPeriod")
    private Long lagPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NfsV4Optimization")
    private Boolean nfsV4Optimization;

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
    @com.aliyun.core.annotation.NameInMap("Squash")
    private String squash;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TransferAcceleration")
    private Boolean transferAcceleration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WindowsAcl")
    private Boolean windowsAcl;

    private UpdateGatewayFileShareRequest(Builder builder) {
        super(builder);
        this.accessBasedEnumeration = builder.accessBasedEnumeration;
        this.backendLimit = builder.backendLimit;
        this.browsable = builder.browsable;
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
        this.indexId = builder.indexId;
        this.kmsRotatePeriod = builder.kmsRotatePeriod;
        this.lagPeriod = builder.lagPeriod;
        this.name = builder.name;
        this.nfsV4Optimization = builder.nfsV4Optimization;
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
        this.squash = builder.squash;
        this.transferAcceleration = builder.transferAcceleration;
        this.windowsAcl = builder.windowsAcl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateGatewayFileShareRequest create() {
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
     * @return browsable
     */
    public Boolean getBrowsable() {
        return this.browsable;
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
     * @return indexId
     */
    public String getIndexId() {
        return this.indexId;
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
     * @return squash
     */
    public String getSquash() {
        return this.squash;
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

    public static final class Builder extends Request.Builder<UpdateGatewayFileShareRequest, Builder> {
        private Boolean accessBasedEnumeration; 
        private Integer backendLimit; 
        private Boolean browsable; 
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
        private String indexId; 
        private Long kmsRotatePeriod; 
        private Long lagPeriod; 
        private String name; 
        private Boolean nfsV4Optimization; 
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
        private String squash; 
        private Boolean transferAcceleration; 
        private Boolean windowsAcl; 

        private Builder() {
            super();
        } 

        private Builder(UpdateGatewayFileShareRequest request) {
            super(request);
            this.accessBasedEnumeration = request.accessBasedEnumeration;
            this.backendLimit = request.backendLimit;
            this.browsable = request.browsable;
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
            this.indexId = request.indexId;
            this.kmsRotatePeriod = request.kmsRotatePeriod;
            this.lagPeriod = request.lagPeriod;
            this.name = request.name;
            this.nfsV4Optimization = request.nfsV4Optimization;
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
            this.squash = request.squash;
            this.transferAcceleration = request.transferAcceleration;
            this.windowsAcl = request.windowsAcl;
        } 

        /**
         * <p>Specifies whether to enable Windows access-based enumeration (ABE) over the SMB protocol. This parameter takes effect only when the `WindowsAcl` parameter is set to `true`. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter is available for file gateways that run version 1.0.45 or later.</li>
         * </ul>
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
         * <p>The maximum upload speed of the file share, in MB/s. Valid values: 0 to 1280. A value of 0 indicates no limit.</p>
         * <blockquote>
         * <p>If you also set FrontendLimit, the value of BackendLimit cannot be less than the value of FrontendLimit.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder backendLimit(Integer backendLimit) {
            this.putQueryParameter("BackendLimit", backendLimit);
            this.backendLimit = backendLimit;
            return this;
        }

        /**
         * <p>Specifies whether the file share is browsable over the SMB protocol. A browsable file share can be discovered in Network Neighborhood. Valid values:</p>
         * <ul>
         * <li><p>true (default): Yes.</p>
         * </li>
         * <li><p>false: No.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter is invalid for the NFS protocol.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder browsable(Boolean browsable) {
            this.putQueryParameter("Browsable", browsable);
            this.browsable = browsable;
            return this;
        }

        /**
         * <p>Specifies whether to enable direct OSS reads for the file share. If enabled, data is read directly from OSS without passing through the gateway cache. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This feature is not recommended for most use cases.</li>
         * </ul>
         * </blockquote>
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
         * <p>The cache mode of the file share. Call the DescribeGatewayFileShares operation to obtain the cache mode. This parameter cannot be modified.</p>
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
         * <p>Deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>b1e08822-1e9c-4f8e-9dd1-a740cb200***</p>
         */
        public Builder clientSideCmk(String clientSideCmk) {
            this.putQueryParameter("ClientSideCmk", clientSideCmk);
            this.clientSideCmk = clientSideCmk;
            return this;
        }

        /**
         * <p>Deprecated.</p>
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
         * <p>Specifies whether to enable Direct I/O (DirectIO) for data transfer on the file share. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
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
         * <p>The maximum download speed of the file share, in MB/s. Valid values: 0 to 12800. A value of 0 indicates no limit. This parameter can be set only if the file share is in replication mode and file data download is enabled. This parameter is available for file gateways that run version 1.3.0 or later.</p>
         * <blockquote>
         * <p>This parameter is valid only when remote sync is enabled for the file share or the file share is added to an express synchronization group.</p>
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
         * <p>Specifies whether to enable upload optimization for the file share. This feature is suitable for scenarios where data is only backed up to the cloud. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>This parameter is available for file gateways that run version 1.0.39 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder fastReclaim(Boolean fastReclaim) {
            this.putQueryParameter("FastReclaim", fastReclaim);
            this.fastReclaim = fastReclaim;
            return this;
        }

        /**
         * <p>The maximum write speed of the file share, in MB/s. Valid values: 0 to 1280. A value of 0 indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder frontendLimit(Integer frontendLimit) {
            this.putQueryParameter("FrontendLimit", frontendLimit);
            this.frontendLimit = frontendLimit;
            return this;
        }

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000c6hshwukkbryp****</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>Specifies whether to ignore file deletions. If this feature is enabled, deleting a file on the gateway does not delete the corresponding file in OSS. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>This parameter is available for file gateways that run version 1.0.40 or later.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder ignoreDelete(Boolean ignoreDelete) {
            this.putQueryParameter("IgnoreDelete", ignoreDelete);
            this.ignoreDelete = ignoreDelete;
            return this;
        }

        /**
         * <p>This parameter is deprecated. Do not set this parameter.</p>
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
         * <p>The ID of the file share. Call the DescribeGatewayFileShares operation to obtain the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NFStest</p>
         */
        public Builder indexId(String indexId) {
            this.putQueryParameter("IndexId", indexId);
            this.indexId = indexId;
            return this;
        }

        /**
         * <p>Deprecated.</p>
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
         * <p>The synchronization latency, in seconds. This is the delay for synchronizing the gateway&quot;s local cache with OSS. Valid values: 5 to 120. The default value is 5.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is available for file gateways that run version 1.0.40 or later.</li>
         * </ul>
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
         * <p>The name of the file share. Call the DescribeGatewayFileShares operation to obtain the name. This parameter cannot be modified.</p>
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
         * <p>Specifies whether to enable NFSv4 optimization to improve mount and upload efficiency over the NFS protocol. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>After you enable this feature, you cannot mount the file share using NFSv3. This parameter is available for file gateways that run version 1.2.0 or later.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder nfsV4Optimization(Boolean nfsV4Optimization) {
            this.putQueryParameter("NfsV4Optimization", nfsV4Optimization);
            this.nfsV4Optimization = nfsV4Optimization;
            return this;
        }

        /**
         * <p>The remote sync interval, in seconds. This parameter is required if you enable remote sync. Valid values: 15 to 36000.</p>
         * <blockquote>
         * <p>If the file share is in replication mode and remote sync is enabled to download file data, the valid values are 3600 to 36000.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>36000</p>
         */
        public Builder pollingInterval(Integer pollingInterval) {
            this.putQueryParameter("PollingInterval", pollingInterval);
            this.pollingInterval = pollingInterval;
            return this;
        }

        /**
         * <p>The list of clients that have read-only permissions on the file share over the NFS protocol. The clients can be IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.146.100</p>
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
         * <p>user1,user2</p>
         */
        public Builder readOnlyUserList(String readOnlyUserList) {
            this.putQueryParameter("ReadOnlyUserList", readOnlyUserList);
            this.readOnlyUserList = readOnlyUserList;
            return this;
        }

        /**
         * <p>The list of clients that have read and write permissions on the file share over the NFS protocol. The clients can be IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.146.100</p>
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
         * <p>user1,user2</p>
         */
        public Builder readWriteUserList(String readWriteUserList) {
            this.putQueryParameter("ReadWriteUserList", readWriteUserList);
            this.readWriteUserList = readWriteUserList;
            return this;
        }

        /**
         * <p>Specifies whether to enable remote sync for the file share. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder remoteSync(Boolean remoteSync) {
            this.putQueryParameter("RemoteSync", remoteSync);
            this.remoteSync = remoteSync;
            return this;
        }

        /**
         * <p>Specifies whether to download file data in replication mode. This parameter is available for file gateways that run version 1.2.0 or later. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>This parameter is valid only when remote sync is enabled for the file share or the file share is added to an express synchronization group.</p>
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
         * <p>Deprecated.</p>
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
         * <p>Deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>b1e08822-1e9c-4f8e-9dd1-a740cb200***</p>
         */
        public Builder serverSideCmk(String serverSideCmk) {
            this.putQueryParameter("ServerSideCmk", serverSideCmk);
            this.serverSideCmk = serverSideCmk;
            return this;
        }

        /**
         * <p>Deprecated.</p>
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
         * <p>The user mapping for the file share over the NFS protocol. The default value is none. Valid values:</p>
         * <ul>
         * <li><p>none</p>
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
         * <p>Specifies whether to enable transfer acceleration for the file share. The corresponding OSS bucket must also have transfer acceleration enabled.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is available for file gateways that run version 1.3.0 or later.</li>
         * </ul>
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
         * <p>Specifies whether to enable access control through a Windows access control list (ACL) over the SMB protocol. This feature requires an Active Directory (AD) domain. Valid values:</p>
         * <ul>
         * <li><p>false (default): No.</p>
         * </li>
         * <li><p>true: Yes.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>This parameter is available for file gateways that run version 1.0.45 or later.</p>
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
        public UpdateGatewayFileShareRequest build() {
            return new UpdateGatewayFileShareRequest(this);
        } 

    } 

}
