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
 * {@link DescribeGatewayFileSharesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewayFileSharesResponseBody</p>
 */
public class DescribeGatewayFileSharesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("FileShares")
    private FileShares fileShares;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeGatewayFileSharesResponseBody(Builder builder) {
        this.code = builder.code;
        this.fileShares = builder.fileShares;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayFileSharesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return fileShares
     */
    public FileShares getFileShares() {
        return this.fileShares;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private FileShares fileShares; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeGatewayFileSharesResponseBody model) {
            this.code = model.code;
            this.fileShares = model.fileShares;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * FileShares.
         */
        public Builder fileShares(FileShares fileShares) {
            this.fileShares = fileShares;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9A3C3C32-3F37-4658-9D38-945D0799CA0E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The request result. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.                                </li>
         * <li>false: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeGatewayFileSharesResponseBody build() {
            return new DescribeGatewayFileSharesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeGatewayFileSharesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayFileSharesResponseBody</p>
     */
    public static class FileShare extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessBasedEnumeration")
        private Boolean accessBasedEnumeration;

        @com.aliyun.core.annotation.NameInMap("ActiveMessages")
        private Long activeMessages;

        @com.aliyun.core.annotation.NameInMap("Address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("BeLimit")
        private Integer beLimit;

        @com.aliyun.core.annotation.NameInMap("BindIPAddr")
        private String bindIPAddr;

        @com.aliyun.core.annotation.NameInMap("Browsable")
        private Boolean browsable;

        @com.aliyun.core.annotation.NameInMap("BucketInfos")
        private String bucketInfos;

        @com.aliyun.core.annotation.NameInMap("BucketsStub")
        private Boolean bucketsStub;

        @com.aliyun.core.annotation.NameInMap("BypassCacheRead")
        private Boolean bypassCacheRead;

        @com.aliyun.core.annotation.NameInMap("CacheMode")
        private String cacheMode;

        @com.aliyun.core.annotation.NameInMap("ClientSideCmk")
        private String clientSideCmk;

        @com.aliyun.core.annotation.NameInMap("ClientSideEncryption")
        private Boolean clientSideEncryption;

        @com.aliyun.core.annotation.NameInMap("DirectIO")
        private Boolean directIO;

        @com.aliyun.core.annotation.NameInMap("DiskId")
        private String diskId;

        @com.aliyun.core.annotation.NameInMap("DiskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("DownloadLimit")
        private Integer downloadLimit;

        @com.aliyun.core.annotation.NameInMap("DownloadQueue")
        private Long downloadQueue;

        @com.aliyun.core.annotation.NameInMap("DownloadRate")
        private Long downloadRate;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("ExpressSyncId")
        private String expressSyncId;

        @com.aliyun.core.annotation.NameInMap("FastReclaim")
        private Boolean fastReclaim;

        @com.aliyun.core.annotation.NameInMap("FeLimit")
        private Integer feLimit;

        @com.aliyun.core.annotation.NameInMap("FileNumLimit")
        private Long fileNumLimit;

        @com.aliyun.core.annotation.NameInMap("FsSizeLimit")
        private Long fsSizeLimit;

        @com.aliyun.core.annotation.NameInMap("HighWatermark")
        private Integer highWatermark;

        @com.aliyun.core.annotation.NameInMap("IgnoreDelete")
        private Boolean ignoreDelete;

        @com.aliyun.core.annotation.NameInMap("InPlace")
        private Boolean inPlace;

        @com.aliyun.core.annotation.NameInMap("InRate")
        private Long inRate;

        @com.aliyun.core.annotation.NameInMap("IndexId")
        private String indexId;

        @com.aliyun.core.annotation.NameInMap("KmsRotatePeriod")
        private String kmsRotatePeriod;

        @com.aliyun.core.annotation.NameInMap("LagPeriod")
        private Long lagPeriod;

        @com.aliyun.core.annotation.NameInMap("LocalPath")
        private String localPath;

        @com.aliyun.core.annotation.NameInMap("LowWatermark")
        private Integer lowWatermark;

        @com.aliyun.core.annotation.NameInMap("MnsHealth")
        private String mnsHealth;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NfsV4Optimization")
        private Boolean nfsV4Optimization;

        @com.aliyun.core.annotation.NameInMap("NoPartition")
        private Boolean noPartition;

        @com.aliyun.core.annotation.NameInMap("ObsoleteBuckets")
        private String obsoleteBuckets;

        @com.aliyun.core.annotation.NameInMap("OssBucketName")
        private String ossBucketName;

        @com.aliyun.core.annotation.NameInMap("OssBucketRegionId")
        private String ossBucketRegionId;

        @com.aliyun.core.annotation.NameInMap("OssBucketSsl")
        private Boolean ossBucketSsl;

        @com.aliyun.core.annotation.NameInMap("OssEndpoint")
        private String ossEndpoint;

        @com.aliyun.core.annotation.NameInMap("OssHealth")
        private String ossHealth;

        @com.aliyun.core.annotation.NameInMap("OssUsed")
        private Long ossUsed;

        @com.aliyun.core.annotation.NameInMap("OutRate")
        private Long outRate;

        @com.aliyun.core.annotation.NameInMap("PartialSyncPaths")
        private String partialSyncPaths;

        @com.aliyun.core.annotation.NameInMap("PathPrefix")
        private String pathPrefix;

        @com.aliyun.core.annotation.NameInMap("PollingInterval")
        private Integer pollingInterval;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("RemainingMetaSpace")
        private Long remainingMetaSpace;

        @com.aliyun.core.annotation.NameInMap("RemoteSync")
        private Boolean remoteSync;

        @com.aliyun.core.annotation.NameInMap("RemoteSyncDownload")
        private Boolean remoteSyncDownload;

        @com.aliyun.core.annotation.NameInMap("RoClientList")
        private String roClientList;

        @com.aliyun.core.annotation.NameInMap("RoUserList")
        private String roUserList;

        @com.aliyun.core.annotation.NameInMap("RwClientList")
        private String rwClientList;

        @com.aliyun.core.annotation.NameInMap("RwUserList")
        private String rwUserList;

        @com.aliyun.core.annotation.NameInMap("ServerSideAlgorithm")
        private String serverSideAlgorithm;

        @com.aliyun.core.annotation.NameInMap("ServerSideCmk")
        private String serverSideCmk;

        @com.aliyun.core.annotation.NameInMap("ServerSideEncryption")
        private Boolean serverSideEncryption;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("Squash")
        private String squash;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SupportArchive")
        private Boolean supportArchive;

        @com.aliyun.core.annotation.NameInMap("SyncProgress")
        private Integer syncProgress;

        @com.aliyun.core.annotation.NameInMap("Throttling")
        private Boolean throttling;

        @com.aliyun.core.annotation.NameInMap("TotalDownload")
        private Long totalDownload;

        @com.aliyun.core.annotation.NameInMap("TotalUpload")
        private Long totalUpload;

        @com.aliyun.core.annotation.NameInMap("TransferAcceleration")
        private Boolean transferAcceleration;

        @com.aliyun.core.annotation.NameInMap("UploadQueue")
        private Long uploadQueue;

        @com.aliyun.core.annotation.NameInMap("Used")
        private Long used;

        @com.aliyun.core.annotation.NameInMap("WindowsAcl")
        private Boolean windowsAcl;

        private FileShare(Builder builder) {
            this.accessBasedEnumeration = builder.accessBasedEnumeration;
            this.activeMessages = builder.activeMessages;
            this.address = builder.address;
            this.beLimit = builder.beLimit;
            this.bindIPAddr = builder.bindIPAddr;
            this.browsable = builder.browsable;
            this.bucketInfos = builder.bucketInfos;
            this.bucketsStub = builder.bucketsStub;
            this.bypassCacheRead = builder.bypassCacheRead;
            this.cacheMode = builder.cacheMode;
            this.clientSideCmk = builder.clientSideCmk;
            this.clientSideEncryption = builder.clientSideEncryption;
            this.directIO = builder.directIO;
            this.diskId = builder.diskId;
            this.diskType = builder.diskType;
            this.downloadLimit = builder.downloadLimit;
            this.downloadQueue = builder.downloadQueue;
            this.downloadRate = builder.downloadRate;
            this.enabled = builder.enabled;
            this.expressSyncId = builder.expressSyncId;
            this.fastReclaim = builder.fastReclaim;
            this.feLimit = builder.feLimit;
            this.fileNumLimit = builder.fileNumLimit;
            this.fsSizeLimit = builder.fsSizeLimit;
            this.highWatermark = builder.highWatermark;
            this.ignoreDelete = builder.ignoreDelete;
            this.inPlace = builder.inPlace;
            this.inRate = builder.inRate;
            this.indexId = builder.indexId;
            this.kmsRotatePeriod = builder.kmsRotatePeriod;
            this.lagPeriod = builder.lagPeriod;
            this.localPath = builder.localPath;
            this.lowWatermark = builder.lowWatermark;
            this.mnsHealth = builder.mnsHealth;
            this.name = builder.name;
            this.nfsV4Optimization = builder.nfsV4Optimization;
            this.noPartition = builder.noPartition;
            this.obsoleteBuckets = builder.obsoleteBuckets;
            this.ossBucketName = builder.ossBucketName;
            this.ossBucketRegionId = builder.ossBucketRegionId;
            this.ossBucketSsl = builder.ossBucketSsl;
            this.ossEndpoint = builder.ossEndpoint;
            this.ossHealth = builder.ossHealth;
            this.ossUsed = builder.ossUsed;
            this.outRate = builder.outRate;
            this.partialSyncPaths = builder.partialSyncPaths;
            this.pathPrefix = builder.pathPrefix;
            this.pollingInterval = builder.pollingInterval;
            this.protocol = builder.protocol;
            this.remainingMetaSpace = builder.remainingMetaSpace;
            this.remoteSync = builder.remoteSync;
            this.remoteSyncDownload = builder.remoteSyncDownload;
            this.roClientList = builder.roClientList;
            this.roUserList = builder.roUserList;
            this.rwClientList = builder.rwClientList;
            this.rwUserList = builder.rwUserList;
            this.serverSideAlgorithm = builder.serverSideAlgorithm;
            this.serverSideCmk = builder.serverSideCmk;
            this.serverSideEncryption = builder.serverSideEncryption;
            this.size = builder.size;
            this.squash = builder.squash;
            this.state = builder.state;
            this.status = builder.status;
            this.supportArchive = builder.supportArchive;
            this.syncProgress = builder.syncProgress;
            this.throttling = builder.throttling;
            this.totalDownload = builder.totalDownload;
            this.totalUpload = builder.totalUpload;
            this.transferAcceleration = builder.transferAcceleration;
            this.uploadQueue = builder.uploadQueue;
            this.used = builder.used;
            this.windowsAcl = builder.windowsAcl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileShare create() {
            return builder().build();
        }

        /**
         * @return accessBasedEnumeration
         */
        public Boolean getAccessBasedEnumeration() {
            return this.accessBasedEnumeration;
        }

        /**
         * @return activeMessages
         */
        public Long getActiveMessages() {
            return this.activeMessages;
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return beLimit
         */
        public Integer getBeLimit() {
            return this.beLimit;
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
        public String getBucketInfos() {
            return this.bucketInfos;
        }

        /**
         * @return bucketsStub
         */
        public Boolean getBucketsStub() {
            return this.bucketsStub;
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
         * @return diskId
         */
        public String getDiskId() {
            return this.diskId;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return downloadLimit
         */
        public Integer getDownloadLimit() {
            return this.downloadLimit;
        }

        /**
         * @return downloadQueue
         */
        public Long getDownloadQueue() {
            return this.downloadQueue;
        }

        /**
         * @return downloadRate
         */
        public Long getDownloadRate() {
            return this.downloadRate;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return expressSyncId
         */
        public String getExpressSyncId() {
            return this.expressSyncId;
        }

        /**
         * @return fastReclaim
         */
        public Boolean getFastReclaim() {
            return this.fastReclaim;
        }

        /**
         * @return feLimit
         */
        public Integer getFeLimit() {
            return this.feLimit;
        }

        /**
         * @return fileNumLimit
         */
        public Long getFileNumLimit() {
            return this.fileNumLimit;
        }

        /**
         * @return fsSizeLimit
         */
        public Long getFsSizeLimit() {
            return this.fsSizeLimit;
        }

        /**
         * @return highWatermark
         */
        public Integer getHighWatermark() {
            return this.highWatermark;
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
         * @return inRate
         */
        public Long getInRate() {
            return this.inRate;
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
        public String getKmsRotatePeriod() {
            return this.kmsRotatePeriod;
        }

        /**
         * @return lagPeriod
         */
        public Long getLagPeriod() {
            return this.lagPeriod;
        }

        /**
         * @return localPath
         */
        public String getLocalPath() {
            return this.localPath;
        }

        /**
         * @return lowWatermark
         */
        public Integer getLowWatermark() {
            return this.lowWatermark;
        }

        /**
         * @return mnsHealth
         */
        public String getMnsHealth() {
            return this.mnsHealth;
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
         * @return noPartition
         */
        public Boolean getNoPartition() {
            return this.noPartition;
        }

        /**
         * @return obsoleteBuckets
         */
        public String getObsoleteBuckets() {
            return this.obsoleteBuckets;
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
         * @return ossHealth
         */
        public String getOssHealth() {
            return this.ossHealth;
        }

        /**
         * @return ossUsed
         */
        public Long getOssUsed() {
            return this.ossUsed;
        }

        /**
         * @return outRate
         */
        public Long getOutRate() {
            return this.outRate;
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
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return remainingMetaSpace
         */
        public Long getRemainingMetaSpace() {
            return this.remainingMetaSpace;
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
         * @return roClientList
         */
        public String getRoClientList() {
            return this.roClientList;
        }

        /**
         * @return roUserList
         */
        public String getRoUserList() {
            return this.roUserList;
        }

        /**
         * @return rwClientList
         */
        public String getRwClientList() {
            return this.rwClientList;
        }

        /**
         * @return rwUserList
         */
        public String getRwUserList() {
            return this.rwUserList;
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
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return squash
         */
        public String getSquash() {
            return this.squash;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return supportArchive
         */
        public Boolean getSupportArchive() {
            return this.supportArchive;
        }

        /**
         * @return syncProgress
         */
        public Integer getSyncProgress() {
            return this.syncProgress;
        }

        /**
         * @return throttling
         */
        public Boolean getThrottling() {
            return this.throttling;
        }

        /**
         * @return totalDownload
         */
        public Long getTotalDownload() {
            return this.totalDownload;
        }

        /**
         * @return totalUpload
         */
        public Long getTotalUpload() {
            return this.totalUpload;
        }

        /**
         * @return transferAcceleration
         */
        public Boolean getTransferAcceleration() {
            return this.transferAcceleration;
        }

        /**
         * @return uploadQueue
         */
        public Long getUploadQueue() {
            return this.uploadQueue;
        }

        /**
         * @return used
         */
        public Long getUsed() {
            return this.used;
        }

        /**
         * @return windowsAcl
         */
        public Boolean getWindowsAcl() {
            return this.windowsAcl;
        }

        public static final class Builder {
            private Boolean accessBasedEnumeration; 
            private Long activeMessages; 
            private String address; 
            private Integer beLimit; 
            private String bindIPAddr; 
            private Boolean browsable; 
            private String bucketInfos; 
            private Boolean bucketsStub; 
            private Boolean bypassCacheRead; 
            private String cacheMode; 
            private String clientSideCmk; 
            private Boolean clientSideEncryption; 
            private Boolean directIO; 
            private String diskId; 
            private String diskType; 
            private Integer downloadLimit; 
            private Long downloadQueue; 
            private Long downloadRate; 
            private Boolean enabled; 
            private String expressSyncId; 
            private Boolean fastReclaim; 
            private Integer feLimit; 
            private Long fileNumLimit; 
            private Long fsSizeLimit; 
            private Integer highWatermark; 
            private Boolean ignoreDelete; 
            private Boolean inPlace; 
            private Long inRate; 
            private String indexId; 
            private String kmsRotatePeriod; 
            private Long lagPeriod; 
            private String localPath; 
            private Integer lowWatermark; 
            private String mnsHealth; 
            private String name; 
            private Boolean nfsV4Optimization; 
            private Boolean noPartition; 
            private String obsoleteBuckets; 
            private String ossBucketName; 
            private String ossBucketRegionId; 
            private Boolean ossBucketSsl; 
            private String ossEndpoint; 
            private String ossHealth; 
            private Long ossUsed; 
            private Long outRate; 
            private String partialSyncPaths; 
            private String pathPrefix; 
            private Integer pollingInterval; 
            private String protocol; 
            private Long remainingMetaSpace; 
            private Boolean remoteSync; 
            private Boolean remoteSyncDownload; 
            private String roClientList; 
            private String roUserList; 
            private String rwClientList; 
            private String rwUserList; 
            private String serverSideAlgorithm; 
            private String serverSideCmk; 
            private Boolean serverSideEncryption; 
            private Long size; 
            private String squash; 
            private String state; 
            private String status; 
            private Boolean supportArchive; 
            private Integer syncProgress; 
            private Boolean throttling; 
            private Long totalDownload; 
            private Long totalUpload; 
            private Boolean transferAcceleration; 
            private Long uploadQueue; 
            private Long used; 
            private Boolean windowsAcl; 

            private Builder() {
            } 

            private Builder(FileShare model) {
                this.accessBasedEnumeration = model.accessBasedEnumeration;
                this.activeMessages = model.activeMessages;
                this.address = model.address;
                this.beLimit = model.beLimit;
                this.bindIPAddr = model.bindIPAddr;
                this.browsable = model.browsable;
                this.bucketInfos = model.bucketInfos;
                this.bucketsStub = model.bucketsStub;
                this.bypassCacheRead = model.bypassCacheRead;
                this.cacheMode = model.cacheMode;
                this.clientSideCmk = model.clientSideCmk;
                this.clientSideEncryption = model.clientSideEncryption;
                this.directIO = model.directIO;
                this.diskId = model.diskId;
                this.diskType = model.diskType;
                this.downloadLimit = model.downloadLimit;
                this.downloadQueue = model.downloadQueue;
                this.downloadRate = model.downloadRate;
                this.enabled = model.enabled;
                this.expressSyncId = model.expressSyncId;
                this.fastReclaim = model.fastReclaim;
                this.feLimit = model.feLimit;
                this.fileNumLimit = model.fileNumLimit;
                this.fsSizeLimit = model.fsSizeLimit;
                this.highWatermark = model.highWatermark;
                this.ignoreDelete = model.ignoreDelete;
                this.inPlace = model.inPlace;
                this.inRate = model.inRate;
                this.indexId = model.indexId;
                this.kmsRotatePeriod = model.kmsRotatePeriod;
                this.lagPeriod = model.lagPeriod;
                this.localPath = model.localPath;
                this.lowWatermark = model.lowWatermark;
                this.mnsHealth = model.mnsHealth;
                this.name = model.name;
                this.nfsV4Optimization = model.nfsV4Optimization;
                this.noPartition = model.noPartition;
                this.obsoleteBuckets = model.obsoleteBuckets;
                this.ossBucketName = model.ossBucketName;
                this.ossBucketRegionId = model.ossBucketRegionId;
                this.ossBucketSsl = model.ossBucketSsl;
                this.ossEndpoint = model.ossEndpoint;
                this.ossHealth = model.ossHealth;
                this.ossUsed = model.ossUsed;
                this.outRate = model.outRate;
                this.partialSyncPaths = model.partialSyncPaths;
                this.pathPrefix = model.pathPrefix;
                this.pollingInterval = model.pollingInterval;
                this.protocol = model.protocol;
                this.remainingMetaSpace = model.remainingMetaSpace;
                this.remoteSync = model.remoteSync;
                this.remoteSyncDownload = model.remoteSyncDownload;
                this.roClientList = model.roClientList;
                this.roUserList = model.roUserList;
                this.rwClientList = model.rwClientList;
                this.rwUserList = model.rwUserList;
                this.serverSideAlgorithm = model.serverSideAlgorithm;
                this.serverSideCmk = model.serverSideCmk;
                this.serverSideEncryption = model.serverSideEncryption;
                this.size = model.size;
                this.squash = model.squash;
                this.state = model.state;
                this.status = model.status;
                this.supportArchive = model.supportArchive;
                this.syncProgress = model.syncProgress;
                this.throttling = model.throttling;
                this.totalDownload = model.totalDownload;
                this.totalUpload = model.totalUpload;
                this.transferAcceleration = model.transferAcceleration;
                this.uploadQueue = model.uploadQueue;
                this.used = model.used;
                this.windowsAcl = model.windowsAcl;
            } 

            /**
             * AccessBasedEnumeration.
             */
            public Builder accessBasedEnumeration(Boolean accessBasedEnumeration) {
                this.accessBasedEnumeration = accessBasedEnumeration;
                return this;
            }

            /**
             * ActiveMessages.
             */
            public Builder activeMessages(Long activeMessages) {
                this.activeMessages = activeMessages;
                return this;
            }

            /**
             * Address.
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * BeLimit.
             */
            public Builder beLimit(Integer beLimit) {
                this.beLimit = beLimit;
                return this;
            }

            /**
             * BindIPAddr.
             */
            public Builder bindIPAddr(String bindIPAddr) {
                this.bindIPAddr = bindIPAddr;
                return this;
            }

            /**
             * Browsable.
             */
            public Builder browsable(Boolean browsable) {
                this.browsable = browsable;
                return this;
            }

            /**
             * BucketInfos.
             */
            public Builder bucketInfos(String bucketInfos) {
                this.bucketInfos = bucketInfos;
                return this;
            }

            /**
             * BucketsStub.
             */
            public Builder bucketsStub(Boolean bucketsStub) {
                this.bucketsStub = bucketsStub;
                return this;
            }

            /**
             * BypassCacheRead.
             */
            public Builder bypassCacheRead(Boolean bypassCacheRead) {
                this.bypassCacheRead = bypassCacheRead;
                return this;
            }

            /**
             * CacheMode.
             */
            public Builder cacheMode(String cacheMode) {
                this.cacheMode = cacheMode;
                return this;
            }

            /**
             * ClientSideCmk.
             */
            public Builder clientSideCmk(String clientSideCmk) {
                this.clientSideCmk = clientSideCmk;
                return this;
            }

            /**
             * ClientSideEncryption.
             */
            public Builder clientSideEncryption(Boolean clientSideEncryption) {
                this.clientSideEncryption = clientSideEncryption;
                return this;
            }

            /**
             * DirectIO.
             */
            public Builder directIO(Boolean directIO) {
                this.directIO = directIO;
                return this;
            }

            /**
             * DiskId.
             */
            public Builder diskId(String diskId) {
                this.diskId = diskId;
                return this;
            }

            /**
             * DiskType.
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * DownloadLimit.
             */
            public Builder downloadLimit(Integer downloadLimit) {
                this.downloadLimit = downloadLimit;
                return this;
            }

            /**
             * DownloadQueue.
             */
            public Builder downloadQueue(Long downloadQueue) {
                this.downloadQueue = downloadQueue;
                return this;
            }

            /**
             * DownloadRate.
             */
            public Builder downloadRate(Long downloadRate) {
                this.downloadRate = downloadRate;
                return this;
            }

            /**
             * Enabled.
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * ExpressSyncId.
             */
            public Builder expressSyncId(String expressSyncId) {
                this.expressSyncId = expressSyncId;
                return this;
            }

            /**
             * FastReclaim.
             */
            public Builder fastReclaim(Boolean fastReclaim) {
                this.fastReclaim = fastReclaim;
                return this;
            }

            /**
             * FeLimit.
             */
            public Builder feLimit(Integer feLimit) {
                this.feLimit = feLimit;
                return this;
            }

            /**
             * FileNumLimit.
             */
            public Builder fileNumLimit(Long fileNumLimit) {
                this.fileNumLimit = fileNumLimit;
                return this;
            }

            /**
             * FsSizeLimit.
             */
            public Builder fsSizeLimit(Long fsSizeLimit) {
                this.fsSizeLimit = fsSizeLimit;
                return this;
            }

            /**
             * HighWatermark.
             */
            public Builder highWatermark(Integer highWatermark) {
                this.highWatermark = highWatermark;
                return this;
            }

            /**
             * IgnoreDelete.
             */
            public Builder ignoreDelete(Boolean ignoreDelete) {
                this.ignoreDelete = ignoreDelete;
                return this;
            }

            /**
             * InPlace.
             */
            public Builder inPlace(Boolean inPlace) {
                this.inPlace = inPlace;
                return this;
            }

            /**
             * InRate.
             */
            public Builder inRate(Long inRate) {
                this.inRate = inRate;
                return this;
            }

            /**
             * IndexId.
             */
            public Builder indexId(String indexId) {
                this.indexId = indexId;
                return this;
            }

            /**
             * KmsRotatePeriod.
             */
            public Builder kmsRotatePeriod(String kmsRotatePeriod) {
                this.kmsRotatePeriod = kmsRotatePeriod;
                return this;
            }

            /**
             * LagPeriod.
             */
            public Builder lagPeriod(Long lagPeriod) {
                this.lagPeriod = lagPeriod;
                return this;
            }

            /**
             * LocalPath.
             */
            public Builder localPath(String localPath) {
                this.localPath = localPath;
                return this;
            }

            /**
             * LowWatermark.
             */
            public Builder lowWatermark(Integer lowWatermark) {
                this.lowWatermark = lowWatermark;
                return this;
            }

            /**
             * MnsHealth.
             */
            public Builder mnsHealth(String mnsHealth) {
                this.mnsHealth = mnsHealth;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * NfsV4Optimization.
             */
            public Builder nfsV4Optimization(Boolean nfsV4Optimization) {
                this.nfsV4Optimization = nfsV4Optimization;
                return this;
            }

            /**
             * NoPartition.
             */
            public Builder noPartition(Boolean noPartition) {
                this.noPartition = noPartition;
                return this;
            }

            /**
             * ObsoleteBuckets.
             */
            public Builder obsoleteBuckets(String obsoleteBuckets) {
                this.obsoleteBuckets = obsoleteBuckets;
                return this;
            }

            /**
             * OssBucketName.
             */
            public Builder ossBucketName(String ossBucketName) {
                this.ossBucketName = ossBucketName;
                return this;
            }

            /**
             * OssBucketRegionId.
             */
            public Builder ossBucketRegionId(String ossBucketRegionId) {
                this.ossBucketRegionId = ossBucketRegionId;
                return this;
            }

            /**
             * OssBucketSsl.
             */
            public Builder ossBucketSsl(Boolean ossBucketSsl) {
                this.ossBucketSsl = ossBucketSsl;
                return this;
            }

            /**
             * OssEndpoint.
             */
            public Builder ossEndpoint(String ossEndpoint) {
                this.ossEndpoint = ossEndpoint;
                return this;
            }

            /**
             * OssHealth.
             */
            public Builder ossHealth(String ossHealth) {
                this.ossHealth = ossHealth;
                return this;
            }

            /**
             * OssUsed.
             */
            public Builder ossUsed(Long ossUsed) {
                this.ossUsed = ossUsed;
                return this;
            }

            /**
             * OutRate.
             */
            public Builder outRate(Long outRate) {
                this.outRate = outRate;
                return this;
            }

            /**
             * PartialSyncPaths.
             */
            public Builder partialSyncPaths(String partialSyncPaths) {
                this.partialSyncPaths = partialSyncPaths;
                return this;
            }

            /**
             * PathPrefix.
             */
            public Builder pathPrefix(String pathPrefix) {
                this.pathPrefix = pathPrefix;
                return this;
            }

            /**
             * PollingInterval.
             */
            public Builder pollingInterval(Integer pollingInterval) {
                this.pollingInterval = pollingInterval;
                return this;
            }

            /**
             * Protocol.
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * RemainingMetaSpace.
             */
            public Builder remainingMetaSpace(Long remainingMetaSpace) {
                this.remainingMetaSpace = remainingMetaSpace;
                return this;
            }

            /**
             * RemoteSync.
             */
            public Builder remoteSync(Boolean remoteSync) {
                this.remoteSync = remoteSync;
                return this;
            }

            /**
             * RemoteSyncDownload.
             */
            public Builder remoteSyncDownload(Boolean remoteSyncDownload) {
                this.remoteSyncDownload = remoteSyncDownload;
                return this;
            }

            /**
             * RoClientList.
             */
            public Builder roClientList(String roClientList) {
                this.roClientList = roClientList;
                return this;
            }

            /**
             * RoUserList.
             */
            public Builder roUserList(String roUserList) {
                this.roUserList = roUserList;
                return this;
            }

            /**
             * RwClientList.
             */
            public Builder rwClientList(String rwClientList) {
                this.rwClientList = rwClientList;
                return this;
            }

            /**
             * RwUserList.
             */
            public Builder rwUserList(String rwUserList) {
                this.rwUserList = rwUserList;
                return this;
            }

            /**
             * ServerSideAlgorithm.
             */
            public Builder serverSideAlgorithm(String serverSideAlgorithm) {
                this.serverSideAlgorithm = serverSideAlgorithm;
                return this;
            }

            /**
             * ServerSideCmk.
             */
            public Builder serverSideCmk(String serverSideCmk) {
                this.serverSideCmk = serverSideCmk;
                return this;
            }

            /**
             * ServerSideEncryption.
             */
            public Builder serverSideEncryption(Boolean serverSideEncryption) {
                this.serverSideEncryption = serverSideEncryption;
                return this;
            }

            /**
             * Size.
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * Squash.
             */
            public Builder squash(String squash) {
                this.squash = squash;
                return this;
            }

            /**
             * State.
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * SupportArchive.
             */
            public Builder supportArchive(Boolean supportArchive) {
                this.supportArchive = supportArchive;
                return this;
            }

            /**
             * SyncProgress.
             */
            public Builder syncProgress(Integer syncProgress) {
                this.syncProgress = syncProgress;
                return this;
            }

            /**
             * Throttling.
             */
            public Builder throttling(Boolean throttling) {
                this.throttling = throttling;
                return this;
            }

            /**
             * TotalDownload.
             */
            public Builder totalDownload(Long totalDownload) {
                this.totalDownload = totalDownload;
                return this;
            }

            /**
             * TotalUpload.
             */
            public Builder totalUpload(Long totalUpload) {
                this.totalUpload = totalUpload;
                return this;
            }

            /**
             * TransferAcceleration.
             */
            public Builder transferAcceleration(Boolean transferAcceleration) {
                this.transferAcceleration = transferAcceleration;
                return this;
            }

            /**
             * UploadQueue.
             */
            public Builder uploadQueue(Long uploadQueue) {
                this.uploadQueue = uploadQueue;
                return this;
            }

            /**
             * Used.
             */
            public Builder used(Long used) {
                this.used = used;
                return this;
            }

            /**
             * WindowsAcl.
             */
            public Builder windowsAcl(Boolean windowsAcl) {
                this.windowsAcl = windowsAcl;
                return this;
            }

            public FileShare build() {
                return new FileShare(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeGatewayFileSharesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayFileSharesResponseBody</p>
     */
    public static class FileShares extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileShare")
        private java.util.List<FileShare> fileShare;

        private FileShares(Builder builder) {
            this.fileShare = builder.fileShare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileShares create() {
            return builder().build();
        }

        /**
         * @return fileShare
         */
        public java.util.List<FileShare> getFileShare() {
            return this.fileShare;
        }

        public static final class Builder {
            private java.util.List<FileShare> fileShare; 

            private Builder() {
            } 

            private Builder(FileShares model) {
                this.fileShare = model.fileShare;
            } 

            /**
             * FileShare.
             */
            public Builder fileShare(java.util.List<FileShare> fileShare) {
                this.fileShare = fileShare;
                return this;
            }

            public FileShares build() {
                return new FileShares(this);
            } 

        } 

    }
}
