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
 * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaHotelListResponseBody</p>
 */
public class TravelokaHotelListResponseBody extends TeaModel {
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

    private TravelokaHotelListResponseBody(Builder builder) {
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

    public static TravelokaHotelListResponseBody create() {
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

        private Builder(TravelokaHotelListResponseBody model) {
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

        public TravelokaHotelListResponseBody build() {
            return new TravelokaHotelListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
     */
    public static class ProviderOriginalRate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fees")
        private Double fees;

        @com.aliyun.core.annotation.NameInMap("taxes")
        private Double taxes;

        @com.aliyun.core.annotation.NameInMap("totalFare")
        private Double totalFare;

        private ProviderOriginalRate(Builder builder) {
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
            private Double fees; 
            private Double taxes; 
            private Double totalFare; 

            private Builder() {
            } 

            private Builder(ProviderOriginalRate model) {
                this.fees = model.fees;
                this.taxes = model.taxes;
                this.totalFare = model.totalFare;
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
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
     */
    public static class HotelInventory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("hotelRoomName")
        private String hotelRoomName;

        @com.aliyun.core.annotation.NameInMap("maxExtraBeds")
        private Integer maxExtraBeds;

        @com.aliyun.core.annotation.NameInMap("numChargedRooms")
        private Integer numChargedRooms;

        @com.aliyun.core.annotation.NameInMap("providerOriginalRate")
        private ProviderOriginalRate providerOriginalRate;

        private HotelInventory(Builder builder) {
            this.currency = builder.currency;
            this.hotelRoomName = builder.hotelRoomName;
            this.maxExtraBeds = builder.maxExtraBeds;
            this.numChargedRooms = builder.numChargedRooms;
            this.providerOriginalRate = builder.providerOriginalRate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HotelInventory create() {
            return builder().build();
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return hotelRoomName
         */
        public String getHotelRoomName() {
            return this.hotelRoomName;
        }

        /**
         * @return maxExtraBeds
         */
        public Integer getMaxExtraBeds() {
            return this.maxExtraBeds;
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

        public static final class Builder {
            private String currency; 
            private String hotelRoomName; 
            private Integer maxExtraBeds; 
            private Integer numChargedRooms; 
            private ProviderOriginalRate providerOriginalRate; 

            private Builder() {
            } 

            private Builder(HotelInventory model) {
                this.currency = model.currency;
                this.hotelRoomName = model.hotelRoomName;
                this.maxExtraBeds = model.maxExtraBeds;
                this.numChargedRooms = model.numChargedRooms;
                this.providerOriginalRate = model.providerOriginalRate;
            } 

            /**
             * currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * hotelRoomName.
             */
            public Builder hotelRoomName(String hotelRoomName) {
                this.hotelRoomName = hotelRoomName;
                return this;
            }

            /**
             * maxExtraBeds.
             */
            public Builder maxExtraBeds(Integer maxExtraBeds) {
                this.maxExtraBeds = maxExtraBeds;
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

            public HotelInventory build() {
                return new HotelInventory(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
     */
    public static class Beds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bedType")
        private String bedType;

        @com.aliyun.core.annotation.NameInMap("numBeds")
        private Integer numBeds;

        private Beds(Builder builder) {
            this.bedType = builder.bedType;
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
         * @return numBeds
         */
        public Integer getNumBeds() {
            return this.numBeds;
        }

        public static final class Builder {
            private String bedType; 
            private Integer numBeds; 

            private Builder() {
            } 

            private Builder(Beds model) {
                this.bedType = model.bedType;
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
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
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
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
     */
    public static class Rooms extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("beds")
        private java.util.List<Beds> beds;

        @com.aliyun.core.annotation.NameInMap("occupancyPolicy")
        private OccupancyPolicy occupancyPolicy;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        @com.aliyun.core.annotation.NameInMap("rateType")
        private String rateType;

        private Rooms(Builder builder) {
            this.beds = builder.beds;
            this.occupancyPolicy = builder.occupancyPolicy;
            this.providerHotelRoomId = builder.providerHotelRoomId;
            this.rateType = builder.rateType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rooms create() {
            return builder().build();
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
         * @return providerHotelRoomId
         */
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        /**
         * @return rateType
         */
        public String getRateType() {
            return this.rateType;
        }

        public static final class Builder {
            private java.util.List<Beds> beds; 
            private OccupancyPolicy occupancyPolicy; 
            private String providerHotelRoomId; 
            private String rateType; 

            private Builder() {
            } 

            private Builder(Rooms model) {
                this.beds = model.beds;
                this.occupancyPolicy = model.occupancyPolicy;
                this.providerHotelRoomId = model.providerHotelRoomId;
                this.rateType = model.rateType;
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
             * providerHotelRoomId.
             */
            public Builder providerHotelRoomId(String providerHotelRoomId) {
                this.providerHotelRoomId = providerHotelRoomId;
                return this;
            }

            /**
             * rateType.
             */
            public Builder rateType(String rateType) {
                this.rateType = rateType;
                return this;
            }

            public Rooms build() {
                return new Rooms(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("hotelInventory")
        private HotelInventory hotelInventory;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("rooms")
        private java.util.List<Rooms> rooms;

        private Results(Builder builder) {
            this.tracerId = builder.tracerId;
            this.hotelInventory = builder.hotelInventory;
            this.providerHotelId = builder.providerHotelId;
            this.rooms = builder.rooms;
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
         * @return hotelInventory
         */
        public HotelInventory getHotelInventory() {
            return this.hotelInventory;
        }

        /**
         * @return providerHotelId
         */
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        /**
         * @return rooms
         */
        public java.util.List<Rooms> getRooms() {
            return this.rooms;
        }

        public static final class Builder {
            private String tracerId; 
            private HotelInventory hotelInventory; 
            private String providerHotelId; 
            private java.util.List<Rooms> rooms; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.tracerId = model.tracerId;
                this.hotelInventory = model.hotelInventory;
                this.providerHotelId = model.providerHotelId;
                this.rooms = model.rooms;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * hotelInventory.
             */
            public Builder hotelInventory(HotelInventory hotelInventory) {
                this.hotelInventory = hotelInventory;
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
             * rooms.
             */
            public Builder rooms(java.util.List<Rooms> rooms) {
                this.rooms = rooms;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelListResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelListResponseBody</p>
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
