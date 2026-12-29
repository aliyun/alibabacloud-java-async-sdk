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
 * {@link TravelokaBookResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaBookResponseBody</p>
 */
public class TravelokaBookResponseBody extends TeaModel {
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

    private TravelokaBookResponseBody(Builder builder) {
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

    public static TravelokaBookResponseBody create() {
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

        private Builder(TravelokaBookResponseBody model) {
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

        public TravelokaBookResponseBody build() {
            return new TravelokaBookResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class Contact extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("firstName")
        private String firstName;

        @com.aliyun.core.annotation.NameInMap("lastName")
        private String lastName;

        @com.aliyun.core.annotation.NameInMap("personTitle")
        private String personTitle;

        @com.aliyun.core.annotation.NameInMap("phone")
        private java.util.List<String> phone;

        private Contact(Builder builder) {
            this.tracerId = builder.tracerId;
            this.email = builder.email;
            this.firstName = builder.firstName;
            this.lastName = builder.lastName;
            this.personTitle = builder.personTitle;
            this.phone = builder.phone;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Contact create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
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
         * @return personTitle
         */
        public String getPersonTitle() {
            return this.personTitle;
        }

        /**
         * @return phone
         */
        public java.util.List<String> getPhone() {
            return this.phone;
        }

        public static final class Builder {
            private String tracerId; 
            private String email; 
            private String firstName; 
            private String lastName; 
            private String personTitle; 
            private java.util.List<String> phone; 

            private Builder() {
            } 

            private Builder(Contact model) {
                this.tracerId = model.tracerId;
                this.email = model.email;
                this.firstName = model.firstName;
                this.lastName = model.lastName;
                this.personTitle = model.personTitle;
                this.phone = model.phone;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * email.
             */
            public Builder email(String email) {
                this.email = email;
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
             * personTitle.
             */
            public Builder personTitle(String personTitle) {
                this.personTitle = personTitle;
                return this;
            }

            /**
             * phone.
             */
            public Builder phone(java.util.List<String> phone) {
                this.phone = phone;
                return this;
            }

            public Contact build() {
                return new Contact(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class SellingRate extends TeaModel {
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

        private SellingRate(Builder builder) {
            this.tracerId = builder.tracerId;
            this.currency = builder.currency;
            this.fees = builder.fees;
            this.taxes = builder.taxes;
            this.totalFare = builder.totalFare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SellingRate create() {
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

            private Builder(SellingRate model) {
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

            public SellingRate build() {
                return new SellingRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class RoomSpecs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("breakfastIncluded")
        private Boolean breakfastIncluded;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        @com.aliyun.core.annotation.NameInMap("refundable")
        private Boolean refundable;

        @com.aliyun.core.annotation.NameInMap("sellingRate")
        private SellingRate sellingRate;

        @com.aliyun.core.annotation.NameInMap("wifiIncluded")
        private Boolean wifiIncluded;

        private RoomSpecs(Builder builder) {
            this.tracerId = builder.tracerId;
            this.availabilityToken = builder.availabilityToken;
            this.breakfastIncluded = builder.breakfastIncluded;
            this.providerHotelRoomId = builder.providerHotelRoomId;
            this.refundable = builder.refundable;
            this.sellingRate = builder.sellingRate;
            this.wifiIncluded = builder.wifiIncluded;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomSpecs create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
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
         * @return providerHotelRoomId
         */
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        /**
         * @return refundable
         */
        public Boolean getRefundable() {
            return this.refundable;
        }

        /**
         * @return sellingRate
         */
        public SellingRate getSellingRate() {
            return this.sellingRate;
        }

        /**
         * @return wifiIncluded
         */
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

        public static final class Builder {
            private String tracerId; 
            private String availabilityToken; 
            private Boolean breakfastIncluded; 
            private String providerHotelRoomId; 
            private Boolean refundable; 
            private SellingRate sellingRate; 
            private Boolean wifiIncluded; 

            private Builder() {
            } 

            private Builder(RoomSpecs model) {
                this.tracerId = model.tracerId;
                this.availabilityToken = model.availabilityToken;
                this.breakfastIncluded = model.breakfastIncluded;
                this.providerHotelRoomId = model.providerHotelRoomId;
                this.refundable = model.refundable;
                this.sellingRate = model.sellingRate;
                this.wifiIncluded = model.wifiIncluded;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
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
             * providerHotelRoomId.
             */
            public Builder providerHotelRoomId(String providerHotelRoomId) {
                this.providerHotelRoomId = providerHotelRoomId;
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
             * sellingRate.
             */
            public Builder sellingRate(SellingRate sellingRate) {
                this.sellingRate = sellingRate;
                return this;
            }

            /**
             * wifiIncluded.
             */
            public Builder wifiIncluded(Boolean wifiIncluded) {
                this.wifiIncluded = wifiIncluded;
                return this;
            }

            public RoomSpecs build() {
                return new RoomSpecs(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class BookSpecSellingRate extends TeaModel {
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

        private BookSpecSellingRate(Builder builder) {
            this.tracerId = builder.tracerId;
            this.currency = builder.currency;
            this.fees = builder.fees;
            this.taxes = builder.taxes;
            this.totalFare = builder.totalFare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BookSpecSellingRate create() {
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

            private Builder(BookSpecSellingRate model) {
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

            public BookSpecSellingRate build() {
                return new BookSpecSellingRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class TotalSearchRate extends TeaModel {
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

        private TotalSearchRate(Builder builder) {
            this.tracerId = builder.tracerId;
            this.currency = builder.currency;
            this.fees = builder.fees;
            this.taxes = builder.taxes;
            this.totalFare = builder.totalFare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TotalSearchRate create() {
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

            private Builder(TotalSearchRate model) {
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

            public TotalSearchRate build() {
                return new TotalSearchRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class BookSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("checkInDate")
        private String checkInDate;

        @com.aliyun.core.annotation.NameInMap("checkOutDate")
        private String checkOutDate;

        @com.aliyun.core.annotation.NameInMap("contact")
        private Contact contact;

        @com.aliyun.core.annotation.NameInMap("numAdults")
        private Integer numAdults;

        @com.aliyun.core.annotation.NameInMap("numChildren")
        private Integer numChildren;

        @com.aliyun.core.annotation.NameInMap("numRooms")
        private Integer numRooms;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("rateType")
        private String rateType;

        @com.aliyun.core.annotation.NameInMap("roomSpecs")
        private java.util.List<RoomSpecs> roomSpecs;

        @com.aliyun.core.annotation.NameInMap("sellingRate")
        private BookSpecSellingRate sellingRate;

        @com.aliyun.core.annotation.NameInMap("totalSearchRate")
        private TotalSearchRate totalSearchRate;

        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        @com.aliyun.core.annotation.NameInMap("wifiIncluded")
        private Boolean wifiIncluded;

        private BookSpec(Builder builder) {
            this.tracerId = builder.tracerId;
            this.checkInDate = builder.checkInDate;
            this.checkOutDate = builder.checkOutDate;
            this.contact = builder.contact;
            this.numAdults = builder.numAdults;
            this.numChildren = builder.numChildren;
            this.numRooms = builder.numRooms;
            this.providerHotelId = builder.providerHotelId;
            this.rateType = builder.rateType;
            this.roomSpecs = builder.roomSpecs;
            this.sellingRate = builder.sellingRate;
            this.totalSearchRate = builder.totalSearchRate;
            this.uniqueId = builder.uniqueId;
            this.wifiIncluded = builder.wifiIncluded;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BookSpec create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        /**
         * @return checkInDate
         */
        public String getCheckInDate() {
            return this.checkInDate;
        }

        /**
         * @return checkOutDate
         */
        public String getCheckOutDate() {
            return this.checkOutDate;
        }

        /**
         * @return contact
         */
        public Contact getContact() {
            return this.contact;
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

        /**
         * @return numRooms
         */
        public Integer getNumRooms() {
            return this.numRooms;
        }

        /**
         * @return providerHotelId
         */
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        /**
         * @return rateType
         */
        public String getRateType() {
            return this.rateType;
        }

        /**
         * @return roomSpecs
         */
        public java.util.List<RoomSpecs> getRoomSpecs() {
            return this.roomSpecs;
        }

        /**
         * @return sellingRate
         */
        public BookSpecSellingRate getSellingRate() {
            return this.sellingRate;
        }

        /**
         * @return totalSearchRate
         */
        public TotalSearchRate getTotalSearchRate() {
            return this.totalSearchRate;
        }

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        /**
         * @return wifiIncluded
         */
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

        public static final class Builder {
            private String tracerId; 
            private String checkInDate; 
            private String checkOutDate; 
            private Contact contact; 
            private Integer numAdults; 
            private Integer numChildren; 
            private Integer numRooms; 
            private String providerHotelId; 
            private String rateType; 
            private java.util.List<RoomSpecs> roomSpecs; 
            private BookSpecSellingRate sellingRate; 
            private TotalSearchRate totalSearchRate; 
            private String uniqueId; 
            private Boolean wifiIncluded; 

            private Builder() {
            } 

            private Builder(BookSpec model) {
                this.tracerId = model.tracerId;
                this.checkInDate = model.checkInDate;
                this.checkOutDate = model.checkOutDate;
                this.contact = model.contact;
                this.numAdults = model.numAdults;
                this.numChildren = model.numChildren;
                this.numRooms = model.numRooms;
                this.providerHotelId = model.providerHotelId;
                this.rateType = model.rateType;
                this.roomSpecs = model.roomSpecs;
                this.sellingRate = model.sellingRate;
                this.totalSearchRate = model.totalSearchRate;
                this.uniqueId = model.uniqueId;
                this.wifiIncluded = model.wifiIncluded;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * checkInDate.
             */
            public Builder checkInDate(String checkInDate) {
                this.checkInDate = checkInDate;
                return this;
            }

            /**
             * checkOutDate.
             */
            public Builder checkOutDate(String checkOutDate) {
                this.checkOutDate = checkOutDate;
                return this;
            }

            /**
             * contact.
             */
            public Builder contact(Contact contact) {
                this.contact = contact;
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

            /**
             * numRooms.
             */
            public Builder numRooms(Integer numRooms) {
                this.numRooms = numRooms;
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
             * rateType.
             */
            public Builder rateType(String rateType) {
                this.rateType = rateType;
                return this;
            }

            /**
             * roomSpecs.
             */
            public Builder roomSpecs(java.util.List<RoomSpecs> roomSpecs) {
                this.roomSpecs = roomSpecs;
                return this;
            }

            /**
             * sellingRate.
             */
            public Builder sellingRate(BookSpecSellingRate sellingRate) {
                this.sellingRate = sellingRate;
                return this;
            }

            /**
             * totalSearchRate.
             */
            public Builder totalSearchRate(TotalSearchRate totalSearchRate) {
                this.totalSearchRate = totalSearchRate;
                return this;
            }

            /**
             * uniqueId.
             */
            public Builder uniqueId(String uniqueId) {
                this.uniqueId = uniqueId;
                return this;
            }

            /**
             * wifiIncluded.
             */
            public Builder wifiIncluded(Boolean wifiIncluded) {
                this.wifiIncluded = wifiIncluded;
                return this;
            }

            public BookSpec build() {
                return new BookSpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("bookSpec")
        private BookSpec bookSpec;

        @com.aliyun.core.annotation.NameInMap("bookingToken")
        private String bookingToken;

        @com.aliyun.core.annotation.NameInMap("failureReason")
        private String failureReason;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Data(Builder builder) {
            this.tracerId = builder.tracerId;
            this.bookSpec = builder.bookSpec;
            this.bookingToken = builder.bookingToken;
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
         * @return bookSpec
         */
        public BookSpec getBookSpec() {
            return this.bookSpec;
        }

        /**
         * @return bookingToken
         */
        public String getBookingToken() {
            return this.bookingToken;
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
            private BookSpec bookSpec; 
            private String bookingToken; 
            private String failureReason; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.tracerId = model.tracerId;
                this.bookSpec = model.bookSpec;
                this.bookingToken = model.bookingToken;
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
             * bookSpec.
             */
            public Builder bookSpec(BookSpec bookSpec) {
                this.bookSpec = bookSpec;
                return this;
            }

            /**
             * bookingToken.
             */
            public Builder bookingToken(String bookingToken) {
                this.bookingToken = bookingToken;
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
