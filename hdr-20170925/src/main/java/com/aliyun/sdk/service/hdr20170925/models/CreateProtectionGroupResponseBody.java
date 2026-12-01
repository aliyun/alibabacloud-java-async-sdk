// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link CreateProtectionGroupResponseBody} extends {@link TeaModel}
 *
 * <p>CreateProtectionGroupResponseBody</p>
 */
public class CreateProtectionGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ProtectionGroupId")
    private String protectionGroupId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateProtectionGroupResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.protectionGroupId = builder.protectionGroupId;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateProtectionGroupResponseBody create() {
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
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return protectionGroupId
     */
    public String getProtectionGroupId() {
        return this.protectionGroupId;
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
        private String message; 
        private String protectionGroupId; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateProtectionGroupResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.protectionGroupId = model.protectionGroupId;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The return code. The value is 200 if the call is successful, or a numeric string representing the error code if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The return message. The value is successful if the call is successful, or an error description if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the protection group.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-000dr7p9vj91vrpprv19</p>
         */
        public Builder protectionGroupId(String protectionGroupId) {
            this.protectionGroupId = protectionGroupId;
            return this;
        }

        /**
         * <p>The request ID. This ID is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message values.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateProtectionGroupResponseBody build() {
            return new CreateProtectionGroupResponseBody(this);
        } 

    } 

}
