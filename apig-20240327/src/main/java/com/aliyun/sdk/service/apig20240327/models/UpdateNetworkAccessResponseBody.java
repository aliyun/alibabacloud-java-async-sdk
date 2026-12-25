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
 * {@link UpdateNetworkAccessResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateNetworkAccessResponseBody</p>
 */
public class UpdateNetworkAccessResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateNetworkAccessResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateNetworkAccessResponseBody create() {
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

        private Builder(UpdateNetworkAccessResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The change result of the multi-tenant gateway. A successful request only indicates that the request is accepted or the original operation is returned. Check whether the status in the summary is Succeeded to confirm completion. The original response is retained for common gateways.</p>
         */
        public Builder data(Data data) {
            this.data = data;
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
         * <p>019F3F7D-9EC4-5F8B-A3F7-97E1369C31BD</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateNetworkAccessResponseBody build() {
            return new UpdateNetworkAccessResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateNetworkAccessResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateNetworkAccessResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("networkAccessOperation")
        private GatewayNetworkAccessOperation networkAccessOperation;

        private Data(Builder builder) {
            this.networkAccessOperation = builder.networkAccessOperation;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return networkAccessOperation
         */
        public GatewayNetworkAccessOperation getNetworkAccessOperation() {
            return this.networkAccessOperation;
        }

        public static final class Builder {
            private GatewayNetworkAccessOperation networkAccessOperation; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.networkAccessOperation = model.networkAccessOperation;
            } 

            /**
             * networkAccessOperation.
             */
            public Builder networkAccessOperation(GatewayNetworkAccessOperation networkAccessOperation) {
                this.networkAccessOperation = networkAccessOperation;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
