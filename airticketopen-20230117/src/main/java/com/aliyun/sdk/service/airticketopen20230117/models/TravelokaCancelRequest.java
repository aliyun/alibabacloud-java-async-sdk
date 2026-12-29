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
 * {@link TravelokaCancelRequest} extends {@link RequestModel}
 *
 * <p>TravelokaCancelRequest</p>
 */
public class TravelokaCancelRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("hotelBooking")
    private HotelBooking hotelBooking;

    private TravelokaCancelRequest(Builder builder) {
        super(builder);
        this.hotelBooking = builder.hotelBooking;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaCancelRequest create() {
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

    public static final class Builder extends Request.Builder<TravelokaCancelRequest, Builder> {
        private HotelBooking hotelBooking; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaCancelRequest request) {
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
        public TravelokaCancelRequest build() {
            return new TravelokaCancelRequest(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaCancelRequest} extends {@link TeaModel}
     *
     * <p>TravelokaCancelRequest</p>
     */
    public static class HotelBooking extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hotelRoomBookingIds")
        private java.util.List<String> hotelRoomBookingIds;

        @com.aliyun.core.annotation.NameInMap("issuanceId")
        private String issuanceId;

        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        private HotelBooking(Builder builder) {
            this.hotelRoomBookingIds = builder.hotelRoomBookingIds;
            this.issuanceId = builder.issuanceId;
            this.uniqueId = builder.uniqueId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HotelBooking create() {
            return builder().build();
        }

        /**
         * @return hotelRoomBookingIds
         */
        public java.util.List<String> getHotelRoomBookingIds() {
            return this.hotelRoomBookingIds;
        }

        /**
         * @return issuanceId
         */
        public String getIssuanceId() {
            return this.issuanceId;
        }

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        public static final class Builder {
            private java.util.List<String> hotelRoomBookingIds; 
            private String issuanceId; 
            private String uniqueId; 

            private Builder() {
            } 

            private Builder(HotelBooking model) {
                this.hotelRoomBookingIds = model.hotelRoomBookingIds;
                this.issuanceId = model.issuanceId;
                this.uniqueId = model.uniqueId;
            } 

            /**
             * hotelRoomBookingIds.
             */
            public Builder hotelRoomBookingIds(java.util.List<String> hotelRoomBookingIds) {
                this.hotelRoomBookingIds = hotelRoomBookingIds;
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
