// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link Address} extends {@link TeaModel}
 *
 * <p>Address</p>
 */
public class Address extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AddressLine")
    private String addressLine;

    @com.aliyun.core.annotation.NameInMap("City")
    private String city;

    @com.aliyun.core.annotation.NameInMap("Country")
    private String country;

    @com.aliyun.core.annotation.NameInMap("District")
    private String district;

    @com.aliyun.core.annotation.NameInMap("Language")
    private String language;

    @com.aliyun.core.annotation.NameInMap("Province")
    private String province;

    @com.aliyun.core.annotation.NameInMap("Township")
    private String township;

    private Address(Builder builder) {
        this.addressLine = builder.addressLine;
        this.city = builder.city;
        this.country = builder.country;
        this.district = builder.district;
        this.language = builder.language;
        this.province = builder.province;
        this.township = builder.township;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Address create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressLine
     */
    public String getAddressLine() {
        return this.addressLine;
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
     * @return district
     */
    public String getDistrict() {
        return this.district;
    }

    /**
     * @return language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @return province
     */
    public String getProvince() {
        return this.province;
    }

    /**
     * @return township
     */
    public String getTownship() {
        return this.township;
    }

    public static final class Builder {
        private String addressLine; 
        private String city; 
        private String country; 
        private String district; 
        private String language; 
        private String province; 
        private String township; 

        private Builder() {
        } 

        private Builder(Address model) {
            this.addressLine = model.addressLine;
            this.city = model.city;
            this.country = model.country;
            this.district = model.district;
            this.language = model.language;
            this.province = model.province;
            this.township = model.township;
        } 

        /**
         * <p>The full address.</p>
         * 
         * <strong>example:</strong>
         * <p>No. 969 West Wenyi Road, Yuhang District, Hangzhou, Zhejiang, China</p>
         */
        public Builder addressLine(String addressLine) {
            this.addressLine = addressLine;
            return this;
        }

        /**
         * <p>The city.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        public Builder city(String city) {
            this.city = city;
            return this;
        }

        /**
         * <p>The country or region.</p>
         * 
         * <strong>example:</strong>
         * <p>China</p>
         */
        public Builder country(String country) {
            this.country = country;
            return this;
        }

        /**
         * <p>The district.</p>
         * 
         * <strong>example:</strong>
         * <p>Yuhang District</p>
         */
        public Builder district(String district) {
            this.district = district;
            return this;
        }

        /**
         * <p>The language, in BCP 47 format.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-Hans</p>
         */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        /**
         * <p>The province.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang Province</p>
         */
        public Builder province(String province) {
            this.province = province;
            return this;
        }

        /**
         * <p>The street.</p>
         * 
         * <strong>example:</strong>
         * <p>West Wenyi Road</p>
         */
        public Builder township(String township) {
            this.township = township;
            return this;
        }

        public Address build() {
            return new Address(this);
        } 

    } 

}
