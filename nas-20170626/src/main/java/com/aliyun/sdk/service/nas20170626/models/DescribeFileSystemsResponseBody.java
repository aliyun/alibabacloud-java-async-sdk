// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nas20170626.models;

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
 * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeFileSystemsResponseBody</p>
 */
public class DescribeFileSystemsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FileSystems")
    private FileSystems fileSystems;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeFileSystemsResponseBody(Builder builder) {
        this.fileSystems = builder.fileSystems;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeFileSystemsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileSystems
     */
    public FileSystems getFileSystems() {
        return this.fileSystems;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private FileSystems fileSystems; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeFileSystemsResponseBody model) {
            this.fileSystems = model.fileSystems;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * FileSystems.
         */
        public Builder fileSystems(FileSystems fileSystems) {
            this.fileSystems = fileSystems;
            return this;
        }

        /**
         * <p>The page number of the file system list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of file systems per page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>035B3A3A-E514-4B41-B906-5D906CFB****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of file systems.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeFileSystemsResponseBody build() {
            return new DescribeFileSystemsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class AutoUpgradeConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("capacityUsedRatio")
        private Integer capacityUsedRatio;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("step")
        private Integer step;

        @com.aliyun.core.annotation.NameInMap("time")
        private Integer time;

        private AutoUpgradeConfig(Builder builder) {
            this.capacityUsedRatio = builder.capacityUsedRatio;
            this.enabled = builder.enabled;
            this.step = builder.step;
            this.time = builder.time;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoUpgradeConfig create() {
            return builder().build();
        }

        /**
         * @return capacityUsedRatio
         */
        public Integer getCapacityUsedRatio() {
            return this.capacityUsedRatio;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return step
         */
        public Integer getStep() {
            return this.step;
        }

        /**
         * @return time
         */
        public Integer getTime() {
            return this.time;
        }

        public static final class Builder {
            private Integer capacityUsedRatio; 
            private Boolean enabled; 
            private Integer step; 
            private Integer time; 

            private Builder() {
            } 

            private Builder(AutoUpgradeConfig model) {
                this.capacityUsedRatio = model.capacityUsedRatio;
                this.enabled = model.enabled;
                this.step = model.step;
                this.time = model.time;
            } 

            /**
             * capacityUsedRatio.
             */
            public Builder capacityUsedRatio(Integer capacityUsedRatio) {
                this.capacityUsedRatio = capacityUsedRatio;
                return this;
            }

            /**
             * enabled.
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * step.
             */
            public Builder step(Integer step) {
                this.step = step;
                return this;
            }

            /**
             * time.
             */
            public Builder time(Integer time) {
                this.time = time;
                return this;
            }

            public AutoUpgradeConfig build() {
                return new AutoUpgradeConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class Ldap extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BindDN")
        private String bindDN;

        @com.aliyun.core.annotation.NameInMap("SearchBase")
        private String searchBase;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        private Ldap(Builder builder) {
            this.bindDN = builder.bindDN;
            this.searchBase = builder.searchBase;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ldap create() {
            return builder().build();
        }

        /**
         * @return bindDN
         */
        public String getBindDN() {
            return this.bindDN;
        }

        /**
         * @return searchBase
         */
        public String getSearchBase() {
            return this.searchBase;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        public static final class Builder {
            private String bindDN; 
            private String searchBase; 
            private String URI; 

            private Builder() {
            } 

            private Builder(Ldap model) {
                this.bindDN = model.bindDN;
                this.searchBase = model.searchBase;
                this.URI = model.URI;
            } 

            /**
             * BindDN.
             */
            public Builder bindDN(String bindDN) {
                this.bindDN = bindDN;
                return this;
            }

            /**
             * SearchBase.
             */
            public Builder searchBase(String searchBase) {
                this.searchBase = searchBase;
                return this;
            }

            /**
             * URI.
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            public Ldap build() {
                return new Ldap(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class ClientMasterNode extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultPasswd")
        private String defaultPasswd;

        @com.aliyun.core.annotation.NameInMap("EcsId")
        private String ecsId;

        @com.aliyun.core.annotation.NameInMap("EcsIp")
        private String ecsIp;

        private ClientMasterNode(Builder builder) {
            this.defaultPasswd = builder.defaultPasswd;
            this.ecsId = builder.ecsId;
            this.ecsIp = builder.ecsIp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ClientMasterNode create() {
            return builder().build();
        }

        /**
         * @return defaultPasswd
         */
        public String getDefaultPasswd() {
            return this.defaultPasswd;
        }

        /**
         * @return ecsId
         */
        public String getEcsId() {
            return this.ecsId;
        }

        /**
         * @return ecsIp
         */
        public String getEcsIp() {
            return this.ecsIp;
        }

        public static final class Builder {
            private String defaultPasswd; 
            private String ecsId; 
            private String ecsIp; 

            private Builder() {
            } 

            private Builder(ClientMasterNode model) {
                this.defaultPasswd = model.defaultPasswd;
                this.ecsId = model.ecsId;
                this.ecsIp = model.ecsIp;
            } 

            /**
             * DefaultPasswd.
             */
            public Builder defaultPasswd(String defaultPasswd) {
                this.defaultPasswd = defaultPasswd;
                return this;
            }

            /**
             * EcsId.
             */
            public Builder ecsId(String ecsId) {
                this.ecsId = ecsId;
                return this;
            }

            /**
             * EcsIp.
             */
            public Builder ecsIp(String ecsIp) {
                this.ecsIp = ecsIp;
                return this;
            }

            public ClientMasterNode build() {
                return new ClientMasterNode(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class ClientMasterNodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClientMasterNode")
        private java.util.List<ClientMasterNode> clientMasterNode;

        private ClientMasterNodes(Builder builder) {
            this.clientMasterNode = builder.clientMasterNode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ClientMasterNodes create() {
            return builder().build();
        }

        /**
         * @return clientMasterNode
         */
        public java.util.List<ClientMasterNode> getClientMasterNode() {
            return this.clientMasterNode;
        }

        public static final class Builder {
            private java.util.List<ClientMasterNode> clientMasterNode; 

            private Builder() {
            } 

            private Builder(ClientMasterNodes model) {
                this.clientMasterNode = model.clientMasterNode;
            } 

            /**
             * ClientMasterNode.
             */
            public Builder clientMasterNode(java.util.List<ClientMasterNode> clientMasterNode) {
                this.clientMasterNode = clientMasterNode;
                return this;
            }

            public ClientMasterNodes build() {
                return new ClientMasterNodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * Key.
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Tag")
        private java.util.List<Tag> tag;

        private Tags(Builder builder) {
            this.tag = builder.tag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tag
         */
        public java.util.List<Tag> getTag() {
            return this.tag;
        }

        public static final class Builder {
            private java.util.List<Tag> tag; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tag = model.tag;
            } 

            /**
             * Tag.
             */
            public Builder tag(java.util.List<Tag> tag) {
                this.tag = tag;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class MountTarget extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessGroupName")
        private String accessGroupName;

        @com.aliyun.core.annotation.NameInMap("ClientMasterNodes")
        private ClientMasterNodes clientMasterNodes;

        @com.aliyun.core.annotation.NameInMap("DualStackMountTargetDomain")
        private String dualStackMountTargetDomain;

        @com.aliyun.core.annotation.NameInMap("MountTargetDomain")
        private String mountTargetDomain;

        @com.aliyun.core.annotation.NameInMap("NetworkType")
        private String networkType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private Tags tags;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("VswId")
        private String vswId;

        private MountTarget(Builder builder) {
            this.accessGroupName = builder.accessGroupName;
            this.clientMasterNodes = builder.clientMasterNodes;
            this.dualStackMountTargetDomain = builder.dualStackMountTargetDomain;
            this.mountTargetDomain = builder.mountTargetDomain;
            this.networkType = builder.networkType;
            this.status = builder.status;
            this.tags = builder.tags;
            this.vpcId = builder.vpcId;
            this.vswId = builder.vswId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MountTarget create() {
            return builder().build();
        }

        /**
         * @return accessGroupName
         */
        public String getAccessGroupName() {
            return this.accessGroupName;
        }

        /**
         * @return clientMasterNodes
         */
        public ClientMasterNodes getClientMasterNodes() {
            return this.clientMasterNodes;
        }

        /**
         * @return dualStackMountTargetDomain
         */
        public String getDualStackMountTargetDomain() {
            return this.dualStackMountTargetDomain;
        }

        /**
         * @return mountTargetDomain
         */
        public String getMountTargetDomain() {
            return this.mountTargetDomain;
        }

        /**
         * @return networkType
         */
        public String getNetworkType() {
            return this.networkType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tags
         */
        public Tags getTags() {
            return this.tags;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vswId
         */
        public String getVswId() {
            return this.vswId;
        }

        public static final class Builder {
            private String accessGroupName; 
            private ClientMasterNodes clientMasterNodes; 
            private String dualStackMountTargetDomain; 
            private String mountTargetDomain; 
            private String networkType; 
            private String status; 
            private Tags tags; 
            private String vpcId; 
            private String vswId; 

            private Builder() {
            } 

            private Builder(MountTarget model) {
                this.accessGroupName = model.accessGroupName;
                this.clientMasterNodes = model.clientMasterNodes;
                this.dualStackMountTargetDomain = model.dualStackMountTargetDomain;
                this.mountTargetDomain = model.mountTargetDomain;
                this.networkType = model.networkType;
                this.status = model.status;
                this.tags = model.tags;
                this.vpcId = model.vpcId;
                this.vswId = model.vswId;
            } 

            /**
             * AccessGroupName.
             */
            public Builder accessGroupName(String accessGroupName) {
                this.accessGroupName = accessGroupName;
                return this;
            }

            /**
             * ClientMasterNodes.
             */
            public Builder clientMasterNodes(ClientMasterNodes clientMasterNodes) {
                this.clientMasterNodes = clientMasterNodes;
                return this;
            }

            /**
             * DualStackMountTargetDomain.
             */
            public Builder dualStackMountTargetDomain(String dualStackMountTargetDomain) {
                this.dualStackMountTargetDomain = dualStackMountTargetDomain;
                return this;
            }

            /**
             * MountTargetDomain.
             */
            public Builder mountTargetDomain(String mountTargetDomain) {
                this.mountTargetDomain = mountTargetDomain;
                return this;
            }

            /**
             * NetworkType.
             */
            public Builder networkType(String networkType) {
                this.networkType = networkType;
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
             * Tags.
             */
            public Builder tags(Tags tags) {
                this.tags = tags;
                return this;
            }

            /**
             * VpcId.
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * VswId.
             */
            public Builder vswId(String vswId) {
                this.vswId = vswId;
                return this;
            }

            public MountTarget build() {
                return new MountTarget(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class MountTargets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MountTarget")
        private java.util.List<MountTarget> mountTarget;

        private MountTargets(Builder builder) {
            this.mountTarget = builder.mountTarget;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MountTargets create() {
            return builder().build();
        }

        /**
         * @return mountTarget
         */
        public java.util.List<MountTarget> getMountTarget() {
            return this.mountTarget;
        }

        public static final class Builder {
            private java.util.List<MountTarget> mountTarget; 

            private Builder() {
            } 

            private Builder(MountTargets model) {
                this.mountTarget = model.mountTarget;
            } 

            /**
             * MountTarget.
             */
            public Builder mountTarget(java.util.List<MountTarget> mountTarget) {
                this.mountTarget = mountTarget;
                return this;
            }

            public MountTargets build() {
                return new MountTargets(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class Options extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableABE")
        private Boolean enableABE;

        @com.aliyun.core.annotation.NameInMap("EnableDataInsight")
        private Boolean enableDataInsight;

        @com.aliyun.core.annotation.NameInMap("EnableOplock")
        private Boolean enableOplock;

        @com.aliyun.core.annotation.NameInMap("VscAccessPointAccessOnly")
        private Boolean vscAccessPointAccessOnly;

        private Options(Builder builder) {
            this.enableABE = builder.enableABE;
            this.enableDataInsight = builder.enableDataInsight;
            this.enableOplock = builder.enableOplock;
            this.vscAccessPointAccessOnly = builder.vscAccessPointAccessOnly;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Options create() {
            return builder().build();
        }

        /**
         * @return enableABE
         */
        public Boolean getEnableABE() {
            return this.enableABE;
        }

        /**
         * @return enableDataInsight
         */
        public Boolean getEnableDataInsight() {
            return this.enableDataInsight;
        }

        /**
         * @return enableOplock
         */
        public Boolean getEnableOplock() {
            return this.enableOplock;
        }

        /**
         * @return vscAccessPointAccessOnly
         */
        public Boolean getVscAccessPointAccessOnly() {
            return this.vscAccessPointAccessOnly;
        }

        public static final class Builder {
            private Boolean enableABE; 
            private Boolean enableDataInsight; 
            private Boolean enableOplock; 
            private Boolean vscAccessPointAccessOnly; 

            private Builder() {
            } 

            private Builder(Options model) {
                this.enableABE = model.enableABE;
                this.enableDataInsight = model.enableDataInsight;
                this.enableOplock = model.enableOplock;
                this.vscAccessPointAccessOnly = model.vscAccessPointAccessOnly;
            } 

            /**
             * EnableABE.
             */
            public Builder enableABE(Boolean enableABE) {
                this.enableABE = enableABE;
                return this;
            }

            /**
             * EnableDataInsight.
             */
            public Builder enableDataInsight(Boolean enableDataInsight) {
                this.enableDataInsight = enableDataInsight;
                return this;
            }

            /**
             * EnableOplock.
             */
            public Builder enableOplock(Boolean enableOplock) {
                this.enableOplock = enableOplock;
                return this;
            }

            /**
             * VscAccessPointAccessOnly.
             */
            public Builder vscAccessPointAccessOnly(Boolean vscAccessPointAccessOnly) {
                this.vscAccessPointAccessOnly = vscAccessPointAccessOnly;
                return this;
            }

            public Options build() {
                return new Options(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class Package extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExpiredTime")
        private String expiredTime;

        @com.aliyun.core.annotation.NameInMap("PackageId")
        private String packageId;

        @com.aliyun.core.annotation.NameInMap("PackageType")
        private String packageType;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        private Package(Builder builder) {
            this.expiredTime = builder.expiredTime;
            this.packageId = builder.packageId;
            this.packageType = builder.packageType;
            this.size = builder.size;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Package create() {
            return builder().build();
        }

        /**
         * @return expiredTime
         */
        public String getExpiredTime() {
            return this.expiredTime;
        }

        /**
         * @return packageId
         */
        public String getPackageId() {
            return this.packageId;
        }

        /**
         * @return packageType
         */
        public String getPackageType() {
            return this.packageType;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private String expiredTime; 
            private String packageId; 
            private String packageType; 
            private Long size; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(Package model) {
                this.expiredTime = model.expiredTime;
                this.packageId = model.packageId;
                this.packageType = model.packageType;
                this.size = model.size;
                this.startTime = model.startTime;
            } 

            /**
             * ExpiredTime.
             */
            public Builder expiredTime(String expiredTime) {
                this.expiredTime = expiredTime;
                return this;
            }

            /**
             * PackageId.
             */
            public Builder packageId(String packageId) {
                this.packageId = packageId;
                return this;
            }

            /**
             * PackageType.
             */
            public Builder packageType(String packageType) {
                this.packageType = packageType;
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
             * StartTime.
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public Package build() {
                return new Package(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class Packages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Package")
        private java.util.List<Package> _package;

        private Packages(Builder builder) {
            this._package = builder._package;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Packages create() {
            return builder().build();
        }

        /**
         * @return _package
         */
        public java.util.List<Package> get_package() {
            return this._package;
        }

        public static final class Builder {
            private java.util.List<Package> _package; 

            private Builder() {
            } 

            private Builder(Packages model) {
                this._package = model._package;
            } 

            /**
             * Package.
             */
            public Builder _package(java.util.List<Package> _package) {
                this._package = _package;
                return this;
            }

            public Packages build() {
                return new Packages(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class ReadCache extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReadCacheCapacity")
        private Long readCacheCapacity;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        private ReadCache(Builder builder) {
            this.readCacheCapacity = builder.readCacheCapacity;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReadCache create() {
            return builder().build();
        }

        /**
         * @return readCacheCapacity
         */
        public Long getReadCacheCapacity() {
            return this.readCacheCapacity;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private Long readCacheCapacity; 
            private String status; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(ReadCache model) {
                this.readCacheCapacity = model.readCacheCapacity;
                this.status = model.status;
                this.updateTime = model.updateTime;
            } 

            /**
             * ReadCacheCapacity.
             */
            public Builder readCacheCapacity(Long readCacheCapacity) {
                this.readCacheCapacity = readCacheCapacity;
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
             * UpdateTime.
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public ReadCache build() {
                return new ReadCache(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class RedundancyVSwitchIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RedundancyVSwitchId")
        private java.util.List<String> redundancyVSwitchId;

        private RedundancyVSwitchIds(Builder builder) {
            this.redundancyVSwitchId = builder.redundancyVSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RedundancyVSwitchIds create() {
            return builder().build();
        }

        /**
         * @return redundancyVSwitchId
         */
        public java.util.List<String> getRedundancyVSwitchId() {
            return this.redundancyVSwitchId;
        }

        public static final class Builder {
            private java.util.List<String> redundancyVSwitchId; 

            private Builder() {
            } 

            private Builder(RedundancyVSwitchIds model) {
                this.redundancyVSwitchId = model.redundancyVSwitchId;
            } 

            /**
             * RedundancyVSwitchId.
             */
            public Builder redundancyVSwitchId(java.util.List<String> redundancyVSwitchId) {
                this.redundancyVSwitchId = redundancyVSwitchId;
                return this;
            }

            public RedundancyVSwitchIds build() {
                return new RedundancyVSwitchIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class SupportedFeatures extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SupportedFeature")
        private java.util.List<String> supportedFeature;

        private SupportedFeatures(Builder builder) {
            this.supportedFeature = builder.supportedFeature;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportedFeatures create() {
            return builder().build();
        }

        /**
         * @return supportedFeature
         */
        public java.util.List<String> getSupportedFeature() {
            return this.supportedFeature;
        }

        public static final class Builder {
            private java.util.List<String> supportedFeature; 

            private Builder() {
            } 

            private Builder(SupportedFeatures model) {
                this.supportedFeature = model.supportedFeature;
            } 

            /**
             * SupportedFeature.
             */
            public Builder supportedFeature(java.util.List<String> supportedFeature) {
                this.supportedFeature = supportedFeature;
                return this;
            }

            public SupportedFeatures build() {
                return new SupportedFeatures(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class TagsTag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TagsTag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TagsTag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(TagsTag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * Key.
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TagsTag build() {
                return new TagsTag(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class FileSystemTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Tag")
        private java.util.List<TagsTag> tag;

        private FileSystemTags(Builder builder) {
            this.tag = builder.tag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileSystemTags create() {
            return builder().build();
        }

        /**
         * @return tag
         */
        public java.util.List<TagsTag> getTag() {
            return this.tag;
        }

        public static final class Builder {
            private java.util.List<TagsTag> tag; 

            private Builder() {
            } 

            private Builder(FileSystemTags model) {
                this.tag = model.tag;
            } 

            /**
             * Tag.
             */
            public Builder tag(java.util.List<TagsTag> tag) {
                this.tag = tag;
                return this;
            }

            public FileSystemTags build() {
                return new FileSystemTags(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class VswIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("VswId")
        private java.util.List<String> vswId;

        private VswIds(Builder builder) {
            this.vswId = builder.vswId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VswIds create() {
            return builder().build();
        }

        /**
         * @return vswId
         */
        public java.util.List<String> getVswId() {
            return this.vswId;
        }

        public static final class Builder {
            private java.util.List<String> vswId; 

            private Builder() {
            } 

            private Builder(VswIds model) {
                this.vswId = model.vswId;
            } 

            /**
             * VswId.
             */
            public Builder vswId(java.util.List<String> vswId) {
                this.vswId = vswId;
                return this;
            }

            public VswIds build() {
                return new VswIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class FileSystem extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessPointCount")
        private String accessPointCount;

        @com.aliyun.core.annotation.NameInMap("AutoSnapshotPolicyId")
        private String autoSnapshotPolicyId;

        @com.aliyun.core.annotation.NameInMap("AutoUpgradeConfig")
        private AutoUpgradeConfig autoUpgradeConfig;

        @com.aliyun.core.annotation.NameInMap("Bandwidth")
        private Long bandwidth;

        @com.aliyun.core.annotation.NameInMap("Capacity")
        private Long capacity;

        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EncryptType")
        private Integer encryptType;

        @com.aliyun.core.annotation.NameInMap("ExpiredTime")
        private String expiredTime;

        @com.aliyun.core.annotation.NameInMap("FileSystemId")
        private String fileSystemId;

        @com.aliyun.core.annotation.NameInMap("FileSystemType")
        private String fileSystemType;

        @com.aliyun.core.annotation.NameInMap("KMSKeyId")
        private String KMSKeyId;

        @com.aliyun.core.annotation.NameInMap("Ldap")
        private Ldap ldap;

        @com.aliyun.core.annotation.NameInMap("MeteredArchiveSize")
        private Long meteredArchiveSize;

        @com.aliyun.core.annotation.NameInMap("MeteredIASize")
        private Long meteredIASize;

        @com.aliyun.core.annotation.NameInMap("MeteredSize")
        private Long meteredSize;

        @com.aliyun.core.annotation.NameInMap("MountTargets")
        private MountTargets mountTargets;

        @com.aliyun.core.annotation.NameInMap("Options")
        private Options options;

        @com.aliyun.core.annotation.NameInMap("Packages")
        private Packages packages;

        @com.aliyun.core.annotation.NameInMap("ProtocolType")
        private String protocolType;

        @com.aliyun.core.annotation.NameInMap("QuorumVswId")
        private String quorumVswId;

        @com.aliyun.core.annotation.NameInMap("ReadCache")
        private ReadCache readCache;

        @com.aliyun.core.annotation.NameInMap("RedundancyType")
        private String redundancyType;

        @com.aliyun.core.annotation.NameInMap("RedundancyVSwitchIds")
        private RedundancyVSwitchIds redundancyVSwitchIds;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        @com.aliyun.core.annotation.NameInMap("SupportedFeatures")
        private SupportedFeatures supportedFeatures;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private FileSystemTags tags;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("VscTarget")
        private String vscTarget;

        @com.aliyun.core.annotation.NameInMap("VswIds")
        private VswIds vswIds;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private FileSystem(Builder builder) {
            this.accessPointCount = builder.accessPointCount;
            this.autoSnapshotPolicyId = builder.autoSnapshotPolicyId;
            this.autoUpgradeConfig = builder.autoUpgradeConfig;
            this.bandwidth = builder.bandwidth;
            this.capacity = builder.capacity;
            this.chargeType = builder.chargeType;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.encryptType = builder.encryptType;
            this.expiredTime = builder.expiredTime;
            this.fileSystemId = builder.fileSystemId;
            this.fileSystemType = builder.fileSystemType;
            this.KMSKeyId = builder.KMSKeyId;
            this.ldap = builder.ldap;
            this.meteredArchiveSize = builder.meteredArchiveSize;
            this.meteredIASize = builder.meteredIASize;
            this.meteredSize = builder.meteredSize;
            this.mountTargets = builder.mountTargets;
            this.options = builder.options;
            this.packages = builder.packages;
            this.protocolType = builder.protocolType;
            this.quorumVswId = builder.quorumVswId;
            this.readCache = builder.readCache;
            this.redundancyType = builder.redundancyType;
            this.redundancyVSwitchIds = builder.redundancyVSwitchIds;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.status = builder.status;
            this.storageType = builder.storageType;
            this.supportedFeatures = builder.supportedFeatures;
            this.tags = builder.tags;
            this.version = builder.version;
            this.vpcId = builder.vpcId;
            this.vscTarget = builder.vscTarget;
            this.vswIds = builder.vswIds;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileSystem create() {
            return builder().build();
        }

        /**
         * @return accessPointCount
         */
        public String getAccessPointCount() {
            return this.accessPointCount;
        }

        /**
         * @return autoSnapshotPolicyId
         */
        public String getAutoSnapshotPolicyId() {
            return this.autoSnapshotPolicyId;
        }

        /**
         * @return autoUpgradeConfig
         */
        public AutoUpgradeConfig getAutoUpgradeConfig() {
            return this.autoUpgradeConfig;
        }

        /**
         * @return bandwidth
         */
        public Long getBandwidth() {
            return this.bandwidth;
        }

        /**
         * @return capacity
         */
        public Long getCapacity() {
            return this.capacity;
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return encryptType
         */
        public Integer getEncryptType() {
            return this.encryptType;
        }

        /**
         * @return expiredTime
         */
        public String getExpiredTime() {
            return this.expiredTime;
        }

        /**
         * @return fileSystemId
         */
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        /**
         * @return fileSystemType
         */
        public String getFileSystemType() {
            return this.fileSystemType;
        }

        /**
         * @return KMSKeyId
         */
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        /**
         * @return ldap
         */
        public Ldap getLdap() {
            return this.ldap;
        }

        /**
         * @return meteredArchiveSize
         */
        public Long getMeteredArchiveSize() {
            return this.meteredArchiveSize;
        }

        /**
         * @return meteredIASize
         */
        public Long getMeteredIASize() {
            return this.meteredIASize;
        }

        /**
         * @return meteredSize
         */
        public Long getMeteredSize() {
            return this.meteredSize;
        }

        /**
         * @return mountTargets
         */
        public MountTargets getMountTargets() {
            return this.mountTargets;
        }

        /**
         * @return options
         */
        public Options getOptions() {
            return this.options;
        }

        /**
         * @return packages
         */
        public Packages getPackages() {
            return this.packages;
        }

        /**
         * @return protocolType
         */
        public String getProtocolType() {
            return this.protocolType;
        }

        /**
         * @return quorumVswId
         */
        public String getQuorumVswId() {
            return this.quorumVswId;
        }

        /**
         * @return readCache
         */
        public ReadCache getReadCache() {
            return this.readCache;
        }

        /**
         * @return redundancyType
         */
        public String getRedundancyType() {
            return this.redundancyType;
        }

        /**
         * @return redundancyVSwitchIds
         */
        public RedundancyVSwitchIds getRedundancyVSwitchIds() {
            return this.redundancyVSwitchIds;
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
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        /**
         * @return supportedFeatures
         */
        public SupportedFeatures getSupportedFeatures() {
            return this.supportedFeatures;
        }

        /**
         * @return tags
         */
        public FileSystemTags getTags() {
            return this.tags;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vscTarget
         */
        public String getVscTarget() {
            return this.vscTarget;
        }

        /**
         * @return vswIds
         */
        public VswIds getVswIds() {
            return this.vswIds;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String accessPointCount; 
            private String autoSnapshotPolicyId; 
            private AutoUpgradeConfig autoUpgradeConfig; 
            private Long bandwidth; 
            private Long capacity; 
            private String chargeType; 
            private String createTime; 
            private String description; 
            private Integer encryptType; 
            private String expiredTime; 
            private String fileSystemId; 
            private String fileSystemType; 
            private String KMSKeyId; 
            private Ldap ldap; 
            private Long meteredArchiveSize; 
            private Long meteredIASize; 
            private Long meteredSize; 
            private MountTargets mountTargets; 
            private Options options; 
            private Packages packages; 
            private String protocolType; 
            private String quorumVswId; 
            private ReadCache readCache; 
            private String redundancyType; 
            private RedundancyVSwitchIds redundancyVSwitchIds; 
            private String regionId; 
            private String resourceGroupId; 
            private String status; 
            private String storageType; 
            private SupportedFeatures supportedFeatures; 
            private FileSystemTags tags; 
            private String version; 
            private String vpcId; 
            private String vscTarget; 
            private VswIds vswIds; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(FileSystem model) {
                this.accessPointCount = model.accessPointCount;
                this.autoSnapshotPolicyId = model.autoSnapshotPolicyId;
                this.autoUpgradeConfig = model.autoUpgradeConfig;
                this.bandwidth = model.bandwidth;
                this.capacity = model.capacity;
                this.chargeType = model.chargeType;
                this.createTime = model.createTime;
                this.description = model.description;
                this.encryptType = model.encryptType;
                this.expiredTime = model.expiredTime;
                this.fileSystemId = model.fileSystemId;
                this.fileSystemType = model.fileSystemType;
                this.KMSKeyId = model.KMSKeyId;
                this.ldap = model.ldap;
                this.meteredArchiveSize = model.meteredArchiveSize;
                this.meteredIASize = model.meteredIASize;
                this.meteredSize = model.meteredSize;
                this.mountTargets = model.mountTargets;
                this.options = model.options;
                this.packages = model.packages;
                this.protocolType = model.protocolType;
                this.quorumVswId = model.quorumVswId;
                this.readCache = model.readCache;
                this.redundancyType = model.redundancyType;
                this.redundancyVSwitchIds = model.redundancyVSwitchIds;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.status = model.status;
                this.storageType = model.storageType;
                this.supportedFeatures = model.supportedFeatures;
                this.tags = model.tags;
                this.version = model.version;
                this.vpcId = model.vpcId;
                this.vscTarget = model.vscTarget;
                this.vswIds = model.vswIds;
                this.zoneId = model.zoneId;
            } 

            /**
             * AccessPointCount.
             */
            public Builder accessPointCount(String accessPointCount) {
                this.accessPointCount = accessPointCount;
                return this;
            }

            /**
             * AutoSnapshotPolicyId.
             */
            public Builder autoSnapshotPolicyId(String autoSnapshotPolicyId) {
                this.autoSnapshotPolicyId = autoSnapshotPolicyId;
                return this;
            }

            /**
             * AutoUpgradeConfig.
             */
            public Builder autoUpgradeConfig(AutoUpgradeConfig autoUpgradeConfig) {
                this.autoUpgradeConfig = autoUpgradeConfig;
                return this;
            }

            /**
             * Bandwidth.
             */
            public Builder bandwidth(Long bandwidth) {
                this.bandwidth = bandwidth;
                return this;
            }

            /**
             * Capacity.
             */
            public Builder capacity(Long capacity) {
                this.capacity = capacity;
                return this;
            }

            /**
             * ChargeType.
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * CreateTime.
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * EncryptType.
             */
            public Builder encryptType(Integer encryptType) {
                this.encryptType = encryptType;
                return this;
            }

            /**
             * ExpiredTime.
             */
            public Builder expiredTime(String expiredTime) {
                this.expiredTime = expiredTime;
                return this;
            }

            /**
             * FileSystemId.
             */
            public Builder fileSystemId(String fileSystemId) {
                this.fileSystemId = fileSystemId;
                return this;
            }

            /**
             * FileSystemType.
             */
            public Builder fileSystemType(String fileSystemType) {
                this.fileSystemType = fileSystemType;
                return this;
            }

            /**
             * KMSKeyId.
             */
            public Builder KMSKeyId(String KMSKeyId) {
                this.KMSKeyId = KMSKeyId;
                return this;
            }

            /**
             * Ldap.
             */
            public Builder ldap(Ldap ldap) {
                this.ldap = ldap;
                return this;
            }

            /**
             * MeteredArchiveSize.
             */
            public Builder meteredArchiveSize(Long meteredArchiveSize) {
                this.meteredArchiveSize = meteredArchiveSize;
                return this;
            }

            /**
             * MeteredIASize.
             */
            public Builder meteredIASize(Long meteredIASize) {
                this.meteredIASize = meteredIASize;
                return this;
            }

            /**
             * MeteredSize.
             */
            public Builder meteredSize(Long meteredSize) {
                this.meteredSize = meteredSize;
                return this;
            }

            /**
             * MountTargets.
             */
            public Builder mountTargets(MountTargets mountTargets) {
                this.mountTargets = mountTargets;
                return this;
            }

            /**
             * Options.
             */
            public Builder options(Options options) {
                this.options = options;
                return this;
            }

            /**
             * Packages.
             */
            public Builder packages(Packages packages) {
                this.packages = packages;
                return this;
            }

            /**
             * ProtocolType.
             */
            public Builder protocolType(String protocolType) {
                this.protocolType = protocolType;
                return this;
            }

            /**
             * QuorumVswId.
             */
            public Builder quorumVswId(String quorumVswId) {
                this.quorumVswId = quorumVswId;
                return this;
            }

            /**
             * ReadCache.
             */
            public Builder readCache(ReadCache readCache) {
                this.readCache = readCache;
                return this;
            }

            /**
             * RedundancyType.
             */
            public Builder redundancyType(String redundancyType) {
                this.redundancyType = redundancyType;
                return this;
            }

            /**
             * RedundancyVSwitchIds.
             */
            public Builder redundancyVSwitchIds(RedundancyVSwitchIds redundancyVSwitchIds) {
                this.redundancyVSwitchIds = redundancyVSwitchIds;
                return this;
            }

            /**
             * RegionId.
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * ResourceGroupId.
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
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
             * StorageType.
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            /**
             * SupportedFeatures.
             */
            public Builder supportedFeatures(SupportedFeatures supportedFeatures) {
                this.supportedFeatures = supportedFeatures;
                return this;
            }

            /**
             * Tags.
             */
            public Builder tags(FileSystemTags tags) {
                this.tags = tags;
                return this;
            }

            /**
             * Version.
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * VpcId.
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * VscTarget.
             */
            public Builder vscTarget(String vscTarget) {
                this.vscTarget = vscTarget;
                return this;
            }

            /**
             * VswIds.
             */
            public Builder vswIds(VswIds vswIds) {
                this.vswIds = vswIds;
                return this;
            }

            /**
             * ZoneId.
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public FileSystem build() {
                return new FileSystem(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeFileSystemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFileSystemsResponseBody</p>
     */
    public static class FileSystems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileSystem")
        private java.util.List<FileSystem> fileSystem;

        private FileSystems(Builder builder) {
            this.fileSystem = builder.fileSystem;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileSystems create() {
            return builder().build();
        }

        /**
         * @return fileSystem
         */
        public java.util.List<FileSystem> getFileSystem() {
            return this.fileSystem;
        }

        public static final class Builder {
            private java.util.List<FileSystem> fileSystem; 

            private Builder() {
            } 

            private Builder(FileSystems model) {
                this.fileSystem = model.fileSystem;
            } 

            /**
             * FileSystem.
             */
            public Builder fileSystem(java.util.List<FileSystem> fileSystem) {
                this.fileSystem = fileSystem;
                return this;
            }

            public FileSystems build() {
                return new FileSystems(this);
            } 

        } 

    }
}
