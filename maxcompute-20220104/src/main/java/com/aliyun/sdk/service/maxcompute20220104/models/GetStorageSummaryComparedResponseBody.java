// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetStorageSummaryComparedResponseBody} extends {@link TeaModel}
 *
 * <p>GetStorageSummaryComparedResponseBody</p>
 */
public class GetStorageSummaryComparedResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetStorageSummaryComparedResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSummaryComparedResponseBody create() {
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
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetStorageSummaryComparedResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>plan &quot;***&quot; does not exist</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code. Valid values:</p>
         * <ul>
         * <li>1xx: Informational response. The request was received and is being processed.</li>
         * <li>2xx: Success. The request was successfully received, understood, and accepted by the server.</li>
         * <li>3xx: Redirection. The request was redirected, and further action is required to complete the request.</li>
         * <li>4xx: Client error. The request contains invalid parameters, bad syntax, or cannot be fulfilled due to specific conditions.</li>
         * <li>5xx: Server error. The server failed to fulfill the request due to other reasons.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0bc3b4b016674434996033675e71ee</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetStorageSummaryComparedResponseBody build() {
            return new GetStorageSummaryComparedResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetStorageSummaryComparedResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSummaryComparedResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("beginDate")
        private String beginDate;

        @com.aliyun.core.annotation.NameInMap("endDate")
        private String endDate;

        @com.aliyun.core.annotation.NameInMap("rate")
        private java.util.Map<String, Double> rate;

        @com.aliyun.core.annotation.NameInMap("unit")
        private java.util.Map<String, String> unit;

        @com.aliyun.core.annotation.NameInMap("value")
        private java.util.Map<String, Double> value;

        private Data(Builder builder) {
            this.beginDate = builder.beginDate;
            this.endDate = builder.endDate;
            this.rate = builder.rate;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return beginDate
         */
        public String getBeginDate() {
            return this.beginDate;
        }

        /**
         * @return endDate
         */
        public String getEndDate() {
            return this.endDate;
        }

        /**
         * @return rate
         */
        public java.util.Map<String, Double> getRate() {
            return this.rate;
        }

        /**
         * @return unit
         */
        public java.util.Map<String, String> getUnit() {
            return this.unit;
        }

        /**
         * @return value
         */
        public java.util.Map<String, Double> getValue() {
            return this.value;
        }

        public static final class Builder {
            private String beginDate; 
            private String endDate; 
            private java.util.Map<String, Double> rate; 
            private java.util.Map<String, String> unit; 
            private java.util.Map<String, Double> value; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.beginDate = model.beginDate;
                this.endDate = model.endDate;
                this.rate = model.rate;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The start date.
             * The format is YYYYMMDD.</p>
             * 
             * <strong>example:</strong>
             * <p>20250601</p>
             */
            public Builder beginDate(String beginDate) {
                this.beginDate = beginDate;
                return this;
            }

            /**
             * <p>The end date.
             * The format is YYYYMMDD.</p>
             * 
             * <strong>example:</strong>
             * <p>20250604</p>
             */
            public Builder endDate(String endDate) {
                this.endDate = endDate;
                return this;
            }

            /**
             * <p>The year-over-year changes in storage volumes from the start date to the end date. Includes the following metrics:</p>
             * <ul>
             * <li>lowFreqStorageRate</li>
             * <li>totalStorageRate</li>
             * <li>standardStorageRate</li>
             * <li>longTermStorageRate</li>
             * </ul>
             */
            public Builder rate(java.util.Map<String, Double> rate) {
                this.rate = rate;
                return this;
            }

            /**
             * <p>The units of the changes in storage volumes from the start date to the end date. Includes the following metrics:</p>
             * <ul>
             * <li>lowFreqStorageUnit</li>
             * <li>totalStorageUnit</li>
             * <li>standardStorageUnit</li>
             * <li>longTermStorageUnit</li>
             * </ul>
             */
            public Builder unit(java.util.Map<String, String> unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The changes in storage volumes from the start date to the end date. Includes the following metrics:</p>
             * <ul>
             * <li>lowFreqStorage</li>
             * <li>totalStorage</li>
             * <li>standardStorage</li>
             * <li>longTermStorage</li>
             * </ul>
             */
            public Builder value(java.util.Map<String, Double> value) {
                this.value = value;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
