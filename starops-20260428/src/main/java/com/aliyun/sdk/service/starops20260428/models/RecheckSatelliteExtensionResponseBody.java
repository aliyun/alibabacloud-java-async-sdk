// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link RecheckSatelliteExtensionResponseBody} extends {@link TeaModel}
 *
 * <p>RecheckSatelliteExtensionResponseBody</p>
 */
public class RecheckSatelliteExtensionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("configRevision")
    private Long configRevision;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private RecheckSatelliteExtensionResponseBody(Builder builder) {
        this.configRevision = builder.configRevision;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecheckSatelliteExtensionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configRevision
     */
    public Long getConfigRevision() {
        return this.configRevision;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long configRevision; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(RecheckSatelliteExtensionResponseBody model) {
            this.configRevision = model.configRevision;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The extension configuration version after the recheck request is written. You can poll GetSatelliteExtension to check the recheck result. When appliedConfigRevision is greater than or equal to this value and the state.status of the extension is no longer STARTING, the state indicates the result of this recheck. If syncStatus is OFFLINE or NO_MACHINE, the recheck is not executed, and you can stop polling.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder configRevision(Long configRevision) {
            this.configRevision = configRevision;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public RecheckSatelliteExtensionResponseBody build() {
            return new RecheckSatelliteExtensionResponseBody(this);
        } 

    } 

}
