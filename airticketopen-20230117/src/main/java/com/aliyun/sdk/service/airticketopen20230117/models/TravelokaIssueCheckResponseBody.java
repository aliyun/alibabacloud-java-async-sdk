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
 * {@link TravelokaIssueCheckResponseBody} extends {@link TeaModel}
 *
 * <p>TravelokaIssueCheckResponseBody</p>
 */
public class TravelokaIssueCheckResponseBody extends TeaModel {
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

    private TravelokaIssueCheckResponseBody(Builder builder) {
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

    public static TravelokaIssueCheckResponseBody create() {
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

        private Builder(TravelokaIssueCheckResponseBody model) {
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

        public TravelokaIssueCheckResponseBody build() {
            return new TravelokaIssueCheckResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TravelokaIssueCheckResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueCheckResponseBody</p>
     */
    public static class Booking extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("issuanceId")
        private String issuanceId;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        private Booking(Builder builder) {
            this.issuanceId = builder.issuanceId;
            this.status = builder.status;
            this.uniqueId = builder.uniqueId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Booking create() {
            return builder().build();
        }

        /**
         * @return issuanceId
         */
        public String getIssuanceId() {
            return this.issuanceId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        public static final class Builder {
            private String issuanceId; 
            private String status; 
            private String uniqueId; 

            private Builder() {
            } 

            private Builder(Booking model) {
                this.issuanceId = model.issuanceId;
                this.status = model.status;
                this.uniqueId = model.uniqueId;
            } 

            /**
             * issuanceId.
             */
            public Builder issuanceId(String issuanceId) {
                this.issuanceId = issuanceId;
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
             * uniqueId.
             */
            public Builder uniqueId(String uniqueId) {
                this.uniqueId = uniqueId;
                return this;
            }

            public Booking build() {
                return new Booking(this);
            } 

        } 

    }
    /**
     * 
     * {@link TravelokaIssueCheckResponseBody} extends {@link TeaModel}
     *
     * <p>TravelokaIssueCheckResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        @com.aliyun.core.annotation.NameInMap("booking")
        private Booking booking;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Data(Builder builder) {
            this.tracerId = builder.tracerId;
            this.booking = builder.booking;
            this.status = builder.status;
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
         * @return booking
         */
        public Booking getBooking() {
            return this.booking;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String tracerId; 
            private Booking booking; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.tracerId = model.tracerId;
                this.booking = model.booking;
                this.status = model.status;
            } 

            /**
             * TracerId.
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            /**
             * booking.
             */
            public Builder booking(Booking booking) {
                this.booking = booking;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
