// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qualitycheck20190115.models;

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
 * {@link RunDecisionModelResponseBody} extends {@link TeaModel}
 *
 * <p>RunDecisionModelResponseBody</p>
 */
public class RunDecisionModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Object data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private RunDecisionModelResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunDecisionModelResponseBody create() {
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
    public Object getData() {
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Object data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(RunDecisionModelResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The call result code. Returns the string <code>200</code> if the call is successful, or the corresponding error code if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The structured results returned by the model. <code>model</code> indicates the model actually used, and <code>answers</code> stores the answers by question ID. For example, you can retrieve the refund status from <code>Data.answers.refund.choice</code>. <code>usage</code> indicates the token usage for the entire call, and <code>latency_ms</code> indicates the model processing duration in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;model&quot;:&quot;lingque-decision-model-pro&quot;,&quot;request_id&quot;:&quot;example-model-request-id&quot;,&quot;answers&quot;:{&quot;refund&quot;:{&quot;type&quot;:&quot;choice&quot;,&quot;choice&quot;:&quot;Refunded&quot;,&quot;confidence&quot;:0.98,&quot;probabilities&quot;:{&quot;Refunded&quot;:0.98,&quot;Not refunded&quot;:0.02}}},&quot;usage&quot;:{&quot;input_tokens&quot;:82,&quot;output_tokens&quot;:49},&quot;latency_ms&quot;:90}</p>
         */
        public Builder data(Object data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The call result message. Returns <code>successful</code> if the call is successful, or the error details if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID of the API call. Provide this value when troubleshooting call issues. <code>Data.request_id</code> is the model request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>63E8B702-7E3A-4E20-87F5-9091AD8C12B6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. <code>true</code> indicates success, and <code>false</code> indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public RunDecisionModelResponseBody build() {
            return new RunDecisionModelResponseBody(this);
        } 

    } 

}
