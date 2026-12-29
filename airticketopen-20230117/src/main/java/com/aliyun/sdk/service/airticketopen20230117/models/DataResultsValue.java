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
 * {@link DataResultsValue} extends {@link TeaModel}
 *
 * <p>DataResultsValue</p>
 */
public class DataResultsValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("room")
    private Room room;

    @com.aliyun.core.annotation.NameInMap("inventories")
    private java.util.List<Inventories> inventories;

    @com.aliyun.core.annotation.NameInMap("TracerId")
    private String tracerId;

    private DataResultsValue(Builder builder) {
        this.room = builder.room;
        this.inventories = builder.inventories;
        this.tracerId = builder.tracerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataResultsValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return room
     */
    public Room getRoom() {
        return this.room;
    }

    /**
     * @return inventories
     */
    public java.util.List<Inventories> getInventories() {
        return this.inventories;
    }

    /**
     * @return tracerId
     */
    public String getTracerId() {
        return this.tracerId;
    }

    public static final class Builder {
        private Room room; 
        private java.util.List<Inventories> inventories; 
        private String tracerId; 

        private Builder() {
        } 

        private Builder(DataResultsValue model) {
            this.room = model.room;
            this.inventories = model.inventories;
            this.tracerId = model.tracerId;
        } 

        /**
         * room.
         */
        public Builder room(Room room) {
            this.room = room;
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
         * TracerId.
         */
        public Builder tracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }

        public DataResultsValue build() {
            return new DataResultsValue(this);
        } 

    } 

    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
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
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class Beds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("numBeds")
        private Integer numBeds;

        @com.aliyun.core.annotation.NameInMap("bedType")
        private String bedType;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        private Beds(Builder builder) {
            this.numBeds = builder.numBeds;
            this.bedType = builder.bedType;
            this.description = builder.description;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Beds create() {
            return builder().build();
        }

        /**
         * @return numBeds
         */
        public Integer getNumBeds() {
            return this.numBeds;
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

        public static final class Builder {
            private Integer numBeds; 
            private String bedType; 
            private String description; 

            private Builder() {
            } 

            private Builder(Beds model) {
                this.numBeds = model.numBeds;
                this.bedType = model.bedType;
                this.description = model.description;
            } 

            /**
             * numBeds.
             */
            public Builder numBeds(Integer numBeds) {
                this.numBeds = numBeds;
                return this;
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

            public Beds build() {
                return new Beds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class OccupancyPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxOccupancy")
        private Integer maxOccupancy;

        @com.aliyun.core.annotation.NameInMap("maxChildOccupancy")
        private Integer maxChildOccupancy;

        private OccupancyPolicy(Builder builder) {
            this.maxOccupancy = builder.maxOccupancy;
            this.maxChildOccupancy = builder.maxChildOccupancy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OccupancyPolicy create() {
            return builder().build();
        }

        /**
         * @return maxOccupancy
         */
        public Integer getMaxOccupancy() {
            return this.maxOccupancy;
        }

        /**
         * @return maxChildOccupancy
         */
        public Integer getMaxChildOccupancy() {
            return this.maxChildOccupancy;
        }

        public static final class Builder {
            private Integer maxOccupancy; 
            private Integer maxChildOccupancy; 

            private Builder() {
            } 

            private Builder(OccupancyPolicy model) {
                this.maxOccupancy = model.maxOccupancy;
                this.maxChildOccupancy = model.maxChildOccupancy;
            } 

            /**
             * maxOccupancy.
             */
            public Builder maxOccupancy(Integer maxOccupancy) {
                this.maxOccupancy = maxOccupancy;
                return this;
            }

            /**
             * maxChildOccupancy.
             */
            public Builder maxChildOccupancy(Integer maxChildOccupancy) {
                this.maxChildOccupancy = maxChildOccupancy;
                return this;
            }

            public OccupancyPolicy build() {
                return new OccupancyPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class EmbeddedAssets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("width")
        private Integer width;

        @com.aliyun.core.annotation.NameInMap("height")
        private Integer height;

        private EmbeddedAssets(Builder builder) {
            this.url = builder.url;
            this.width = builder.width;
            this.height = builder.height;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EmbeddedAssets create() {
            return builder().build();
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

        /**
         * @return height
         */
        public Integer getHeight() {
            return this.height;
        }

        public static final class Builder {
            private String url; 
            private Integer width; 
            private Integer height; 

            private Builder() {
            } 

            private Builder(EmbeddedAssets model) {
                this.url = model.url;
                this.width = model.width;
                this.height = model.height;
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

            /**
             * height.
             */
            public Builder height(Integer height) {
                this.height = height;
                return this;
            }

            public EmbeddedAssets build() {
                return new EmbeddedAssets(this);
            } 

        } 

    }
    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class Room extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("caption")
        private String caption;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("size")
        private Size size;

        @com.aliyun.core.annotation.NameInMap("beds")
        private java.util.List<Beds> beds;

        @com.aliyun.core.annotation.NameInMap("occupancyPolicy")
        private OccupancyPolicy occupancyPolicy;

        @com.aliyun.core.annotation.NameInMap("hotelRoomType")
        private String hotelRoomType;

        @com.aliyun.core.annotation.NameInMap("view")
        private String view;

        @com.aliyun.core.annotation.NameInMap("hasTerrace")
        private Boolean hasTerrace;

        @com.aliyun.core.annotation.NameInMap("smokingPreferences")
        private String smokingPreferences;

        @com.aliyun.core.annotation.NameInMap("embeddedAssets")
        private java.util.List<EmbeddedAssets> embeddedAssets;

        private Room(Builder builder) {
            this.providerHotelRoomId = builder.providerHotelRoomId;
            this.providerHotelId = builder.providerHotelId;
            this.caption = builder.caption;
            this.description = builder.description;
            this.size = builder.size;
            this.beds = builder.beds;
            this.occupancyPolicy = builder.occupancyPolicy;
            this.hotelRoomType = builder.hotelRoomType;
            this.view = builder.view;
            this.hasTerrace = builder.hasTerrace;
            this.smokingPreferences = builder.smokingPreferences;
            this.embeddedAssets = builder.embeddedAssets;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Room create() {
            return builder().build();
        }

        /**
         * @return providerHotelRoomId
         */
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        /**
         * @return providerHotelId
         */
        public String getProviderHotelId() {
            return this.providerHotelId;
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
         * @return size
         */
        public Size getSize() {
            return this.size;
        }

        /**
         * @return beds
         */
        public java.util.List<Beds> getBeds() {
            return this.beds;
        }

        /**
         * @return occupancyPolicy
         */
        public OccupancyPolicy getOccupancyPolicy() {
            return this.occupancyPolicy;
        }

        /**
         * @return hotelRoomType
         */
        public String getHotelRoomType() {
            return this.hotelRoomType;
        }

        /**
         * @return view
         */
        public String getView() {
            return this.view;
        }

        /**
         * @return hasTerrace
         */
        public Boolean getHasTerrace() {
            return this.hasTerrace;
        }

        /**
         * @return smokingPreferences
         */
        public String getSmokingPreferences() {
            return this.smokingPreferences;
        }

        /**
         * @return embeddedAssets
         */
        public java.util.List<EmbeddedAssets> getEmbeddedAssets() {
            return this.embeddedAssets;
        }

        public static final class Builder {
            private String providerHotelRoomId; 
            private String providerHotelId; 
            private String caption; 
            private String description; 
            private Size size; 
            private java.util.List<Beds> beds; 
            private OccupancyPolicy occupancyPolicy; 
            private String hotelRoomType; 
            private String view; 
            private Boolean hasTerrace; 
            private String smokingPreferences; 
            private java.util.List<EmbeddedAssets> embeddedAssets; 

            private Builder() {
            } 

            private Builder(Room model) {
                this.providerHotelRoomId = model.providerHotelRoomId;
                this.providerHotelId = model.providerHotelId;
                this.caption = model.caption;
                this.description = model.description;
                this.size = model.size;
                this.beds = model.beds;
                this.occupancyPolicy = model.occupancyPolicy;
                this.hotelRoomType = model.hotelRoomType;
                this.view = model.view;
                this.hasTerrace = model.hasTerrace;
                this.smokingPreferences = model.smokingPreferences;
                this.embeddedAssets = model.embeddedAssets;
            } 

            /**
             * providerHotelRoomId.
             */
            public Builder providerHotelRoomId(String providerHotelRoomId) {
                this.providerHotelRoomId = providerHotelRoomId;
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
             * size.
             */
            public Builder size(Size size) {
                this.size = size;
                return this;
            }

            /**
             * beds.
             */
            public Builder beds(java.util.List<Beds> beds) {
                this.beds = beds;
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
             * hotelRoomType.
             */
            public Builder hotelRoomType(String hotelRoomType) {
                this.hotelRoomType = hotelRoomType;
                return this;
            }

            /**
             * view.
             */
            public Builder view(String view) {
                this.view = view;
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
             * smokingPreferences.
             */
            public Builder smokingPreferences(String smokingPreferences) {
                this.smokingPreferences = smokingPreferences;
                return this;
            }

            /**
             * embeddedAssets.
             */
            public Builder embeddedAssets(java.util.List<EmbeddedAssets> embeddedAssets) {
                this.embeddedAssets = embeddedAssets;
                return this;
            }

            public Room build() {
                return new Room(this);
            } 

        } 

    }
    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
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
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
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
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class ProviderOriginalRate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("totalFare")
        private Double totalFare;

        @com.aliyun.core.annotation.NameInMap("taxes")
        private Double taxes;

        @com.aliyun.core.annotation.NameInMap("fees")
        private Double fees;

        private ProviderOriginalRate(Builder builder) {
            this.currency = builder.currency;
            this.totalFare = builder.totalFare;
            this.taxes = builder.taxes;
            this.fees = builder.fees;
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
         * @return totalFare
         */
        public Double getTotalFare() {
            return this.totalFare;
        }

        /**
         * @return taxes
         */
        public Double getTaxes() {
            return this.taxes;
        }

        /**
         * @return fees
         */
        public Double getFees() {
            return this.fees;
        }

        public static final class Builder {
            private String currency; 
            private Double totalFare; 
            private Double taxes; 
            private Double fees; 

            private Builder() {
            } 

            private Builder(ProviderOriginalRate model) {
                this.currency = model.currency;
                this.totalFare = model.totalFare;
                this.taxes = model.taxes;
                this.fees = model.fees;
            } 

            /**
             * currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * totalFare.
             */
            public Builder totalFare(Double totalFare) {
                this.totalFare = totalFare;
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
             * fees.
             */
            public Builder fees(Double fees) {
                this.fees = fees;
                return this;
            }

            public ProviderOriginalRate build() {
                return new ProviderOriginalRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class ProviderCancellationPolicyInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cancelDateTime")
        private String cancelDateTime;

        @com.aliyun.core.annotation.NameInMap("cancellationFee")
        private Double cancellationFee;

        @com.aliyun.core.annotation.NameInMap("nightCount")
        private Integer nightCount;

        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        private ProviderCancellationPolicyInfoList(Builder builder) {
            this.cancelDateTime = builder.cancelDateTime;
            this.cancellationFee = builder.cancellationFee;
            this.nightCount = builder.nightCount;
            this.currency = builder.currency;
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
         * @return nightCount
         */
        public Integer getNightCount() {
            return this.nightCount;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        public static final class Builder {
            private String cancelDateTime; 
            private Double cancellationFee; 
            private Integer nightCount; 
            private String currency; 

            private Builder() {
            } 

            private Builder(ProviderCancellationPolicyInfoList model) {
                this.cancelDateTime = model.cancelDateTime;
                this.cancellationFee = model.cancellationFee;
                this.nightCount = model.nightCount;
                this.currency = model.currency;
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
             * nightCount.
             */
            public Builder nightCount(Integer nightCount) {
                this.nightCount = nightCount;
                return this;
            }

            /**
             * currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            public ProviderCancellationPolicyInfoList build() {
                return new ProviderCancellationPolicyInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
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
     * {@link DataResultsValue} extends {@link TeaModel}
     *
     * <p>DataResultsValue</p>
     */
    public static class Inventories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("rateType")
        private String rateType;

        @com.aliyun.core.annotation.NameInMap("breakfastIncluded")
        private Boolean breakfastIncluded;

        @com.aliyun.core.annotation.NameInMap("mealPlan")
        private MealPlan mealPlan;

        @com.aliyun.core.annotation.NameInMap("wifiIncluded")
        private Boolean wifiIncluded;

        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("providerOriginalRate")
        private ProviderOriginalRate providerOriginalRate;

        @com.aliyun.core.annotation.NameInMap("numChargedRooms")
        private Integer numChargedRooms;

        @com.aliyun.core.annotation.NameInMap("refundable")
        private Boolean refundable;

        @com.aliyun.core.annotation.NameInMap("cancellationPolicy")
        private CancellationPolicy cancellationPolicy;

        @com.aliyun.core.annotation.NameInMap("commissionRate")
        private Double commissionRate;

        private Inventories(Builder builder) {
            this.availabilityToken = builder.availabilityToken;
            this.rateType = builder.rateType;
            this.breakfastIncluded = builder.breakfastIncluded;
            this.mealPlan = builder.mealPlan;
            this.wifiIncluded = builder.wifiIncluded;
            this.currency = builder.currency;
            this.providerOriginalRate = builder.providerOriginalRate;
            this.numChargedRooms = builder.numChargedRooms;
            this.refundable = builder.refundable;
            this.cancellationPolicy = builder.cancellationPolicy;
            this.commissionRate = builder.commissionRate;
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
         * @return rateType
         */
        public String getRateType() {
            return this.rateType;
        }

        /**
         * @return breakfastIncluded
         */
        public Boolean getBreakfastIncluded() {
            return this.breakfastIncluded;
        }

        /**
         * @return mealPlan
         */
        public MealPlan getMealPlan() {
            return this.mealPlan;
        }

        /**
         * @return wifiIncluded
         */
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return providerOriginalRate
         */
        public ProviderOriginalRate getProviderOriginalRate() {
            return this.providerOriginalRate;
        }

        /**
         * @return numChargedRooms
         */
        public Integer getNumChargedRooms() {
            return this.numChargedRooms;
        }

        /**
         * @return refundable
         */
        public Boolean getRefundable() {
            return this.refundable;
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

        public static final class Builder {
            private String availabilityToken; 
            private String rateType; 
            private Boolean breakfastIncluded; 
            private MealPlan mealPlan; 
            private Boolean wifiIncluded; 
            private String currency; 
            private ProviderOriginalRate providerOriginalRate; 
            private Integer numChargedRooms; 
            private Boolean refundable; 
            private CancellationPolicy cancellationPolicy; 
            private Double commissionRate; 

            private Builder() {
            } 

            private Builder(Inventories model) {
                this.availabilityToken = model.availabilityToken;
                this.rateType = model.rateType;
                this.breakfastIncluded = model.breakfastIncluded;
                this.mealPlan = model.mealPlan;
                this.wifiIncluded = model.wifiIncluded;
                this.currency = model.currency;
                this.providerOriginalRate = model.providerOriginalRate;
                this.numChargedRooms = model.numChargedRooms;
                this.refundable = model.refundable;
                this.cancellationPolicy = model.cancellationPolicy;
                this.commissionRate = model.commissionRate;
            } 

            /**
             * availabilityToken.
             */
            public Builder availabilityToken(String availabilityToken) {
                this.availabilityToken = availabilityToken;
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
             * breakfastIncluded.
             */
            public Builder breakfastIncluded(Boolean breakfastIncluded) {
                this.breakfastIncluded = breakfastIncluded;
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
             * wifiIncluded.
             */
            public Builder wifiIncluded(Boolean wifiIncluded) {
                this.wifiIncluded = wifiIncluded;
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
             * providerOriginalRate.
             */
            public Builder providerOriginalRate(ProviderOriginalRate providerOriginalRate) {
                this.providerOriginalRate = providerOriginalRate;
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
             * refundable.
             */
            public Builder refundable(Boolean refundable) {
                this.refundable = refundable;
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

            public Inventories build() {
                return new Inventories(this);
            } 

        } 

    }
}
