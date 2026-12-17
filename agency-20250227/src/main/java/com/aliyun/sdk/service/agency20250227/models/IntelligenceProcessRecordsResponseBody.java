// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link IntelligenceProcessRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>IntelligenceProcessRecordsResponseBody</p>
 */
public class IntelligenceProcessRecordsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private IntelligenceProcessRecordsResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.msg = builder.msg;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IntelligenceProcessRecordsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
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
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private java.util.List<Data> data; 
        private Integer httpStatusCode; 
        private String message; 
        private String msg; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(IntelligenceProcessRecordsResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The detailed access denial information returned when the RAM user lacks permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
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
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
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
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * Msg.
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019F449A-85D2-5943-B7E1-B963D236BC09</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public IntelligenceProcessRecordsResponseBody build() {
            return new IntelligenceProcessRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link IntelligenceProcessRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>IntelligenceProcessRecordsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CallSummary")
        private String callSummary;

        @com.aliyun.core.annotation.NameInMap("FeedbackInfo")
        private String feedbackInfo;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("NoIntentionReason")
        private String noIntentionReason;

        @com.aliyun.core.annotation.NameInMap("OperatorEmpId")
        private String operatorEmpId;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        @com.aliyun.core.annotation.NameInMap("RecordType")
        private String recordType;

        @com.aliyun.core.annotation.NameInMap("StatusAfter")
        private Integer statusAfter;

        @com.aliyun.core.annotation.NameInMap("StatusBefore")
        private Integer statusBefore;

        private Data(Builder builder) {
            this.callSummary = builder.callSummary;
            this.feedbackInfo = builder.feedbackInfo;
            this.gmtCreate = builder.gmtCreate;
            this.noIntentionReason = builder.noIntentionReason;
            this.operatorEmpId = builder.operatorEmpId;
            this.operatorName = builder.operatorName;
            this.recordType = builder.recordType;
            this.statusAfter = builder.statusAfter;
            this.statusBefore = builder.statusBefore;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return callSummary
         */
        public String getCallSummary() {
            return this.callSummary;
        }

        /**
         * @return feedbackInfo
         */
        public String getFeedbackInfo() {
            return this.feedbackInfo;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return noIntentionReason
         */
        public String getNoIntentionReason() {
            return this.noIntentionReason;
        }

        /**
         * @return operatorEmpId
         */
        public String getOperatorEmpId() {
            return this.operatorEmpId;
        }

        /**
         * @return operatorName
         */
        public String getOperatorName() {
            return this.operatorName;
        }

        /**
         * @return recordType
         */
        public String getRecordType() {
            return this.recordType;
        }

        /**
         * @return statusAfter
         */
        public Integer getStatusAfter() {
            return this.statusAfter;
        }

        /**
         * @return statusBefore
         */
        public Integer getStatusBefore() {
            return this.statusBefore;
        }

        public static final class Builder {
            private String callSummary; 
            private String feedbackInfo; 
            private String gmtCreate; 
            private String noIntentionReason; 
            private String operatorEmpId; 
            private String operatorName; 
            private String recordType; 
            private Integer statusAfter; 
            private Integer statusBefore; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.callSummary = model.callSummary;
                this.feedbackInfo = model.feedbackInfo;
                this.gmtCreate = model.gmtCreate;
                this.noIntentionReason = model.noIntentionReason;
                this.operatorEmpId = model.operatorEmpId;
                this.operatorName = model.operatorName;
                this.recordType = model.recordType;
                this.statusAfter = model.statusAfter;
                this.statusBefore = model.statusBefore;
            } 

            /**
             * <p>The outbound call summary.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Conversation script&quot;:&quot;Opening greeting, stating partner identity, and ending with an apology&quot;,&quot;Customer interest&quot;:{&quot;Interest&quot;:&quot;None&quot;,&quot;Explicitly rejected&quot;:&quot;No&quot;},&quot;Cloud resource status&quot;:&quot;Not mentioned&quot;,&quot;Contact information&quot;:{&quot;Provided&quot;:&quot;No&quot;,&quot;Contact information&quot;:&quot;None&quot;},&quot;Next action&quot;:{&quot;Mentioned&quot;:&quot;No&quot;,&quot;Follow-up measures&quot;:&quot;None&quot;}}</p>
             */
            public Builder callSummary(String callSummary) {
                this.callSummary = callSummary;
                return this;
            }

            /**
             * <p>The feedback information.</p>
             * 
             * <strong>example:</strong>
             * <p>Interested. The customer has placed an order</p>
             */
            public Builder feedbackInfo(String feedbackInfo) {
                this.feedbackInfo = feedbackInfo;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-07 10:27:46</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The reason for no interest.</p>
             */
            public Builder noIntentionReason(String noIntentionReason) {
                this.noIntentionReason = noIntentionReason;
                return this;
            }

            /**
             * <p>The operator.</p>
             * <ul>
             * <li>If the operation is performed by the Alibaba Cloud account, the value is the UID of the Alibaba Cloud account.</li>
             * <li>If the operation is performed by an employee account, the value is the UID of the employee account.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1928456199615678</p>
             */
            public Builder operatorEmpId(String operatorEmpId) {
                this.operatorEmpId = operatorEmpId;
                return this;
            }

            /**
             * <p>The name of the operator.</p>
             * <ul>
             * <li>If the operation is performed by the Alibaba Cloud account, the value is the logon name of the Alibaba Cloud account.</li>
             * <li>If the operation is performed by an employee account, the value is the logon name of the employee account.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:finance@cathay-ins.com.cn">finance@cathay-ins.com.cn</a></p>
             */
            public Builder operatorName(String operatorName) {
                this.operatorName = operatorName;
                return this;
            }

            /**
             * <p>The record type. Valid values:</p>
             * <ul>
             * <li>create: Creation.</li>
             * <li>update: Update.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>create</p>
             */
            public Builder recordType(String recordType) {
                this.recordType = recordType;
                return this;
            }

            /**
             * <p>The status after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder statusAfter(Integer statusAfter) {
                this.statusAfter = statusAfter;
                return this;
            }

            /**
             * <p>The status before the change.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder statusBefore(Integer statusBefore) {
                this.statusBefore = statusBefore;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
