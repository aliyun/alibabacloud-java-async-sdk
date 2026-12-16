// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeModelClassListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeModelClassListResponseBody</p>
 */
public class DescribeModelClassListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeModelClassListResponseBody(Builder builder) {
        this.items = builder.items;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeModelClassListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private String regionId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeModelClassListResponseBody model) {
            this.items = model.items;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of available model specifications.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The ID of the queried region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>E2E-REQUEST-ID</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeModelClassListResponseBody build() {
            return new DescribeModelClassListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeModelClassListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeModelClassListResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClassCode")
        private String classCode;

        @com.aliyun.core.annotation.NameInMap("Cpu")
        private Integer cpu;

        @com.aliyun.core.annotation.NameInMap("DefaultCapacity")
        private Long defaultCapacity;

        @com.aliyun.core.annotation.NameInMap("DefaultEngine")
        private String defaultEngine;

        @com.aliyun.core.annotation.NameInMap("EngineConfigs")
        private java.util.Map<String, ItemsEngineConfigsValue> engineConfigs;

        @com.aliyun.core.annotation.NameInMap("HourlyConvertedPrice")
        private String hourlyConvertedPrice;

        @com.aliyun.core.annotation.NameInMap("MemoryClass")
        private Integer memoryClass;

        @com.aliyun.core.annotation.NameInMap("MonthlyDiscountPrice")
        private String monthlyDiscountPrice;

        @com.aliyun.core.annotation.NameInMap("MonthlyOriginalPrice")
        private String monthlyOriginalPrice;

        @com.aliyun.core.annotation.NameInMap("SupportedEngines")
        private java.util.List<String> supportedEngines;

        private Items(Builder builder) {
            this.classCode = builder.classCode;
            this.cpu = builder.cpu;
            this.defaultCapacity = builder.defaultCapacity;
            this.defaultEngine = builder.defaultEngine;
            this.engineConfigs = builder.engineConfigs;
            this.hourlyConvertedPrice = builder.hourlyConvertedPrice;
            this.memoryClass = builder.memoryClass;
            this.monthlyDiscountPrice = builder.monthlyDiscountPrice;
            this.monthlyOriginalPrice = builder.monthlyOriginalPrice;
            this.supportedEngines = builder.supportedEngines;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return classCode
         */
        public String getClassCode() {
            return this.classCode;
        }

        /**
         * @return cpu
         */
        public Integer getCpu() {
            return this.cpu;
        }

        /**
         * @return defaultCapacity
         */
        public Long getDefaultCapacity() {
            return this.defaultCapacity;
        }

        /**
         * @return defaultEngine
         */
        public String getDefaultEngine() {
            return this.defaultEngine;
        }

        /**
         * @return engineConfigs
         */
        public java.util.Map<String, ItemsEngineConfigsValue> getEngineConfigs() {
            return this.engineConfigs;
        }

        /**
         * @return hourlyConvertedPrice
         */
        public String getHourlyConvertedPrice() {
            return this.hourlyConvertedPrice;
        }

        /**
         * @return memoryClass
         */
        public Integer getMemoryClass() {
            return this.memoryClass;
        }

        /**
         * @return monthlyDiscountPrice
         */
        public String getMonthlyDiscountPrice() {
            return this.monthlyDiscountPrice;
        }

        /**
         * @return monthlyOriginalPrice
         */
        public String getMonthlyOriginalPrice() {
            return this.monthlyOriginalPrice;
        }

        /**
         * @return supportedEngines
         */
        public java.util.List<String> getSupportedEngines() {
            return this.supportedEngines;
        }

        public static final class Builder {
            private String classCode; 
            private Integer cpu; 
            private Long defaultCapacity; 
            private String defaultEngine; 
            private java.util.Map<String, ItemsEngineConfigsValue> engineConfigs; 
            private String hourlyConvertedPrice; 
            private Integer memoryClass; 
            private String monthlyDiscountPrice; 
            private String monthlyOriginalPrice; 
            private java.util.List<String> supportedEngines; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.classCode = model.classCode;
                this.cpu = model.cpu;
                this.defaultCapacity = model.defaultCapacity;
                this.defaultEngine = model.defaultEngine;
                this.engineConfigs = model.engineConfigs;
                this.hourlyConvertedPrice = model.hourlyConvertedPrice;
                this.memoryClass = model.memoryClass;
                this.monthlyDiscountPrice = model.monthlyDiscountPrice;
                this.monthlyOriginalPrice = model.monthlyOriginalPrice;
                this.supportedEngines = model.supportedEngines;
            } 

            /**
             * <p>The code of the model deployment specification.</p>
             * 
             * <strong>example:</strong>
             * <p>polar.pg.g8.2xlarge.gu2050</p>
             */
            public Builder classCode(String classCode) {
                this.classCode = classCode;
                return this;
            }

            /**
             * <p>The number of CPU cores for the specification.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder cpu(Integer cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * <p>The default model capacity of the specification.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder defaultCapacity(Long defaultCapacity) {
                this.defaultCapacity = defaultCapacity;
                return this;
            }

            /**
             * <p>The default inference engine used for the specification.</p>
             * 
             * <strong>example:</strong>
             * <p>sglang</p>
             */
            public Builder defaultEngine(String defaultEngine) {
                this.defaultEngine = defaultEngine;
                return this;
            }

            /**
             * <p>The startup configurations indexed by inference engine name.</p>
             */
            public Builder engineConfigs(java.util.Map<String, ItemsEngineConfigsValue> engineConfigs) {
                this.engineConfigs = engineConfigs;
                return this;
            }

            /**
             * <p>The hourly price converted by dividing the discounted monthly subscription price by 720, in CNY. This parameter is an empty string if the price inquiry is unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>28.75</p>
             */
            public Builder hourlyConvertedPrice(String hourlyConvertedPrice) {
                this.hourlyConvertedPrice = hourlyConvertedPrice;
                return this;
            }

            /**
             * <p>The memory size of the specification, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder memoryClass(Integer memoryClass) {
                this.memoryClass = memoryClass;
                return this;
            }

            /**
             * <p>The discounted monthly subscription price of the specification for the customer, in CNY. This parameter is an empty string if the price inquiry is unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>20700.00</p>
             */
            public Builder monthlyDiscountPrice(String monthlyDiscountPrice) {
                this.monthlyDiscountPrice = monthlyDiscountPrice;
                return this;
            }

            /**
             * <p>The original monthly subscription price of the specification, in CNY. This parameter is an empty string if the price inquiry is unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>20700.00</p>
             */
            public Builder monthlyOriginalPrice(String monthlyOriginalPrice) {
                this.monthlyOriginalPrice = monthlyOriginalPrice;
                return this;
            }

            /**
             * <p>The list of inference engines supported by the specification.</p>
             */
            public Builder supportedEngines(java.util.List<String> supportedEngines) {
                this.supportedEngines = supportedEngines;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
