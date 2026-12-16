// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ChangeGatewaySpecResponseBody} extends {@link TeaModel}
 *
 * <p>ChangeGatewaySpecResponseBody</p>
 */
public class ChangeGatewaySpecResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ChangeGatewaySpecResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChangeGatewaySpecResponseBody create() {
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
    public Data getData() {
        return this.data;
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ChangeGatewaySpecResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Ok indicates that the transaction has been accepted. If the call fails, handle the error based on the HTTP status code and specific error code.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>Returned when the order ID can be determined, and contains the string orderId. Omitted when the transaction is accepted but the order ID cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;orderId&quot;:&quot;2000000000000001&quot;}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The specific cause returned when the call fails. This field is omitted in a successful response. The example shows the error description returned when the specified gateway does not exist.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified gateway is not found.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier for this API call. You can provide this ID when troubleshooting request issues.</p>
         * 
         * <strong>example:</strong>
         * <p>6E3C4A29-B3D1-4D51-A35E-904B077F21BC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ChangeGatewaySpecResponseBody build() {
            return new ChangeGatewaySpecResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ChangeGatewaySpecResponseBody} extends {@link TeaModel}
     *
     * <p>ChangeGatewaySpecResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("orderId")
        private String orderId;

        private Data(Builder builder) {
            this.orderId = builder.orderId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return orderId
         */
        public String getOrderId() {
            return this.orderId;
        }

        public static final class Builder {
            private String orderId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.orderId = model.orderId;
            } 

            /**
             * <p>Optional. Returned when the transaction is accepted and the unique order ID can be determined. If omitted, you can query the order in the Order Center by gateway instance and submission time.</p>
             * 
             * <strong>example:</strong>
             * <p>2000000000000001</p>
             */
            public Builder orderId(String orderId) {
                this.orderId = orderId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
