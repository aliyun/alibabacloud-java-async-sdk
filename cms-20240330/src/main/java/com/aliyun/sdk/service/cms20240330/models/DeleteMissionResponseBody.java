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
 * {@link DeleteMissionResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteMissionResponseBody</p>
 */
public class DeleteMissionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DeleteMissionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteMissionResponseBody create() {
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

        private Builder(DeleteMissionResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the request. You can use this ID to troubleshoot API call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>48B7D2CA-315F-4C2D-A786-9E3AB4CDE5F1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeleteMissionResponseBody build() {
            return new DeleteMissionResponseBody(this);
        } 

    } 

}
