// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.airticketopen20230117.models;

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
 * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaRoomListResponseBody</p>
 */
public class TravelokaRoomListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TracerId")
    private String tracerId;

    private TravelokaRoomListResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.tracerId = builder.tracerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaRoomListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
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

    /**
     * @return tracerId
     */
    public String getTracerId() {
        return this.tracerId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private String requestId; 
        private Boolean success; 
        private String tracerId; 

        private Builder() {
        } 

        private Builder(TravelokaRoomListResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.requestId = model.requestId;
            this.success = model.success;
            this.tracerId = model.tracerId;
        } 

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * ErrorCode.
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * ErrorMsg.
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * TracerId.
         */
        public Builder tracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }

        public TravelokaRoomListResponseBody build() {
            return new TravelokaRoomListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class ProviderCancellationPolicyInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cancelDateTime")
        private String cancelDateTime;

        @com.aliyun.core.annotation.NameInMap("cancellationFee")
        private Double cancellationFee;

        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("nightCount")
        private Integer nightCount;

        private ProviderCancellationPolicyInfoList(Builder builder) {
            this.cancelDateTime = builder.cancelDateTime;
            this.cancellationFee = builder.cancellationFee;
            this.currency = builder.currency;
            this.nightCount = builder.nightCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProviderCancellationPolicyInfoList create() {
            return builder().build();
        }

        /**
         * @return cancelDateTime
         */
        public String getCancelDateTime() {
            return this.cancelDateTime;
        }

        /**
         * @return cancellationFee
         */
        public Double getCancellationFee() {
            return this.cancellationFee;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return nightCount
         */
        public Integer getNightCount() {
            return this.nightCount;
        }

        public static final class Builder {
            private String cancelDateTime; 
            private Double cancellationFee; 
            private String currency; 
            private Integer nightCount; 

            private Builder() {
            } 

            private Builder(ProviderCancellationPolicyInfoList model) {
                this.cancelDateTime = model.cancelDateTime;
                this.cancellationFee = model.cancellationFee;
                this.currency = model.currency;
                this.nightCount = model.nightCount;
            } 

            /**
             * cancelDateTime.
             */
            public Builder cancelDateTime(String cancelDateTime) {
                this.cancelDateTime = cancelDateTime;
                return this;
            }

            /**
             * cancellationFee.
             */
            public Builder cancellationFee(Double cancellationFee) {
                this.cancellationFee = cancellationFee;
                return this;
            }

            /**
             * currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * nightCount.
             */
            public Builder nightCount(Integer nightCount) {
                this.nightCount = nightCount;
                return this;
            }

            public ProviderCancellationPolicyInfoList build() {
                return new ProviderCancellationPolicyInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class CancellationPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("providerCancellationPolicyInfoList")
        private java.util.List<ProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList;

        private CancellationPolicy(Builder builder) {
            this.providerCancellationPolicyInfoList = builder.providerCancellationPolicyInfoList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CancellationPolicy create() {
            return builder().build();
        }

        /**
         * @return providerCancellationPolicyInfoList
         */
        public java.util.List<ProviderCancellationPolicyInfoList> getProviderCancellationPolicyInfoList() {
            return this.providerCancellationPolicyInfoList;
        }

        public static final class Builder {
            private java.util.List<ProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList; 

            private Builder() {
            } 

            private Builder(CancellationPolicy model) {
                this.providerCancellationPolicyInfoList = model.providerCancellationPolicyInfoList;
            } 

            /**
             * providerCancellationPolicyInfoList.
             */
            public Builder providerCancellationPolicyInfoList(java.util.List<ProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList) {
                this.providerCancellationPolicyInfoList = providerCancellationPolicyInfoList;
                return this;
            }

            public CancellationPolicy build() {
                return new CancellationPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Pax extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("adults")
        private Integer adults;

        private Pax(Builder builder) {
            this.adults = builder.adults;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pax create() {
            return builder().build();
        }

        /**
         * @return adults
         */
        public Integer getAdults() {
            return this.adults;
        }

        public static final class Builder {
            private Integer adults; 

            private Builder() {
            } 

            private Builder(Pax model) {
                this.adults = model.adults;
            } 

            /**
             * adults.
             */
            public Builder adults(Integer adults) {
                this.adults = adults;
                return this;
            }

            public Pax build() {
                return new Pax(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class MealPlan extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("pax")
        private Pax pax;

        private MealPlan(Builder builder) {
            this.code = builder.code;
            this.pax = builder.pax;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MealPlan create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return pax
         */
        public Pax getPax() {
            return this.pax;
        }

        public static final class Builder {
            private String code; 
            private Pax pax; 

            private Builder() {
            } 

            private Builder(MealPlan model) {
                this.code = model.code;
                this.pax = model.pax;
            } 

            /**
             * code.
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * pax.
             */
            public Builder pax(Pax pax) {
                this.pax = pax;
                return this;
            }

            public MealPlan build() {
                return new MealPlan(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class ProviderOriginalRate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("fees")
        private Double fees;

        @com.aliyun.core.annotation.NameInMap("taxes")
        private Double taxes;

        @com.aliyun.core.annotation.NameInMap("totalFare")
        private Double totalFare;

        private ProviderOriginalRate(Builder builder) {
            this.currency = builder.currency;
            this.fees = builder.fees;
            this.taxes = builder.taxes;
            this.totalFare = builder.totalFare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProviderOriginalRate create() {
            return builder().build();
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return fees
         */
        public Double getFees() {
            return this.fees;
        }

        /**
         * @return taxes
         */
        public Double getTaxes() {
            return this.taxes;
        }

        /**
         * @return totalFare
         */
        public Double getTotalFare() {
            return this.totalFare;
        }

        public static final class Builder {
            private String currency; 
            private Double fees; 
            private Double taxes; 
            private Double totalFare; 

            private Builder() {
            } 

            private Builder(ProviderOriginalRate model) {
                this.currency = model.currency;
                this.fees = model.fees;
                this.taxes = model.taxes;
                this.totalFare = model.totalFare;
            } 

            /**
             * currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * fees.
             */
            public Builder fees(Double fees) {
                this.fees = fees;
                return this;
            }

            /**
             * taxes.
             */
            public Builder taxes(Double taxes) {
                this.taxes = taxes;
                return this;
            }

            /**
             * totalFare.
             */
            public Builder totalFare(Double totalFare) {
                this.totalFare = totalFare;
                return this;
            }

            public ProviderOriginalRate build() {
                return new ProviderOriginalRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Inventories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("breakfastIncluded")
        private Boolean breakfastIncluded;

        @com.aliyun.core.annotation.NameInMap("cancellationPolicy")
        private CancellationPolicy cancellationPolicy;

        @com.aliyun.core.annotation.NameInMap("commissionRate")
        private Double commissionRate;

        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("mealPlan")
        private MealPlan mealPlan;

        @com.aliyun.core.annotation.NameInMap("numChargedRooms")
        private Integer numChargedRooms;

        @com.aliyun.core.annotation.NameInMap("providerOriginalRate")
        private ProviderOriginalRate providerOriginalRate;

        @com.aliyun.core.annotation.NameInMap("rateType")
        private String rateType;

        @com.aliyun.core.annotation.NameInMap("refundable")
        private Boolean refundable;

        @com.aliyun.core.annotation.NameInMap("wifiIncluded")
        private Boolean wifiIncluded;

        private Inventories(Builder builder) {
            this.availabilityToken = builder.availabilityToken;
            this.breakfastIncluded = builder.breakfastIncluded;
            this.cancellationPolicy = builder.cancellationPolicy;
            this.commissionRate = builder.commissionRate;
            this.currency = builder.currency;
            this.mealPlan = builder.mealPlan;
            this.numChargedRooms = builder.numChargedRooms;
            this.providerOriginalRate = builder.providerOriginalRate;
            this.rateType = builder.rateType;
            this.refundable = builder.refundable;
            this.wifiIncluded = builder.wifiIncluded;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Inventories create() {
            return builder().build();
        }

        /**
         * @return availabilityToken
         */
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        /**
         * @return breakfastIncluded
         */
        public Boolean getBreakfastIncluded() {
            return this.breakfastIncluded;
        }

        /**
         * @return cancellationPolicy
         */
        public CancellationPolicy getCancellationPolicy() {
            return this.cancellationPolicy;
        }

        /**
         * @return commissionRate
         */
        public Double getCommissionRate() {
            return this.commissionRate;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return mealPlan
         */
        public MealPlan getMealPlan() {
            return this.mealPlan;
        }

        /**
         * @return numChargedRooms
         */
        public Integer getNumChargedRooms() {
            return this.numChargedRooms;
        }

        /**
         * @return providerOriginalRate
         */
        public ProviderOriginalRate getProviderOriginalRate() {
            return this.providerOriginalRate;
        }

        /**
         * @return rateType
         */
        public String getRateType() {
            return this.rateType;
        }

        /**
         * @return refundable
         */
        public Boolean getRefundable() {
            return this.refundable;
        }

        /**
         * @return wifiIncluded
         */
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

        public static final class Builder {
            private String availabilityToken; 
            private Boolean breakfastIncluded; 
            private CancellationPolicy cancellationPolicy; 
            private Double commissionRate; 
            private String currency; 
            private MealPlan mealPlan; 
            private Integer numChargedRooms; 
            private ProviderOriginalRate providerOriginalRate; 
            private String rateType; 
            private Boolean refundable; 
            private Boolean wifiIncluded; 

            private Builder() {
            } 

            private Builder(Inventories model) {
                this.availabilityToken = model.availabilityToken;
                this.breakfastIncluded = model.breakfastIncluded;
                this.cancellationPolicy = model.cancellationPolicy;
                this.commissionRate = model.commissionRate;
                this.currency = model.currency;
                this.mealPlan = model.mealPlan;
                this.numChargedRooms = model.numChargedRooms;
                this.providerOriginalRate = model.providerOriginalRate;
                this.rateType = model.rateType;
                this.refundable = model.refundable;
                this.wifiIncluded = model.wifiIncluded;
            } 

            /**
             * availabilityToken.
             */
            public Builder availabilityToken(String availabilityToken) {
                this.availabilityToken = availabilityToken;
                return this;
            }

            /**
             * breakfastIncluded.
             */
            public Builder breakfastIncluded(Boolean breakfastIncluded) {
                this.breakfastIncluded = breakfastIncluded;
                return this;
            }

            /**
             * cancellationPolicy.
             */
            public Builder cancellationPolicy(CancellationPolicy cancellationPolicy) {
                this.cancellationPolicy = cancellationPolicy;
                return this;
            }

            /**
             * commissionRate.
             */
            public Builder commissionRate(Double commissionRate) {
                this.commissionRate = commissionRate;
                return this;
            }

            /**
             * currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * mealPlan.
             */
            public Builder mealPlan(MealPlan mealPlan) {
                this.mealPlan = mealPlan;
                return this;
            }

            /**
             * numChargedRooms.
             */
            public Builder numChargedRooms(Integer numChargedRooms) {
                this.numChargedRooms = numChargedRooms;
                return this;
            }

            /**
             * providerOriginalRate.
             */
            public Builder providerOriginalRate(ProviderOriginalRate providerOriginalRate) {
                this.providerOriginalRate = providerOriginalRate;
                return this;
            }

            /**
             * rateType.
             */
            public Builder rateType(String rateType) {
                this.rateType = rateType;
                return this;
            }

            /**
             * refundable.
             */
            public Builder refundable(Boolean refundable) {
                this.refundable = refundable;
                return this;
            }

            /**
             * wifiIncluded.
             */
            public Builder wifiIncluded(Boolean wifiIncluded) {
                this.wifiIncluded = wifiIncluded;
                return this;
            }

            public Inventories build() {
                return new Inventories(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Beds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bedType")
        private String bedType;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("numBeds")
        private Integer numBeds;

        private Beds(Builder builder) {
            this.bedType = builder.bedType;
            this.description = builder.description;
            this.numBeds = builder.numBeds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Beds create() {
            return builder().build();
        }

        /**
         * @return bedType
         */
        public String getBedType() {
            return this.bedType;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return numBeds
         */
        public Integer getNumBeds() {
            return this.numBeds;
        }

        public static final class Builder {
            private String bedType; 
            private String description; 
            private Integer numBeds; 

            private Builder() {
            } 

            private Builder(Beds model) {
                this.bedType = model.bedType;
                this.description = model.description;
                this.numBeds = model.numBeds;
            } 

            /**
             * bedType.
             */
            public Builder bedType(String bedType) {
                this.bedType = bedType;
                return this;
            }

            /**
             * description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * numBeds.
             */
            public Builder numBeds(Integer numBeds) {
                this.numBeds = numBeds;
                return this;
            }

            public Beds build() {
                return new Beds(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class EmbeddedAssets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("height")
        private Integer height;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("width")
        private Integer width;

        private EmbeddedAssets(Builder builder) {
            this.height = builder.height;
            this.url = builder.url;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EmbeddedAssets create() {
            return builder().build();
        }

        /**
         * @return height
         */
        public Integer getHeight() {
            return this.height;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        /**
         * @return width
         */
        public Integer getWidth() {
            return this.width;
        }

        public static final class Builder {
            private Integer height; 
            private String url; 
            private Integer width; 

            private Builder() {
            } 

            private Builder(EmbeddedAssets model) {
                this.height = model.height;
                this.url = model.url;
                this.width = model.width;
            } 

            /**
             * height.
             */
            public Builder height(Integer height) {
                this.height = height;
                return this;
            }

            /**
             * url.
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * width.
             */
            public Builder width(Integer width) {
                this.width = width;
                return this;
            }

            public EmbeddedAssets build() {
                return new EmbeddedAssets(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class OccupancyPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxChildOccupancy")
        private Integer maxChildOccupancy;

        @com.aliyun.core.annotation.NameInMap("maxOccupancy")
        private Integer maxOccupancy;

        private OccupancyPolicy(Builder builder) {
            this.maxChildOccupancy = builder.maxChildOccupancy;
            this.maxOccupancy = builder.maxOccupancy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OccupancyPolicy create() {
            return builder().build();
        }

        /**
         * @return maxChildOccupancy
         */
        public Integer getMaxChildOccupancy() {
            return this.maxChildOccupancy;
        }

        /**
         * @return maxOccupancy
         */
        public Integer getMaxOccupancy() {
            return this.maxOccupancy;
        }

        public static final class Builder {
            private Integer maxChildOccupancy; 
            private Integer maxOccupancy; 

            private Builder() {
            } 

            private Builder(OccupancyPolicy model) {
                this.maxChildOccupancy = model.maxChildOccupancy;
                this.maxOccupancy = model.maxOccupancy;
            } 

            /**
             * maxChildOccupancy.
             */
            public Builder maxChildOccupancy(Integer maxChildOccupancy) {
                this.maxChildOccupancy = maxChildOccupancy;
                return this;
            }

            /**
             * maxOccupancy.
             */
            public Builder maxOccupancy(Integer maxOccupancy) {
                this.maxOccupancy = maxOccupancy;
                return this;
            }

            public OccupancyPolicy build() {
                return new OccupancyPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Size extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("size")
        private Double size;

        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        private Size(Builder builder) {
            this.size = builder.size;
            this.unit = builder.unit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Size create() {
            return builder().build();
        }

        /**
         * @return size
         */
        public Double getSize() {
            return this.size;
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        public static final class Builder {
            private Double size; 
            private String unit; 

            private Builder() {
            } 

            private Builder(Size model) {
                this.size = model.size;
                this.unit = model.unit;
            } 

            /**
             * size.
             */
            public Builder size(Double size) {
                this.size = size;
                return this;
            }

            /**
             * unit.
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            public Size build() {
                return new Size(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Room extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("beds")
        private java.util.List<Beds> beds;

        @com.aliyun.core.annotation.NameInMap("caption")
        private String caption;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("embeddedAssets")
        private java.util.List<EmbeddedAssets> embeddedAssets;

        @com.aliyun.core.annotation.NameInMap("hasTerrace")
        private Boolean hasTerrace;

        @com.aliyun.core.annotation.NameInMap("hotelRoomType")
        private String hotelRoomType;

        @com.aliyun.core.annotation.NameInMap("occupancyPolicy")
        private OccupancyPolicy occupancyPolicy;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        @com.aliyun.core.annotation.NameInMap("size")
        private Size size;

        @com.aliyun.core.annotation.NameInMap("smokingPreferences")
        private String smokingPreferences;

        @com.aliyun.core.annotation.NameInMap("view")
        private String view;

        private Room(Builder builder) {
            this.beds = builder.beds;
            this.caption = builder.caption;
            this.description = builder.description;
            this.embeddedAssets = builder.embeddedAssets;
            this.hasTerrace = builder.hasTerrace;
            this.hotelRoomType = builder.hotelRoomType;
            this.occupancyPolicy = builder.occupancyPolicy;
            this.providerHotelId = builder.providerHotelId;
            this.providerHotelRoomId = builder.providerHotelRoomId;
            this.size = builder.size;
            this.smokingPreferences = builder.smokingPreferences;
            this.view = builder.view;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Room create() {
            return builder().build();
        }

        /**
         * @return beds
         */
        public java.util.List<Beds> getBeds() {
            return this.beds;
        }

        /**
         * @return caption
         */
        public String getCaption() {
            return this.caption;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return embeddedAssets
         */
        public java.util.List<EmbeddedAssets> getEmbeddedAssets() {
            return this.embeddedAssets;
        }

        /**
         * @return hasTerrace
         */
        public Boolean getHasTerrace() {
            return this.hasTerrace;
        }

        /**
         * @return hotelRoomType
         */
        public String getHotelRoomType() {
            return this.hotelRoomType;
        }

        /**
         * @return occupancyPolicy
         */
        public OccupancyPolicy getOccupancyPolicy() {
            return this.occupancyPolicy;
        }

        /**
         * @return providerHotelId
         */
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        /**
         * @return providerHotelRoomId
         */
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        /**
         * @return size
         */
        public Size getSize() {
            return this.size;
        }

        /**
         * @return smokingPreferences
         */
        public String getSmokingPreferences() {
            return this.smokingPreferences;
        }

        /**
         * @return view
         */
        public String getView() {
            return this.view;
        }

        public static final class Builder {
            private java.util.List<Beds> beds; 
            private String caption; 
            private String description; 
            private java.util.List<EmbeddedAssets> embeddedAssets; 
            private Boolean hasTerrace; 
            private String hotelRoomType; 
            private OccupancyPolicy occupancyPolicy; 
            private String providerHotelId; 
            private String providerHotelRoomId; 
            private Size size; 
            private String smokingPreferences; 
            private String view; 

            private Builder() {
            } 

            private Builder(Room model) {
                this.beds = model.beds;
                this.caption = model.caption;
                this.description = model.description;
                this.embeddedAssets = model.embeddedAssets;
                this.hasTerrace = model.hasTerrace;
                this.hotelRoomType = model.hotelRoomType;
                this.occupancyPolicy = model.occupancyPolicy;
                this.providerHotelId = model.providerHotelId;
                this.providerHotelRoomId = model.providerHotelRoomId;
                this.size = model.size;
                this.smokingPreferences = model.smokingPreferences;
                this.view = model.view;
            } 

            /**
             * beds.
             */
            public Builder beds(java.util.List<Beds> beds) {
                this.beds = beds;
                return this;
            }

            /**
             * caption.
             */
            public Builder caption(String caption) {
                this.caption = caption;
                return this;
            }

            /**
             * description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * embeddedAssets.
             */
            public Builder embeddedAssets(java.util.List<EmbeddedAssets> embeddedAssets) {
                this.embeddedAssets = embeddedAssets;
                return this;
            }

            /**
             * hasTerrace.
             */
            public Builder hasTerrace(Boolean hasTerrace) {
                this.hasTerrace = hasTerrace;
                return this;
            }

            /**
             * hotelRoomType.
             */
            public Builder hotelRoomType(String hotelRoomType) {
                this.hotelRoomType = hotelRoomType;
                return this;
            }

            /**
             * occupancyPolicy.
             */
            public Builder occupancyPolicy(OccupancyPolicy occupancyPolicy) {
                this.occupancyPolicy = occupancyPolicy;
                return this;
            }

            /**
             * providerHotelId.
             */
            public Builder providerHotelId(String providerHotelId) {
                this.providerHotelId = providerHotelId;
                return this;
            }

            /**
             * providerHotelRoomId.
             */
            public Builder providerHotelRoomId(String providerHotelRoomId) {
                this.providerHotelRoomId = providerHotelRoomId;
                return this;
            }

            /**
             * size.
             */
            public Builder size(Size size) {
                this.size = size;
                return this;
            }

            /**
             * smokingPreferences.
             */
            public Builder smokingPreferences(String smokingPreferences) {
                this.smokingPreferences = smokingPreferences;
                return this;
            }

            /**
             * view.
             */
            public Builder view(String view) {
                this.view = view;
                return this;
            }

            public Room build() {
                return new Room(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("inventories")
        private java.util.List<Inventories> inventories;

        @com.aliyun.core.annotation.NameInMap("room")
        private Room room;

        private Results(Builder builder) {
            this.tracerId = builder.tracerId;
            this.inventories = builder.inventories;
            this.room = builder.room;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        /**
         * @return inventories
         */
        public java.util.List<Inventories> getInventories() {
            return this.inventories;
        }

        /**
         * @return room
         */
        public Room getRoom() {
            return this.room;
        }

        public static final class Builder {
            private String tracerId; 
            private java.util.List<Inventories> inventories; 
            private Room room; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.tracerId = model.tracerId;
                this.inventories = model.inventories;
                this.room = model.room;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * inventories.
             */
            public Builder inventories(java.util.List<Inventories> inventories) {
                this.inventories = inventories;
                return this;
            }

            /**
             * room.
             */
            public Builder room(Room room) {
                this.room = room;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaRoomListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaRoomListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("results")
        private java.util.List<Results> results;

        private Data(Builder builder) {
            this.results = builder.results;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return results
         */
        public java.util.List<Results> getResults() {
            return this.results;
        }

        public static final class Builder {
            private java.util.List<Results> results; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.results = model.results;
            } 

            /**
             * results.
             */
            public Builder results(java.util.List<Results> results) {
                this.results = results;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
