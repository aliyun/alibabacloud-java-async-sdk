// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.iacservice20210806.models;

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
 * {@link TriggerStackResponseBody} extends {@link TeaModel}
 *
 * <p>TriggerStackResponseBody</p>
 */
public class TriggerStackResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("triggerId")
    private String triggerId;

    private TriggerStackResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.triggerId = builder.triggerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TriggerStackResponseBody create() {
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
     * @return triggerId
     */
    public String getTriggerId() {
        return this.triggerId;
    }

    public static final class Builder {
        private String requestId; 
        private String triggerId; 

        private Builder() {
        } 

        private Builder(TriggerStackResponseBody model) {
            this.requestId = model.requestId;
            this.triggerId = model.triggerId;
        } 

        /**
         * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>5FE84246-BB17-54BF-9F7A-F496270AC6DA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The trigger ID of the operation. Save this ID to query the execution result or confirm the corresponding plan.</p>
         * 
         * <strong>example:</strong>
         * <p>event-as151av2iadc5f6c2k0****</p>
         */
        public Builder triggerId(String triggerId) {
            this.triggerId = triggerId;
            return this;
        }

        public TriggerStackResponseBody build() {
            return new TriggerStackResponseBody(this);
        } 

    } 

}
