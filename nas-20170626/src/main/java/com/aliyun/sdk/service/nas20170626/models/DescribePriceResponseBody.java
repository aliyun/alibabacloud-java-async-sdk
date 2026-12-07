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
 * {@link DescribePriceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePriceResponseBody</p>
 */
public class DescribePriceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Price")
    private Price price;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribePriceResponseBody(Builder builder) {
        this.price = builder.price;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePriceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return price
     */
    public Price getPrice() {
        return this.price;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Price price; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribePriceResponseBody model) {
            this.price = model.price;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The pricing information, including the order price, commodity details, and discount rules.</p>
         */
        public Builder price(Price price) {
            this.price = price;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D4E5F6A7-B8C9-0123-DEFA-234567890123</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribePriceResponseBody build() {
            return new DescribePriceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class ModuleInstance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DiscountFee")
        private Double discountFee;

        @com.aliyun.core.annotation.NameInMap("FinalUnitFee")
        private String finalUnitFee;

        @com.aliyun.core.annotation.NameInMap("ModuleCode")
        private String moduleCode;

        @com.aliyun.core.annotation.NameInMap("ModuleName")
        private String moduleName;

        @com.aliyun.core.annotation.NameInMap("OriginUnitFee")
        private String originUnitFee;

        @com.aliyun.core.annotation.NameInMap("PayFee")
        private Double payFee;

        @com.aliyun.core.annotation.NameInMap("PriceUnit")
        private String priceUnit;

        @com.aliyun.core.annotation.NameInMap("TotalProductFee")
        private Double totalProductFee;

        private ModuleInstance(Builder builder) {
            this.discountFee = builder.discountFee;
            this.finalUnitFee = builder.finalUnitFee;
            this.moduleCode = builder.moduleCode;
            this.moduleName = builder.moduleName;
            this.originUnitFee = builder.originUnitFee;
            this.payFee = builder.payFee;
            this.priceUnit = builder.priceUnit;
            this.totalProductFee = builder.totalProductFee;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModuleInstance create() {
            return builder().build();
        }

        /**
         * @return discountFee
         */
        public Double getDiscountFee() {
            return this.discountFee;
        }

        /**
         * @return finalUnitFee
         */
        public String getFinalUnitFee() {
            return this.finalUnitFee;
        }

        /**
         * @return moduleCode
         */
        public String getModuleCode() {
            return this.moduleCode;
        }

        /**
         * @return moduleName
         */
        public String getModuleName() {
            return this.moduleName;
        }

        /**
         * @return originUnitFee
         */
        public String getOriginUnitFee() {
            return this.originUnitFee;
        }

        /**
         * @return payFee
         */
        public Double getPayFee() {
            return this.payFee;
        }

        /**
         * @return priceUnit
         */
        public String getPriceUnit() {
            return this.priceUnit;
        }

        /**
         * @return totalProductFee
         */
        public Double getTotalProductFee() {
            return this.totalProductFee;
        }

        public static final class Builder {
            private Double discountFee; 
            private String finalUnitFee; 
            private String moduleCode; 
            private String moduleName; 
            private String originUnitFee; 
            private Double payFee; 
            private String priceUnit; 
            private Double totalProductFee; 

            private Builder() {
            } 

            private Builder(ModuleInstance model) {
                this.discountFee = model.discountFee;
                this.finalUnitFee = model.finalUnitFee;
                this.moduleCode = model.moduleCode;
                this.moduleName = model.moduleName;
                this.originUnitFee = model.originUnitFee;
                this.payFee = model.payFee;
                this.priceUnit = model.priceUnit;
                this.totalProductFee = model.totalProductFee;
            } 

            /**
             * DiscountFee.
             */
            public Builder discountFee(Double discountFee) {
                this.discountFee = discountFee;
                return this;
            }

            /**
             * FinalUnitFee.
             */
            public Builder finalUnitFee(String finalUnitFee) {
                this.finalUnitFee = finalUnitFee;
                return this;
            }

            /**
             * ModuleCode.
             */
            public Builder moduleCode(String moduleCode) {
                this.moduleCode = moduleCode;
                return this;
            }

            /**
             * ModuleName.
             */
            public Builder moduleName(String moduleName) {
                this.moduleName = moduleName;
                return this;
            }

            /**
             * OriginUnitFee.
             */
            public Builder originUnitFee(String originUnitFee) {
                this.originUnitFee = originUnitFee;
                return this;
            }

            /**
             * PayFee.
             */
            public Builder payFee(Double payFee) {
                this.payFee = payFee;
                return this;
            }

            /**
             * PriceUnit.
             */
            public Builder priceUnit(String priceUnit) {
                this.priceUnit = priceUnit;
                return this;
            }

            /**
             * TotalProductFee.
             */
            public Builder totalProductFee(Double totalProductFee) {
                this.totalProductFee = totalProductFee;
                return this;
            }

            public ModuleInstance build() {
                return new ModuleInstance(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class OrderLinesModuleInstance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModuleInstance")
        private java.util.List<ModuleInstance> moduleInstance;

        private OrderLinesModuleInstance(Builder builder) {
            this.moduleInstance = builder.moduleInstance;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OrderLinesModuleInstance create() {
            return builder().build();
        }

        /**
         * @return moduleInstance
         */
        public java.util.List<ModuleInstance> getModuleInstance() {
            return this.moduleInstance;
        }

        public static final class Builder {
            private java.util.List<ModuleInstance> moduleInstance; 

            private Builder() {
            } 

            private Builder(OrderLinesModuleInstance model) {
                this.moduleInstance = model.moduleInstance;
            } 

            /**
             * ModuleInstance.
             */
            public Builder moduleInstance(java.util.List<ModuleInstance> moduleInstance) {
                this.moduleInstance = moduleInstance;
                return this;
            }

            public OrderLinesModuleInstance build() {
                return new OrderLinesModuleInstance(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class OrderLines extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("CommodityCode")
        private String commodityCode;

        @com.aliyun.core.annotation.NameInMap("CommodityName")
        private String commodityName;

        @com.aliyun.core.annotation.NameInMap("DiscountPrice")
        private Double discountPrice;

        @com.aliyun.core.annotation.NameInMap("ModuleInstance")
        private OrderLinesModuleInstance moduleInstance;

        @com.aliyun.core.annotation.NameInMap("TotalCostPrice")
        private Double totalCostPrice;

        @com.aliyun.core.annotation.NameInMap("TotalPrice")
        private Double totalPrice;

        private OrderLines(Builder builder) {
            this.chargeType = builder.chargeType;
            this.commodityCode = builder.commodityCode;
            this.commodityName = builder.commodityName;
            this.discountPrice = builder.discountPrice;
            this.moduleInstance = builder.moduleInstance;
            this.totalCostPrice = builder.totalCostPrice;
            this.totalPrice = builder.totalPrice;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OrderLines create() {
            return builder().build();
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return commodityCode
         */
        public String getCommodityCode() {
            return this.commodityCode;
        }

        /**
         * @return commodityName
         */
        public String getCommodityName() {
            return this.commodityName;
        }

        /**
         * @return discountPrice
         */
        public Double getDiscountPrice() {
            return this.discountPrice;
        }

        /**
         * @return moduleInstance
         */
        public OrderLinesModuleInstance getModuleInstance() {
            return this.moduleInstance;
        }

        /**
         * @return totalCostPrice
         */
        public Double getTotalCostPrice() {
            return this.totalCostPrice;
        }

        /**
         * @return totalPrice
         */
        public Double getTotalPrice() {
            return this.totalPrice;
        }

        public static final class Builder {
            private String chargeType; 
            private String commodityCode; 
            private String commodityName; 
            private Double discountPrice; 
            private OrderLinesModuleInstance moduleInstance; 
            private Double totalCostPrice; 
            private Double totalPrice; 

            private Builder() {
            } 

            private Builder(OrderLines model) {
                this.chargeType = model.chargeType;
                this.commodityCode = model.commodityCode;
                this.commodityName = model.commodityName;
                this.discountPrice = model.discountPrice;
                this.moduleInstance = model.moduleInstance;
                this.totalCostPrice = model.totalCostPrice;
                this.totalPrice = model.totalPrice;
            } 

            /**
             * ChargeType.
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * CommodityCode.
             */
            public Builder commodityCode(String commodityCode) {
                this.commodityCode = commodityCode;
                return this;
            }

            /**
             * CommodityName.
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * DiscountPrice.
             */
            public Builder discountPrice(Double discountPrice) {
                this.discountPrice = discountPrice;
                return this;
            }

            /**
             * ModuleInstance.
             */
            public Builder moduleInstance(OrderLinesModuleInstance moduleInstance) {
                this.moduleInstance = moduleInstance;
                return this;
            }

            /**
             * TotalCostPrice.
             */
            public Builder totalCostPrice(Double totalCostPrice) {
                this.totalCostPrice = totalCostPrice;
                return this;
            }

            /**
             * TotalPrice.
             */
            public Builder totalPrice(Double totalPrice) {
                this.totalPrice = totalPrice;
                return this;
            }

            public OrderLines build() {
                return new OrderLines(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class OrderOrderLines extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OrderLines")
        private java.util.List<OrderLines> orderLines;

        private OrderOrderLines(Builder builder) {
            this.orderLines = builder.orderLines;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OrderOrderLines create() {
            return builder().build();
        }

        /**
         * @return orderLines
         */
        public java.util.List<OrderLines> getOrderLines() {
            return this.orderLines;
        }

        public static final class Builder {
            private java.util.List<OrderLines> orderLines; 

            private Builder() {
            } 

            private Builder(OrderOrderLines model) {
                this.orderLines = model.orderLines;
            } 

            /**
             * OrderLines.
             */
            public Builder orderLines(java.util.List<OrderLines> orderLines) {
                this.orderLines = orderLines;
                return this;
            }

            public OrderOrderLines build() {
                return new OrderOrderLines(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class Order extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("OrderLines")
        private OrderOrderLines orderLines;

        private Order(Builder builder) {
            this.currency = builder.currency;
            this.orderLines = builder.orderLines;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Order create() {
            return builder().build();
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return orderLines
         */
        public OrderOrderLines getOrderLines() {
            return this.orderLines;
        }

        public static final class Builder {
            private String currency; 
            private OrderOrderLines orderLines; 

            private Builder() {
            } 

            private Builder(Order model) {
                this.currency = model.currency;
                this.orderLines = model.orderLines;
            } 

            /**
             * <p>The currency unit. Valid values:</p>
             * <ul>
             * <li>CNY: Chinese Yuan.</li>
             * <li>USD: US Dollar.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * OrderLines.
             */
            public Builder orderLines(OrderOrderLines orderLines) {
                this.orderLines = orderLines;
                return this;
            }

            public Order build() {
                return new Order(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RuleDescId")
        private Long ruleDescId;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Rules(Builder builder) {
            this.name = builder.name;
            this.ruleDescId = builder.ruleDescId;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rules create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return ruleDescId
         */
        public Long getRuleDescId() {
            return this.ruleDescId;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String name; 
            private Long ruleDescId; 
            private String title; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.name = model.name;
                this.ruleDescId = model.ruleDescId;
                this.title = model.title;
            } 

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * RuleDescId.
             */
            public Builder ruleDescId(Long ruleDescId) {
                this.ruleDescId = ruleDescId;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class PriceRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Rules")
        private java.util.List<Rules> rules;

        private PriceRules(Builder builder) {
            this.rules = builder.rules;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PriceRules create() {
            return builder().build();
        }

        /**
         * @return rules
         */
        public java.util.List<Rules> getRules() {
            return this.rules;
        }

        public static final class Builder {
            private java.util.List<Rules> rules; 

            private Builder() {
            } 

            private Builder(PriceRules model) {
                this.rules = model.rules;
            } 

            /**
             * Rules.
             */
            public Builder rules(java.util.List<Rules> rules) {
                this.rules = rules;
                return this;
            }

            public PriceRules build() {
                return new PriceRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribePriceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePriceResponseBody</p>
     */
    public static class Price extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Order")
        private Order order;

        @com.aliyun.core.annotation.NameInMap("Rules")
        private PriceRules rules;

        private Price(Builder builder) {
            this.order = builder.order;
            this.rules = builder.rules;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Price create() {
            return builder().build();
        }

        /**
         * @return order
         */
        public Order getOrder() {
            return this.order;
        }

        /**
         * @return rules
         */
        public PriceRules getRules() {
            return this.rules;
        }

        public static final class Builder {
            private Order order; 
            private PriceRules rules; 

            private Builder() {
            } 

            private Builder(Price model) {
                this.order = model.order;
                this.rules = model.rules;
            } 

            /**
             * <p>The order pricing information.</p>
             */
            public Builder order(Order order) {
                this.order = order;
                return this;
            }

            /**
             * Rules.
             */
            public Builder rules(PriceRules rules) {
                this.rules = rules;
                return this;
            }

            public Price build() {
                return new Price(this);
            } 

        } 

    }
}
