// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20180501.models;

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
 * {@link SendRcsMessageResponseBody} extends {@link TeaModel}
 *
 * <p>SendRcsMessageResponseBody</p>
 */
public class SendRcsMessageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Model")
    private java.util.Map<String, ?> model;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private SendRcsMessageResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.message = builder.message;
        this.model = builder.model;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendRcsMessageResponseBody create() {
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
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return model
     */
    public java.util.Map<String, ?> getModel() {
        return this.model;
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
        private String accessDeniedDetail; 
        private String code; 
        private String message; 
        private java.util.Map<String, ?> model; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SendRcsMessageResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.message = model.message;
            this.model = model.model;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The diagnostic information returned when partial permission verification fails, used to troubleshoot denied operations. Restrict access scope and mask sensitive information when logging.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AuthAction&quot;:&quot;dysms:SendRcsMessage&quot;}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The request processing result code. Returns OK when accepted successfully. If the call fails, troubleshoot the cause based on the error code. For example, InvalidParameter indicates invalid request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description of the request processing result for troubleshooting reference. Determine the acceptance result based on Success and Code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The business result returned when the request is accepted successfully. Save the original value of the messageId field to associate subsequent message status receipts. If a successful response lacks this field, keep the RequestId for verification to avoid automatic resending.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;messageId&quot;:&quot;52ea74aa-bf6a-4c33-b995-7bdb0204f661&quot;}</p>
         */
        public Builder model(java.util.Map<String, ?> model) {
            this.model = model;
            return this;
        }

        /**
         * <p>The request ID of this API call. Save this value for troubleshooting. Use Model.messageId to associate message receipts.</p>
         * 
         * <strong>example:</strong>
         * <p>B7418E45-4A09-4A9B-8B07-3E9233012F12</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the send request has been accepted. A value of true and a Code of OK indicate that the platform has accepted the request. Refer to the corresponding status receipt to check whether the message is delivered or read.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SendRcsMessageResponseBody build() {
            return new SendRcsMessageResponseBody(this);
        } 

    } 

}
