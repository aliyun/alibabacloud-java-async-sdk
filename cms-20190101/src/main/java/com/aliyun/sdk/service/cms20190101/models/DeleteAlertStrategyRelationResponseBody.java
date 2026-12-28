// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DeleteAlertStrategyRelationResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteAlertStrategyRelationResponseBody</p>
 */
public class DeleteAlertStrategyRelationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private String data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DeleteAlertStrategyRelationResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAlertStrategyRelationResponseBody create() {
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
    public String getData() {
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
        private String data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DeleteAlertStrategyRelationResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business return code. A value of <code>200</code> indicates success. Business logic failure may also occur under HTTP <code>200</code>. For example, when the region to which the account belongs does not match the requested region, the business code is the string <code>403</code>. The success example of this field and the failure example of <code>Message</code> correspond to two independent calls. For field examples concatenated by supporting tools, check them item by item. The success response is based on the return of the same successful call.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The name of the alert returned when the notification policy is successfully dissociated. The value is the same as the <code>AlertName</code> in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs-demo-cpu-001</p>
         */
        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message returned when the business logic fails. This field is usually omitted when the business logic succeeds. The example for this field applies only to business logic failure scenarios under HTTP <code>200</code>. When <code>Code</code> is the string <code>403</code> and <code>Message</code> contains <code>does not belong to this region</code>, it indicates that the region to which the account belongs does not match the requested region.</p>
         * 
         * <strong>example:</strong>
         * <p>user 1234*****<em><strong>5678 does not belong to this region 12</strong></em></p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request. The field example shows a trace ID generated when the backend does not receive an upstream request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cms_1a234b56789c4d01a23456789abcdef0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the business logic succeeded. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DeleteAlertStrategyRelationResponseBody build() {
            return new DeleteAlertStrategyRelationResponseBody(this);
        } 

    } 

}
