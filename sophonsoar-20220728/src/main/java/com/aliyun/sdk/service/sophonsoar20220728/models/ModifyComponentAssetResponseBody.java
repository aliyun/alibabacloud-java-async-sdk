// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link ModifyComponentAssetResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyComponentAssetResponseBody</p>
 */
public class ModifyComponentAssetResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ModifyComponentAssetResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyComponentAssetResponseBody create() {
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

        private Builder(ModifyComponentAssetResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the request. This ID is unique to each request and is used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>1C5F11E9-464E-51F0-9296-43BB312A0557</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ModifyComponentAssetResponseBody build() {
            return new ModifyComponentAssetResponseBody(this);
        } 

    } 

}
