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
 * {@link TriggerSQLJobDiagnosisResponseBody} extends {@link TeaModel}
 *
 * <p>TriggerSQLJobDiagnosisResponseBody</p>
 */
public class TriggerSQLJobDiagnosisResponseBody extends TeaModel {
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

    private TriggerSQLJobDiagnosisResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TriggerSQLJobDiagnosisResponseBody create() {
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

        private Builder(TriggerSQLJobDiagnosisResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The information about the real-time diagnostic task.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PERMISSION</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The status code in the response body. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique ID of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public TriggerSQLJobDiagnosisResponseBody build() {
            return new TriggerSQLJobDiagnosisResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TriggerSQLJobDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>TriggerSQLJobDiagnosisResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("jobInsightId")
        private String jobInsightId;

        private Data(Builder builder) {
            this.jobInsightId = builder.jobInsightId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return jobInsightId
         */
        public String getJobInsightId() {
            return this.jobInsightId;
        }

        public static final class Builder {
            private String jobInsightId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.jobInsightId = model.jobInsightId;
            } 

            /**
             * <p>The ID of the real-time diagnostic task. You can use this ID to call GetSQLJobDiagnosis to query the results.</p>
             * 
             * <strong>example:</strong>
             * <p>5f6db3ed-0331-30a1-b657-b64621d1eb15</p>
             */
            public Builder jobInsightId(String jobInsightId) {
                this.jobInsightId = jobInsightId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
