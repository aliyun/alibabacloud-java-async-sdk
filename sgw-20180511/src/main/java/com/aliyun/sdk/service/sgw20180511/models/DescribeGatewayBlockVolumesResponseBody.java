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
 * {@link DescribeGatewayBlockVolumesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewayBlockVolumesResponseBody</p>
 */
public class DescribeGatewayBlockVolumesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BlockVolumes")
    private BlockVolumes blockVolumes;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeGatewayBlockVolumesResponseBody(Builder builder) {
        this.blockVolumes = builder.blockVolumes;
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayBlockVolumesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return blockVolumes
     */
    public BlockVolumes getBlockVolumes() {
        return this.blockVolumes;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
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
        private BlockVolumes blockVolumes; 
        private String code; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeGatewayBlockVolumesResponseBody model) {
            this.blockVolumes = model.blockVolumes;
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * BlockVolumes.
         */
        public Builder blockVolumes(BlockVolumes blockVolumes) {
            this.blockVolumes = blockVolumes;
            return this;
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
         * <p>787D4AD4-5536-4C36-9FB0-D74C0554D344</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeGatewayBlockVolumesResponseBody build() {
            return new DescribeGatewayBlockVolumesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeGatewayBlockVolumesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayBlockVolumesResponseBody</p>
     */
    public static class BlockVolume extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("CacheMode")
        private String cacheMode;

        @com.aliyun.core.annotation.NameInMap("ChapEnabled")
        private Boolean chapEnabled;

        @com.aliyun.core.annotation.NameInMap("ChapInUser")
        private String chapInUser;

        @com.aliyun.core.annotation.NameInMap("ChunkSize")
        private Integer chunkSize;

        @com.aliyun.core.annotation.NameInMap("DiskId")
        private String diskId;

        @com.aliyun.core.annotation.NameInMap("DiskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("IndexId")
        private String indexId;

        @com.aliyun.core.annotation.NameInMap("LocalPath")
        private String localPath;

        @com.aliyun.core.annotation.NameInMap("LunId")
        private Integer lunId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OssBucketName")
        private String ossBucketName;

        @com.aliyun.core.annotation.NameInMap("OssBucketRegionId")
        private String ossBucketRegionId;

        @com.aliyun.core.annotation.NameInMap("OssBucketSsl")
        private Boolean ossBucketSsl;

        @com.aliyun.core.annotation.NameInMap("OssEndpoint")
        private String ossEndpoint;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Target")
        private String target;

        @com.aliyun.core.annotation.NameInMap("TotalDownload")
        private Long totalDownload;

        @com.aliyun.core.annotation.NameInMap("TotalUpload")
        private Long totalUpload;

        @com.aliyun.core.annotation.NameInMap("VolumeState")
        private Integer volumeState;

        private BlockVolume(Builder builder) {
            this.address = builder.address;
            this.cacheMode = builder.cacheMode;
            this.chapEnabled = builder.chapEnabled;
            this.chapInUser = builder.chapInUser;
            this.chunkSize = builder.chunkSize;
            this.diskId = builder.diskId;
            this.diskType = builder.diskType;
            this.enabled = builder.enabled;
            this.indexId = builder.indexId;
            this.localPath = builder.localPath;
            this.lunId = builder.lunId;
            this.name = builder.name;
            this.ossBucketName = builder.ossBucketName;
            this.ossBucketRegionId = builder.ossBucketRegionId;
            this.ossBucketSsl = builder.ossBucketSsl;
            this.ossEndpoint = builder.ossEndpoint;
            this.port = builder.port;
            this.protocol = builder.protocol;
            this.size = builder.size;
            this.state = builder.state;
            this.status = builder.status;
            this.target = builder.target;
            this.totalDownload = builder.totalDownload;
            this.totalUpload = builder.totalUpload;
            this.volumeState = builder.volumeState;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BlockVolume create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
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
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return indexId
         */
        public String getIndexId() {
            return this.indexId;
        }

        /**
         * @return localPath
         */
        public String getLocalPath() {
            return this.localPath;
        }

        /**
         * @return lunId
         */
        public Integer getLunId() {
            return this.lunId;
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
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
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
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return target
         */
        public String getTarget() {
            return this.target;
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
         * @return volumeState
         */
        public Integer getVolumeState() {
            return this.volumeState;
        }

        public static final class Builder {
            private String address; 
            private String cacheMode; 
            private Boolean chapEnabled; 
            private String chapInUser; 
            private Integer chunkSize; 
            private String diskId; 
            private String diskType; 
            private Boolean enabled; 
            private String indexId; 
            private String localPath; 
            private Integer lunId; 
            private String name; 
            private String ossBucketName; 
            private String ossBucketRegionId; 
            private Boolean ossBucketSsl; 
            private String ossEndpoint; 
            private Integer port; 
            private String protocol; 
            private Long size; 
            private String state; 
            private Integer status; 
            private String target; 
            private Long totalDownload; 
            private Long totalUpload; 
            private Integer volumeState; 

            private Builder() {
            } 

            private Builder(BlockVolume model) {
                this.address = model.address;
                this.cacheMode = model.cacheMode;
                this.chapEnabled = model.chapEnabled;
                this.chapInUser = model.chapInUser;
                this.chunkSize = model.chunkSize;
                this.diskId = model.diskId;
                this.diskType = model.diskType;
                this.enabled = model.enabled;
                this.indexId = model.indexId;
                this.localPath = model.localPath;
                this.lunId = model.lunId;
                this.name = model.name;
                this.ossBucketName = model.ossBucketName;
                this.ossBucketRegionId = model.ossBucketRegionId;
                this.ossBucketSsl = model.ossBucketSsl;
                this.ossEndpoint = model.ossEndpoint;
                this.port = model.port;
                this.protocol = model.protocol;
                this.size = model.size;
                this.state = model.state;
                this.status = model.status;
                this.target = model.target;
                this.totalDownload = model.totalDownload;
                this.totalUpload = model.totalUpload;
                this.volumeState = model.volumeState;
            } 

            /**
             * Address.
             */
            public Builder address(String address) {
                this.address = address;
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
             * ChapEnabled.
             */
            public Builder chapEnabled(Boolean chapEnabled) {
                this.chapEnabled = chapEnabled;
                return this;
            }

            /**
             * ChapInUser.
             */
            public Builder chapInUser(String chapInUser) {
                this.chapInUser = chapInUser;
                return this;
            }

            /**
             * ChunkSize.
             */
            public Builder chunkSize(Integer chunkSize) {
                this.chunkSize = chunkSize;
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
             * Enabled.
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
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
             * LocalPath.
             */
            public Builder localPath(String localPath) {
                this.localPath = localPath;
                return this;
            }

            /**
             * LunId.
             */
            public Builder lunId(Integer lunId) {
                this.lunId = lunId;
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
             * Port.
             */
            public Builder port(Integer port) {
                this.port = port;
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
             * Size.
             */
            public Builder size(Long size) {
                this.size = size;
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
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * Target.
             */
            public Builder target(String target) {
                this.target = target;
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
             * VolumeState.
             */
            public Builder volumeState(Integer volumeState) {
                this.volumeState = volumeState;
                return this;
            }

            public BlockVolume build() {
                return new BlockVolume(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeGatewayBlockVolumesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayBlockVolumesResponseBody</p>
     */
    public static class BlockVolumes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BlockVolume")
        private java.util.List<BlockVolume> blockVolume;

        private BlockVolumes(Builder builder) {
            this.blockVolume = builder.blockVolume;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BlockVolumes create() {
            return builder().build();
        }

        /**
         * @return blockVolume
         */
        public java.util.List<BlockVolume> getBlockVolume() {
            return this.blockVolume;
        }

        public static final class Builder {
            private java.util.List<BlockVolume> blockVolume; 

            private Builder() {
            } 

            private Builder(BlockVolumes model) {
                this.blockVolume = model.blockVolume;
            } 

            /**
             * BlockVolume.
             */
            public Builder blockVolume(java.util.List<BlockVolume> blockVolume) {
                this.blockVolume = blockVolume;
                return this;
            }

            public BlockVolumes build() {
                return new BlockVolumes(this);
            } 

        } 

    }
}
