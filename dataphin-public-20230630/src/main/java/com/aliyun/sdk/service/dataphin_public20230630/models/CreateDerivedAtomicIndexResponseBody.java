// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link CreateDerivedAtomicIndexResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDerivedAtomicIndexResponseBody</p>
 */
public class CreateDerivedAtomicIndexResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateDerivedAtomicIndexResponseBody(Builder builder) {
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

    public static CreateDerivedAtomicIndexResponseBody create() {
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
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateDerivedAtomicIndexResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The identifier of the draft derived atomic metric saved in this request.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the request. The business success depends on the Success field and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message of the request. If the request fails, use Code and RequestId to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateDerivedAtomicIndexResponseBody build() {
            return new CreateDerivedAtomicIndexResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateDerivedAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>CreateDerivedAtomicIndexResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        private Long atomicIndexId;

        private Data(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public static final class Builder {
            private Long atomicIndexId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.atomicIndexId = model.atomicIndexId;
            } 

            /**
             * <p>The ID of the derived atomic metric. Pass this value to AtomicIndexId when calling SubmitAtomicIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223538</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
