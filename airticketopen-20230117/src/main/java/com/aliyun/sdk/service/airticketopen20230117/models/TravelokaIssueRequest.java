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
 * {@link TravelokaIssueRequest} extends {@link RequestModel}
 *
 * <p>TravelokaIssueRequest</p>
 */
public class TravelokaIssueRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("hotelBooking")
    private HotelBooking hotelBooking;

    private TravelokaIssueRequest(Builder builder) {
        super(builder);
        this.hotelBooking = builder.hotelBooking;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaIssueRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hotelBooking
     */
    public HotelBooking getHotelBooking() {
        return this.hotelBooking;
    }

    public static final class Builder extends Request.Builder<TravelokaIssueRequest, Builder> {
        private HotelBooking hotelBooking; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaIssueRequest request) {
            super(request);
            this.hotelBooking = request.hotelBooking;
        } 

        /**
         * hotelBooking.
         */
        public Builder hotelBooking(HotelBooking hotelBooking) {
            String hotelBookingShrink = shrink(hotelBooking, "hotelBooking", "json");
            this.putBodyParameter("hotelBooking", hotelBookingShrink);
            this.hotelBooking = hotelBooking;
            return this;
        }

        @Override
        public TravelokaIssueRequest build() {
            return new TravelokaIssueRequest(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaIssueRequest} extends {@link TeaModel}
     *
     * <p>TravelokaIssueRequest</p>
     */
    public static class Guests extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("firstName")
        private String firstName;

        @com.aliyun.core.annotation.NameInMap("lastName")
        private String lastName;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        private Guests(Builder builder) {
            this.tracerId = builder.tracerId;
            this.firstName = builder.firstName;
            this.lastName = builder.lastName;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Guests create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        /**
         * @return firstName
         */
        public String getFirstName() {
            return this.firstName;
        }

        /**
         * @return lastName
         */
        public String getLastName() {
            return this.lastName;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String tracerId; 
            private String firstName; 
            private String lastName; 
            private String title; 

            private Builder() {
            } 

            private Builder(Guests model) {
                this.tracerId = model.tracerId;
                this.firstName = model.firstName;
                this.lastName = model.lastName;
                this.title = model.title;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * firstName.
             */
            public Builder firstName(String firstName) {
                this.firstName = firstName;
                return this;
            }

            /**
             * lastName.
             */
            public Builder lastName(String lastName) {
                this.lastName = lastName;
                return this;
            }

            /**
             * title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Guests build() {
                return new Guests(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaIssueRequest} extends {@link TeaModel}
     *
     * <p>TravelokaIssueRequest</p>
     */
    public static class GuestInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("guests")
        private java.util.List<Guests> guests;

        @com.aliyun.core.annotation.NameInMap("numAdults")
        private Integer numAdults;

        @com.aliyun.core.annotation.NameInMap("numChildren")
        private Integer numChildren;

        private GuestInfo(Builder builder) {
            this.guests = builder.guests;
            this.numAdults = builder.numAdults;
            this.numChildren = builder.numChildren;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GuestInfo create() {
            return builder().build();
        }

        /**
         * @return guests
         */
        public java.util.List<Guests> getGuests() {
            return this.guests;
        }

        /**
         * @return numAdults
         */
        public Integer getNumAdults() {
            return this.numAdults;
        }

        /**
         * @return numChildren
         */
        public Integer getNumChildren() {
            return this.numChildren;
        }

        public static final class Builder {
            private java.util.List<Guests> guests; 
            private Integer numAdults; 
            private Integer numChildren; 

            private Builder() {
            } 

            private Builder(GuestInfo model) {
                this.guests = model.guests;
                this.numAdults = model.numAdults;
                this.numChildren = model.numChildren;
            } 

            /**
             * guests.
             */
            public Builder guests(java.util.List<Guests> guests) {
                this.guests = guests;
                return this;
            }

            /**
             * numAdults.
             */
            public Builder numAdults(Integer numAdults) {
                this.numAdults = numAdults;
                return this;
            }

            /**
             * numChildren.
             */
            public Builder numChildren(Integer numChildren) {
                this.numChildren = numChildren;
                return this;
            }

            public GuestInfo build() {
                return new GuestInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaIssueRequest} extends {@link TeaModel}
     *
     * <p>TravelokaIssueRequest</p>
     */
    public static class PerRoomBookedRate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("fees")
        private Double fees;

        @com.aliyun.core.annotation.NameInMap("taxes")
        private Double taxes;

        @com.aliyun.core.annotation.NameInMap("totalFare")
        private Double totalFare;

        private PerRoomBookedRate(Builder builder) {
            this.tracerId = builder.tracerId;
            this.currency = builder.currency;
            this.fees = builder.fees;
            this.taxes = builder.taxes;
            this.totalFare = builder.totalFare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PerRoomBookedRate create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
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
            private String tracerId; 
            private String currency; 
            private Double fees; 
            private Double taxes; 
            private Double totalFare; 

            private Builder() {
            } 

            private Builder(PerRoomBookedRate model) {
                this.tracerId = model.tracerId;
                this.currency = model.currency;
                this.fees = model.fees;
                this.taxes = model.taxes;
                this.totalFare = model.totalFare;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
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

            public PerRoomBookedRate build() {
                return new PerRoomBookedRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaIssueRequest} extends {@link TeaModel}
     *
     * <p>TravelokaIssueRequest</p>
     */
    public static class Rooms extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("guestInfo")
        private GuestInfo guestInfo;

        @com.aliyun.core.annotation.NameInMap("perRoomBookedRate")
        private PerRoomBookedRate perRoomBookedRate;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        private Rooms(Builder builder) {
            this.availabilityToken = builder.availabilityToken;
            this.guestInfo = builder.guestInfo;
            this.perRoomBookedRate = builder.perRoomBookedRate;
            this.providerHotelRoomId = builder.providerHotelRoomId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rooms create() {
            return builder().build();
        }

        /**
         * @return availabilityToken
         */
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        /**
         * @return guestInfo
         */
        public GuestInfo getGuestInfo() {
            return this.guestInfo;
        }

        /**
         * @return perRoomBookedRate
         */
        public PerRoomBookedRate getPerRoomBookedRate() {
            return this.perRoomBookedRate;
        }

        /**
         * @return providerHotelRoomId
         */
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public static final class Builder {
            private String availabilityToken; 
            private GuestInfo guestInfo; 
            private PerRoomBookedRate perRoomBookedRate; 
            private String providerHotelRoomId; 

            private Builder() {
            } 

            private Builder(Rooms model) {
                this.availabilityToken = model.availabilityToken;
                this.guestInfo = model.guestInfo;
                this.perRoomBookedRate = model.perRoomBookedRate;
                this.providerHotelRoomId = model.providerHotelRoomId;
            } 

            /**
             * availabilityToken.
             */
            public Builder availabilityToken(String availabilityToken) {
                this.availabilityToken = availabilityToken;
                return this;
            }

            /**
             * guestInfo.
             */
            public Builder guestInfo(GuestInfo guestInfo) {
                this.guestInfo = guestInfo;
                return this;
            }

            /**
             * perRoomBookedRate.
             */
            public Builder perRoomBookedRate(PerRoomBookedRate perRoomBookedRate) {
                this.perRoomBookedRate = perRoomBookedRate;
                return this;
            }

            /**
             * providerHotelRoomId.
             */
            public Builder providerHotelRoomId(String providerHotelRoomId) {
                this.providerHotelRoomId = providerHotelRoomId;
                return this;
            }

            public Rooms build() {
                return new Rooms(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaIssueRequest} extends {@link TeaModel}
     *
     * <p>TravelokaIssueRequest</p>
     */
    public static class HotelBooking extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bookingToken")
        private String bookingToken;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("rooms")
        private java.util.List<Rooms> rooms;

        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        private HotelBooking(Builder builder) {
            this.bookingToken = builder.bookingToken;
            this.providerHotelId = builder.providerHotelId;
            this.rooms = builder.rooms;
            this.uniqueId = builder.uniqueId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HotelBooking create() {
            return builder().build();
        }

        /**
         * @return bookingToken
         */
        public String getBookingToken() {
            return this.bookingToken;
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

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        public static final class Builder {
            private String bookingToken; 
            private String providerHotelId; 
            private java.util.List<Rooms> rooms; 
            private String uniqueId; 

            private Builder() {
            } 

            private Builder(HotelBooking model) {
                this.bookingToken = model.bookingToken;
                this.providerHotelId = model.providerHotelId;
                this.rooms = model.rooms;
                this.uniqueId = model.uniqueId;
            } 

            /**
             * bookingToken.
             */
            public Builder bookingToken(String bookingToken) {
                this.bookingToken = bookingToken;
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

            /**
             * uniqueId.
             */
            public Builder uniqueId(String uniqueId) {
                this.uniqueId = uniqueId;
                return this;
            }

            public HotelBooking build() {
                return new HotelBooking(this);
            } 

        } 

    }
}
