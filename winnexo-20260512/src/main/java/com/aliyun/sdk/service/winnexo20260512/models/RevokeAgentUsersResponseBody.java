// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link RevokeAgentUsersResponseBody} extends {@link TeaModel}
 *
 * <p>RevokeAgentUsersResponseBody</p>
 */
public class RevokeAgentUsersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("revokedCount")
    private Long revokedCount;

    private RevokeAgentUsersResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.revokedCount = builder.revokedCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RevokeAgentUsersResponseBody create() {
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
     * @return revokedCount
     */
    public Long getRevokedCount() {
        return this.revokedCount;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private Long revokedCount; 

        private Builder() {
        } 

        private Builder(RevokeAgentUsersResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.revokedCount = model.revokedCount;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The number of records successfully revoked in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revokedCount(Long revokedCount) {
            this.revokedCount = revokedCount;
            return this;
        }

        public RevokeAgentUsersResponseBody build() {
            return new RevokeAgentUsersResponseBody(this);
        } 

    } 

}
