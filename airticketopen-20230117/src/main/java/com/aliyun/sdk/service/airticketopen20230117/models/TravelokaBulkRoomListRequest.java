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
 * {@link TravelokaBulkRoomListRequest} extends {@link RequestModel}
 *
 * <p>TravelokaBulkRoomListRequest</p>
 */
public class TravelokaBulkRoomListRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("cache")
    private Boolean cache;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("cheapestOnly")
    private Boolean cheapestOnly;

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
    @com.aliyun.core.annotation.NameInMap("currency")
    private String currency;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("hotelRatePlanType")
    private String hotelRatePlanType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("locale")
    private String locale;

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
    @com.aliyun.core.annotation.NameInMap("providerHotelIds")
    private java.util.List<String> providerHotelIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("rateTypes")
    private java.util.List<String> rateTypes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceMarket")
    private String sourceMarket;

    private TravelokaBulkRoomListRequest(Builder builder) {
        super(builder);
        this.cache = builder.cache;
        this.cheapestOnly = builder.cheapestOnly;
        this.checkInDate = builder.checkInDate;
        this.checkOutDate = builder.checkOutDate;
        this.childrenAges = builder.childrenAges;
        this.currency = builder.currency;
        this.hotelRatePlanType = builder.hotelRatePlanType;
        this.locale = builder.locale;
        this.numAdults = builder.numAdults;
        this.numChildren = builder.numChildren;
        this.numRooms = builder.numRooms;
        this.providerHotelIds = builder.providerHotelIds;
        this.rateTypes = builder.rateTypes;
        this.sourceMarket = builder.sourceMarket;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaBulkRoomListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cache
     */
    public Boolean getCache() {
        return this.cache;
    }

    /**
     * @return cheapestOnly
     */
    public Boolean getCheapestOnly() {
        return this.cheapestOnly;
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
     * @return currency
     */
    public String getCurrency() {
        return this.currency;
    }

    /**
     * @return hotelRatePlanType
     */
    public String getHotelRatePlanType() {
        return this.hotelRatePlanType;
    }

    /**
     * @return locale
     */
    public String getLocale() {
        return this.locale;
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
     * @return providerHotelIds
     */
    public java.util.List<String> getProviderHotelIds() {
        return this.providerHotelIds;
    }

    /**
     * @return rateTypes
     */
    public java.util.List<String> getRateTypes() {
        return this.rateTypes;
    }

    /**
     * @return sourceMarket
     */
    public String getSourceMarket() {
        return this.sourceMarket;
    }

    public static final class Builder extends Request.Builder<TravelokaBulkRoomListRequest, Builder> {
        private Boolean cache; 
        private Boolean cheapestOnly; 
        private String checkInDate; 
        private String checkOutDate; 
        private java.util.List<Integer> childrenAges; 
        private String currency; 
        private String hotelRatePlanType; 
        private String locale; 
        private Integer numAdults; 
        private Integer numChildren; 
        private Integer numRooms; 
        private java.util.List<String> providerHotelIds; 
        private java.util.List<String> rateTypes; 
        private String sourceMarket; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaBulkRoomListRequest request) {
            super(request);
            this.cache = request.cache;
            this.cheapestOnly = request.cheapestOnly;
            this.checkInDate = request.checkInDate;
            this.checkOutDate = request.checkOutDate;
            this.childrenAges = request.childrenAges;
            this.currency = request.currency;
            this.hotelRatePlanType = request.hotelRatePlanType;
            this.locale = request.locale;
            this.numAdults = request.numAdults;
            this.numChildren = request.numChildren;
            this.numRooms = request.numRooms;
            this.providerHotelIds = request.providerHotelIds;
            this.rateTypes = request.rateTypes;
            this.sourceMarket = request.sourceMarket;
        } 

        /**
         * cache.
         */
        public Builder cache(Boolean cache) {
            this.putBodyParameter("cache", cache);
            this.cache = cache;
            return this;
        }

        /**
         * cheapestOnly.
         */
        public Builder cheapestOnly(Boolean cheapestOnly) {
            this.putBodyParameter("cheapestOnly", cheapestOnly);
            this.cheapestOnly = cheapestOnly;
            return this;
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
         * currency.
         */
        public Builder currency(String currency) {
            this.putBodyParameter("currency", currency);
            this.currency = currency;
            return this;
        }

        /**
         * hotelRatePlanType.
         */
        public Builder hotelRatePlanType(String hotelRatePlanType) {
            this.putBodyParameter("hotelRatePlanType", hotelRatePlanType);
            this.hotelRatePlanType = hotelRatePlanType;
            return this;
        }

        /**
         * locale.
         */
        public Builder locale(String locale) {
            this.putBodyParameter("locale", locale);
            this.locale = locale;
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
         * providerHotelIds.
         */
        public Builder providerHotelIds(java.util.List<String> providerHotelIds) {
            String providerHotelIdsShrink = shrink(providerHotelIds, "providerHotelIds", "json");
            this.putBodyParameter("providerHotelIds", providerHotelIdsShrink);
            this.providerHotelIds = providerHotelIds;
            return this;
        }

        /**
         * rateTypes.
         */
        public Builder rateTypes(java.util.List<String> rateTypes) {
            String rateTypesShrink = shrink(rateTypes, "rateTypes", "json");
            this.putBodyParameter("rateTypes", rateTypesShrink);
            this.rateTypes = rateTypes;
            return this;
        }

        /**
         * sourceMarket.
         */
        public Builder sourceMarket(String sourceMarket) {
            this.putBodyParameter("sourceMarket", sourceMarket);
            this.sourceMarket = sourceMarket;
            return this;
        }

        @Override
        public TravelokaBulkRoomListRequest build() {
            return new TravelokaBulkRoomListRequest(this);
        } 

    } 

}
