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
 * {@link TravelokaRoomListRequest} extends {@link RequestModel}
 *
 * <p>TravelokaRoomListRequest</p>
 */
public class TravelokaRoomListRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccountNo")
    private Long accountNo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("availabilityToken")
    private String availabilityToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("cache")
    private Boolean cache;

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
    @com.aliyun.core.annotation.NameInMap("providerHotelId")
    private String providerHotelId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("providerHotelRoomId")
    private String providerHotelRoomId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("rateTypes")
    private java.util.List<String> rateTypes;

    private TravelokaRoomListRequest(Builder builder) {
        super(builder);
        this.accountNo = builder.accountNo;
        this.availabilityToken = builder.availabilityToken;
        this.cache = builder.cache;
        this.checkInDate = builder.checkInDate;
        this.checkOutDate = builder.checkOutDate;
        this.childrenAges = builder.childrenAges;
        this.currency = builder.currency;
        this.locale = builder.locale;
        this.numAdults = builder.numAdults;
        this.numChildren = builder.numChildren;
        this.numRooms = builder.numRooms;
        this.providerHotelId = builder.providerHotelId;
        this.providerHotelRoomId = builder.providerHotelRoomId;
        this.rateTypes = builder.rateTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaRoomListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountNo
     */
    public Long getAccountNo() {
        return this.accountNo;
    }

    /**
     * @return availabilityToken
     */
    public String getAvailabilityToken() {
        return this.availabilityToken;
    }

    /**
     * @return cache
     */
    public Boolean getCache() {
        return this.cache;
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
     * @return rateTypes
     */
    public java.util.List<String> getRateTypes() {
        return this.rateTypes;
    }

    public static final class Builder extends Request.Builder<TravelokaRoomListRequest, Builder> {
        private Long accountNo; 
        private String availabilityToken; 
        private Boolean cache; 
        private String checkInDate; 
        private String checkOutDate; 
        private java.util.List<Integer> childrenAges; 
        private String currency; 
        private String locale; 
        private Integer numAdults; 
        private Integer numChildren; 
        private Integer numRooms; 
        private String providerHotelId; 
        private String providerHotelRoomId; 
        private java.util.List<String> rateTypes; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaRoomListRequest request) {
            super(request);
            this.accountNo = request.accountNo;
            this.availabilityToken = request.availabilityToken;
            this.cache = request.cache;
            this.checkInDate = request.checkInDate;
            this.checkOutDate = request.checkOutDate;
            this.childrenAges = request.childrenAges;
            this.currency = request.currency;
            this.locale = request.locale;
            this.numAdults = request.numAdults;
            this.numChildren = request.numChildren;
            this.numRooms = request.numRooms;
            this.providerHotelId = request.providerHotelId;
            this.providerHotelRoomId = request.providerHotelRoomId;
            this.rateTypes = request.rateTypes;
        } 

        /**
         * AccountNo.
         */
        public Builder accountNo(Long accountNo) {
            this.putBodyParameter("AccountNo", accountNo);
            this.accountNo = accountNo;
            return this;
        }

        /**
         * availabilityToken.
         */
        public Builder availabilityToken(String availabilityToken) {
            this.putBodyParameter("availabilityToken", availabilityToken);
            this.availabilityToken = availabilityToken;
            return this;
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
         * providerHotelId.
         */
        public Builder providerHotelId(String providerHotelId) {
            this.putBodyParameter("providerHotelId", providerHotelId);
            this.providerHotelId = providerHotelId;
            return this;
        }

        /**
         * providerHotelRoomId.
         */
        public Builder providerHotelRoomId(String providerHotelRoomId) {
            this.putBodyParameter("providerHotelRoomId", providerHotelRoomId);
            this.providerHotelRoomId = providerHotelRoomId;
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

        @Override
        public TravelokaRoomListRequest build() {
            return new TravelokaRoomListRequest(this);
        } 

    } 

}
