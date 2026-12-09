// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link CreateVpcConnectionResponseBody} extends {@link TeaModel}
 *
 * <p>CreateVpcConnectionResponseBody</p>
 */
public class CreateVpcConnectionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("VpcConnectionId")
    private String vpcConnectionId;

    private CreateVpcConnectionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.vpcConnectionId = builder.vpcConnectionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVpcConnectionResponseBody create() {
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
     * @return vpcConnectionId
     */
    public String getVpcConnectionId() {
        return this.vpcConnectionId;
    }

    public static final class Builder {
        private String requestId; 
        private String vpcConnectionId; 

        private Builder() {
        } 

        private Builder(CreateVpcConnectionResponseBody model) {
            this.requestId = model.requestId;
            this.vpcConnectionId = model.vpcConnectionId;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the network connectivity.</p>
         * 
         * <strong>example:</strong>
         * <p>vc-xxx</p>
         */
        public Builder vpcConnectionId(String vpcConnectionId) {
            this.vpcConnectionId = vpcConnectionId;
            return this;
        }

        public CreateVpcConnectionResponseBody build() {
            return new CreateVpcConnectionResponseBody(this);
        } 

    } 

}
