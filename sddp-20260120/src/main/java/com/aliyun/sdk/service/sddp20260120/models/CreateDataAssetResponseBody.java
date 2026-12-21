// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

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
 * {@link CreateDataAssetResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDataAssetResponseBody</p>
 */
public class CreateDataAssetResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateDataAssetResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataAssetResponseBody create() {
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

    public static final class Builder {
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateDataAssetResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The unique identifier of the API request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-12AB-34CD-56EF-7890ABCDEF12</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateDataAssetResponseBody build() {
            return new CreateDataAssetResponseBody(this);
        } 

    } 

}
