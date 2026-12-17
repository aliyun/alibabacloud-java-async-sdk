// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link UpdateOptimizeTaskResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateOptimizeTaskResponseBody</p>
 */
public class UpdateOptimizeTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("extra")
    private java.util.Map<String, ?> extra;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateOptimizeTaskResponseBody(Builder builder) {
        this.extra = builder.extra;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateOptimizeTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return extra
     */
    public java.util.Map<String, ?> getExtra() {
        return this.extra;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.Map<String, ?> extra; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(UpdateOptimizeTaskResponseBody model) {
            this.extra = model.extra;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The version number and update time returned when saving managed backtesting configurations. Idempotent replays return the original receipt from the first save.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;revision&quot;:19,&quot;updateTime&quot;:&quot;2026-12-15T06:00:00.123456Z&quot;}</p>
         */
        public Builder extra(java.util.Map<String, ?> extra) {
            this.extra = extra;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateOptimizeTaskResponseBody build() {
            return new UpdateOptimizeTaskResponseBody(this);
        } 

    } 

}
