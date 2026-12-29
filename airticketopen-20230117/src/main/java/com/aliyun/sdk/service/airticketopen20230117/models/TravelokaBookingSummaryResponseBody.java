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
 * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaBookingSummaryResponseBody</p>
 */
public class TravelokaBookingSummaryResponseBody extends TeaModel {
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

    private TravelokaBookingSummaryResponseBody(Builder builder) {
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

    public static TravelokaBookingSummaryResponseBody create() {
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

        private Builder(TravelokaBookingSummaryResponseBody model) {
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

        public TravelokaBookingSummaryResponseBody build() {
            return new TravelokaBookingSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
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
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
     */
    public static class ProviderCancellationPolicyInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("cancelDateTime")
        private String cancelDateTime;

        @com.aliyun.core.annotation.NameInMap("cancellationFee")
        private Double cancellationFee;

        @com.aliyun.core.annotation.NameInMap("currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("nightCount")
        private Integer nightCount;

        private ProviderCancellationPolicyInfoList(Builder builder) {
            this.tracerId = builder.tracerId;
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
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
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
            private String tracerId; 
            private String cancelDateTime; 
            private Double cancellationFee; 
            private String currency; 
            private Integer nightCount; 

            private Builder() {
            } 

            private Builder(ProviderCancellationPolicyInfoList model) {
                this.tracerId = model.tracerId;
                this.cancelDateTime = model.cancelDateTime;
                this.cancellationFee = model.cancellationFee;
                this.currency = model.currency;
                this.nightCount = model.nightCount;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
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
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
     */
    public static class CancellationPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("providerCancellationPolicyInfoList")
        private java.util.List<ProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList;

        private CancellationPolicy(Builder builder) {
            this.tracerId = builder.tracerId;
            this.providerCancellationPolicyInfoList = builder.providerCancellationPolicyInfoList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CancellationPolicy create() {
            return builder().build();
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        /**
         * @return providerCancellationPolicyInfoList
         */
        public java.util.List<ProviderCancellationPolicyInfoList> getProviderCancellationPolicyInfoList() {
            return this.providerCancellationPolicyInfoList;
        }

        public static final class Builder {
            private String tracerId; 
            private java.util.List<ProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList; 

            private Builder() {
            } 

            private Builder(CancellationPolicy model) {
                this.tracerId = model.tracerId;
                this.providerCancellationPolicyInfoList = model.providerCancellationPolicyInfoList;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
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
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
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
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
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
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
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
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
     */
    public static class ProviderRoomBookingSummaryList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availabilityToken")
        private String availabilityToken;

        @com.aliyun.core.annotation.NameInMap("cancellationPolicy")
        private CancellationPolicy cancellationPolicy;

        @com.aliyun.core.annotation.NameInMap("mealPlan")
        private MealPlan mealPlan;

        @com.aliyun.core.annotation.NameInMap("numAdults")
        private Integer numAdults;

        @com.aliyun.core.annotation.NameInMap("numChildren")
        private Integer numChildren;

        @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
        private String providerHotelRoomId;

        @com.aliyun.core.annotation.NameInMap("refundable")
        private Boolean refundable;

        @com.aliyun.core.annotation.NameInMap("roomBookingId")
        private String roomBookingId;

        @com.aliyun.core.annotation.NameInMap("sellingRate")
        private SellingRate sellingRate;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private ProviderRoomBookingSummaryList(Builder builder) {
            this.availabilityToken = builder.availabilityToken;
            this.cancellationPolicy = builder.cancellationPolicy;
            this.mealPlan = builder.mealPlan;
            this.numAdults = builder.numAdults;
            this.numChildren = builder.numChildren;
            this.providerHotelRoomId = builder.providerHotelRoomId;
            this.refundable = builder.refundable;
            this.roomBookingId = builder.roomBookingId;
            this.sellingRate = builder.sellingRate;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProviderRoomBookingSummaryList create() {
            return builder().build();
        }

        /**
         * @return availabilityToken
         */
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        /**
         * @return cancellationPolicy
         */
        public CancellationPolicy getCancellationPolicy() {
            return this.cancellationPolicy;
        }

        /**
         * @return mealPlan
         */
        public MealPlan getMealPlan() {
            return this.mealPlan;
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
         * @return roomBookingId
         */
        public String getRoomBookingId() {
            return this.roomBookingId;
        }

        /**
         * @return sellingRate
         */
        public SellingRate getSellingRate() {
            return this.sellingRate;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String availabilityToken; 
            private CancellationPolicy cancellationPolicy; 
            private MealPlan mealPlan; 
            private Integer numAdults; 
            private Integer numChildren; 
            private String providerHotelRoomId; 
            private Boolean refundable; 
            private String roomBookingId; 
            private SellingRate sellingRate; 
            private String status; 

            private Builder() {
            } 

            private Builder(ProviderRoomBookingSummaryList model) {
                this.availabilityToken = model.availabilityToken;
                this.cancellationPolicy = model.cancellationPolicy;
                this.mealPlan = model.mealPlan;
                this.numAdults = model.numAdults;
                this.numChildren = model.numChildren;
                this.providerHotelRoomId = model.providerHotelRoomId;
                this.refundable = model.refundable;
                this.roomBookingId = model.roomBookingId;
                this.sellingRate = model.sellingRate;
                this.status = model.status;
            } 

            /**
             * availabilityToken.
             */
            public Builder availabilityToken(String availabilityToken) {
                this.availabilityToken = availabilityToken;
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
             * mealPlan.
             */
            public Builder mealPlan(MealPlan mealPlan) {
                this.mealPlan = mealPlan;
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
             * roomBookingId.
             */
            public Builder roomBookingId(String roomBookingId) {
                this.roomBookingId = roomBookingId;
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
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public ProviderRoomBookingSummaryList build() {
                return new ProviderRoomBookingSummaryList(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
     */
    public static class TotalRate extends TeaModel {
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

        private TotalRate(Builder builder) {
            this.tracerId = builder.tracerId;
            this.currency = builder.currency;
            this.fees = builder.fees;
            this.taxes = builder.taxes;
            this.totalFare = builder.totalFare;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TotalRate create() {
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

            private Builder(TotalRate model) {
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

            public TotalRate build() {
                return new TotalRate(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaBookingSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaBookingSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("bookingToken")
        private String bookingToken;

        @com.aliyun.core.annotation.NameInMap("guests")
        private java.util.List<Guests> guests;

        @com.aliyun.core.annotation.NameInMap("issuanceId")
        private String issuanceId;

        @com.aliyun.core.annotation.NameInMap("providerHotelId")
        private String providerHotelId;

        @com.aliyun.core.annotation.NameInMap("providerRoomBookingSummaryList")
        private java.util.List<ProviderRoomBookingSummaryList> providerRoomBookingSummaryList;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("totalRate")
        private TotalRate totalRate;

        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        private Data(Builder builder) {
            this.tracerId = builder.tracerId;
            this.bookingToken = builder.bookingToken;
            this.guests = builder.guests;
            this.issuanceId = builder.issuanceId;
            this.providerHotelId = builder.providerHotelId;
            this.providerRoomBookingSummaryList = builder.providerRoomBookingSummaryList;
            this.status = builder.status;
            this.totalRate = builder.totalRate;
            this.uniqueId = builder.uniqueId;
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
         * @return bookingToken
         */
        public String getBookingToken() {
            return this.bookingToken;
        }

        /**
         * @return guests
         */
        public java.util.List<Guests> getGuests() {
            return this.guests;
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
         * @return providerRoomBookingSummaryList
         */
        public java.util.List<ProviderRoomBookingSummaryList> getProviderRoomBookingSummaryList() {
            return this.providerRoomBookingSummaryList;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return totalRate
         */
        public TotalRate getTotalRate() {
            return this.totalRate;
        }

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        public static final class Builder {
            private String tracerId; 
            private String bookingToken; 
            private java.util.List<Guests> guests; 
            private String issuanceId; 
            private String providerHotelId; 
            private java.util.List<ProviderRoomBookingSummaryList> providerRoomBookingSummaryList; 
            private String status; 
            private TotalRate totalRate; 
            private String uniqueId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.tracerId = model.tracerId;
                this.bookingToken = model.bookingToken;
                this.guests = model.guests;
                this.issuanceId = model.issuanceId;
                this.providerHotelId = model.providerHotelId;
                this.providerRoomBookingSummaryList = model.providerRoomBookingSummaryList;
                this.status = model.status;
                this.totalRate = model.totalRate;
                this.uniqueId = model.uniqueId;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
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
             * guests.
             */
            public Builder guests(java.util.List<Guests> guests) {
                this.guests = guests;
                return this;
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
             * providerRoomBookingSummaryList.
             */
            public Builder providerRoomBookingSummaryList(java.util.List<ProviderRoomBookingSummaryList> providerRoomBookingSummaryList) {
                this.providerRoomBookingSummaryList = providerRoomBookingSummaryList;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * totalRate.
             */
            public Builder totalRate(TotalRate totalRate) {
                this.totalRate = totalRate;
                return this;
            }

            /**
             * uniqueId.
             */
            public Builder uniqueId(String uniqueId) {
                this.uniqueId = uniqueId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
