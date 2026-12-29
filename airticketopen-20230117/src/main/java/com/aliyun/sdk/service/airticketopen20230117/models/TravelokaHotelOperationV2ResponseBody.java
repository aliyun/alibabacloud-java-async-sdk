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
 * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaHotelOperationV2ResponseBody</p>
 */
public class TravelokaHotelOperationV2ResponseBody extends TeaModel {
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

    private TravelokaHotelOperationV2ResponseBody(Builder builder) {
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

    public static TravelokaHotelOperationV2ResponseBody create() {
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

        private Builder(TravelokaHotelOperationV2ResponseBody model) {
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

        public TravelokaHotelOperationV2ResponseBody build() {
            return new TravelokaHotelOperationV2ResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Errors extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("errorId")
        private String errorId;

        @com.aliyun.core.annotation.NameInMap("errorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("errorStatus")
        private String errorStatus;

        private Errors(Builder builder) {
            this.errorId = builder.errorId;
            this.errorMessage = builder.errorMessage;
            this.errorStatus = builder.errorStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Errors create() {
            return builder().build();
        }

        /**
         * @return errorId
         */
        public String getErrorId() {
            return this.errorId;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return errorStatus
         */
        public String getErrorStatus() {
            return this.errorStatus;
        }

        public static final class Builder {
            private String errorId; 
            private String errorMessage; 
            private String errorStatus; 

            private Builder() {
            } 

            private Builder(Errors model) {
                this.errorId = model.errorId;
                this.errorMessage = model.errorMessage;
                this.errorStatus = model.errorStatus;
            } 

            /**
             * errorId.
             */
            public Builder errorId(String errorId) {
                this.errorId = errorId;
                return this;
            }

            /**
             * errorMessage.
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * errorStatus.
             */
            public Builder errorStatus(String errorStatus) {
                this.errorStatus = errorStatus;
                return this;
            }

            public Errors build() {
                return new Errors(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyCategorization extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("propertyType")
        private String propertyType;

        @com.aliyun.core.annotation.NameInMap("starRating")
        private Double starRating;

        private PropertyCategorization(Builder builder) {
            this.propertyType = builder.propertyType;
            this.starRating = builder.starRating;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyCategorization create() {
            return builder().build();
        }

        /**
         * @return propertyType
         */
        public String getPropertyType() {
            return this.propertyType;
        }

        /**
         * @return starRating
         */
        public Double getStarRating() {
            return this.starRating;
        }

        public static final class Builder {
            private String propertyType; 
            private Double starRating; 

            private Builder() {
            } 

            private Builder(PropertyCategorization model) {
                this.propertyType = model.propertyType;
                this.starRating = model.starRating;
            } 

            /**
             * propertyType.
             */
            public Builder propertyType(String propertyType) {
                this.propertyType = propertyType;
                return this;
            }

            /**
             * starRating.
             */
            public Builder starRating(Double starRating) {
                this.starRating = starRating;
                return this;
            }

            public PropertyCategorization build() {
                return new PropertyCategorization(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyCheckInOut extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("checkInTime")
        private String checkInTime;

        @com.aliyun.core.annotation.NameInMap("checkOutTime")
        private String checkOutTime;

        private PropertyCheckInOut(Builder builder) {
            this.checkInTime = builder.checkInTime;
            this.checkOutTime = builder.checkOutTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyCheckInOut create() {
            return builder().build();
        }

        /**
         * @return checkInTime
         */
        public String getCheckInTime() {
            return this.checkInTime;
        }

        /**
         * @return checkOutTime
         */
        public String getCheckOutTime() {
            return this.checkOutTime;
        }

        public static final class Builder {
            private String checkInTime; 
            private String checkOutTime; 

            private Builder() {
            } 

            private Builder(PropertyCheckInOut model) {
                this.checkInTime = model.checkInTime;
                this.checkOutTime = model.checkOutTime;
            } 

            /**
             * checkInTime.
             */
            public Builder checkInTime(String checkInTime) {
                this.checkInTime = checkInTime;
                return this;
            }

            /**
             * checkOutTime.
             */
            public Builder checkOutTime(String checkOutTime) {
                this.checkOutTime = checkOutTime;
                return this;
            }

            public PropertyCheckInOut build() {
                return new PropertyCheckInOut(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyDescription extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("general")
        private String general;

        private PropertyDescription(Builder builder) {
            this.general = builder.general;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyDescription create() {
            return builder().build();
        }

        /**
         * @return general
         */
        public String getGeneral() {
            return this.general;
        }

        public static final class Builder {
            private String general; 

            private Builder() {
            } 

            private Builder(PropertyDescription model) {
                this.general = model.general;
            } 

            /**
             * general.
             */
            public Builder general(String general) {
                this.general = general;
                return this;
            }

            public PropertyDescription build() {
                return new PropertyDescription(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class FeeInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("isFree")
        private Boolean isFree;

        private FeeInfo(Builder builder) {
            this.isFree = builder.isFree;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FeeInfo create() {
            return builder().build();
        }

        /**
         * @return isFree
         */
        public Boolean getIsFree() {
            return this.isFree;
        }

        public static final class Builder {
            private Boolean isFree; 

            private Builder() {
            } 

            private Builder(FeeInfo model) {
                this.isFree = model.isFree;
            } 

            /**
             * isFree.
             */
            public Builder isFree(Boolean isFree) {
                this.isFree = isFree;
                return this;
            }

            public FeeInfo build() {
                return new FeeInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Facilities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("facilityType")
        private String facilityType;

        @com.aliyun.core.annotation.NameInMap("feeInfo")
        private FeeInfo feeInfo;

        private Facilities(Builder builder) {
            this.facilityType = builder.facilityType;
            this.feeInfo = builder.feeInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Facilities create() {
            return builder().build();
        }

        /**
         * @return facilityType
         */
        public String getFacilityType() {
            return this.facilityType;
        }

        /**
         * @return feeInfo
         */
        public FeeInfo getFeeInfo() {
            return this.feeInfo;
        }

        public static final class Builder {
            private String facilityType; 
            private FeeInfo feeInfo; 

            private Builder() {
            } 

            private Builder(Facilities model) {
                this.facilityType = model.facilityType;
                this.feeInfo = model.feeInfo;
            } 

            /**
             * facilityType.
             */
            public Builder facilityType(String facilityType) {
                this.facilityType = facilityType;
                return this;
            }

            /**
             * feeInfo.
             */
            public Builder feeInfo(FeeInfo feeInfo) {
                this.feeInfo = feeInfo;
                return this;
            }

            public Facilities build() {
                return new Facilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyFacilities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("facilities")
        private java.util.List<Facilities> facilities;

        private PropertyFacilities(Builder builder) {
            this.facilities = builder.facilities;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyFacilities create() {
            return builder().build();
        }

        /**
         * @return facilities
         */
        public java.util.List<Facilities> getFacilities() {
            return this.facilities;
        }

        public static final class Builder {
            private java.util.List<Facilities> facilities; 

            private Builder() {
            } 

            private Builder(PropertyFacilities model) {
                this.facilities = model.facilities;
            } 

            /**
             * facilities.
             */
            public Builder facilities(java.util.List<Facilities> facilities) {
                this.facilities = facilities;
                return this;
            }

            public PropertyFacilities build() {
                return new PropertyFacilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyImages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("caption")
        private String caption;

        @com.aliyun.core.annotation.NameInMap("height")
        private Integer height;

        @com.aliyun.core.annotation.NameInMap("isActive")
        private Boolean isActive;

        @com.aliyun.core.annotation.NameInMap("isMain")
        private Boolean isMain;

        @com.aliyun.core.annotation.NameInMap("sort")
        private Integer sort;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("width")
        private Integer width;

        private PropertyImages(Builder builder) {
            this.caption = builder.caption;
            this.height = builder.height;
            this.isActive = builder.isActive;
            this.isMain = builder.isMain;
            this.sort = builder.sort;
            this.url = builder.url;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyImages create() {
            return builder().build();
        }

        /**
         * @return caption
         */
        public String getCaption() {
            return this.caption;
        }

        /**
         * @return height
         */
        public Integer getHeight() {
            return this.height;
        }

        /**
         * @return isActive
         */
        public Boolean getIsActive() {
            return this.isActive;
        }

        /**
         * @return isMain
         */
        public Boolean getIsMain() {
            return this.isMain;
        }

        /**
         * @return sort
         */
        public Integer getSort() {
            return this.sort;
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

        public static final class Builder {
            private String caption; 
            private Integer height; 
            private Boolean isActive; 
            private Boolean isMain; 
            private Integer sort; 
            private String url; 
            private Integer width; 

            private Builder() {
            } 

            private Builder(PropertyImages model) {
                this.caption = model.caption;
                this.height = model.height;
                this.isActive = model.isActive;
                this.isMain = model.isMain;
                this.sort = model.sort;
                this.url = model.url;
                this.width = model.width;
            } 

            /**
             * caption.
             */
            public Builder caption(String caption) {
                this.caption = caption;
                return this;
            }

            /**
             * height.
             */
            public Builder height(Integer height) {
                this.height = height;
                return this;
            }

            /**
             * isActive.
             */
            public Builder isActive(Boolean isActive) {
                this.isActive = isActive;
                return this;
            }

            /**
             * isMain.
             */
            public Builder isMain(Boolean isMain) {
                this.isMain = isMain;
                return this;
            }

            /**
             * sort.
             */
            public Builder sort(Integer sort) {
                this.sort = sort;
                return this;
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

            public PropertyImages build() {
                return new PropertyImages(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Address extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("city")
        private String city;

        @com.aliyun.core.annotation.NameInMap("country")
        private String country;

        @com.aliyun.core.annotation.NameInMap("line")
        private java.util.List<String> line;

        @com.aliyun.core.annotation.NameInMap("postalCode")
        private String postalCode;

        @com.aliyun.core.annotation.NameInMap("province")
        private String province;

        private Address(Builder builder) {
            this.city = builder.city;
            this.country = builder.country;
            this.line = builder.line;
            this.postalCode = builder.postalCode;
            this.province = builder.province;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Address create() {
            return builder().build();
        }

        /**
         * @return city
         */
        public String getCity() {
            return this.city;
        }

        /**
         * @return country
         */
        public String getCountry() {
            return this.country;
        }

        /**
         * @return line
         */
        public java.util.List<String> getLine() {
            return this.line;
        }

        /**
         * @return postalCode
         */
        public String getPostalCode() {
            return this.postalCode;
        }

        /**
         * @return province
         */
        public String getProvince() {
            return this.province;
        }

        public static final class Builder {
            private String city; 
            private String country; 
            private java.util.List<String> line; 
            private String postalCode; 
            private String province; 

            private Builder() {
            } 

            private Builder(Address model) {
                this.city = model.city;
                this.country = model.country;
                this.line = model.line;
                this.postalCode = model.postalCode;
                this.province = model.province;
            } 

            /**
             * city.
             */
            public Builder city(String city) {
                this.city = city;
                return this;
            }

            /**
             * country.
             */
            public Builder country(String country) {
                this.country = country;
                return this;
            }

            /**
             * line.
             */
            public Builder line(java.util.List<String> line) {
                this.line = line;
                return this;
            }

            /**
             * postalCode.
             */
            public Builder postalCode(String postalCode) {
                this.postalCode = postalCode;
                return this;
            }

            /**
             * province.
             */
            public Builder province(String province) {
                this.province = province;
                return this;
            }

            public Address build() {
                return new Address(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class GeoLocation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("latitude")
        private Double latitude;

        @com.aliyun.core.annotation.NameInMap("longitude")
        private Double longitude;

        private GeoLocation(Builder builder) {
            this.latitude = builder.latitude;
            this.longitude = builder.longitude;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GeoLocation create() {
            return builder().build();
        }

        /**
         * @return latitude
         */
        public Double getLatitude() {
            return this.latitude;
        }

        /**
         * @return longitude
         */
        public Double getLongitude() {
            return this.longitude;
        }

        public static final class Builder {
            private Double latitude; 
            private Double longitude; 

            private Builder() {
            } 

            private Builder(GeoLocation model) {
                this.latitude = model.latitude;
                this.longitude = model.longitude;
            } 

            /**
             * latitude.
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * longitude.
             */
            public Builder longitude(Double longitude) {
                this.longitude = longitude;
                return this;
            }

            public GeoLocation build() {
                return new GeoLocation(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyLocation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("address")
        private Address address;

        @com.aliyun.core.annotation.NameInMap("countryIso")
        private String countryIso;

        @com.aliyun.core.annotation.NameInMap("geoLocation")
        private GeoLocation geoLocation;

        private PropertyLocation(Builder builder) {
            this.address = builder.address;
            this.countryIso = builder.countryIso;
            this.geoLocation = builder.geoLocation;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyLocation create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public Address getAddress() {
            return this.address;
        }

        /**
         * @return countryIso
         */
        public String getCountryIso() {
            return this.countryIso;
        }

        /**
         * @return geoLocation
         */
        public GeoLocation getGeoLocation() {
            return this.geoLocation;
        }

        public static final class Builder {
            private Address address; 
            private String countryIso; 
            private GeoLocation geoLocation; 

            private Builder() {
            } 

            private Builder(PropertyLocation model) {
                this.address = model.address;
                this.countryIso = model.countryIso;
                this.geoLocation = model.geoLocation;
            } 

            /**
             * address.
             */
            public Builder address(Address address) {
                this.address = address;
                return this;
            }

            /**
             * countryIso.
             */
            public Builder countryIso(String countryIso) {
                this.countryIso = countryIso;
                return this;
            }

            /**
             * geoLocation.
             */
            public Builder geoLocation(GeoLocation geoLocation) {
                this.geoLocation = geoLocation;
                return this;
            }

            public PropertyLocation build() {
                return new PropertyLocation(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyName extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("formerName")
        private String formerName;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private PropertyName(Builder builder) {
            this.formerName = builder.formerName;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyName create() {
            return builder().build();
        }

        /**
         * @return formerName
         */
        public String getFormerName() {
            return this.formerName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String formerName; 
            private String name; 

            private Builder() {
            } 

            private Builder(PropertyName model) {
                this.formerName = model.formerName;
                this.name = model.name;
            } 

            /**
             * formerName.
             */
            public Builder formerName(String formerName) {
                this.formerName = formerName;
                return this;
            }

            /**
             * name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public PropertyName build() {
                return new PropertyName(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyPaymentMethod extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("rateTypes")
        private java.util.List<String> rateTypes;

        private PropertyPaymentMethod(Builder builder) {
            this.rateTypes = builder.rateTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyPaymentMethod create() {
            return builder().build();
        }

        /**
         * @return rateTypes
         */
        public java.util.List<String> getRateTypes() {
            return this.rateTypes;
        }

        public static final class Builder {
            private java.util.List<String> rateTypes; 

            private Builder() {
            } 

            private Builder(PropertyPaymentMethod model) {
                this.rateTypes = model.rateTypes;
            } 

            /**
             * rateTypes.
             */
            public Builder rateTypes(java.util.List<String> rateTypes) {
                this.rateTypes = rateTypes;
                return this;
            }

            public PropertyPaymentMethod build() {
                return new PropertyPaymentMethod(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class PropertyStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("builtYear")
        private Integer builtYear;

        @com.aliyun.core.annotation.NameInMap("lastRenovatedYear")
        private Integer lastRenovatedYear;

        @com.aliyun.core.annotation.NameInMap("numFloors")
        private Integer numFloors;

        @com.aliyun.core.annotation.NameInMap("numRooms")
        private Integer numRooms;

        private PropertyStatistics(Builder builder) {
            this.builtYear = builder.builtYear;
            this.lastRenovatedYear = builder.lastRenovatedYear;
            this.numFloors = builder.numFloors;
            this.numRooms = builder.numRooms;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PropertyStatistics create() {
            return builder().build();
        }

        /**
         * @return builtYear
         */
        public Integer getBuiltYear() {
            return this.builtYear;
        }

        /**
         * @return lastRenovatedYear
         */
        public Integer getLastRenovatedYear() {
            return this.lastRenovatedYear;
        }

        /**
         * @return numFloors
         */
        public Integer getNumFloors() {
            return this.numFloors;
        }

        /**
         * @return numRooms
         */
        public Integer getNumRooms() {
            return this.numRooms;
        }

        public static final class Builder {
            private Integer builtYear; 
            private Integer lastRenovatedYear; 
            private Integer numFloors; 
            private Integer numRooms; 

            private Builder() {
            } 

            private Builder(PropertyStatistics model) {
                this.builtYear = model.builtYear;
                this.lastRenovatedYear = model.lastRenovatedYear;
                this.numFloors = model.numFloors;
                this.numRooms = model.numRooms;
            } 

            /**
             * builtYear.
             */
            public Builder builtYear(Integer builtYear) {
                this.builtYear = builtYear;
                return this;
            }

            /**
             * lastRenovatedYear.
             */
            public Builder lastRenovatedYear(Integer lastRenovatedYear) {
                this.lastRenovatedYear = lastRenovatedYear;
                return this;
            }

            /**
             * numFloors.
             */
            public Builder numFloors(Integer numFloors) {
                this.numFloors = numFloors;
                return this;
            }

            /**
             * numRooms.
             */
            public Builder numRooms(Integer numRooms) {
                this.numRooms = numRooms;
                return this;
            }

            public PropertyStatistics build() {
                return new PropertyStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Property extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("propertyCategorization")
        private PropertyCategorization propertyCategorization;

        @com.aliyun.core.annotation.NameInMap("propertyCheckInOut")
        private PropertyCheckInOut propertyCheckInOut;

        @com.aliyun.core.annotation.NameInMap("propertyDescription")
        private PropertyDescription propertyDescription;

        @com.aliyun.core.annotation.NameInMap("propertyFacilities")
        private PropertyFacilities propertyFacilities;

        @com.aliyun.core.annotation.NameInMap("propertyImages")
        private java.util.List<PropertyImages> propertyImages;

        @com.aliyun.core.annotation.NameInMap("propertyLocation")
        private PropertyLocation propertyLocation;

        @com.aliyun.core.annotation.NameInMap("propertyName")
        private PropertyName propertyName;

        @com.aliyun.core.annotation.NameInMap("propertyPaymentMethod")
        private PropertyPaymentMethod propertyPaymentMethod;

        @com.aliyun.core.annotation.NameInMap("propertyStatistics")
        private PropertyStatistics propertyStatistics;

        @com.aliyun.core.annotation.NameInMap("providerPropertyId")
        private String providerPropertyId;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Property(Builder builder) {
            this.propertyCategorization = builder.propertyCategorization;
            this.propertyCheckInOut = builder.propertyCheckInOut;
            this.propertyDescription = builder.propertyDescription;
            this.propertyFacilities = builder.propertyFacilities;
            this.propertyImages = builder.propertyImages;
            this.propertyLocation = builder.propertyLocation;
            this.propertyName = builder.propertyName;
            this.propertyPaymentMethod = builder.propertyPaymentMethod;
            this.propertyStatistics = builder.propertyStatistics;
            this.providerPropertyId = builder.providerPropertyId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Property create() {
            return builder().build();
        }

        /**
         * @return propertyCategorization
         */
        public PropertyCategorization getPropertyCategorization() {
            return this.propertyCategorization;
        }

        /**
         * @return propertyCheckInOut
         */
        public PropertyCheckInOut getPropertyCheckInOut() {
            return this.propertyCheckInOut;
        }

        /**
         * @return propertyDescription
         */
        public PropertyDescription getPropertyDescription() {
            return this.propertyDescription;
        }

        /**
         * @return propertyFacilities
         */
        public PropertyFacilities getPropertyFacilities() {
            return this.propertyFacilities;
        }

        /**
         * @return propertyImages
         */
        public java.util.List<PropertyImages> getPropertyImages() {
            return this.propertyImages;
        }

        /**
         * @return propertyLocation
         */
        public PropertyLocation getPropertyLocation() {
            return this.propertyLocation;
        }

        /**
         * @return propertyName
         */
        public PropertyName getPropertyName() {
            return this.propertyName;
        }

        /**
         * @return propertyPaymentMethod
         */
        public PropertyPaymentMethod getPropertyPaymentMethod() {
            return this.propertyPaymentMethod;
        }

        /**
         * @return propertyStatistics
         */
        public PropertyStatistics getPropertyStatistics() {
            return this.propertyStatistics;
        }

        /**
         * @return providerPropertyId
         */
        public String getProviderPropertyId() {
            return this.providerPropertyId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private PropertyCategorization propertyCategorization; 
            private PropertyCheckInOut propertyCheckInOut; 
            private PropertyDescription propertyDescription; 
            private PropertyFacilities propertyFacilities; 
            private java.util.List<PropertyImages> propertyImages; 
            private PropertyLocation propertyLocation; 
            private PropertyName propertyName; 
            private PropertyPaymentMethod propertyPaymentMethod; 
            private PropertyStatistics propertyStatistics; 
            private String providerPropertyId; 
            private String status; 

            private Builder() {
            } 

            private Builder(Property model) {
                this.propertyCategorization = model.propertyCategorization;
                this.propertyCheckInOut = model.propertyCheckInOut;
                this.propertyDescription = model.propertyDescription;
                this.propertyFacilities = model.propertyFacilities;
                this.propertyImages = model.propertyImages;
                this.propertyLocation = model.propertyLocation;
                this.propertyName = model.propertyName;
                this.propertyPaymentMethod = model.propertyPaymentMethod;
                this.propertyStatistics = model.propertyStatistics;
                this.providerPropertyId = model.providerPropertyId;
                this.status = model.status;
            } 

            /**
             * propertyCategorization.
             */
            public Builder propertyCategorization(PropertyCategorization propertyCategorization) {
                this.propertyCategorization = propertyCategorization;
                return this;
            }

            /**
             * propertyCheckInOut.
             */
            public Builder propertyCheckInOut(PropertyCheckInOut propertyCheckInOut) {
                this.propertyCheckInOut = propertyCheckInOut;
                return this;
            }

            /**
             * propertyDescription.
             */
            public Builder propertyDescription(PropertyDescription propertyDescription) {
                this.propertyDescription = propertyDescription;
                return this;
            }

            /**
             * propertyFacilities.
             */
            public Builder propertyFacilities(PropertyFacilities propertyFacilities) {
                this.propertyFacilities = propertyFacilities;
                return this;
            }

            /**
             * propertyImages.
             */
            public Builder propertyImages(java.util.List<PropertyImages> propertyImages) {
                this.propertyImages = propertyImages;
                return this;
            }

            /**
             * propertyLocation.
             */
            public Builder propertyLocation(PropertyLocation propertyLocation) {
                this.propertyLocation = propertyLocation;
                return this;
            }

            /**
             * propertyName.
             */
            public Builder propertyName(PropertyName propertyName) {
                this.propertyName = propertyName;
                return this;
            }

            /**
             * propertyPaymentMethod.
             */
            public Builder propertyPaymentMethod(PropertyPaymentMethod propertyPaymentMethod) {
                this.propertyPaymentMethod = propertyPaymentMethod;
                return this;
            }

            /**
             * propertyStatistics.
             */
            public Builder propertyStatistics(PropertyStatistics propertyStatistics) {
                this.propertyStatistics = propertyStatistics;
                return this;
            }

            /**
             * providerPropertyId.
             */
            public Builder providerPropertyId(String providerPropertyId) {
                this.providerPropertyId = providerPropertyId;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Property build() {
                return new Property(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomFacilitiesFeeInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("isFree")
        private Boolean isFree;

        private RoomFacilitiesFeeInfo(Builder builder) {
            this.isFree = builder.isFree;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomFacilitiesFeeInfo create() {
            return builder().build();
        }

        /**
         * @return isFree
         */
        public Boolean getIsFree() {
            return this.isFree;
        }

        public static final class Builder {
            private Boolean isFree; 

            private Builder() {
            } 

            private Builder(RoomFacilitiesFeeInfo model) {
                this.isFree = model.isFree;
            } 

            /**
             * isFree.
             */
            public Builder isFree(Boolean isFree) {
                this.isFree = isFree;
                return this;
            }

            public RoomFacilitiesFeeInfo build() {
                return new RoomFacilitiesFeeInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomFacilities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("facilityType")
        private String facilityType;

        @com.aliyun.core.annotation.NameInMap("feeInfo")
        private RoomFacilitiesFeeInfo feeInfo;

        private RoomFacilities(Builder builder) {
            this.facilityType = builder.facilityType;
            this.feeInfo = builder.feeInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomFacilities create() {
            return builder().build();
        }

        /**
         * @return facilityType
         */
        public String getFacilityType() {
            return this.facilityType;
        }

        /**
         * @return feeInfo
         */
        public RoomFacilitiesFeeInfo getFeeInfo() {
            return this.feeInfo;
        }

        public static final class Builder {
            private String facilityType; 
            private RoomFacilitiesFeeInfo feeInfo; 

            private Builder() {
            } 

            private Builder(RoomFacilities model) {
                this.facilityType = model.facilityType;
                this.feeInfo = model.feeInfo;
            } 

            /**
             * facilityType.
             */
            public Builder facilityType(String facilityType) {
                this.facilityType = facilityType;
                return this;
            }

            /**
             * feeInfo.
             */
            public Builder feeInfo(RoomFacilitiesFeeInfo feeInfo) {
                this.feeInfo = feeInfo;
                return this;
            }

            public RoomFacilities build() {
                return new RoomFacilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomImages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("caption")
        private String caption;

        @com.aliyun.core.annotation.NameInMap("isActive")
        private Boolean isActive;

        @com.aliyun.core.annotation.NameInMap("isMain")
        private Boolean isMain;

        @com.aliyun.core.annotation.NameInMap("sort")
        private Integer sort;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private RoomImages(Builder builder) {
            this.caption = builder.caption;
            this.isActive = builder.isActive;
            this.isMain = builder.isMain;
            this.sort = builder.sort;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomImages create() {
            return builder().build();
        }

        /**
         * @return caption
         */
        public String getCaption() {
            return this.caption;
        }

        /**
         * @return isActive
         */
        public Boolean getIsActive() {
            return this.isActive;
        }

        /**
         * @return isMain
         */
        public Boolean getIsMain() {
            return this.isMain;
        }

        /**
         * @return sort
         */
        public Integer getSort() {
            return this.sort;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String caption; 
            private Boolean isActive; 
            private Boolean isMain; 
            private Integer sort; 
            private String url; 

            private Builder() {
            } 

            private Builder(RoomImages model) {
                this.caption = model.caption;
                this.isActive = model.isActive;
                this.isMain = model.isMain;
                this.sort = model.sort;
                this.url = model.url;
            } 

            /**
             * caption.
             */
            public Builder caption(String caption) {
                this.caption = caption;
                return this;
            }

            /**
             * isActive.
             */
            public Builder isActive(Boolean isActive) {
                this.isActive = isActive;
                return this;
            }

            /**
             * isMain.
             */
            public Builder isMain(Boolean isMain) {
                this.isMain = isMain;
                return this;
            }

            /**
             * sort.
             */
            public Builder sort(Integer sort) {
                this.sort = sort;
                return this;
            }

            /**
             * url.
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public RoomImages build() {
                return new RoomImages(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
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
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Arrangements extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("beds")
        private java.util.List<Beds> beds;

        private Arrangements(Builder builder) {
            this.beds = builder.beds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Arrangements create() {
            return builder().build();
        }

        /**
         * @return beds
         */
        public java.util.List<Beds> getBeds() {
            return this.beds;
        }

        public static final class Builder {
            private java.util.List<Beds> beds; 

            private Builder() {
            } 

            private Builder(Arrangements model) {
                this.beds = model.beds;
            } 

            /**
             * beds.
             */
            public Builder beds(java.util.List<Beds> beds) {
                this.beds = beds;
                return this;
            }

            public Arrangements build() {
                return new Arrangements(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomLayouts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("arrangements")
        private java.util.List<Arrangements> arrangements;

        private RoomLayouts(Builder builder) {
            this.arrangements = builder.arrangements;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomLayouts create() {
            return builder().build();
        }

        /**
         * @return arrangements
         */
        public java.util.List<Arrangements> getArrangements() {
            return this.arrangements;
        }

        public static final class Builder {
            private java.util.List<Arrangements> arrangements; 

            private Builder() {
            } 

            private Builder(RoomLayouts model) {
                this.arrangements = model.arrangements;
            } 

            /**
             * arrangements.
             */
            public Builder arrangements(java.util.List<Arrangements> arrangements) {
                this.arrangements = arrangements;
                return this;
            }

            public RoomLayouts build() {
                return new RoomLayouts(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomOccupancies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxAdultOccupancy")
        private Integer maxAdultOccupancy;

        @com.aliyun.core.annotation.NameInMap("maxChildOccupancy")
        private Integer maxChildOccupancy;

        @com.aliyun.core.annotation.NameInMap("maxOccupancy")
        private Integer maxOccupancy;

        private RoomOccupancies(Builder builder) {
            this.maxAdultOccupancy = builder.maxAdultOccupancy;
            this.maxChildOccupancy = builder.maxChildOccupancy;
            this.maxOccupancy = builder.maxOccupancy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomOccupancies create() {
            return builder().build();
        }

        /**
         * @return maxAdultOccupancy
         */
        public Integer getMaxAdultOccupancy() {
            return this.maxAdultOccupancy;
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
            private Integer maxAdultOccupancy; 
            private Integer maxChildOccupancy; 
            private Integer maxOccupancy; 

            private Builder() {
            } 

            private Builder(RoomOccupancies model) {
                this.maxAdultOccupancy = model.maxAdultOccupancy;
                this.maxChildOccupancy = model.maxChildOccupancy;
                this.maxOccupancy = model.maxOccupancy;
            } 

            /**
             * maxAdultOccupancy.
             */
            public Builder maxAdultOccupancy(Integer maxAdultOccupancy) {
                this.maxAdultOccupancy = maxAdultOccupancy;
                return this;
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

            public RoomOccupancies build() {
                return new RoomOccupancies(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("size")
        private Double size;

        @com.aliyun.core.annotation.NameInMap("unitOfMeasurement")
        private String unitOfMeasurement;

        private RoomSize(Builder builder) {
            this.size = builder.size;
            this.unitOfMeasurement = builder.unitOfMeasurement;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomSize create() {
            return builder().build();
        }

        /**
         * @return size
         */
        public Double getSize() {
            return this.size;
        }

        /**
         * @return unitOfMeasurement
         */
        public String getUnitOfMeasurement() {
            return this.unitOfMeasurement;
        }

        public static final class Builder {
            private Double size; 
            private String unitOfMeasurement; 

            private Builder() {
            } 

            private Builder(RoomSize model) {
                this.size = model.size;
                this.unitOfMeasurement = model.unitOfMeasurement;
            } 

            /**
             * size.
             */
            public Builder size(Double size) {
                this.size = size;
                return this;
            }

            /**
             * unitOfMeasurement.
             */
            public Builder unitOfMeasurement(String unitOfMeasurement) {
                this.unitOfMeasurement = unitOfMeasurement;
                return this;
            }

            public RoomSize build() {
                return new RoomSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class RoomView extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hasWindow")
        private Boolean hasWindow;

        @com.aliyun.core.annotation.NameInMap("roomViews")
        private java.util.List<String> roomViews;

        private RoomView(Builder builder) {
            this.hasWindow = builder.hasWindow;
            this.roomViews = builder.roomViews;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoomView create() {
            return builder().build();
        }

        /**
         * @return hasWindow
         */
        public Boolean getHasWindow() {
            return this.hasWindow;
        }

        /**
         * @return roomViews
         */
        public java.util.List<String> getRoomViews() {
            return this.roomViews;
        }

        public static final class Builder {
            private Boolean hasWindow; 
            private java.util.List<String> roomViews; 

            private Builder() {
            } 

            private Builder(RoomView model) {
                this.hasWindow = model.hasWindow;
                this.roomViews = model.roomViews;
            } 

            /**
             * hasWindow.
             */
            public Builder hasWindow(Boolean hasWindow) {
                this.hasWindow = hasWindow;
                return this;
            }

            /**
             * roomViews.
             */
            public Builder roomViews(java.util.List<String> roomViews) {
                this.roomViews = roomViews;
                return this;
            }

            public RoomView build() {
                return new RoomView(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Rooms extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("providerPropertyId")
        private String providerPropertyId;

        @com.aliyun.core.annotation.NameInMap("providerRoomId")
        private String providerRoomId;

        @com.aliyun.core.annotation.NameInMap("roomDescription")
        private String roomDescription;

        @com.aliyun.core.annotation.NameInMap("roomFacilities")
        private java.util.List<RoomFacilities> roomFacilities;

        @com.aliyun.core.annotation.NameInMap("roomImages")
        private java.util.List<RoomImages> roomImages;

        @com.aliyun.core.annotation.NameInMap("roomLayouts")
        private java.util.List<RoomLayouts> roomLayouts;

        @com.aliyun.core.annotation.NameInMap("roomName")
        private String roomName;

        @com.aliyun.core.annotation.NameInMap("roomOccupancies")
        private RoomOccupancies roomOccupancies;

        @com.aliyun.core.annotation.NameInMap("roomSize")
        private RoomSize roomSize;

        @com.aliyun.core.annotation.NameInMap("roomView")
        private RoomView roomView;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Rooms(Builder builder) {
            this.providerPropertyId = builder.providerPropertyId;
            this.providerRoomId = builder.providerRoomId;
            this.roomDescription = builder.roomDescription;
            this.roomFacilities = builder.roomFacilities;
            this.roomImages = builder.roomImages;
            this.roomLayouts = builder.roomLayouts;
            this.roomName = builder.roomName;
            this.roomOccupancies = builder.roomOccupancies;
            this.roomSize = builder.roomSize;
            this.roomView = builder.roomView;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rooms create() {
            return builder().build();
        }

        /**
         * @return providerPropertyId
         */
        public String getProviderPropertyId() {
            return this.providerPropertyId;
        }

        /**
         * @return providerRoomId
         */
        public String getProviderRoomId() {
            return this.providerRoomId;
        }

        /**
         * @return roomDescription
         */
        public String getRoomDescription() {
            return this.roomDescription;
        }

        /**
         * @return roomFacilities
         */
        public java.util.List<RoomFacilities> getRoomFacilities() {
            return this.roomFacilities;
        }

        /**
         * @return roomImages
         */
        public java.util.List<RoomImages> getRoomImages() {
            return this.roomImages;
        }

        /**
         * @return roomLayouts
         */
        public java.util.List<RoomLayouts> getRoomLayouts() {
            return this.roomLayouts;
        }

        /**
         * @return roomName
         */
        public String getRoomName() {
            return this.roomName;
        }

        /**
         * @return roomOccupancies
         */
        public RoomOccupancies getRoomOccupancies() {
            return this.roomOccupancies;
        }

        /**
         * @return roomSize
         */
        public RoomSize getRoomSize() {
            return this.roomSize;
        }

        /**
         * @return roomView
         */
        public RoomView getRoomView() {
            return this.roomView;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String providerPropertyId; 
            private String providerRoomId; 
            private String roomDescription; 
            private java.util.List<RoomFacilities> roomFacilities; 
            private java.util.List<RoomImages> roomImages; 
            private java.util.List<RoomLayouts> roomLayouts; 
            private String roomName; 
            private RoomOccupancies roomOccupancies; 
            private RoomSize roomSize; 
            private RoomView roomView; 
            private String status; 

            private Builder() {
            } 

            private Builder(Rooms model) {
                this.providerPropertyId = model.providerPropertyId;
                this.providerRoomId = model.providerRoomId;
                this.roomDescription = model.roomDescription;
                this.roomFacilities = model.roomFacilities;
                this.roomImages = model.roomImages;
                this.roomLayouts = model.roomLayouts;
                this.roomName = model.roomName;
                this.roomOccupancies = model.roomOccupancies;
                this.roomSize = model.roomSize;
                this.roomView = model.roomView;
                this.status = model.status;
            } 

            /**
             * providerPropertyId.
             */
            public Builder providerPropertyId(String providerPropertyId) {
                this.providerPropertyId = providerPropertyId;
                return this;
            }

            /**
             * providerRoomId.
             */
            public Builder providerRoomId(String providerRoomId) {
                this.providerRoomId = providerRoomId;
                return this;
            }

            /**
             * roomDescription.
             */
            public Builder roomDescription(String roomDescription) {
                this.roomDescription = roomDescription;
                return this;
            }

            /**
             * roomFacilities.
             */
            public Builder roomFacilities(java.util.List<RoomFacilities> roomFacilities) {
                this.roomFacilities = roomFacilities;
                return this;
            }

            /**
             * roomImages.
             */
            public Builder roomImages(java.util.List<RoomImages> roomImages) {
                this.roomImages = roomImages;
                return this;
            }

            /**
             * roomLayouts.
             */
            public Builder roomLayouts(java.util.List<RoomLayouts> roomLayouts) {
                this.roomLayouts = roomLayouts;
                return this;
            }

            /**
             * roomName.
             */
            public Builder roomName(String roomName) {
                this.roomName = roomName;
                return this;
            }

            /**
             * roomOccupancies.
             */
            public Builder roomOccupancies(RoomOccupancies roomOccupancies) {
                this.roomOccupancies = roomOccupancies;
                return this;
            }

            /**
             * roomSize.
             */
            public Builder roomSize(RoomSize roomSize) {
                this.roomSize = roomSize;
                return this;
            }

            /**
             * roomView.
             */
            public Builder roomView(RoomView roomView) {
                this.roomView = roomView;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Rooms build() {
                return new Rooms(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Hotels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("property")
        private Property property;

        @com.aliyun.core.annotation.NameInMap("providerId")
        private String providerId;

        @com.aliyun.core.annotation.NameInMap("rooms")
        private java.util.List<Rooms> rooms;

        private Hotels(Builder builder) {
            this.property = builder.property;
            this.providerId = builder.providerId;
            this.rooms = builder.rooms;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Hotels create() {
            return builder().build();
        }

        /**
         * @return property
         */
        public Property getProperty() {
            return this.property;
        }

        /**
         * @return providerId
         */
        public String getProviderId() {
            return this.providerId;
        }

        /**
         * @return rooms
         */
        public java.util.List<Rooms> getRooms() {
            return this.rooms;
        }

        public static final class Builder {
            private Property property; 
            private String providerId; 
            private java.util.List<Rooms> rooms; 

            private Builder() {
            } 

            private Builder(Hotels model) {
                this.property = model.property;
                this.providerId = model.providerId;
                this.rooms = model.rooms;
            } 

            /**
             * property.
             */
            public Builder property(Property property) {
                this.property = property;
                return this;
            }

            /**
             * providerId.
             */
            public Builder providerId(String providerId) {
                this.providerId = providerId;
                return this;
            }

            /**
             * rooms.
             */
            public Builder rooms(java.util.List<Rooms> rooms) {
                this.rooms = rooms;
                return this;
            }

            public Hotels build() {
                return new Hotels(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaHotelOperationV2ResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaHotelOperationV2ResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("errors")
        private java.util.List<Errors> errors;

        @com.aliyun.core.annotation.NameInMap("hotels")
        private java.util.List<Hotels> hotels;

        private Data(Builder builder) {
            this.errors = builder.errors;
            this.hotels = builder.hotels;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return errors
         */
        public java.util.List<Errors> getErrors() {
            return this.errors;
        }

        /**
         * @return hotels
         */
        public java.util.List<Hotels> getHotels() {
            return this.hotels;
        }

        public static final class Builder {
            private java.util.List<Errors> errors; 
            private java.util.List<Hotels> hotels; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.errors = model.errors;
                this.hotels = model.hotels;
            } 

            /**
             * errors.
             */
            public Builder errors(java.util.List<Errors> errors) {
                this.errors = errors;
                return this;
            }

            /**
             * hotels.
             */
            public Builder hotels(java.util.List<Hotels> hotels) {
                this.hotels = hotels;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
