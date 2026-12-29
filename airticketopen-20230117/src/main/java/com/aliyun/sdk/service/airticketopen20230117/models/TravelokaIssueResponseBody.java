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
 * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaIssueResponseBody</p>
 */
public class TravelokaIssueResponseBody extends TeaModel {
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

    private TravelokaIssueResponseBody(Builder builder) {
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

    public static TravelokaIssueResponseBody create() {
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

        private Builder(TravelokaIssueResponseBody model) {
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

        public TravelokaIssueResponseBody build() {
            return new TravelokaIssueResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueResponseBody</p>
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
     * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueResponseBody</p>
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
     * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueResponseBody</p>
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
     * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueResponseBody</p>
     */
    public static class Rooms extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("guestInfo")
        private GuestInfo guestInfo;

        @com.aliyun.core.annotation.NameInMap("hotelRoomBookingId")
        private String hotelRoomBookingId;

        @com.aliyun.core.annotation.NameInMap("perRoomBookedRate")
        private PerRoomBookedRate perRoomBookedRate;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        private Rooms(Builder builder) {
            this.availabilityToken = builder.availabilityToken;
            this.guestInfo = builder.guestInfo;
            this.hotelRoomBookingId = builder.hotelRoomBookingId;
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
         * @return hotelRoomBookingId
         */
        public String getHotelRoomBookingId() {
            return this.hotelRoomBookingId;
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
            private String hotelRoomBookingId; 
            private PerRoomBookedRate perRoomBookedRate; 
            private String providerHotelRoomId; 

            private Builder() {
            } 

            private Builder(Rooms model) {
                this.availabilityToken = model.availabilityToken;
                this.guestInfo = model.guestInfo;
                this.hotelRoomBookingId = model.hotelRoomBookingId;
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
             * hotelRoomBookingId.
             */
            public Builder hotelRoomBookingId(String hotelRoomBookingId) {
                this.hotelRoomBookingId = hotelRoomBookingId;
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
     * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueResponseBody</p>
     */
    public static class Booking extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("issuanceId")
        private String issuanceId;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("rooms")
        private java.util.List<Rooms> rooms;

        @com.aliyun.core.annotation.NameInMap("sourceProvider")
        private String sourceProvider;

        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        private Booking(Builder builder) {
            this.issuanceId = builder.issuanceId;
            this.providerHotelId = builder.providerHotelId;
            this.rooms = builder.rooms;
            this.sourceProvider = builder.sourceProvider;
            this.uniqueId = builder.uniqueId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Booking create() {
            return builder().build();
        }

        /**
         * @return issuanceId
         */
        public String getIssuanceId() {
            return this.issuanceId;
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
         * @return sourceProvider
         */
        public String getSourceProvider() {
            return this.sourceProvider;
        }

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        public static final class Builder {
            private String issuanceId; 
            private String providerHotelId; 
            private java.util.List<Rooms> rooms; 
            private String sourceProvider; 
            private String uniqueId; 

            private Builder() {
            } 

            private Builder(Booking model) {
                this.issuanceId = model.issuanceId;
                this.providerHotelId = model.providerHotelId;
                this.rooms = model.rooms;
                this.sourceProvider = model.sourceProvider;
                this.uniqueId = model.uniqueId;
            } 

            /**
             * issuanceId.
             */
            public Builder issuanceId(String issuanceId) {
                this.issuanceId = issuanceId;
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
             * sourceProvider.
             */
            public Builder sourceProvider(String sourceProvider) {
                this.sourceProvider = sourceProvider;
                return this;
            }

            /**
             * uniqueId.
             */
            public Builder uniqueId(String uniqueId) {
                this.uniqueId = uniqueId;
                return this;
            }

            public Booking build() {
                return new Booking(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaIssueResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("booking")
        private Booking booking;

        @com.aliyun.core.annotation.NameInMap("failureReason")
        private String failureReason;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Data(Builder builder) {
            this.tracerId = builder.tracerId;
            this.booking = builder.booking;
            this.failureReason = builder.failureReason;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        /**
         * @return booking
         */
        public Booking getBooking() {
            return this.booking;
        }

        /**
         * @return failureReason
         */
        public String getFailureReason() {
            return this.failureReason;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String tracerId; 
            private Booking booking; 
            private String failureReason; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.tracerId = model.tracerId;
                this.booking = model.booking;
                this.failureReason = model.failureReason;
                this.status = model.status;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * booking.
             */
            public Builder booking(Booking booking) {
                this.booking = booking;
                return this;
            }

            /**
             * failureReason.
             */
            public Builder failureReason(String failureReason) {
                this.failureReason = failureReason;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
