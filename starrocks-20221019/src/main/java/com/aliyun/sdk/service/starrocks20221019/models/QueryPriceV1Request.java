// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starrocks20221019.models;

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
 * {@link QueryPriceV1Request} extends {@link RequestModel}
 *
 * <p>QueryPriceV1Request</p>
 */
public class QueryPriceV1Request extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AgentNodeGroup")
    private AgentNodeGroup agentNodeGroup;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BackendNodeGroups")
    private java.util.List<BackendNodeGroups> backendNodeGroups;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Duration")
    private Integer duration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FrontendNodeGroups")
    private java.util.List<FrontendNodeGroups> frontendNodeGroups;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ObserverNodeGroups")
    private java.util.List<ObserverNodeGroups> observerNodeGroups;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PackageType")
    private String packageType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PayType")
    private String payType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PricingCycle")
    private String pricingCycle;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PromotionOptionNo")
    private String promotionOptionNo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RunMode")
    private String runMode;

    private QueryPriceV1Request(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.agentNodeGroup = builder.agentNodeGroup;
        this.backendNodeGroups = builder.backendNodeGroups;
        this.duration = builder.duration;
        this.frontendNodeGroups = builder.frontendNodeGroups;
        this.observerNodeGroups = builder.observerNodeGroups;
        this.packageType = builder.packageType;
        this.payType = builder.payType;
        this.pricingCycle = builder.pricingCycle;
        this.promotionOptionNo = builder.promotionOptionNo;
        this.runMode = builder.runMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryPriceV1Request create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return agentNodeGroup
     */
    public AgentNodeGroup getAgentNodeGroup() {
        return this.agentNodeGroup;
    }

    /**
     * @return backendNodeGroups
     */
    public java.util.List<BackendNodeGroups> getBackendNodeGroups() {
        return this.backendNodeGroups;
    }

    /**
     * @return duration
     */
    public Integer getDuration() {
        return this.duration;
    }

    /**
     * @return frontendNodeGroups
     */
    public java.util.List<FrontendNodeGroups> getFrontendNodeGroups() {
        return this.frontendNodeGroups;
    }

    /**
     * @return observerNodeGroups
     */
    public java.util.List<ObserverNodeGroups> getObserverNodeGroups() {
        return this.observerNodeGroups;
    }

    /**
     * @return packageType
     */
    public String getPackageType() {
        return this.packageType;
    }

    /**
     * @return payType
     */
    public String getPayType() {
        return this.payType;
    }

    /**
     * @return pricingCycle
     */
    public String getPricingCycle() {
        return this.pricingCycle;
    }

    /**
     * @return promotionOptionNo
     */
    public String getPromotionOptionNo() {
        return this.promotionOptionNo;
    }

    /**
     * @return runMode
     */
    public String getRunMode() {
        return this.runMode;
    }

    public static final class Builder extends Request.Builder<QueryPriceV1Request, Builder> {
        private String regionId; 
        private AgentNodeGroup agentNodeGroup; 
        private java.util.List<BackendNodeGroups> backendNodeGroups; 
        private Integer duration; 
        private java.util.List<FrontendNodeGroups> frontendNodeGroups; 
        private java.util.List<ObserverNodeGroups> observerNodeGroups; 
        private String packageType; 
        private String payType; 
        private String pricingCycle; 
        private String promotionOptionNo; 
        private String runMode; 

        private Builder() {
            super();
        } 

        private Builder(QueryPriceV1Request request) {
            super(request);
            this.regionId = request.regionId;
            this.agentNodeGroup = request.agentNodeGroup;
            this.backendNodeGroups = request.backendNodeGroups;
            this.duration = request.duration;
            this.frontendNodeGroups = request.frontendNodeGroups;
            this.observerNodeGroups = request.observerNodeGroups;
            this.packageType = request.packageType;
            this.payType = request.payType;
            this.pricingCycle = request.pricingCycle;
            this.promotionOptionNo = request.promotionOptionNo;
            this.runMode = request.runMode;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The agent compute group.</p>
         */
        public Builder agentNodeGroup(AgentNodeGroup agentNodeGroup) {
            this.putBodyParameter("AgentNodeGroup", agentNodeGroup);
            this.agentNodeGroup = agentNodeGroup;
            return this;
        }

        /**
         * <p>The backend (BE) or compute node (CN) compute groups.</p>
         */
        public Builder backendNodeGroups(java.util.List<BackendNodeGroups> backendNodeGroups) {
            this.putBodyParameter("BackendNodeGroups", backendNodeGroups);
            this.backendNodeGroups = backendNodeGroups;
            return this;
        }

        /**
         * <p>The subscription duration. This parameter is valid only when PayType is set to prePaid.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder duration(Integer duration) {
            this.putBodyParameter("Duration", duration);
            this.duration = duration;
            return this;
        }

        /**
         * <p>The frontend (FE) node groups.</p>
         */
        public Builder frontendNodeGroups(java.util.List<FrontendNodeGroups> frontendNodeGroups) {
            this.putBodyParameter("FrontendNodeGroups", frontendNodeGroups);
            this.frontendNodeGroups = frontendNodeGroups;
            return this;
        }

        /**
         * <p>The Observer compute groups.</p>
         */
        public Builder observerNodeGroups(java.util.List<ObserverNodeGroups> observerNodeGroups) {
            this.putBodyParameter("ObserverNodeGroups", observerNodeGroups);
            this.observerNodeGroups = observerNodeGroups;
            return this;
        }

        /**
         * <p>The instance edition. Valid values:</p>
         * <ul>
         * <li>trial: Trial Edition.</li>
         * <li>official: Standard Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>official</p>
         */
        public Builder packageType(String packageType) {
            this.putBodyParameter("PackageType", packageType);
            this.packageType = packageType;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ol>
         * <li>prePaid: subscription.</li>
         * <li>postPaid: pay-as-you-go.</li>
         * </ol>
         * 
         * <strong>example:</strong>
         * <p>prePaid</p>
         */
        public Builder payType(String payType) {
            this.putBodyParameter("PayType", payType);
            this.payType = payType;
            return this;
        }

        /**
         * <p>The unit of the subscription duration. Valid values:</p>
         * <ul>
         * <li>Month</li>
         * <li>Year</li>
         * </ul>
         * This parameter is valid only when PayType is set to prePaid.
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder pricingCycle(String pricingCycle) {
            this.putBodyParameter("PricingCycle", pricingCycle);
            this.pricingCycle = pricingCycle;
            return this;
        }

        /**
         * <p>The ID of the coupon.</p>
         * 
         * <strong>example:</strong>
         * <p>youhuiquan_12378dfj6</p>
         */
        public Builder promotionOptionNo(String promotionOptionNo) {
            this.putBodyParameter("PromotionOptionNo", promotionOptionNo);
            this.promotionOptionNo = promotionOptionNo;
            return this;
        }

        /**
         * <p>The running mode of the cluster. Valid values:</p>
         * <ul>
         * <li>shared_nothing: shared-nothing architecture.</li>
         * <li>shared_data: shared-data architecture.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>shared_data</p>
         */
        public Builder runMode(String runMode) {
            this.putBodyParameter("RunMode", runMode);
            this.runMode = runMode;
            return this;
        }

        @Override
        public QueryPriceV1Request build() {
            return new QueryPriceV1Request(this);
        } 

    } 

    /**
     * 
     * {@link QueryPriceV1Request} extends {@link TeaModel}
     *
     * <p>QueryPriceV1Request</p>
     */
    public static class AgentNodeGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private Integer cu;

        private AgentNodeGroup(Builder builder) {
            this.cu = builder.cu;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AgentNodeGroup create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public Integer getCu() {
            return this.cu;
        }

        public static final class Builder {
            private Integer cu; 

            private Builder() {
            } 

            private Builder(AgentNodeGroup model) {
                this.cu = model.cu;
            } 

            /**
             * <p>The number of compute units (CUs). A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder cu(Integer cu) {
                this.cu = cu;
                return this;
            }

            public AgentNodeGroup build() {
                return new AgentNodeGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryPriceV1Request} extends {@link TeaModel}
     *
     * <p>QueryPriceV1Request</p>
     */
    public static class BackendNodeGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private String cu;

        @com.aliyun.core.annotation.NameInMap("diskNumber")
        private Integer diskNumber;

        @com.aliyun.core.annotation.NameInMap("diskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("localStorageInstanceType")
        private String localStorageInstanceType;

        @com.aliyun.core.annotation.NameInMap("nodeGroupName")
        private String nodeGroupName;

        @com.aliyun.core.annotation.NameInMap("residentNodeNumber")
        private Integer residentNodeNumber;

        @com.aliyun.core.annotation.NameInMap("specType")
        private String specType;

        @com.aliyun.core.annotation.NameInMap("storagePerformanceLevel")
        private String storagePerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("storageSize")
        private Integer storageSize;

        @com.aliyun.core.annotation.NameInMap("walDiskNumber")
        private Integer walDiskNumber;

        @com.aliyun.core.annotation.NameInMap("walStoragePerformanceLevel")
        private String walStoragePerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("walStorageSize")
        private Integer walStorageSize;

        @com.aliyun.core.annotation.NameInMap("warehouseType")
        private String warehouseType;

        private BackendNodeGroups(Builder builder) {
            this.cu = builder.cu;
            this.diskNumber = builder.diskNumber;
            this.diskType = builder.diskType;
            this.localStorageInstanceType = builder.localStorageInstanceType;
            this.nodeGroupName = builder.nodeGroupName;
            this.residentNodeNumber = builder.residentNodeNumber;
            this.specType = builder.specType;
            this.storagePerformanceLevel = builder.storagePerformanceLevel;
            this.storageSize = builder.storageSize;
            this.walDiskNumber = builder.walDiskNumber;
            this.walStoragePerformanceLevel = builder.walStoragePerformanceLevel;
            this.walStorageSize = builder.walStorageSize;
            this.warehouseType = builder.warehouseType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BackendNodeGroups create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public String getCu() {
            return this.cu;
        }

        /**
         * @return diskNumber
         */
        public Integer getDiskNumber() {
            return this.diskNumber;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return localStorageInstanceType
         */
        public String getLocalStorageInstanceType() {
            return this.localStorageInstanceType;
        }

        /**
         * @return nodeGroupName
         */
        public String getNodeGroupName() {
            return this.nodeGroupName;
        }

        /**
         * @return residentNodeNumber
         */
        public Integer getResidentNodeNumber() {
            return this.residentNodeNumber;
        }

        /**
         * @return specType
         */
        public String getSpecType() {
            return this.specType;
        }

        /**
         * @return storagePerformanceLevel
         */
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        /**
         * @return storageSize
         */
        public Integer getStorageSize() {
            return this.storageSize;
        }

        /**
         * @return walDiskNumber
         */
        public Integer getWalDiskNumber() {
            return this.walDiskNumber;
        }

        /**
         * @return walStoragePerformanceLevel
         */
        public String getWalStoragePerformanceLevel() {
            return this.walStoragePerformanceLevel;
        }

        /**
         * @return walStorageSize
         */
        public Integer getWalStorageSize() {
            return this.walStorageSize;
        }

        /**
         * @return warehouseType
         */
        public String getWarehouseType() {
            return this.warehouseType;
        }

        public static final class Builder {
            private String cu; 
            private Integer diskNumber; 
            private String diskType; 
            private String localStorageInstanceType; 
            private String nodeGroupName; 
            private Integer residentNodeNumber; 
            private String specType; 
            private String storagePerformanceLevel; 
            private Integer storageSize; 
            private Integer walDiskNumber; 
            private String walStoragePerformanceLevel; 
            private Integer walStorageSize; 
            private String warehouseType; 

            private Builder() {
            } 

            private Builder(BackendNodeGroups model) {
                this.cu = model.cu;
                this.diskNumber = model.diskNumber;
                this.diskType = model.diskType;
                this.localStorageInstanceType = model.localStorageInstanceType;
                this.nodeGroupName = model.nodeGroupName;
                this.residentNodeNumber = model.residentNodeNumber;
                this.specType = model.specType;
                this.storagePerformanceLevel = model.storagePerformanceLevel;
                this.storageSize = model.storageSize;
                this.walDiskNumber = model.walDiskNumber;
                this.walStoragePerformanceLevel = model.walStoragePerformanceLevel;
                this.walStorageSize = model.walStorageSize;
                this.warehouseType = model.warehouseType;
            } 

            /**
             * <p>The number of CUs. A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory. If SpecType is set to the memory-enhanced instance family, 1 CU = 1 vCPU + 8 GiB of memory.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder cu(String cu) {
                this.cu = cu;
                return this;
            }

            /**
             * <p>The number of disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder diskNumber(Integer diskNumber) {
                this.diskNumber = diskNumber;
                return this;
            }

            /**
             * <p>The disk type of the compute group. Set this parameter to essd for dual-disk KV compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>essd</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The instance type of the local SSD for the node group. This parameter is valid only when the instance is ECS-based and SpecType is set to localSSD or bigData.</p>
             * 
             * <strong>example:</strong>
             * <p>local_ssd_4_4xlarge</p>
             */
            public Builder localStorageInstanceType(String localStorageInstanceType) {
                this.localStorageInstanceType = localStorageInstanceType;
                return this;
            }

            /**
             * <p>The name of the compute group. Use default_warehouse for the first compute group, and use unique names for other compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>analytics</p>
             */
            public Builder nodeGroupName(String nodeGroupName) {
                this.nodeGroupName = nodeGroupName;
                return this;
            }

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder residentNodeNumber(Integer residentNodeNumber) {
                this.residentNodeNumber = residentNodeNumber;
                return this;
            }

            /**
             * <p>The specification type of the compute group. Valid values:</p>
             * <ul>
             * <li>standard: Standard Edition.</li>
             * <li>localSSD: local SSD.</li>
             * <li>bigData: large-capacity storage.</li>
             * <li>ramEnhanced: memory-enhanced instance family.</li>
             * <li>networkEnhanced: network-enhanced.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder specType(String specType) {
                this.specType = specType;
                return this;
            }

            /**
             * <p>The performance level (PL) of the cloud disk. Valid values:</p>
             * <ul>
             * <li>pl0: up to 10,000 random read/write IOPS per disk.</li>
             * <li>pl1: up to 50,000 random read/write IOPS per disk.</li>
             * <li>pl2: up to 100,000 random read/write IOPS per disk.</li>
             * <li>pl3: up to 1,000,000 random read/write IOPS per disk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>pl1</p>
             */
            public Builder storagePerformanceLevel(String storagePerformanceLevel) {
                this.storagePerformanceLevel = storagePerformanceLevel;
                return this;
            }

            /**
             * <p>The storage size. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder storageSize(Integer storageSize) {
                this.storageSize = storageSize;
                return this;
            }

            /**
             * <p>The number of write-ahead log (WAL) disks per node in a dual-disk KV compute group. Specify this parameter only when the target version supports dual disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder walDiskNumber(Integer walDiskNumber) {
                this.walDiskNumber = walDiskNumber;
                return this;
            }

            /**
             * <p>The ESSD performance level of the WAL disks in a dual-disk KV compute group.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder walStoragePerformanceLevel(String walStoragePerformanceLevel) {
                this.walStoragePerformanceLevel = walStoragePerformanceLevel;
                return this;
            }

            /**
             * <p>The capacity of a single WAL disk in a dual-disk KV compute group. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder walStorageSize(Integer walStorageSize) {
                this.walStorageSize = walStorageSize;
                return this;
            }

            /**
             * <p>The type of the new compute group. If this parameter is not specified, the pricing is calculated based on the GENERAL type. KV indicates a row-store compute group.</p>
             * 
             * <strong>example:</strong>
             * <p>KV</p>
             */
            public Builder warehouseType(String warehouseType) {
                this.warehouseType = warehouseType;
                return this;
            }

            public BackendNodeGroups build() {
                return new BackendNodeGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryPriceV1Request} extends {@link TeaModel}
     *
     * <p>QueryPriceV1Request</p>
     */
    public static class FrontendNodeGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private String cu;

        @com.aliyun.core.annotation.NameInMap("diskNumber")
        private Integer diskNumber;

        @com.aliyun.core.annotation.NameInMap("localStorageInstanceType")
        private String localStorageInstanceType;

        @com.aliyun.core.annotation.NameInMap("residentNodeNumber")
        private Integer residentNodeNumber;

        @com.aliyun.core.annotation.NameInMap("specType")
        private String specType;

        @com.aliyun.core.annotation.NameInMap("storagePerformanceLevel")
        private String storagePerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("storageSize")
        private Integer storageSize;

        private FrontendNodeGroups(Builder builder) {
            this.cu = builder.cu;
            this.diskNumber = builder.diskNumber;
            this.localStorageInstanceType = builder.localStorageInstanceType;
            this.residentNodeNumber = builder.residentNodeNumber;
            this.specType = builder.specType;
            this.storagePerformanceLevel = builder.storagePerformanceLevel;
            this.storageSize = builder.storageSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FrontendNodeGroups create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public String getCu() {
            return this.cu;
        }

        /**
         * @return diskNumber
         */
        public Integer getDiskNumber() {
            return this.diskNumber;
        }

        /**
         * @return localStorageInstanceType
         */
        public String getLocalStorageInstanceType() {
            return this.localStorageInstanceType;
        }

        /**
         * @return residentNodeNumber
         */
        public Integer getResidentNodeNumber() {
            return this.residentNodeNumber;
        }

        /**
         * @return specType
         */
        public String getSpecType() {
            return this.specType;
        }

        /**
         * @return storagePerformanceLevel
         */
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        /**
         * @return storageSize
         */
        public Integer getStorageSize() {
            return this.storageSize;
        }

        public static final class Builder {
            private String cu; 
            private Integer diskNumber; 
            private String localStorageInstanceType; 
            private Integer residentNodeNumber; 
            private String specType; 
            private String storagePerformanceLevel; 
            private Integer storageSize; 

            private Builder() {
            } 

            private Builder(FrontendNodeGroups model) {
                this.cu = model.cu;
                this.diskNumber = model.diskNumber;
                this.localStorageInstanceType = model.localStorageInstanceType;
                this.residentNodeNumber = model.residentNodeNumber;
                this.specType = model.specType;
                this.storagePerformanceLevel = model.storagePerformanceLevel;
                this.storageSize = model.storageSize;
            } 

            /**
             * <p>The number of compute units (CUs). A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder cu(String cu) {
                this.cu = cu;
                return this;
            }

            /**
             * <p>The number of disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder diskNumber(Integer diskNumber) {
                this.diskNumber = diskNumber;
                return this;
            }

            /**
             * <p>The instance type of the local SSD. You do not need to set this parameter for FE compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder localStorageInstanceType(String localStorageInstanceType) {
                this.localStorageInstanceType = localStorageInstanceType;
                return this;
            }

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder residentNodeNumber(Integer residentNodeNumber) {
                this.residentNodeNumber = residentNodeNumber;
                return this;
            }

            /**
             * <p>The specification type of the compute group. Only the standard type is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder specType(String specType) {
                this.specType = specType;
                return this;
            }

            /**
             * <p>The performance level (PL) of the cloud disk. Only pl1 is supported, which provides a maximum of 50,000 random read/write IOPS per disk.</p>
             * 
             * <strong>example:</strong>
             * <p>pl1</p>
             */
            public Builder storagePerformanceLevel(String storagePerformanceLevel) {
                this.storagePerformanceLevel = storagePerformanceLevel;
                return this;
            }

            /**
             * <p>The storage size. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder storageSize(Integer storageSize) {
                this.storageSize = storageSize;
                return this;
            }

            public FrontendNodeGroups build() {
                return new FrontendNodeGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryPriceV1Request} extends {@link TeaModel}
     *
     * <p>QueryPriceV1Request</p>
     */
    public static class ObserverNodeGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private String cu;

        @com.aliyun.core.annotation.NameInMap("diskNumber")
        private Integer diskNumber;

        @com.aliyun.core.annotation.NameInMap("localStorageInstanceType")
        private String localStorageInstanceType;

        @com.aliyun.core.annotation.NameInMap("residentNodeNumber")
        private Integer residentNodeNumber;

        @com.aliyun.core.annotation.NameInMap("specType")
        private String specType;

        @com.aliyun.core.annotation.NameInMap("storagePerformanceLevel")
        private String storagePerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("storageSize")
        private Integer storageSize;

        private ObserverNodeGroups(Builder builder) {
            this.cu = builder.cu;
            this.diskNumber = builder.diskNumber;
            this.localStorageInstanceType = builder.localStorageInstanceType;
            this.residentNodeNumber = builder.residentNodeNumber;
            this.specType = builder.specType;
            this.storagePerformanceLevel = builder.storagePerformanceLevel;
            this.storageSize = builder.storageSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObserverNodeGroups create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public String getCu() {
            return this.cu;
        }

        /**
         * @return diskNumber
         */
        public Integer getDiskNumber() {
            return this.diskNumber;
        }

        /**
         * @return localStorageInstanceType
         */
        public String getLocalStorageInstanceType() {
            return this.localStorageInstanceType;
        }

        /**
         * @return residentNodeNumber
         */
        public Integer getResidentNodeNumber() {
            return this.residentNodeNumber;
        }

        /**
         * @return specType
         */
        public String getSpecType() {
            return this.specType;
        }

        /**
         * @return storagePerformanceLevel
         */
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        /**
         * @return storageSize
         */
        public Integer getStorageSize() {
            return this.storageSize;
        }

        public static final class Builder {
            private String cu; 
            private Integer diskNumber; 
            private String localStorageInstanceType; 
            private Integer residentNodeNumber; 
            private String specType; 
            private String storagePerformanceLevel; 
            private Integer storageSize; 

            private Builder() {
            } 

            private Builder(ObserverNodeGroups model) {
                this.cu = model.cu;
                this.diskNumber = model.diskNumber;
                this.localStorageInstanceType = model.localStorageInstanceType;
                this.residentNodeNumber = model.residentNodeNumber;
                this.specType = model.specType;
                this.storagePerformanceLevel = model.storagePerformanceLevel;
                this.storageSize = model.storageSize;
            } 

            /**
             * <p>The number of compute units (CUs). A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder cu(String cu) {
                this.cu = cu;
                return this;
            }

            /**
             * <p>The number of disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder diskNumber(Integer diskNumber) {
                this.diskNumber = diskNumber;
                return this;
            }

            /**
             * <p>The instance type of the local SSD. You do not need to set this parameter for Observer compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder localStorageInstanceType(String localStorageInstanceType) {
                this.localStorageInstanceType = localStorageInstanceType;
                return this;
            }

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder residentNodeNumber(Integer residentNodeNumber) {
                this.residentNodeNumber = residentNodeNumber;
                return this;
            }

            /**
             * <p>The specification type of the compute group. Only the standard type is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder specType(String specType) {
                this.specType = specType;
                return this;
            }

            /**
             * <p>The performance level (PL) of the cloud disk. Only pl1 is supported, which provides a maximum of 50,000 random read/write IOPS per disk.</p>
             * 
             * <strong>example:</strong>
             * <p>pl1</p>
             */
            public Builder storagePerformanceLevel(String storagePerformanceLevel) {
                this.storagePerformanceLevel = storagePerformanceLevel;
                return this;
            }

            /**
             * <p>The storage size. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder storageSize(Integer storageSize) {
                this.storageSize = storageSize;
                return this;
            }

            public ObserverNodeGroups build() {
                return new ObserverNodeGroups(this);
            } 

        } 

    }
}
