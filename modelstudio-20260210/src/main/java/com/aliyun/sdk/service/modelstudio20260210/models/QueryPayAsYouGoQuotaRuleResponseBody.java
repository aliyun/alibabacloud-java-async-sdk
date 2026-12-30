// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.modelstudio20260210.models;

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
 * {@link QueryPayAsYouGoQuotaRuleResponseBody} extends {@link TeaModel}
 *
 * <p>QueryPayAsYouGoQuotaRuleResponseBody</p>
 */
public class QueryPayAsYouGoQuotaRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private QueryPayAsYouGoQuotaRuleResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryPayAsYouGoQuotaRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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

    public static final class Builder {
        private String code; 
        private java.util.List<Data> data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(QueryPayAsYouGoQuotaRuleResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>E4C14AE6-E987-5C2F-9230-9960AB48F4F2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public QueryPayAsYouGoQuotaRuleResponseBody build() {
            return new QueryPayAsYouGoQuotaRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryPayAsYouGoQuotaRuleResponseBody} extends {@link TeaModel}
     *
     * <p>QueryPayAsYouGoQuotaRuleResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accSubObjType")
        private String accSubObjType;

        @com.aliyun.core.annotation.NameInMap("accSubObjValue")
        private String accSubObjValue;

        @com.aliyun.core.annotation.NameInMap("alertStatus")
        private String alertStatus;

        @com.aliyun.core.annotation.NameInMap("alertThresholdAmount")
        private Double alertThresholdAmount;

        @com.aliyun.core.annotation.NameInMap("currentAmount")
        private Double currentAmount;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("thresholdAmount")
        private Double thresholdAmount;

        private Data(Builder builder) {
            this.accSubObjType = builder.accSubObjType;
            this.accSubObjValue = builder.accSubObjValue;
            this.alertStatus = builder.alertStatus;
            this.alertThresholdAmount = builder.alertThresholdAmount;
            this.currentAmount = builder.currentAmount;
            this.status = builder.status;
            this.thresholdAmount = builder.thresholdAmount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accSubObjType
         */
        public String getAccSubObjType() {
            return this.accSubObjType;
        }

        /**
         * @return accSubObjValue
         */
        public String getAccSubObjValue() {
            return this.accSubObjValue;
        }

        /**
         * @return alertStatus
         */
        public String getAlertStatus() {
            return this.alertStatus;
        }

        /**
         * @return alertThresholdAmount
         */
        public Double getAlertThresholdAmount() {
            return this.alertThresholdAmount;
        }

        /**
         * @return currentAmount
         */
        public Double getCurrentAmount() {
            return this.currentAmount;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return thresholdAmount
         */
        public Double getThresholdAmount() {
            return this.thresholdAmount;
        }

        public static final class Builder {
            private String accSubObjType; 
            private String accSubObjValue; 
            private String alertStatus; 
            private Double alertThresholdAmount; 
            private Double currentAmount; 
            private String status; 
            private Double thresholdAmount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accSubObjType = model.accSubObjType;
                this.accSubObjValue = model.accSubObjValue;
                this.alertStatus = model.alertStatus;
                this.alertThresholdAmount = model.alertThresholdAmount;
                this.currentAmount = model.currentAmount;
                this.status = model.status;
                this.thresholdAmount = model.thresholdAmount;
            } 

            /**
             * <p>The budget object type.</p>
             * 
             * <strong>example:</strong>
             * <p>workSpaceId</p>
             */
            public Builder accSubObjType(String accSubObjType) {
                this.accSubObjType = accSubObjType;
                return this;
            }

            /**
             * <p>The budget object.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-123abc</p>
             */
            public Builder accSubObjValue(String accSubObjValue) {
                this.accSubObjValue = accSubObjValue;
                return this;
            }

            /**
             * <p>The status of the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder alertStatus(String alertStatus) {
                this.alertStatus = alertStatus;
                return this;
            }

            /**
             * <p>The budget alert threshold. The value is a percentage. For example, to trigger an alert when the usage reaches 80%, set this parameter to 80.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder alertThresholdAmount(Double alertThresholdAmount) {
                this.alertThresholdAmount = alertThresholdAmount;
                return this;
            }

            /**
             * <p>The current cumulative amount.</p>
             * 
             * <strong>example:</strong>
             * <p>600</p>
             */
            public Builder currentAmount(Double currentAmount) {
                this.currentAmount = currentAmount;
                return this;
            }

            /**
             * <p>Specifies whether to immediately stop the service when the budget limit is reached.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The budget limit threshold. Unit: CNY or USD, depending on the currency of the account.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder thresholdAmount(Double thresholdAmount) {
                this.thresholdAmount = thresholdAmount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
