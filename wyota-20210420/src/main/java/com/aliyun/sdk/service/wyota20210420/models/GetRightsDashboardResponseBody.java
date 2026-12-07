// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link GetRightsDashboardResponseBody} extends {@link TeaModel}
 *
 * <p>GetRightsDashboardResponseBody</p>
 */
public class GetRightsDashboardResponseBody extends TeaModel {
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

    private GetRightsDashboardResponseBody(Builder builder) {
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

    public static GetRightsDashboardResponseBody create() {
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

        private Builder(GetRightsDashboardResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code that indicates the business processing result. If the call fails, you can use this code along with the error message for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>PARAM_ERROR</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The privilege information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>parameter error</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID used to locate the call.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. true indicates success, and false indicates failure.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetRightsDashboardResponseBody build() {
            return new GetRightsDashboardResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetRightsDashboardResponseBody} extends {@link TeaModel}
     *
     * <p>GetRightsDashboardResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActivateFailedCount")
        private Integer activateFailedCount;

        @com.aliyun.core.annotation.NameInMap("NearExpireCount")
        private Integer nearExpireCount;

        @com.aliyun.core.annotation.NameInMap("WaitActivateCount")
        private Integer waitActivateCount;

        private Data(Builder builder) {
            this.activateFailedCount = builder.activateFailedCount;
            this.nearExpireCount = builder.nearExpireCount;
            this.waitActivateCount = builder.waitActivateCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return activateFailedCount
         */
        public Integer getActivateFailedCount() {
            return this.activateFailedCount;
        }

        /**
         * @return nearExpireCount
         */
        public Integer getNearExpireCount() {
            return this.nearExpireCount;
        }

        /**
         * @return waitActivateCount
         */
        public Integer getWaitActivateCount() {
            return this.waitActivateCount;
        }

        public static final class Builder {
            private Integer activateFailedCount; 
            private Integer nearExpireCount; 
            private Integer waitActivateCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.activateFailedCount = model.activateFailedCount;
                this.nearExpireCount = model.nearExpireCount;
                this.waitActivateCount = model.waitActivateCount;
            } 

            /**
             * <p>The number of privileges that failed to activate.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder activateFailedCount(Integer activateFailedCount) {
                this.activateFailedCount = activateFailedCount;
                return this;
            }

            /**
             * <p>The number of privileges nearing expiration.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder nearExpireCount(Integer nearExpireCount) {
                this.nearExpireCount = nearExpireCount;
                return this;
            }

            /**
             * <p>The number of privileges pending activation.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder waitActivateCount(Integer waitActivateCount) {
                this.waitActivateCount = waitActivateCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
