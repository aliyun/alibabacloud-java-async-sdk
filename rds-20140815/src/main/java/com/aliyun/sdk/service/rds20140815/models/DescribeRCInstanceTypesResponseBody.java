// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeRCInstanceTypesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRCInstanceTypesResponseBody</p>
 */
public class DescribeRCInstanceTypesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InstanceTypes")
    private InstanceTypes instanceTypes;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeRCInstanceTypesResponseBody(Builder builder) {
        this.instanceTypes = builder.instanceTypes;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRCInstanceTypesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceTypes
     */
    public InstanceTypes getInstanceTypes() {
        return this.instanceTypes;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private InstanceTypes instanceTypes; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeRCInstanceTypesResponseBody model) {
            this.instanceTypes = model.instanceTypes;
            this.requestId = model.requestId;
        } 

        /**
         * InstanceTypes.
         */
        public Builder instanceTypes(InstanceTypes instanceTypes) {
            this.instanceTypes = instanceTypes;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeRCInstanceTypesResponseBody build() {
            return new DescribeRCInstanceTypesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRCInstanceTypesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRCInstanceTypesResponseBody</p>
     */
    public static class SupportedBootModes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SupportedBootMode")
        private java.util.List<String> supportedBootMode;

        private SupportedBootModes(Builder builder) {
            this.supportedBootMode = builder.supportedBootMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportedBootModes create() {
            return builder().build();
        }

        /**
         * @return supportedBootMode
         */
        public java.util.List<String> getSupportedBootMode() {
            return this.supportedBootMode;
        }

        public static final class Builder {
            private java.util.List<String> supportedBootMode; 

            private Builder() {
            } 

            private Builder(SupportedBootModes model) {
                this.supportedBootMode = model.supportedBootMode;
            } 

            /**
             * SupportedBootMode.
             */
            public Builder supportedBootMode(java.util.List<String> supportedBootMode) {
                this.supportedBootMode = supportedBootMode;
                return this;
            }

            public SupportedBootModes build() {
                return new SupportedBootModes(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeRCInstanceTypesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRCInstanceTypesResponseBody</p>
     */
    public static class InstanceType extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BaselineCredit")
        private Integer baselineCredit;

        @com.aliyun.core.annotation.NameInMap("CpuCoreCount")
        private Integer cpuCoreCount;

        @com.aliyun.core.annotation.NameInMap("DiskQuantity")
        private Long diskQuantity;

        @com.aliyun.core.annotation.NameInMap("EniIpv6AddressQuantity")
        private Integer eniIpv6AddressQuantity;

        @com.aliyun.core.annotation.NameInMap("EniPrivateIpAddressQuantity")
        private Integer eniPrivateIpAddressQuantity;

        @com.aliyun.core.annotation.NameInMap("EniQuantity")
        private Integer eniQuantity;

        @com.aliyun.core.annotation.NameInMap("EniTotalQuantity")
        private Integer eniTotalQuantity;

        @com.aliyun.core.annotation.NameInMap("EniTrunkSupported")
        private Boolean eniTrunkSupported;

        @com.aliyun.core.annotation.NameInMap("EriQuantity")
        private Integer eriQuantity;

        @com.aliyun.core.annotation.NameInMap("InitialCredit")
        private Integer initialCredit;

        @com.aliyun.core.annotation.NameInMap("InstanceBandwidthRx")
        private Long instanceBandwidthRx;

        @com.aliyun.core.annotation.NameInMap("InstanceBandwidthTx")
        private Long instanceBandwidthTx;

        @com.aliyun.core.annotation.NameInMap("InstanceCategory")
        private String instanceCategory;

        @com.aliyun.core.annotation.NameInMap("InstanceFamilyLevel")
        private String instanceFamilyLevel;

        @com.aliyun.core.annotation.NameInMap("InstancePpsRx")
        private Long instancePpsRx;

        @com.aliyun.core.annotation.NameInMap("InstancePpsTx")
        private Long instancePpsTx;

        @com.aliyun.core.annotation.NameInMap("InstanceTypeFamily")
        private String instanceTypeFamily;

        @com.aliyun.core.annotation.NameInMap("InstanceTypeId")
        private String instanceTypeId;

        @com.aliyun.core.annotation.NameInMap("JumboFrameSupport")
        private Boolean jumboFrameSupport;

        @com.aliyun.core.annotation.NameInMap("LocalStorageAmount")
        private Integer localStorageAmount;

        @com.aliyun.core.annotation.NameInMap("LocalStorageCapacity")
        private Long localStorageCapacity;

        @com.aliyun.core.annotation.NameInMap("LocalStorageCategory")
        private String localStorageCategory;

        @com.aliyun.core.annotation.NameInMap("MaximumQueueNumberPerEni")
        private Integer maximumQueueNumberPerEni;

        @com.aliyun.core.annotation.NameInMap("MemorySize")
        private Integer memorySize;

        @com.aliyun.core.annotation.NameInMap("NetworkCardQuantity")
        private Integer networkCardQuantity;

        @com.aliyun.core.annotation.NameInMap("NetworkEncryptionSupport")
        private Boolean networkEncryptionSupport;

        @com.aliyun.core.annotation.NameInMap("NvmeSupport")
        private String nvmeSupport;

        @com.aliyun.core.annotation.NameInMap("PrimaryEniQueueNumber")
        private Integer primaryEniQueueNumber;

        @com.aliyun.core.annotation.NameInMap("QueuePairNumber")
        private Integer queuePairNumber;

        @com.aliyun.core.annotation.NameInMap("SecondaryEniQueueNumber")
        private Integer secondaryEniQueueNumber;

        @com.aliyun.core.annotation.NameInMap("SupportedBootModes")
        private SupportedBootModes supportedBootModes;

        @com.aliyun.core.annotation.NameInMap("TotalEniQueueQuantity")
        private Integer totalEniQueueQuantity;

        private InstanceType(Builder builder) {
            this.baselineCredit = builder.baselineCredit;
            this.cpuCoreCount = builder.cpuCoreCount;
            this.diskQuantity = builder.diskQuantity;
            this.eniIpv6AddressQuantity = builder.eniIpv6AddressQuantity;
            this.eniPrivateIpAddressQuantity = builder.eniPrivateIpAddressQuantity;
            this.eniQuantity = builder.eniQuantity;
            this.eniTotalQuantity = builder.eniTotalQuantity;
            this.eniTrunkSupported = builder.eniTrunkSupported;
            this.eriQuantity = builder.eriQuantity;
            this.initialCredit = builder.initialCredit;
            this.instanceBandwidthRx = builder.instanceBandwidthRx;
            this.instanceBandwidthTx = builder.instanceBandwidthTx;
            this.instanceCategory = builder.instanceCategory;
            this.instanceFamilyLevel = builder.instanceFamilyLevel;
            this.instancePpsRx = builder.instancePpsRx;
            this.instancePpsTx = builder.instancePpsTx;
            this.instanceTypeFamily = builder.instanceTypeFamily;
            this.instanceTypeId = builder.instanceTypeId;
            this.jumboFrameSupport = builder.jumboFrameSupport;
            this.localStorageAmount = builder.localStorageAmount;
            this.localStorageCapacity = builder.localStorageCapacity;
            this.localStorageCategory = builder.localStorageCategory;
            this.maximumQueueNumberPerEni = builder.maximumQueueNumberPerEni;
            this.memorySize = builder.memorySize;
            this.networkCardQuantity = builder.networkCardQuantity;
            this.networkEncryptionSupport = builder.networkEncryptionSupport;
            this.nvmeSupport = builder.nvmeSupport;
            this.primaryEniQueueNumber = builder.primaryEniQueueNumber;
            this.queuePairNumber = builder.queuePairNumber;
            this.secondaryEniQueueNumber = builder.secondaryEniQueueNumber;
            this.supportedBootModes = builder.supportedBootModes;
            this.totalEniQueueQuantity = builder.totalEniQueueQuantity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceType create() {
            return builder().build();
        }

        /**
         * @return baselineCredit
         */
        public Integer getBaselineCredit() {
            return this.baselineCredit;
        }

        /**
         * @return cpuCoreCount
         */
        public Integer getCpuCoreCount() {
            return this.cpuCoreCount;
        }

        /**
         * @return diskQuantity
         */
        public Long getDiskQuantity() {
            return this.diskQuantity;
        }

        /**
         * @return eniIpv6AddressQuantity
         */
        public Integer getEniIpv6AddressQuantity() {
            return this.eniIpv6AddressQuantity;
        }

        /**
         * @return eniPrivateIpAddressQuantity
         */
        public Integer getEniPrivateIpAddressQuantity() {
            return this.eniPrivateIpAddressQuantity;
        }

        /**
         * @return eniQuantity
         */
        public Integer getEniQuantity() {
            return this.eniQuantity;
        }

        /**
         * @return eniTotalQuantity
         */
        public Integer getEniTotalQuantity() {
            return this.eniTotalQuantity;
        }

        /**
         * @return eniTrunkSupported
         */
        public Boolean getEniTrunkSupported() {
            return this.eniTrunkSupported;
        }

        /**
         * @return eriQuantity
         */
        public Integer getEriQuantity() {
            return this.eriQuantity;
        }

        /**
         * @return initialCredit
         */
        public Integer getInitialCredit() {
            return this.initialCredit;
        }

        /**
         * @return instanceBandwidthRx
         */
        public Long getInstanceBandwidthRx() {
            return this.instanceBandwidthRx;
        }

        /**
         * @return instanceBandwidthTx
         */
        public Long getInstanceBandwidthTx() {
            return this.instanceBandwidthTx;
        }

        /**
         * @return instanceCategory
         */
        public String getInstanceCategory() {
            return this.instanceCategory;
        }

        /**
         * @return instanceFamilyLevel
         */
        public String getInstanceFamilyLevel() {
            return this.instanceFamilyLevel;
        }

        /**
         * @return instancePpsRx
         */
        public Long getInstancePpsRx() {
            return this.instancePpsRx;
        }

        /**
         * @return instancePpsTx
         */
        public Long getInstancePpsTx() {
            return this.instancePpsTx;
        }

        /**
         * @return instanceTypeFamily
         */
        public String getInstanceTypeFamily() {
            return this.instanceTypeFamily;
        }

        /**
         * @return instanceTypeId
         */
        public String getInstanceTypeId() {
            return this.instanceTypeId;
        }

        /**
         * @return jumboFrameSupport
         */
        public Boolean getJumboFrameSupport() {
            return this.jumboFrameSupport;
        }

        /**
         * @return localStorageAmount
         */
        public Integer getLocalStorageAmount() {
            return this.localStorageAmount;
        }

        /**
         * @return localStorageCapacity
         */
        public Long getLocalStorageCapacity() {
            return this.localStorageCapacity;
        }

        /**
         * @return localStorageCategory
         */
        public String getLocalStorageCategory() {
            return this.localStorageCategory;
        }

        /**
         * @return maximumQueueNumberPerEni
         */
        public Integer getMaximumQueueNumberPerEni() {
            return this.maximumQueueNumberPerEni;
        }

        /**
         * @return memorySize
         */
        public Integer getMemorySize() {
            return this.memorySize;
        }

        /**
         * @return networkCardQuantity
         */
        public Integer getNetworkCardQuantity() {
            return this.networkCardQuantity;
        }

        /**
         * @return networkEncryptionSupport
         */
        public Boolean getNetworkEncryptionSupport() {
            return this.networkEncryptionSupport;
        }

        /**
         * @return nvmeSupport
         */
        public String getNvmeSupport() {
            return this.nvmeSupport;
        }

        /**
         * @return primaryEniQueueNumber
         */
        public Integer getPrimaryEniQueueNumber() {
            return this.primaryEniQueueNumber;
        }

        /**
         * @return queuePairNumber
         */
        public Integer getQueuePairNumber() {
            return this.queuePairNumber;
        }

        /**
         * @return secondaryEniQueueNumber
         */
        public Integer getSecondaryEniQueueNumber() {
            return this.secondaryEniQueueNumber;
        }

        /**
         * @return supportedBootModes
         */
        public SupportedBootModes getSupportedBootModes() {
            return this.supportedBootModes;
        }

        /**
         * @return totalEniQueueQuantity
         */
        public Integer getTotalEniQueueQuantity() {
            return this.totalEniQueueQuantity;
        }

        public static final class Builder {
            private Integer baselineCredit; 
            private Integer cpuCoreCount; 
            private Long diskQuantity; 
            private Integer eniIpv6AddressQuantity; 
            private Integer eniPrivateIpAddressQuantity; 
            private Integer eniQuantity; 
            private Integer eniTotalQuantity; 
            private Boolean eniTrunkSupported; 
            private Integer eriQuantity; 
            private Integer initialCredit; 
            private Long instanceBandwidthRx; 
            private Long instanceBandwidthTx; 
            private String instanceCategory; 
            private String instanceFamilyLevel; 
            private Long instancePpsRx; 
            private Long instancePpsTx; 
            private String instanceTypeFamily; 
            private String instanceTypeId; 
            private Boolean jumboFrameSupport; 
            private Integer localStorageAmount; 
            private Long localStorageCapacity; 
            private String localStorageCategory; 
            private Integer maximumQueueNumberPerEni; 
            private Integer memorySize; 
            private Integer networkCardQuantity; 
            private Boolean networkEncryptionSupport; 
            private String nvmeSupport; 
            private Integer primaryEniQueueNumber; 
            private Integer queuePairNumber; 
            private Integer secondaryEniQueueNumber; 
            private SupportedBootModes supportedBootModes; 
            private Integer totalEniQueueQuantity; 

            private Builder() {
            } 

            private Builder(InstanceType model) {
                this.baselineCredit = model.baselineCredit;
                this.cpuCoreCount = model.cpuCoreCount;
                this.diskQuantity = model.diskQuantity;
                this.eniIpv6AddressQuantity = model.eniIpv6AddressQuantity;
                this.eniPrivateIpAddressQuantity = model.eniPrivateIpAddressQuantity;
                this.eniQuantity = model.eniQuantity;
                this.eniTotalQuantity = model.eniTotalQuantity;
                this.eniTrunkSupported = model.eniTrunkSupported;
                this.eriQuantity = model.eriQuantity;
                this.initialCredit = model.initialCredit;
                this.instanceBandwidthRx = model.instanceBandwidthRx;
                this.instanceBandwidthTx = model.instanceBandwidthTx;
                this.instanceCategory = model.instanceCategory;
                this.instanceFamilyLevel = model.instanceFamilyLevel;
                this.instancePpsRx = model.instancePpsRx;
                this.instancePpsTx = model.instancePpsTx;
                this.instanceTypeFamily = model.instanceTypeFamily;
                this.instanceTypeId = model.instanceTypeId;
                this.jumboFrameSupport = model.jumboFrameSupport;
                this.localStorageAmount = model.localStorageAmount;
                this.localStorageCapacity = model.localStorageCapacity;
                this.localStorageCategory = model.localStorageCategory;
                this.maximumQueueNumberPerEni = model.maximumQueueNumberPerEni;
                this.memorySize = model.memorySize;
                this.networkCardQuantity = model.networkCardQuantity;
                this.networkEncryptionSupport = model.networkEncryptionSupport;
                this.nvmeSupport = model.nvmeSupport;
                this.primaryEniQueueNumber = model.primaryEniQueueNumber;
                this.queuePairNumber = model.queuePairNumber;
                this.secondaryEniQueueNumber = model.secondaryEniQueueNumber;
                this.supportedBootModes = model.supportedBootModes;
                this.totalEniQueueQuantity = model.totalEniQueueQuantity;
            } 

            /**
             * BaselineCredit.
             */
            public Builder baselineCredit(Integer baselineCredit) {
                this.baselineCredit = baselineCredit;
                return this;
            }

            /**
             * CpuCoreCount.
             */
            public Builder cpuCoreCount(Integer cpuCoreCount) {
                this.cpuCoreCount = cpuCoreCount;
                return this;
            }

            /**
             * DiskQuantity.
             */
            public Builder diskQuantity(Long diskQuantity) {
                this.diskQuantity = diskQuantity;
                return this;
            }

            /**
             * EniIpv6AddressQuantity.
             */
            public Builder eniIpv6AddressQuantity(Integer eniIpv6AddressQuantity) {
                this.eniIpv6AddressQuantity = eniIpv6AddressQuantity;
                return this;
            }

            /**
             * EniPrivateIpAddressQuantity.
             */
            public Builder eniPrivateIpAddressQuantity(Integer eniPrivateIpAddressQuantity) {
                this.eniPrivateIpAddressQuantity = eniPrivateIpAddressQuantity;
                return this;
            }

            /**
             * EniQuantity.
             */
            public Builder eniQuantity(Integer eniQuantity) {
                this.eniQuantity = eniQuantity;
                return this;
            }

            /**
             * EniTotalQuantity.
             */
            public Builder eniTotalQuantity(Integer eniTotalQuantity) {
                this.eniTotalQuantity = eniTotalQuantity;
                return this;
            }

            /**
             * EniTrunkSupported.
             */
            public Builder eniTrunkSupported(Boolean eniTrunkSupported) {
                this.eniTrunkSupported = eniTrunkSupported;
                return this;
            }

            /**
             * EriQuantity.
             */
            public Builder eriQuantity(Integer eriQuantity) {
                this.eriQuantity = eriQuantity;
                return this;
            }

            /**
             * InitialCredit.
             */
            public Builder initialCredit(Integer initialCredit) {
                this.initialCredit = initialCredit;
                return this;
            }

            /**
             * InstanceBandwidthRx.
             */
            public Builder instanceBandwidthRx(Long instanceBandwidthRx) {
                this.instanceBandwidthRx = instanceBandwidthRx;
                return this;
            }

            /**
             * InstanceBandwidthTx.
             */
            public Builder instanceBandwidthTx(Long instanceBandwidthTx) {
                this.instanceBandwidthTx = instanceBandwidthTx;
                return this;
            }

            /**
             * InstanceCategory.
             */
            public Builder instanceCategory(String instanceCategory) {
                this.instanceCategory = instanceCategory;
                return this;
            }

            /**
             * InstanceFamilyLevel.
             */
            public Builder instanceFamilyLevel(String instanceFamilyLevel) {
                this.instanceFamilyLevel = instanceFamilyLevel;
                return this;
            }

            /**
             * InstancePpsRx.
             */
            public Builder instancePpsRx(Long instancePpsRx) {
                this.instancePpsRx = instancePpsRx;
                return this;
            }

            /**
             * InstancePpsTx.
             */
            public Builder instancePpsTx(Long instancePpsTx) {
                this.instancePpsTx = instancePpsTx;
                return this;
            }

            /**
             * InstanceTypeFamily.
             */
            public Builder instanceTypeFamily(String instanceTypeFamily) {
                this.instanceTypeFamily = instanceTypeFamily;
                return this;
            }

            /**
             * InstanceTypeId.
             */
            public Builder instanceTypeId(String instanceTypeId) {
                this.instanceTypeId = instanceTypeId;
                return this;
            }

            /**
             * JumboFrameSupport.
             */
            public Builder jumboFrameSupport(Boolean jumboFrameSupport) {
                this.jumboFrameSupport = jumboFrameSupport;
                return this;
            }

            /**
             * LocalStorageAmount.
             */
            public Builder localStorageAmount(Integer localStorageAmount) {
                this.localStorageAmount = localStorageAmount;
                return this;
            }

            /**
             * LocalStorageCapacity.
             */
            public Builder localStorageCapacity(Long localStorageCapacity) {
                this.localStorageCapacity = localStorageCapacity;
                return this;
            }

            /**
             * LocalStorageCategory.
             */
            public Builder localStorageCategory(String localStorageCategory) {
                this.localStorageCategory = localStorageCategory;
                return this;
            }

            /**
             * MaximumQueueNumberPerEni.
             */
            public Builder maximumQueueNumberPerEni(Integer maximumQueueNumberPerEni) {
                this.maximumQueueNumberPerEni = maximumQueueNumberPerEni;
                return this;
            }

            /**
             * MemorySize.
             */
            public Builder memorySize(Integer memorySize) {
                this.memorySize = memorySize;
                return this;
            }

            /**
             * NetworkCardQuantity.
             */
            public Builder networkCardQuantity(Integer networkCardQuantity) {
                this.networkCardQuantity = networkCardQuantity;
                return this;
            }

            /**
             * NetworkEncryptionSupport.
             */
            public Builder networkEncryptionSupport(Boolean networkEncryptionSupport) {
                this.networkEncryptionSupport = networkEncryptionSupport;
                return this;
            }

            /**
             * NvmeSupport.
             */
            public Builder nvmeSupport(String nvmeSupport) {
                this.nvmeSupport = nvmeSupport;
                return this;
            }

            /**
             * PrimaryEniQueueNumber.
             */
            public Builder primaryEniQueueNumber(Integer primaryEniQueueNumber) {
                this.primaryEniQueueNumber = primaryEniQueueNumber;
                return this;
            }

            /**
             * QueuePairNumber.
             */
            public Builder queuePairNumber(Integer queuePairNumber) {
                this.queuePairNumber = queuePairNumber;
                return this;
            }

            /**
             * SecondaryEniQueueNumber.
             */
            public Builder secondaryEniQueueNumber(Integer secondaryEniQueueNumber) {
                this.secondaryEniQueueNumber = secondaryEniQueueNumber;
                return this;
            }

            /**
             * SupportedBootModes.
             */
            public Builder supportedBootModes(SupportedBootModes supportedBootModes) {
                this.supportedBootModes = supportedBootModes;
                return this;
            }

            /**
             * TotalEniQueueQuantity.
             */
            public Builder totalEniQueueQuantity(Integer totalEniQueueQuantity) {
                this.totalEniQueueQuantity = totalEniQueueQuantity;
                return this;
            }

            public InstanceType build() {
                return new InstanceType(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeRCInstanceTypesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRCInstanceTypesResponseBody</p>
     */
    public static class InstanceTypes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InstanceType")
        private java.util.List<InstanceType> instanceType;

        private InstanceTypes(Builder builder) {
            this.instanceType = builder.instanceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceTypes create() {
            return builder().build();
        }

        /**
         * @return instanceType
         */
        public java.util.List<InstanceType> getInstanceType() {
            return this.instanceType;
        }

        public static final class Builder {
            private java.util.List<InstanceType> instanceType; 

            private Builder() {
            } 

            private Builder(InstanceTypes model) {
                this.instanceType = model.instanceType;
            } 

            /**
             * InstanceType.
             */
            public Builder instanceType(java.util.List<InstanceType> instanceType) {
                this.instanceType = instanceType;
                return this;
            }

            public InstanceTypes build() {
                return new InstanceTypes(this);
            } 

        } 

    }
}
