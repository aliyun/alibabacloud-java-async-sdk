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
 * {@link TravelokaHotelOperationV2Request} extends {@link RequestModel}
 *
 * <p>TravelokaHotelOperationV2Request</p>
 */
public class TravelokaHotelOperationV2Request extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("countryISOs")
    private java.util.List<String> countryISOs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fields")
    private java.util.List<String> fields;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("from")
    private String from;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("lastUpdateTime")
    private String lastUpdateTime;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("locale")
    private String locale;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("providerHotelIds")
    private java.util.List<String> providerHotelIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("to")
    private String to;

    private TravelokaHotelOperationV2Request(Builder builder) {
        super(builder);
        this.countryISOs = builder.countryISOs;
        this.fields = builder.fields;
        this.from = builder.from;
        this.lastUpdateTime = builder.lastUpdateTime;
        this.locale = builder.locale;
        this.providerHotelIds = builder.providerHotelIds;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaHotelOperationV2Request create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return countryISOs
     */
    public java.util.List<String> getCountryISOs() {
        return this.countryISOs;
    }

    /**
     * @return fields
     */
    public java.util.List<String> getFields() {
        return this.fields;
    }

    /**
     * @return from
     */
    public String getFrom() {
        return this.from;
    }

    /**
     * @return lastUpdateTime
     */
    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    /**
     * @return locale
     */
    public String getLocale() {
        return this.locale;
    }

    /**
     * @return providerHotelIds
     */
    public java.util.List<String> getProviderHotelIds() {
        return this.providerHotelIds;
    }

    /**
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    public static final class Builder extends Request.Builder<TravelokaHotelOperationV2Request, Builder> {
        private java.util.List<String> countryISOs; 
        private java.util.List<String> fields; 
        private String from; 
        private String lastUpdateTime; 
        private String locale; 
        private java.util.List<String> providerHotelIds; 
        private String to; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaHotelOperationV2Request request) {
            super(request);
            this.countryISOs = request.countryISOs;
            this.fields = request.fields;
            this.from = request.from;
            this.lastUpdateTime = request.lastUpdateTime;
            this.locale = request.locale;
            this.providerHotelIds = request.providerHotelIds;
            this.to = request.to;
        } 

        /**
         * countryISOs.
         */
        public Builder countryISOs(java.util.List<String> countryISOs) {
            String countryISOsShrink = shrink(countryISOs, "countryISOs", "json");
            this.putBodyParameter("countryISOs", countryISOsShrink);
            this.countryISOs = countryISOs;
            return this;
        }

        /**
         * fields.
         */
        public Builder fields(java.util.List<String> fields) {
            String fieldsShrink = shrink(fields, "fields", "json");
            this.putBodyParameter("fields", fieldsShrink);
            this.fields = fields;
            return this;
        }

        /**
         * from.
         */
        public Builder from(String from) {
            this.putBodyParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * lastUpdateTime.
         */
        public Builder lastUpdateTime(String lastUpdateTime) {
            this.putBodyParameter("lastUpdateTime", lastUpdateTime);
            this.lastUpdateTime = lastUpdateTime;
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
         * providerHotelIds.
         */
        public Builder providerHotelIds(java.util.List<String> providerHotelIds) {
            String providerHotelIdsShrink = shrink(providerHotelIds, "providerHotelIds", "json");
            this.putBodyParameter("providerHotelIds", providerHotelIdsShrink);
            this.providerHotelIds = providerHotelIds;
            return this;
        }

        /**
         * to.
         */
        public Builder to(String to) {
            this.putBodyParameter("to", to);
            this.to = to;
            return this;
        }

        @Override
        public TravelokaHotelOperationV2Request build() {
            return new TravelokaHotelOperationV2Request(this);
        } 

    } 

}
