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
 * {@link TravelokaBookingSummaryRequest} extends {@link RequestModel}
 *
 * <p>TravelokaBookingSummaryRequest</p>
 */
public class TravelokaBookingSummaryRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("availabilityToken")
    private String availabilityToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("bookingToken")
    private String bookingToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("issuanceId")
    private String issuanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("uniqueId")
    private String uniqueId;

    private TravelokaBookingSummaryRequest(Builder builder) {
        super(builder);
        this.availabilityToken = builder.availabilityToken;
        this.bookingToken = builder.bookingToken;
        this.issuanceId = builder.issuanceId;
        this.uniqueId = builder.uniqueId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TravelokaBookingSummaryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return availabilityToken
     */
    public String getAvailabilityToken() {
        return this.availabilityToken;
    }

    /**
     * @return bookingToken
     */
    public String getBookingToken() {
        return this.bookingToken;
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

    public static final class Builder extends Request.Builder<TravelokaBookingSummaryRequest, Builder> {
        private String availabilityToken; 
        private String bookingToken; 
        private String issuanceId; 
        private String uniqueId; 

        private Builder() {
            super();
        } 

        private Builder(TravelokaBookingSummaryRequest request) {
            super(request);
            this.availabilityToken = request.availabilityToken;
            this.bookingToken = request.bookingToken;
            this.issuanceId = request.issuanceId;
            this.uniqueId = request.uniqueId;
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
         * bookingToken.
         */
        public Builder bookingToken(String bookingToken) {
            this.putBodyParameter("bookingToken", bookingToken);
            this.bookingToken = bookingToken;
            return this;
        }

        /**
         * issuanceId.
         */
        public Builder issuanceId(String issuanceId) {
            this.putBodyParameter("issuanceId", issuanceId);
            this.issuanceId = issuanceId;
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
        public TravelokaBookingSummaryRequest build() {
            return new TravelokaBookingSummaryRequest(this);
        } 

    } 

}
