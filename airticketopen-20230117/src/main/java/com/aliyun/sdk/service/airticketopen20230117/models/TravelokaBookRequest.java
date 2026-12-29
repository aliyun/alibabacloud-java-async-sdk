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
 * {@link TravelokaBookRequest} extends {@link RequestModel}
 *
 * <p>TravelokaBookRequest</p>
 */
public class TravelokaBookRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("checkInDate")
    private String checkInDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("checkOutDate")
    private String checkOutDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("childrenAges")
    private java.util.List<Integer> childrenAges;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("contact")
    private Contact contact;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("guests")
    private java.util.List<Guests> guests;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("numAdults")
    private Integer numAdults;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("numChildren")
    private Integer numChildren;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("numRooms")
    private Integer numRooms;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("providerHotelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String providerHotelId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("roomSpecs")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<RoomSpecs> roomSpecs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("specialRequest")
    private String specialRequest;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("uniqueId")
    private String uniqueId;

    private TravelokaBookRequest(Builder builder) {
        super(builder);
        this.checkInDate = builder.checkInDate;
        this.checkOutDate = builder.checkOutDate;
        this.childrenAges = builder.childrenAges;
        this.contact = builder.contact;
        this.guests = builder.guests;
        this.numAdults = builder.numAdults;
        this.numChildren = builder.numChildren;
        this.numRooms = builder.numRooms;
        this.providerHotelId = builder.providerHotelId;
        this.roomSpecs = builder.roomSpecs;
        this.specialRequest = builder.specialRequest;
        this.uniqueId = builder.uniqueId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaBookRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return childrenAges
     */
    public java.util.List<Integer> getChildrenAges() {
        return this.childrenAges;
    }

    /**
     * @return contact
     */
    public Contact getContact() {
        return this.contact;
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
     * @return roomSpecs
     */
    public java.util.List<RoomSpecs> getRoomSpecs() {
        return this.roomSpecs;
    }

    /**
     * @return specialRequest
     */
    public String getSpecialRequest() {
        return this.specialRequest;
    }

    /**
     * @return uniqueId
     */
    public String getUniqueId() {
        return this.uniqueId;
    }

    public static final class Builder extends Request.Builder<TravelokaBookRequest, Builder> {
        private String checkInDate; 
        private String checkOutDate; 
        private java.util.List<Integer> childrenAges; 
        private Contact contact; 
        private java.util.List<Guests> guests; 
        private Integer numAdults; 
        private Integer numChildren; 
        private Integer numRooms; 
        private String providerHotelId; 
        private java.util.List<RoomSpecs> roomSpecs; 
        private String specialRequest; 
        private String uniqueId; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaBookRequest request) {
            super(request);
            this.checkInDate = request.checkInDate;
            this.checkOutDate = request.checkOutDate;
            this.childrenAges = request.childrenAges;
            this.contact = request.contact;
            this.guests = request.guests;
            this.numAdults = request.numAdults;
            this.numChildren = request.numChildren;
            this.numRooms = request.numRooms;
            this.providerHotelId = request.providerHotelId;
            this.roomSpecs = request.roomSpecs;
            this.specialRequest = request.specialRequest;
            this.uniqueId = request.uniqueId;
        } 

        /**
         * checkInDate.
         */
        public Builder checkInDate(String checkInDate) {
            this.putBodyParameter("checkInDate", checkInDate);
            this.checkInDate = checkInDate;
            return this;
        }

        /**
         * checkOutDate.
         */
        public Builder checkOutDate(String checkOutDate) {
            this.putBodyParameter("checkOutDate", checkOutDate);
            this.checkOutDate = checkOutDate;
            return this;
        }

        /**
         * childrenAges.
         */
        public Builder childrenAges(java.util.List<Integer> childrenAges) {
            String childrenAgesShrink = shrink(childrenAges, "childrenAges", "json");
            this.putBodyParameter("childrenAges", childrenAgesShrink);
            this.childrenAges = childrenAges;
            return this;
        }

        /**
         * contact.
         */
        public Builder contact(Contact contact) {
            String contactShrink = shrink(contact, "contact", "json");
            this.putBodyParameter("contact", contactShrink);
            this.contact = contact;
            return this;
        }

        /**
         * guests.
         */
        public Builder guests(java.util.List<Guests> guests) {
            String guestsShrink = shrink(guests, "guests", "json");
            this.putBodyParameter("guests", guestsShrink);
            this.guests = guests;
            return this;
        }

        /**
         * numAdults.
         */
        public Builder numAdults(Integer numAdults) {
            this.putBodyParameter("numAdults", numAdults);
            this.numAdults = numAdults;
            return this;
        }

        /**
         * numChildren.
         */
        public Builder numChildren(Integer numChildren) {
            this.putBodyParameter("numChildren", numChildren);
            this.numChildren = numChildren;
            return this;
        }

        /**
         * numRooms.
         */
        public Builder numRooms(Integer numRooms) {
            this.putBodyParameter("numRooms", numRooms);
            this.numRooms = numRooms;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>H001</p>
         */
        public Builder providerHotelId(String providerHotelId) {
            this.putBodyParameter("providerHotelId", providerHotelId);
            this.providerHotelId = providerHotelId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder roomSpecs(java.util.List<RoomSpecs> roomSpecs) {
            String roomSpecsShrink = shrink(roomSpecs, "roomSpecs", "json");
            this.putBodyParameter("roomSpecs", roomSpecsShrink);
            this.roomSpecs = roomSpecs;
            return this;
        }

        /**
         * specialRequest.
         */
        public Builder specialRequest(String specialRequest) {
            this.putBodyParameter("specialRequest", specialRequest);
            this.specialRequest = specialRequest;
            return this;
        }

        /**
         * uniqueId.
         */
        public Builder uniqueId(String uniqueId) {
            this.putBodyParameter("uniqueId", uniqueId);
            this.uniqueId = uniqueId;
            return this;
        }

        @Override
        public TravelokaBookRequest build() {
            return new TravelokaBookRequest(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaBookRequest} extends {@link TeaModel}
     *
     * <p>TravelokaBookRequest</p>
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
     * {@link TravelokaBookRequest} extends {@link TeaModel}
     *
     * <p>TravelokaBookRequest</p>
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
     * {@link TravelokaBookRequest} extends {@link TeaModel}
     *
     * <p>TravelokaBookRequest</p>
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
     * {@link TravelokaBookRequest} extends {@link TeaModel}
     *
     * <p>TravelokaBookRequest</p>
     */
    public static class RoomSpecs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        @com.aliyun.core.annotation.Validation(required = true)
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("breakfastIncluded")
        private Boolean breakfastIncluded;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>4b1c2b99-be21-4a08-882a-e8b01a944af8</p>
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>R001</p>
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
}
