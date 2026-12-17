// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20180501.models;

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
 * {@link QueryMessageResponseBody} extends {@link TeaModel}
 *
 * <p>QueryMessageResponseBody</p>
 */
public class QueryMessageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorDescription")
    private String errorDescription;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("MessageId")
    private String messageId;

    @com.aliyun.core.annotation.NameInMap("NumberDetail")
    private NumberDetail numberDetail;

    @com.aliyun.core.annotation.NameInMap("ReceiveDate")
    private String receiveDate;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResponseCode")
    private String responseCode;

    @com.aliyun.core.annotation.NameInMap("ResponseDescription")
    private String responseDescription;

    @com.aliyun.core.annotation.NameInMap("SendDate")
    private String sendDate;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("To")
    private String to;

    private QueryMessageResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorDescription = builder.errorDescription;
        this.message = builder.message;
        this.messageId = builder.messageId;
        this.numberDetail = builder.numberDetail;
        this.receiveDate = builder.receiveDate;
        this.requestId = builder.requestId;
        this.responseCode = builder.responseCode;
        this.responseDescription = builder.responseDescription;
        this.sendDate = builder.sendDate;
        this.status = builder.status;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryMessageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorDescription
     */
    public String getErrorDescription() {
        return this.errorDescription;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return messageId
     */
    public String getMessageId() {
        return this.messageId;
    }

    /**
     * @return numberDetail
     */
    public NumberDetail getNumberDetail() {
        return this.numberDetail;
    }

    /**
     * @return receiveDate
     */
    public String getReceiveDate() {
        return this.receiveDate;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return responseCode
     */
    public String getResponseCode() {
        return this.responseCode;
    }

    /**
     * @return responseDescription
     */
    public String getResponseDescription() {
        return this.responseDescription;
    }

    /**
     * @return sendDate
     */
    public String getSendDate() {
        return this.sendDate;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorDescription; 
        private String message; 
        private String messageId; 
        private NumberDetail numberDetail; 
        private String receiveDate; 
        private String requestId; 
        private String responseCode; 
        private String responseDescription; 
        private String sendDate; 
        private String status; 
        private String to; 

        private Builder() {
        } 

        private Builder(QueryMessageResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorDescription = model.errorDescription;
            this.message = model.message;
            this.messageId = model.messageId;
            this.numberDetail = model.numberDetail;
            this.receiveDate = model.receiveDate;
            this.requestId = model.requestId;
            this.responseCode = model.responseCode;
            this.responseDescription = model.responseDescription;
            this.sendDate = model.sendDate;
            this.status = model.status;
            this.to = model.to;
        } 

        /**
         * <p>The delivery status code of the SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>DELIVERED</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The description of the SMS delivery status code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder errorDescription(String errorDescription) {
            this.errorDescription = errorDescription;
            return this;
        }

        /**
         * <p>The content of the SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello!</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1008030xxx3003</p>
         */
        public Builder messageId(String messageId) {
            this.messageId = messageId;
            return this;
        }

        /**
         * <p>The number details.</p>
         */
        public Builder numberDetail(NumberDetail numberDetail) {
            this.numberDetail = numberDetail;
            return this;
        }

        /**
         * <p>The time when the carrier receipt is received for the sent SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>Mon, 24 Dec 2018 16:58:22 +0800</p>
         */
        public Builder receiveDate(String receiveDate) {
            this.receiveDate = receiveDate;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F655A8D5-B967-440B-8683-DAD6FF8D28D0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The submission status of the SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder responseCode(String responseCode) {
            this.responseCode = responseCode;
            return this;
        }

        /**
         * <p>The detailed description of the SMS submission status.</p>
         * 
         * <strong>example:</strong>
         * <p>The SMS Send Request was accepted</p>
         */
        public Builder responseDescription(String responseDescription) {
            this.responseDescription = responseDescription;
            return this;
        }

        /**
         * <p>The time when the SMS message is forwarded to the carrier.</p>
         * 
         * <strong>example:</strong>
         * <p>Mon, 24 Dec 2018 16:58:22 +0800</p>
         */
        public Builder sendDate(String sendDate) {
            this.sendDate = sendDate;
            return this;
        }

        /**
         * <p>The delivery status of the SMS message. Valid values:</p>
         * <ul>
         * <li>1: Delivered.</li>
         * <li>2: Delivery failed. </li>
         * <li>3: Delivering.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The recipient number.</p>
         * 
         * <strong>example:</strong>
         * <p>6581xxx810</p>
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        public QueryMessageResponseBody build() {
            return new QueryMessageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryMessageResponseBody} extends {@link TeaModel}
     *
     * <p>QueryMessageResponseBody</p>
     */
    public static class NumberDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Carrier")
        private String carrier;

        @com.aliyun.core.annotation.NameInMap("Country")
        private String country;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        private NumberDetail(Builder builder) {
            this.carrier = builder.carrier;
            this.country = builder.country;
            this.region = builder.region;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NumberDetail create() {
            return builder().build();
        }

        /**
         * @return carrier
         */
        public String getCarrier() {
            return this.carrier;
        }

        /**
         * @return country
         */
        public String getCountry() {
            return this.country;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        public static final class Builder {
            private String carrier; 
            private String country; 
            private String region; 

            private Builder() {
            } 

            private Builder(NumberDetail model) {
                this.carrier = model.carrier;
                this.country = model.country;
                this.region = model.region;
            } 

            /**
             * <p>The carrier network to which the number belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>CMI</p>
             */
            public Builder carrier(String carrier) {
                this.carrier = carrier;
                return this;
            }

            /**
             * <p>The country to which the number belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>China</p>
             */
            public Builder country(String country) {
                this.country = country;
                return this;
            }

            /**
             * <p>The region to which the number belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>HongKong</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            public NumberDetail build() {
                return new NumberDetail(this);
            } 

        } 

    }
}
