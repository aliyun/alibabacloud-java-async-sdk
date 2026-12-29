// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link CreateDiskPoolResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDiskPoolResponseBody</p>
 */
public class CreateDiskPoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DiskPoolId")
    private String diskPoolId;

    @com.aliyun.core.annotation.NameInMap("OrderId")
    private Long orderId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateDiskPoolResponseBody(Builder builder) {
        this.diskPoolId = builder.diskPoolId;
        this.orderId = builder.orderId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDiskPoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diskPoolId
     */
    public String getDiskPoolId() {
        return this.diskPoolId;
    }

    /**
     * @return orderId
     */
    public Long getOrderId() {
        return this.orderId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String diskPoolId; 
        private Long orderId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateDiskPoolResponseBody model) {
            this.diskPoolId = model.diskPoolId;
            this.orderId = model.orderId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the disk pool instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dp-xdsssafsda</p>
         */
        public Builder diskPoolId(String diskPoolId) {
            this.diskPoolId = diskPoolId;
            return this;
        }

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>50155660025****</p>
         */
        public Builder orderId(Long orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The request ID. This parameter is returned regardless of whether the call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>17EE62D8-064E-5404-8B0D-72122478****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateDiskPoolResponseBody build() {
            return new CreateDiskPoolResponseBody(this);
        } 

    } 

}
