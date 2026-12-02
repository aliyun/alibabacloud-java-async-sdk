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
 * {@link CreateSecurityGroupMappingResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSecurityGroupMappingResponseBody</p>
 */
public class CreateSecurityGroupMappingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupMappingId")
    private String securityGroupMappingId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateSecurityGroupMappingResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.securityGroupMappingId = builder.securityGroupMappingId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSecurityGroupMappingResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return securityGroupMappingId
     */
    public String getSecurityGroupMappingId() {
        return this.securityGroupMappingId;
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
        private String requestId; 
        private String securityGroupMappingId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateSecurityGroupMappingResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.securityGroupMappingId = model.securityGroupMappingId;
            this.success = model.success;
        } 

        /**
         * <p>The return code. The value is 200 for a successful call, or a numeric string corresponding to the error code for a failed call.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The return message. The value is successful for a successful call, or the error description for a failed call.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The security group mapping ID.</p>
         * 
         * <strong>example:</strong>
         * <p>nm-000s6m4oayoga6446ago</p>
         */
        public Builder securityGroupMappingId(String securityGroupMappingId) {
            this.securityGroupMappingId = securityGroupMappingId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. If the value is false, the gateway maps the response to an API error based on the Code and Message values.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateSecurityGroupMappingResponseBody build() {
            return new CreateSecurityGroupMappingResponseBody(this);
        } 

    } 

}
