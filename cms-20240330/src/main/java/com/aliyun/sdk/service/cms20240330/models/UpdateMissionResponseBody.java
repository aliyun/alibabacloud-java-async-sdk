// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link UpdateMissionResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateMissionResponseBody</p>
 */
public class UpdateMissionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateMissionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMissionResponseBody create() {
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

        private Builder(UpdateMissionResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The unique identifier of the update request. You can use this ID to track and troubleshoot the call.</p>
         * 
         * <strong>example:</strong>
         * <p>1A2B3C4D-5E6F-4A7B-8C9D-0A1B2C3D4E5F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateMissionResponseBody build() {
            return new UpdateMissionResponseBody(this);
        } 

    } 

}
