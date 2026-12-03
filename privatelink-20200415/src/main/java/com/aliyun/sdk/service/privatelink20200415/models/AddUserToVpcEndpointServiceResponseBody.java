// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415.models;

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
 * {@link AddUserToVpcEndpointServiceResponseBody} extends {@link TeaModel}
 *
 * <p>AddUserToVpcEndpointServiceResponseBody</p>
 */
public class AddUserToVpcEndpointServiceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("userARN")
    private String userARN;

    @com.aliyun.core.annotation.NameInMap("userId")
    private Long userId;

    private AddUserToVpcEndpointServiceResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.userARN = builder.userARN;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddUserToVpcEndpointServiceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return userARN
     */
    public String getUserARN() {
        return this.userARN;
    }

    /**
     * @return userId
     */
    public Long getUserId() {
        return this.userId;
    }

    public static final class Builder {
        private String requestId; 
        private String userARN; 
        private Long userId; 

        private Builder() {
        } 

        private Builder(AddUserToVpcEndpointServiceResponseBody model) {
            this.requestId = model.requestId;
            this.userARN = model.userARN;
            this.userId = model.userId;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0ED8D006-F706-4D23-88ED-E11ED28DCAC0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The service whitelist in ARN format that is added in this authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram:<em>::</em></p>
         */
        public Builder userARN(String userARN) {
            this.userARN = userARN;
            return this;
        }

        /**
         * <p>The service whitelist in UID format that is added in this authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        public Builder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public AddUserToVpcEndpointServiceResponseBody build() {
            return new AddUserToVpcEndpointServiceResponseBody(this);
        } 

    } 

}
