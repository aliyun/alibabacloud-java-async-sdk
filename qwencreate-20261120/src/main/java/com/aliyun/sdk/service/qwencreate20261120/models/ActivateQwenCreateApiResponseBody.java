// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwencreate20261120.models;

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
 * {@link ActivateQwenCreateApiResponseBody} extends {@link TeaModel}
 *
 * <p>ActivateQwenCreateApiResponseBody</p>
 */
public class ActivateQwenCreateApiResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ActivateQwenCreateApiResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ActivateQwenCreateApiResponseBody create() {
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

        private Builder(ActivateQwenCreateApiResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result code of the request. <code>OK</code> indicates that the API operation returned the activation result. To check whether the service is activated, refer to <code>data.status</code>. If an error occurs, the corresponding error code is returned, such as <code>BAD_REQUEST</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The activation result for the Alibaba Cloud account to which the caller belongs, including the activation status and the reason if applicable. If a RAM user calls this operation, the result of the parent Alibaba Cloud account is returned.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The text description of <code>code</code>. If <code>code</code> is <code>OK</code>, the value is <code>success</code>. If the activation fails or the order needs to be verified, refer to <code>data.failMessage</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request. Provide this value when you troubleshoot API call issues or contact technical support.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-request-001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ActivateQwenCreateApiResponseBody build() {
            return new ActivateQwenCreateApiResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ActivateQwenCreateApiResponseBody} extends {@link TeaModel}
     *
     * <p>ActivateQwenCreateApiResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("failMessage")
        private String failMessage;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Data(Builder builder) {
            this.failMessage = builder.failMessage;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return failMessage
         */
        public String getFailMessage() {
            return this.failMessage;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String failMessage; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.failMessage = model.failMessage;
                this.status = model.status;
            } 

            /**
             * <p>The reason for failure or unsubscription when the status is <code>FAILED</code>, or the items to be verified when the status is <code>PENDING_CONFIRMATION</code>. This field is omitted when the status is <code>ACTIVE</code> or <code>ACTIVATING</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>The service has been unsubscribed and reactivation is not supported in the current period</p>
             */
            public Builder failMessage(String failMessage) {
                this.failMessage = failMessage;
                return this;
            }

            /**
             * <p>The activation status. Valid values: <code>ACTIVATING</code>: The activation is in progress. <code>ACTIVE</code>: The service is activated. <code>FAILED</code>: The activation failed or the service is unsubscribed. <code>PENDING_CONFIRMATION</code>: The order or activation result is not confirmed. Contact technical support to verify the original order.</p>
             * 
             * <strong>example:</strong>
             * <p>FAILED</p>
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
