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
 * {@link CreateAtomicIndexResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAtomicIndexResponseBody</p>
 */
public class CreateAtomicIndexResponseBody extends TeaModel {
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

    private CreateAtomicIndexResponseBody(Builder builder) {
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

    public static CreateAtomicIndexResponseBody create() {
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

        private Builder(CreateAtomicIndexResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>请求结果码。请求失败时结合 Message 排查参数、权限或业务校验错误。</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>本次保存的原子指标草稿标识。</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>本次请求的 HTTP 状态码。业务是否成功以 Success 和具体操作结果为准。</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>请求结果说明。请求失败时请结合 Code 和 RequestId 定位问题。</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>本次请求的追踪 ID。排查接口错误时提供此值，不可用作模型 ID 或异步查询凭证。</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>本次请求是否成功。false 时检查 Code 和 Message。true 时读取 Data。</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateAtomicIndexResponseBody build() {
            return new CreateAtomicIndexResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAtomicIndexResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAtomicIndexResponseBody</p>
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
             * <p>原子指标 ID。调用 SubmitAtomicIndex 时传给 AtomicIndexId。</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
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
