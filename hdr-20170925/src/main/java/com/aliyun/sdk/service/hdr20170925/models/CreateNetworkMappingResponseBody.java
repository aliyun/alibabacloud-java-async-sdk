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
 * {@link CreateNetworkMappingResponseBody} extends {@link TeaModel}
 *
 * <p>CreateNetworkMappingResponseBody</p>
 */
public class CreateNetworkMappingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("NetworkMappingId")
    private String networkMappingId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateNetworkMappingResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.networkMappingId = builder.networkMappingId;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNetworkMappingResponseBody create() {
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
     * @return networkMappingId
     */
    public String getNetworkMappingId() {
        return this.networkMappingId;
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
        private String networkMappingId; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateNetworkMappingResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.networkMappingId = model.networkMappingId;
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
         * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the network mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>nm-000lzfxh3rh93zxxz39h</p>
         */
        public Builder networkMappingId(String networkMappingId) {
            this.networkMappingId = networkMappingId;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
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

        public CreateNetworkMappingResponseBody build() {
            return new CreateNetworkMappingResponseBody(this);
        } 

    } 

}
