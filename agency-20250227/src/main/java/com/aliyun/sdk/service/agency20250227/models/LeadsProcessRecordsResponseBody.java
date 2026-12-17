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
 * {@link LeadsProcessRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>LeadsProcessRecordsResponseBody</p>
 */
public class LeadsProcessRecordsResponseBody extends TeaModel {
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

    private LeadsProcessRecordsResponseBody(Builder builder) {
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

    public static LeadsProcessRecordsResponseBody create() {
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

        private Builder(LeadsProcessRecordsResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the access denial when the RAM user does not have the required permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The status code of the response. A value of 200 indicates success.</p>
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
         * <p>Success</p>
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
         * <p>9C14ADFE-DF0A-54D4-8BD5-45D0839246B4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public LeadsProcessRecordsResponseBody build() {
            return new LeadsProcessRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link LeadsProcessRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>LeadsProcessRecordsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CallSummary")
        private String callSummary;

        @com.aliyun.core.annotation.NameInMap("FeedbackInfo")
        private String feedbackInfo;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("LeadsStatusAfter")
        private Integer leadsStatusAfter;

        @com.aliyun.core.annotation.NameInMap("LeadsStatusBefore")
        private Integer leadsStatusBefore;

        @com.aliyun.core.annotation.NameInMap("NoIntentionReason")
        private String noIntentionReason;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        @com.aliyun.core.annotation.NameInMap("RecordType")
        private String recordType;

        private Data(Builder builder) {
            this.callSummary = builder.callSummary;
            this.feedbackInfo = builder.feedbackInfo;
            this.gmtCreate = builder.gmtCreate;
            this.leadsStatusAfter = builder.leadsStatusAfter;
            this.leadsStatusBefore = builder.leadsStatusBefore;
            this.noIntentionReason = builder.noIntentionReason;
            this.operatorName = builder.operatorName;
            this.recordType = builder.recordType;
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
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return leadsStatusAfter
         */
        public Integer getLeadsStatusAfter() {
            return this.leadsStatusAfter;
        }

        /**
         * @return leadsStatusBefore
         */
        public Integer getLeadsStatusBefore() {
            return this.leadsStatusBefore;
        }

        /**
         * @return noIntentionReason
         */
        public String getNoIntentionReason() {
            return this.noIntentionReason;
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

        public static final class Builder {
            private String callSummary; 
            private String feedbackInfo; 
            private Long gmtCreate; 
            private Integer leadsStatusAfter; 
            private Integer leadsStatusBefore; 
            private String noIntentionReason; 
            private String operatorName; 
            private String recordType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.callSummary = model.callSummary;
                this.feedbackInfo = model.feedbackInfo;
                this.gmtCreate = model.gmtCreate;
                this.leadsStatusAfter = model.leadsStatusAfter;
                this.leadsStatusBefore = model.leadsStatusBefore;
                this.noIntentionReason = model.noIntentionReason;
                this.operatorName = model.operatorName;
                this.recordType = model.recordType;
            } 

            /**
             * <p>The outbound call summary.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Communication script&quot;:&quot;Opening greeting, stating partner identity and ending with an apology&quot;,&quot;Customer intention&quot;:{&quot;Intention&quot;:&quot;None&quot;,&quot;Explicitly refused&quot;:&quot;No&quot;},&quot;Cloud resource status&quot;:&quot;Not mentioned&quot;,&quot;Contact information&quot;:{&quot;Provided&quot;:&quot;No&quot;,&quot;Contact information&quot;:&quot;None&quot;},&quot;Next steps&quot;:{&quot;Mentioned&quot;:&quot;No&quot;,&quot;Follow-up measures&quot;:&quot;None&quot;}}</p>
             */
            public Builder callSummary(String callSummary) {
                this.callSummary = callSummary;
                return this;
            }

            /**
             * <p>The feedback information.</p>
             * 
             * <strong>example:</strong>
             * <p>Contacted the customer and obtained the contact information. The customer scenario is an office scenario. A customer visit will be arranged later</p>
             */
            public Builder feedbackInfo(String feedbackInfo) {
                this.feedbackInfo = feedbackInfo;
                return this;
            }

            /**
             * <p>The creation time. The value is a millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1765937045000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The status after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder leadsStatusAfter(Integer leadsStatusAfter) {
                this.leadsStatusAfter = leadsStatusAfter;
                return this;
            }

            /**
             * <p>The status before the change.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder leadsStatusBefore(Integer leadsStatusBefore) {
                this.leadsStatusBefore = leadsStatusBefore;
                return this;
            }

            /**
             * <p>The reason for no intention. This field is filled when the status is 3. Valid values:</p>
             * <ul>
             * <li>refuse: The customer explicitly refused to be contacted.</li>
             * <li>competitor: The customer is already using a competitor&quot;s product.</li>
             * <li>closed: The customer&quot;s business is closed.</li>
             * <li>unreachable: The customer is unreachable.</li>
             * <li>other: Other reasons.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>refuse</p>
             */
            public Builder noIntentionReason(String noIntentionReason) {
                this.noIntentionReason = noIntentionReason;
                return this;
            }

            /**
             * <p>The name of the operator.</p>
             * <ul>
             * <li>If the operation is performed by the Alibaba Cloud account, the value is the UID of the Alibaba Cloud account.</li>
             * <li>If the operation is performed by a RAM user, the value is the UID of the RAM user.</li>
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
             * <li>create: The lead is created.</li>
             * <li>change: The status is changed.</li>
             * <li>update: The feedback information is updated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>create</p>
             */
            public Builder recordType(String recordType) {
                this.recordType = recordType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
